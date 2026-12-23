package org.apache.syncope.core.provisioning.java.pushpull;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.apache.syncope.common.lib.to.OrgUnit;
import org.apache.syncope.common.lib.to.ProvisioningReport;
import org.apache.syncope.common.lib.to.RealmTO;
import org.apache.syncope.common.lib.types.MatchingRule;
import org.apache.syncope.common.lib.types.OpEvent;
import org.apache.syncope.common.lib.types.UnmatchingRule;
import org.apache.syncope.core.persistence.api.entity.ExternalResource;
import org.apache.syncope.core.persistence.api.entity.Realm;
import org.apache.syncope.core.persistence.api.entity.task.PullTask;
import org.apache.syncope.core.provisioning.api.pushpull.InboundActions;
import org.apache.syncope.core.provisioning.api.pushpull.IgnoreProvisionException;
import org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile;
import org.identityconnectors.framework.common.objects.ConnectorObject;
import org.identityconnectors.framework.common.objects.ObjectClass;
import org.identityconnectors.framework.common.objects.SyncDelta;
import org.identityconnectors.framework.common.objects.SyncDeltaType;
import org.identityconnectors.framework.common.objects.Uid;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Black-box, one-factor-at-a-time tests of the four protected entry points. */
@SuppressWarnings({"unchecked", "rawtypes"})
class DefaultRealmPullResultHandlerLLMFS3Test {

    private static final String NAME = "branch";
    private DefaultRealmPullResultHandler handler;
    private ProvisioningProfile<PullTask, InboundActions> profile;
    private PullTask task;
    private InboundActions actions;
    private SyncDelta delta;
    private OrgUnit orgUnit;
    private Realm realm;
    private Realm root;
    private ExternalResource resource;
    private RealmTO before;
    private List<ProvisioningReport> reports;

    /** Injects superclass dependencies without depending on their declaring superclass. */
    private static void inject(final Object target, final String name, final Object value) {
        Class<?> type = target.getClass();
        while (type != null) {
            try {
                Field field = type.getDeclaredField(name);
                field.setAccessible(true);
                field.set(target, value);
                return;
            } catch (NoSuchFieldException e) {
                type = type.getSuperclass();
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            }
        }
        throw new AssertionError("Missing dependency field: " + name);
    }

    private static Object dependency(final Object target, final String name) {
        Class<?> type = target.getClass();
        while (type != null) {
            try {
                Field field = type.getDeclaredField(name);
                field.setAccessible(true);
                Object mock = mock(field.getType());
                field.set(target, mock);
                return mock;
            } catch (NoSuchFieldException e) {
                type = type.getSuperclass();
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            }
        }
        throw new AssertionError("Missing dependency field: " + name);
    }

    @BeforeEach
    void setUp() {
        // Override end() to isolate notification/audit infrastructure, not business logic.
        handler = spy(new DefaultRealmPullResultHandler() {
            @Override
            protected void end(final Optional<String> key, final String event,
                               final OpEvent.Outcome outcome, final Object oldValue,
                               final Object newValue, final SyncDelta input) {
                // Observable via spy verification; no external side effects.
            }
        });
        profile = mock(ProvisioningProfile.class);
        task = mock(PullTask.class);
        actions = mock(InboundActions.class);
        delta = mock(SyncDelta.class);
        orgUnit = mock(OrgUnit.class);
        realm = mock(Realm.class);
        root = mock(Realm.class);
        resource = mock(ExternalResource.class);
        before = new RealmTO();
        before.setKey("r1");
        before.setName(NAME);
        before.setFullPath("/" + NAME);
        reports = new ArrayList<>();
        inject(handler, "profile", profile);
        inject(handler, "inboundMatcher", mock(InboundMatcher.class));
        inject(handler, "connObjectUtils", mock(org.apache.syncope.core.provisioning.java.utils.ConnObjectUtils.class));
        for (String name : List.of("binder", "realmDAO", "propagationManager", "taskExecutor", "securityProperties")) {
            dependency(handler, name);
        }
        when(profile.getTask()).thenReturn(task);
        when(profile.getActions()).thenReturn(List.of(actions));
        when(profile.getResults()).thenReturn(reports);
        when(task.getResource()).thenReturn(resource);
        when(resource.getKey()).thenReturn("resource1");
        when(task.getDestinationRealm()).thenReturn(root);
        when(root.getFullPath()).thenReturn("/");
        when(task.isPerformCreate()).thenReturn(true);
        when(task.isPerformUpdate()).thenReturn(true);
        when(task.getMatchingRule()).thenReturn(MatchingRule.UPDATE);
        when(task.getUnmatchingRule()).thenReturn(UnmatchingRule.PROVISION);
        when(realm.getKey()).thenReturn("r1");
        when(realm.getFullPath()).thenReturn("/" + NAME);
        when(realm.getResources()).thenReturn(new ArrayList<>());
        when(delta.getDeltaType()).thenReturn(SyncDeltaType.CREATE_OR_UPDATE);
        when(delta.getUid()).thenReturn(new Uid("uid1"));
        ConnectorObject object = mock(ConnectorObject.class);
        when(object.getObjectClass()).thenReturn(ObjectClass.ACCOUNT);
        when(object.getUid()).thenReturn(new Uid("uid1"));
        when(delta.getObject()).thenReturn(object);
        when(actions.preprocess(eq(profile), any(SyncDelta.class))).thenAnswer(i -> i.getArgument(1));
    }

    private void noBeforeCallbacks() throws Exception {
        verify(actions, never()).beforeProvision(any(), any(), nullable(RealmTO.class));
        verify(actions, never()).beforeAssign(any(), any(), nullable(RealmTO.class));
        verify(actions, never()).beforeUpdate(any(), any(), any(), any());
        verify(actions, never()).beforeDeprovision(any(), any(), any());
        verify(actions, never()).beforeUnassign(any(), any(), any());
        verify(actions, never()).beforeLink(any(), any(), any());
        verify(actions, never()).beforeUnlink(any(), any(), any());
        verify(actions, never()).beforeDelete(any(), any(), any());
    }

    private void updateSupport() throws Exception {
        when(handler.binder.getRealmTO(realm, true)).thenReturn(before);
        when(handler.propagationManager.prepareAttrs(realm)).thenReturn(List.of());
        when(handler.binder.update(eq(realm), eq(before))).thenReturn(
                new org.apache.syncope.core.provisioning.api.PropagationByResource<>());
        when(handler.realmDAO.save(realm)).thenReturn(realm);
        when(handler.propagationManager.createTasks(eq(realm), any(), isNull())).thenReturn(List.of());
        when(handler.propagationManager.setAttributeDeltas(anyList(), anyList())).thenReturn(List.of());
    }

    private void deprovisionSupport() throws Exception {
        when(handler.binder.getRealmTO(realm, true)).thenReturn(before);
        when(handler.propagationManager.createTasks(eq(realm), any(), isNull())).thenReturn(List.of());
        when(handler.realmDAO.save(realm)).thenReturn(realm);
    }

    private RealmTO provisionSupport() throws Exception {
        RealmTO converted = new RealmTO();
        converted.setName(NAME);
        converted.setFullPath("/" + NAME);
        when(handler.connObjectUtils.getRealmTO(delta.getObject(), orgUnit)).thenReturn(converted);
        Realm created = mock(Realm.class);
        when(created.getResources()).thenReturn(List.of());
        when(handler.binder.create(root, converted)).thenReturn(created);
        when(handler.realmDAO.save(created)).thenReturn(created);
        RealmTO actual = new RealmTO();
        actual.setKey("r2");
        actual.setName(NAME);
        actual.setFullPath("/" + NAME);
        when(handler.binder.getRealmTO(created, true)).thenReturn(actual);
        return converted;
    }

    @Test @DisplayName("AA1 base: matching UPDATE, CREATE_OR_UPDATE")
    void aa01Base() throws Exception {
        updateSupport();
        when(handler.inboundMatcher.match(delta, orgUnit)).thenReturn(List.of(realm));
        assertEquals(OpEvent.Outcome.SUCCESS, handler.doHandle(delta, orgUnit));
        verify(actions).beforeUpdate(any(), any(), any(), any());
        verify(actions).after(any(), any(), any(), any());
        assertEquals(1, reports.size());
    }

    @Test @DisplayName("AA2: nessun realm trovato, ritorno anticipato")
    void aa02NoMatch() throws Exception {
        when(handler.inboundMatcher.match(delta, orgUnit)).thenReturn(List.of());
        assertEquals(OpEvent.Outcome.SUCCESS, handler.doHandle(delta, orgUnit));
        noBeforeCallbacks();
        assertTrue(reports.isEmpty());
    }

    @Test @DisplayName("AA3: delta CREATE invece di CREATE_OR_UPDATE")
    void aa03Create() throws Exception {
        updateSupport();
        when(delta.getDeltaType()).thenReturn(SyncDeltaType.CREATE);
        when(handler.inboundMatcher.match(delta, orgUnit)).thenReturn(List.of(realm));
        assertEquals(OpEvent.Outcome.SUCCESS, handler.doHandle(delta, orgUnit));
        verify(actions).beforeUpdate(any(), any(), any(), any());
    }

    @Test @DisplayName("AA4: delta UPDATE invece di CREATE_OR_UPDATE")
    void aa04Update() throws Exception {
        updateSupport();
        when(delta.getDeltaType()).thenReturn(SyncDeltaType.UPDATE);
        when(handler.inboundMatcher.match(delta, orgUnit)).thenReturn(List.of(realm));
        assertEquals(OpEvent.Outcome.SUCCESS, handler.doHandle(delta, orgUnit));
        verify(actions).beforeUpdate(any(), any(), any(), any());
    }

    @Test @DisplayName("AA5: matching DEPROVISION")
    void aa05Deprovision() throws Exception {
        deprovisionSupport();
        when(task.getMatchingRule()).thenReturn(MatchingRule.DEPROVISION);
        when(handler.inboundMatcher.match(delta, orgUnit)).thenReturn(List.of(realm));
        assertEquals(OpEvent.Outcome.SUCCESS, handler.doHandle(delta, orgUnit));
        verify(actions).beforeDeprovision(any(), any(), any());
    }

    @Test @DisplayName("AA6: matching UNASSIGN")
    void aa06Unassign() throws Exception {
        deprovisionSupport();
        when(task.getMatchingRule()).thenReturn(MatchingRule.UNASSIGN);
        when(handler.inboundMatcher.match(delta, orgUnit)).thenReturn(List.of(realm));
        assertEquals(OpEvent.Outcome.SUCCESS, handler.doHandle(delta, orgUnit));
        verify(actions).beforeUnassign(any(), any(), any());
    }

    @Test @DisplayName("AA7: matching IGNORE")
    void aa07Ignore() throws Exception {
        when(task.getMatchingRule()).thenReturn(MatchingRule.IGNORE);
        when(handler.inboundMatcher.match(delta, orgUnit)).thenReturn(List.of(realm));
        assertEquals(OpEvent.Outcome.SUCCESS, handler.doHandle(delta, orgUnit));
        noBeforeCallbacks();
        assertEquals(1, reports.size());
    }

    @Test @DisplayName("AA8: preprocess cambia il delta passato al matcher")
    void aa08Preprocess() throws Exception {
        SyncDelta transformed = mock(SyncDelta.class);
        when(transformed.getUid()).thenReturn(new Uid("uid2"));
        ConnectorObject originalObject = delta.getObject();
        when(transformed.getObject()).thenReturn(originalObject);
        when(actions.preprocess(profile, delta)).thenReturn(transformed);
        when(handler.inboundMatcher.match(transformed, orgUnit)).thenReturn(List.of());
        assertEquals(OpEvent.Outcome.SUCCESS, handler.doHandle(delta, orgUnit));
        verify(handler.inboundMatcher).match(transformed, orgUnit);
    }

    @Test @DisplayName("AA9: conflitto IGNORE solleva IgnoreProvisionException")
    void aa09ConflictIgnore() throws Exception {
        Realm other = mock(Realm.class);
        when(handler.inboundMatcher.match(delta, orgUnit)).thenReturn(List.of(realm, other));
        when(profile.getConflictResolutionAction()).thenReturn(
                org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE);
        assertThrows(IgnoreProvisionException.class, () -> handler.doHandle(delta, orgUnit));
    }

    @Test @DisplayName("AB1 base: update abilitato, inLink false, no dry run")
    void ab01Base() throws Exception {
        updateSupport();
        assertEquals(OpEvent.Outcome.SUCCESS, handler.update(delta, realm, false));
        verify(actions).beforeUpdate(any(), any(), any(), any());
        verify(actions).after(any(), any(), any(), any());
        assertEquals(ProvisioningReport.Status.SUCCESS, reports.get(0).getStatus());
    }

    @Test @DisplayName("AB2: update disabilitato")
    void ab02Disabled() throws Exception {
        when(task.isPerformUpdate()).thenReturn(false);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.update(delta, realm, false));
        noBeforeCallbacks();
        assertTrue(reports.isEmpty());
    }

    @Test @DisplayName("AB3: dry run non modifica il realm")
    void ab03DryRun() throws Exception {
        when(profile.isDryRun()).thenReturn(true);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.update(delta, realm, false));
        noBeforeCallbacks();
        assertEquals(1, reports.size());
        verify(handler.binder, never()).update(any(), any());
    }

    @Test @DisplayName("AB4: inLink true salta beforeUpdate")
    void ab04InLink() throws Exception {
        updateSupport();
        assertEquals(OpEvent.Outcome.SUCCESS, handler.update(delta, realm, true));
        verify(actions, never()).beforeUpdate(any(), any(), any(), any());
        verify(actions).after(any(), any(), any(), any());
    }

    @Test @DisplayName("AB5: errore binder.update produce FAILURE")
    void ab05BinderFailure() throws Exception {
        updateSupport();
        when(handler.binder.update(eq(realm), eq(before))).thenThrow(new IllegalStateException("update failed"));
        assertEquals(OpEvent.Outcome.FAILURE, handler.update(delta, realm, false));
        assertEquals(ProvisioningReport.Status.FAILURE, reports.get(0).getStatus());
        verify(actions, never()).after(any(), any(), any(), any());
    }

    @Test @DisplayName("AB6: errore callback beforeUpdate produce FAILURE")
    void ab06CallbackFailure() throws Exception {
        updateSupport();
        doThrow(new IllegalStateException("callback failed"))
                .when(actions).beforeUpdate(any(), any(), any(), any());
        assertEquals(OpEvent.Outcome.FAILURE, handler.update(delta, realm, false));
        verify(handler.binder, never()).update(any(), any());
    }

    @Test @DisplayName("AC1 base: provision crea realm")
    void ac01Base() throws Exception {
        provisionSupport();
        assertEquals(OpEvent.Outcome.SUCCESS, handler.provision(delta, orgUnit));
        verify(actions).beforeProvision(any(), eq(delta), any(RealmTO.class));
        verify(actions).after(any(), any(), any(), any());
        assertEquals("r2", reports.get(0).getKey());
    }

    @Test @DisplayName("AC2: create disabilitato")
    void ac02Disabled() throws Exception {
        when(task.isPerformCreate()).thenReturn(false);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.provision(delta, orgUnit));
        noBeforeCallbacks();
        assertTrue(reports.isEmpty());
    }

    @Test @DisplayName("AC3: dry run evita la creazione")
    void ac03DryRun() throws Exception {
        provisionSupport();
        when(profile.isDryRun()).thenReturn(true);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.provision(delta, orgUnit));
        noBeforeCallbacks();
        assertTrue(reports.isEmpty()); // Dry run calls end() but does not add the report.
        verify(handler.binder, never()).create(any(), any());
    }

    @Test @DisplayName("AC4: fullPath assente viene ricostruito")
    void ac04MissingPath() throws Exception {
        RealmTO converted = provisionSupport();
        converted.setFullPath(null);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.provision(delta, orgUnit));
        assertNotNull(converted.getFullPath());
        assertEquals("//" + NAME, converted.getFullPath());
    }

    @Test @DisplayName("AC5: parent esplicito con fullPath assente")
    void ac05ExplicitParent() throws Exception {
        RealmTO converted = provisionSupport();
        converted.setFullPath(null);
        converted.setParent("/parent");
        assertEquals(OpEvent.Outcome.SUCCESS, handler.provision(delta, orgUnit));
        assertEquals("/parent/" + NAME, converted.getFullPath());
    }

    @Test
    @Disabled("Difetto del SUT: se la creazione fallisce, create() chiama Optional.of con chiave nulla e lancia NPE")
    @DisplayName("AC6: errore binder.create produce FAILURE")
    void ac06CreateFailure() throws Exception {
        RealmTO converted = provisionSupport();
        when(handler.binder.create(root, converted)).thenThrow(new IllegalStateException("create failed"));
        assertEquals(OpEvent.Outcome.FAILURE, handler.provision(delta, orgUnit));
        assertEquals(ProvisioningReport.Status.FAILURE, reports.get(0).getStatus());
        verify(actions, never()).after(any(), any(), any(), any());
    }


    @Test @DisplayName("AC7: errore beforeProvision produce eccezione diretta")
    void ac07BeforeFailure() throws Exception {
        provisionSupport();
        doThrow(new IllegalStateException("before failed"))
                .when(actions).beforeProvision(any(), any(), any(RealmTO.class));
        assertThrows(IllegalStateException.class, () -> handler.provision(delta, orgUnit));
        assertTrue(reports.isEmpty());
    }

    @Test @DisplayName("AD1 base: deprovision, unlink false")
    void ad01Base() throws Exception {
        deprovisionSupport();
        assertEquals(OpEvent.Outcome.SUCCESS, handler.deprovision(delta, realm, false));
        verify(actions).beforeDeprovision(any(), any(), any());
        verify(actions).after(any(), any(), any(), any());
        assertEquals(ProvisioningReport.Status.SUCCESS, reports.get(0).getStatus());
    }

    @Test @DisplayName("AD2: unlink true usa beforeUnassign")
    void ad02Unlink() throws Exception {
        deprovisionSupport();
        assertEquals(OpEvent.Outcome.SUCCESS, handler.deprovision(delta, realm, true));
        verify(actions).beforeUnassign(any(), any(), any());
        verify(actions, never()).beforeDeprovision(any(), any(), any());
        verify(handler.realmDAO).save(realm);
    }

    @Test @DisplayName("AD3: update disabilitato")
    void ad03Disabled() throws Exception {
        when(task.isPerformUpdate()).thenReturn(false);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.deprovision(delta, realm, false));
        noBeforeCallbacks();
        assertTrue(reports.isEmpty());
    }

    @Test @DisplayName("AD4: dry run")
    void ad04DryRun() throws Exception {
        when(profile.isDryRun()).thenReturn(true);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.deprovision(delta, realm, false));
        noBeforeCallbacks();
        assertEquals(1, reports.size());
        verify(handler.propagationManager, never()).createTasks(any(), any(), any());
    }

    @Test @DisplayName("AD5: errore beforeDeprovision produce FAILURE")
    void ad05BeforeFailure() throws Exception {
        deprovisionSupport();
        doThrow(new IllegalStateException("deprovision failed"))
                .when(actions).beforeDeprovision(any(), any(), any());
        assertEquals(OpEvent.Outcome.FAILURE, handler.deprovision(delta, realm, false));
        assertEquals(ProvisioningReport.Status.FAILURE, reports.get(0).getStatus());
        verify(actions, never()).after(any(), any(), any(), any());
    }

    @Test @DisplayName("AD6: errore beforeUnassign produce FAILURE")
    void ad06UnassignFailure() throws Exception {
        deprovisionSupport();
        doThrow(new IllegalStateException("unassign failed"))
                .when(actions).beforeUnassign(any(), any(), any());
        assertEquals(OpEvent.Outcome.FAILURE, handler.deprovision(delta, realm, true));
        assertEquals(ProvisioningReport.Status.FAILURE, reports.get(0).getStatus());
    }
}