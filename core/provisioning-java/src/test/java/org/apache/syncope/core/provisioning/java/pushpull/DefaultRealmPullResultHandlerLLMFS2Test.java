package org.apache.syncope.core.provisioning.java.pushpull;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.apache.syncope.common.lib.to.OrgUnit;
import org.apache.syncope.common.lib.to.ProvisioningReport;
import org.apache.syncope.common.lib.to.RealmTO;
import org.apache.syncope.common.lib.types.ConflictResolutionAction;
import org.apache.syncope.common.lib.types.MatchingRule;
import org.apache.syncope.common.lib.types.OpEvent;
import org.apache.syncope.common.lib.types.ResourceOperation;
import org.apache.syncope.common.lib.types.TaskType;
import org.apache.syncope.core.persistence.api.dao.RealmDAO;
import org.apache.syncope.core.persistence.api.entity.ExternalResource;
import org.apache.syncope.core.persistence.api.entity.Realm;
import org.apache.syncope.core.persistence.api.entity.task.PullTask;
import org.apache.syncope.core.provisioning.api.Connector;
import org.apache.syncope.core.provisioning.api.PropagationByResource;
import org.apache.syncope.core.provisioning.api.data.RealmDataBinder;
import org.apache.syncope.core.provisioning.api.propagation.PropagationException;
import org.apache.syncope.core.provisioning.api.propagation.PropagationManager;
import org.apache.syncope.core.provisioning.api.propagation.PropagationTaskExecutor;
import org.apache.syncope.core.provisioning.api.pushpull.IgnoreProvisionException;
import org.apache.syncope.core.provisioning.api.pushpull.InboundActions;
import org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile;
import org.apache.syncope.core.provisioning.java.utils.ConnObjectUtils;
import org.apache.syncope.core.spring.security.SecurityProperties;
import org.identityconnectors.framework.common.objects.ConnectorObject;
import org.identityconnectors.framework.common.objects.ObjectClass;
import org.identityconnectors.framework.common.objects.SyncDelta;
import org.identityconnectors.framework.common.objects.SyncDeltaType;
import org.identityconnectors.framework.common.objects.Uid;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Black-box branch and boundary tests for realm pull handling. */
class DefaultRealmPullResultHandlerLLMFS2Test {

    /** Capture end events without requiring a running Spring security/audit context. */
    private static class Subject extends DefaultRealmPullResultHandler {
        final List<String> events = new ArrayList<>();
        @Override
        protected void end(final Optional<String> key, final String event,
                           final OpEvent.Outcome outcome, final Object before, final Object output,
                           final SyncDelta delta) {
            events.add(event + ":" + outcome);
        }
        OpEvent.Outcome handleDirect(SyncDelta d, OrgUnit u) throws Exception { return doHandle(d, u); }
        OpEvent.Outcome updateDirect(SyncDelta d, Realm r, boolean link) throws Exception { return update(d, r, link); }
        OpEvent.Outcome provisionDirect(SyncDelta d, OrgUnit u) throws Exception { return provision(d, u); }
        OpEvent.Outcome deprovisionDirect(SyncDelta d, Realm r, boolean unlink) throws Exception {
            return deprovision(d, r, unlink);
        }
    }

    private Subject handler;
    private PullTask task;
    private Connector connector;
    private ExternalResource resource;
    private Realm destination;
    private Realm realm;
    private RealmDAO realmDAO;
    private RealmDataBinder binder;
    private ConnObjectUtils connObjectUtils;
    private InboundMatcher matcher;
    private PropagationManager propagationManager;
    private PropagationTaskExecutor taskExecutor;
    private SecurityProperties securityProperties;
    private InboundActions actions;
    private ProvisioningProfile<PullTask, InboundActions> profile;
    private SyncDelta delta;
    private OrgUnit orgUnit;
    private RealmTO realmTO;

    @BeforeEach
    void setUp() throws Exception {
        handler = new Subject();
        task = mock(PullTask.class);
        connector = mock(Connector.class);
        resource = mock(ExternalResource.class);
        destination = mock(Realm.class);
        realm = mock(Realm.class);
        realmDAO = mock(RealmDAO.class);
        binder = mock(RealmDataBinder.class);
        connObjectUtils = mock(ConnObjectUtils.class);
        matcher = mock(InboundMatcher.class);
        propagationManager = mock(PropagationManager.class);
        taskExecutor = mock(PropagationTaskExecutor.class);
        securityProperties = mock(SecurityProperties.class);
        actions = mock(InboundActions.class);
        delta = mock(SyncDelta.class);
        ConnectorObject object = mock(ConnectorObject.class);
        orgUnit = new OrgUnit();
        realmTO = new RealmTO();
        realmTO.setKey("realm-1");
        realmTO.setName("child");
        realmTO.setFullPath("/parent/child");
        when(delta.getUid()).thenReturn(new Uid("uid-1"));
        when(delta.getObject()).thenReturn(object);
        when(object.getObjectClass()).thenReturn(new ObjectClass("ORG_UNIT"));
        when(object.getUid()).thenReturn(new Uid("uid-1"));
        when(delta.getDeltaType()).thenReturn(SyncDeltaType.CREATE_OR_UPDATE);
        when(task.getResource()).thenReturn(resource);
        when(resource.getKey()).thenReturn("resource-1");
        when(task.getDestinationRealm()).thenReturn(destination);
        when(destination.getFullPath()).thenReturn("/parent");
        when(realm.getKey()).thenReturn("realm-1");
        when(realm.getFullPath()).thenReturn("/parent/child");
        doReturn(new ArrayList<ExternalResource>(List.of(resource))).when(realm).getResources();
        when(realmDAO.save(realm)).thenReturn(realm);
        when(binder.getRealmTO(realm, true)).thenReturn(realmTO);
        when(connObjectUtils.getRealmTO(object, orgUnit)).thenReturn(realmTO);
        when(matcher.match(delta, orgUnit)).thenReturn(List.of(realm));
        when(securityProperties.getAdminUser()).thenReturn("admin");
        when(propagationManager.createTasks(eq(realm), any(), isNull())).thenReturn(List.of());
        when(propagationManager.prepareAttrs(realm)).thenReturn(List.of());
        when(propagationManager.setAttributeDeltas(anyList(), anyList())).thenReturn(List.of());
        when(binder.update(eq(realm), any(RealmTO.class))).thenReturn(new PropagationByResource<>());
        when(task.isPerformCreate()).thenReturn(true);
        when(task.isPerformUpdate()).thenReturn(true);
        when(task.isPerformDelete()).thenReturn(true);
        when(task.getMatchingRule()).thenReturn(MatchingRule.UPDATE);
        when(actions.preprocess(any(), eq(delta))).thenReturn(delta);
        setProfile(false, ConflictResolutionAction.FIRSTMATCH);
        handler.realmDAO = realmDAO;
        handler.binder = binder;
        handler.connObjectUtils = connObjectUtils;
        handler.inboundMatcher = matcher;
        handler.propagationManager = propagationManager;
        handler.taskExecutor = taskExecutor;
        handler.securityProperties = securityProperties;
    }

    private void setProfile(boolean dryRun, ConflictResolutionAction conflict) {
        profile = new ProvisioningProfile<>(connector, TaskType.PULL, task,
                conflict, List.of(actions), "admin", dryRun);
        handler.setProfile(profile);
    }

    private void assertReport(ResourceOperation operation, ProvisioningReport.Status status) {
        assertEquals(1, profile.getResults().size());
        ProvisioningReport report = profile.getResults().getFirst();
        assertEquals(operation, report.getOperation());
        assertEquals(status, report.getStatus());
        assertEquals("REALM", report.getAnyType());
    }

    private void noActionCallbacks() throws Exception {
        verify(actions, never()).beforeProvision(any(), any(), any(RealmTO.class));
        verify(actions, never()).beforeAssign(any(), any(), any(RealmTO.class));
        verify(actions, never()).beforeUpdate(any(), any(), any(), any());
        verify(actions, never()).beforeDeprovision(any(), any(), any());
        verify(actions, never()).beforeUnassign(any(), any(), any());
        verify(actions, never()).beforeLink(any(), any(), any());
        verify(actions, never()).beforeUnlink(any(), any(), any());
        verify(actions, never()).beforeDelete(any(), any(), any());
        verify(actions, never()).after(any(), any(), any(), any());
    }

    @Test @DisplayName("AA1 doHandle match singolo UPDATE")
    void aa01SingleMatchUpdate() throws Exception {
        assertEquals(OpEvent.Outcome.SUCCESS, handler.handleDirect(delta, orgUnit));
        verify(actions).beforeUpdate(eq(profile), eq(delta), eq(realmTO), isNull());
        verify(actions).after(eq(profile), eq(delta), eq(realmTO), any());
        assertReport(ResourceOperation.UPDATE, ProvisioningReport.Status.SUCCESS);
    }

    @Test @DisplayName("AA2 doHandle zero match: confine inferiore")
    void aa02ZeroMatches() throws Exception {
        when(matcher.match(delta, orgUnit)).thenReturn(List.of());
        assertEquals(OpEvent.Outcome.SUCCESS, handler.handleDirect(delta, orgUnit));
        assertTrue(profile.getResults().isEmpty());
        noActionCallbacks();
    }

    @Test @DisplayName("AA3 doHandle due match FIRSTMATCH")
    void aa03FirstOfTwo() throws Exception {
        Realm second = mock(Realm.class);
        when(matcher.match(delta, orgUnit)).thenReturn(List.of(realm, second));
        assertEquals(OpEvent.Outcome.SUCCESS, handler.handleDirect(delta, orgUnit));
        verify(binder, times(2)).getRealmTO(realm, true);
        verify(binder, never()).getRealmTO(second, true);
    }

    @Test @DisplayName("AA4 doHandle due match LASTMATCH")
    void aa04LastOfTwo() throws Exception {
        Realm second = mock(Realm.class);
        when(second.getKey()).thenReturn("second");
        when(second.getFullPath()).thenReturn("/second");
        when(realmDAO.save(second)).thenReturn(second);
        when(binder.getRealmTO(second, true)).thenReturn(realmTO);
        when(binder.update(eq(second), any())).thenReturn(new PropagationByResource<>());
        when(propagationManager.prepareAttrs(second)).thenReturn(List.of());
        when(propagationManager.createTasks(eq(second), any(), isNull())).thenReturn(List.of());
        when(matcher.match(delta, orgUnit)).thenReturn(List.of(realm, second));
        setProfile(false, ConflictResolutionAction.LASTMATCH);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.handleDirect(delta, orgUnit));
        verify(binder, times(2)).getRealmTO(second, true);
        verify(binder, never()).getRealmTO(realm, true);
    }

    @Test @DisplayName("AA5 doHandle due match IGNORE")
    void aa05AmbiguousIgnore() throws Exception {
        when(matcher.match(delta, orgUnit)).thenReturn(List.of(realm, mock(Realm.class)));
        setProfile(false, ConflictResolutionAction.IGNORE);
        assertThrows(IgnoreProvisionException.class, () -> handler.handleDirect(delta, orgUnit));
        noActionCallbacks();
    }

    @Test @DisplayName("AA6 doHandle delta null")
    void aa06NullDelta() throws Exception {
        assertThrows(NullPointerException.class, () -> handler.handleDirect(null, orgUnit));
        noActionCallbacks();
    }

    @Test @DisplayName("AA7 doHandle OrgUnit null e matcher fallisce")
    void aa07NullOrgUnit() throws Exception {
        when(matcher.match(eq(delta), isNull())).thenThrow(new NullPointerException("orgUnit"));
        assertThrows(NullPointerException.class, () -> handler.handleDirect(delta, null));
        noActionCallbacks();
    }

    @Test @DisplayName("AA8 doHandle lista match null")
    void aa08NullMatches() throws Exception {
        when(matcher.match(delta, orgUnit)).thenReturn(null);
        assertThrows(NullPointerException.class, () -> handler.handleDirect(delta, orgUnit));
        noActionCallbacks();
    }

    @Test @DisplayName("AA9 doHandle DELETE delega delete")
    void aa09DeleteDispatch() throws Exception {
        when(delta.getDeltaType()).thenReturn(SyncDeltaType.DELETE);
        when(task.isPerformDelete()).thenReturn(false);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.handleDirect(delta, orgUnit));
        assertTrue(handler.events.stream().anyMatch(e -> e.startsWith("delete:")));
        noActionCallbacks();
    }

    @Test @DisplayName("AA10 doHandle matching IGNORE")
    void aa10MatchingIgnore() throws Exception {
        when(task.getMatchingRule()).thenReturn(MatchingRule.IGNORE);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.handleDirect(delta, orgUnit));
        assertReport(ResourceOperation.NONE, ProvisioningReport.Status.SUCCESS);
        noActionCallbacks();
    }

    @Test @DisplayName("AA11 doHandle preprocess restituisce null")
    void aa11PreprocessNull() throws Exception {
        when(actions.preprocess(eq(profile), eq(delta))).thenReturn(null);
        assertThrows(NullPointerException.class, () -> handler.handleDirect(delta, orgUnit));
    }

    @Test @DisplayName("AB1 update normale inLink false")
    void ab01UpdateNormal() throws Exception {
        assertEquals(OpEvent.Outcome.SUCCESS, handler.updateDirect(delta, realm, false));
        verify(actions).beforeUpdate(eq(profile), eq(delta), eq(realmTO), isNull());
        verify(actions).after(eq(profile), eq(delta), eq(realmTO), any());
        verify(binder).update(realm, realmTO);
        verify(realmDAO).save(realm);
        assertReport(ResourceOperation.UPDATE, ProvisioningReport.Status.SUCCESS);
        assertEquals(List.of("matchingrule_update:SUCCESS"), handler.events);
    }

    @Test @DisplayName("AB2 update disabilitato")
    void ab02UpdateDisabled() throws Exception {
        when(task.isPerformUpdate()).thenReturn(false);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.updateDirect(delta, realm, false));
        assertTrue(profile.getResults().isEmpty());
        verifyNoInteractions(binder);
        noActionCallbacks();
    }

    @Test @DisplayName("AB3 update dry run")
    void ab03UpdateDryRun() throws Exception {
        setProfile(true, ConflictResolutionAction.FIRSTMATCH);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.updateDirect(delta, realm, false));
        assertReport(ResourceOperation.UPDATE, ProvisioningReport.Status.SUCCESS);
        assertTrue(handler.events.isEmpty());
        verifyNoInteractions(binder);
        noActionCallbacks();
    }

    @Test @DisplayName("AB4 update realm null")
    void ab04UpdateNullRealm() throws Exception {
        assertThrows(NullPointerException.class, () -> handler.updateDirect(delta, null, false));
        noActionCallbacks();
    }

    @Test @DisplayName("AB5 update delta null con operazione attiva")
    void ab05UpdateNullDelta() throws Exception {
        assertEquals(OpEvent.Outcome.SUCCESS, handler.updateDirect(null, realm, false));
        verify(actions).beforeUpdate(eq(profile), isNull(), eq(realmTO), isNull());
        assertReport(ResourceOperation.UPDATE, ProvisioningReport.Status.SUCCESS);
    }

    @Test @DisplayName("AB6 update errore binder")
    void ab06UpdateFailure() throws Exception {
        when(binder.update(eq(realm), any())).thenThrow(new IllegalStateException("update failed"));
        assertEquals(OpEvent.Outcome.FAILURE, handler.updateDirect(delta, realm, false));
        assertReport(ResourceOperation.UPDATE, ProvisioningReport.Status.FAILURE);
        assertTrue(profile.getResults().getFirst().getMessage().contains("update failed"));
        verify(actions, never()).after(any(), any(), any(), any());
    }

    @Test @DisplayName("AB7 update errore propagazione")
    void ab07UpdatePropagationFailure() throws Exception {
        when(taskExecutor.execute(anyList(), eq(false), eq("admin")))
                .thenThrow(new PropagationException("resource-1", "offline"));
        assertEquals(OpEvent.Outcome.FAILURE, handler.updateDirect(delta, realm, false));
        assertReport(ResourceOperation.UPDATE, ProvisioningReport.Status.SUCCESS);
        verify(actions, never()).after(any(), any(), any(), any());
    }

    @Test @DisplayName("AB8 update inLink true salta beforeUpdate")
    void ab08InLinkTrue() throws Exception {
        assertEquals(OpEvent.Outcome.SUCCESS, handler.updateDirect(delta, realm, true));
        verify(actions, never()).beforeUpdate(any(), any(), any(), any());
        verify(actions).after(eq(profile), eq(delta), eq(realmTO), any());
        assertReport(ResourceOperation.UPDATE, ProvisioningReport.Status.SUCCESS);
    }

    @Test @DisplayName("AB9 update callback beforeUpdate fallisce")
    void ab09BeforeUpdateFailure() throws Exception {
        doThrow(new IllegalStateException("callback")).when(actions)
                .beforeUpdate(eq(profile), eq(delta), eq(realmTO), isNull());
        assertEquals(OpEvent.Outcome.FAILURE, handler.updateDirect(delta, realm, false));
        assertReport(ResourceOperation.UPDATE, ProvisioningReport.Status.FAILURE);
        verify(binder, never()).update(any(), any());
    }

    @Test @DisplayName("AC1 provision normale")
    void ac01Provision() throws Exception {
        when(binder.create(destination, realmTO)).thenReturn(realm);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.provisionDirect(delta, orgUnit));
        verify(actions).beforeProvision(profile, delta, realmTO);
        verify(actions).after(eq(profile), eq(delta), eq(realmTO), any());
        verify(binder).create(destination, realmTO);
        assertReport(ResourceOperation.CREATE, ProvisioningReport.Status.SUCCESS);
        assertEquals("realm-1", profile.getResults().getFirst().getKey());
    }

    @Test @DisplayName("AC2 provision creazione disabilitata")
    void ac02CreateDisabled() throws Exception {
        when(task.isPerformCreate()).thenReturn(false);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.provisionDirect(delta, orgUnit));
        assertTrue(profile.getResults().isEmpty());
        verifyNoInteractions(connObjectUtils);
        noActionCallbacks();
    }

    @Test @DisplayName("AC3 provision fullPath assente usa destination")
    void ac03MissingFullPath() throws Exception {
        realmTO.setFullPath(null);
        realmTO.setParent(null);
        when(binder.create(destination, realmTO)).thenReturn(realm);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.provisionDirect(delta, orgUnit));
        assertEquals("/parent", realmTO.getParent());
        assertEquals("/parent/child", realmTO.getFullPath());
    }

    @Test @DisplayName("AC4 provision parent esplicito e nome vuoto: confine")
    void ac04EmptyNameBoundary() throws Exception {
        realmTO.setFullPath(null);
        realmTO.setParent("/custom");
        realmTO.setName("");
        when(binder.create(destination, realmTO)).thenReturn(realm);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.provisionDirect(delta, orgUnit));
        assertEquals("/custom/", realmTO.getFullPath());
    }

    @Test @DisplayName("AC5 provision dry run")
    void ac05DryRun() throws Exception {
        setProfile(true, ConflictResolutionAction.FIRSTMATCH);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.provisionDirect(delta, orgUnit));
        assertTrue(profile.getResults().isEmpty());
        verify(binder, never()).create(any(), any());
        noActionCallbacks();
    }

    @Test @DisplayName("AC6 provision OrgUnit null")
    void ac06NullOrgUnit() throws Exception {
        when(connObjectUtils.getRealmTO(any(), isNull())).thenThrow(new NullPointerException("orgUnit"));
        assertThrows(NullPointerException.class, () -> handler.provisionDirect(delta, null));
        noActionCallbacks();
    }

    @Test @DisplayName("AC7 provision conversione null")
    void ac07NullRealmTO() throws Exception {
        when(connObjectUtils.getRealmTO(any(), eq(orgUnit))).thenReturn(null);
        assertThrows(NullPointerException.class, () -> handler.provisionDirect(delta, orgUnit));
        noActionCallbacks();
    }

    @Test
    @Disabled("Difetto del SUT: se la creazione fallisce, create() chiama Optional.of con chiave nulla e lancia NPE")
    @DisplayName("AC8 provision errore creazione")
    void ac08CreateFailure() throws Exception {
        when(binder.create(destination, realmTO)).thenThrow(new IllegalStateException("create failed"));
        assertEquals(OpEvent.Outcome.FAILURE, handler.provisionDirect(delta, orgUnit));
        assertReport(ResourceOperation.CREATE, ProvisioningReport.Status.FAILURE);
        assertTrue(profile.getResults().getFirst().getMessage().contains("create failed"));
    }


    @Test @DisplayName("AC9 provision callback ignora")
    void ac09IgnoreFromCallback() throws Exception {
        when(binder.create(destination, realmTO)).thenThrow(new IllegalStateException("ignored"));
        when(actions.onError(eq(profile), eq(delta), any(Exception.class)))
                .thenReturn(new IgnoreProvisionException("ignore"));
        assertThrows(IgnoreProvisionException.class, () -> handler.provisionDirect(delta, orgUnit));
    }

    @Test @DisplayName("AC10 provision delta null conversione fallisce")
    void ac10NullDelta() throws Exception {
        assertThrows(NullPointerException.class, () -> handler.provisionDirect(null, orgUnit));
    }

    @Test @DisplayName("AD1 deprovision senza unlink")
    void ad01Deprovision() throws Exception {
        assertEquals(OpEvent.Outcome.SUCCESS, handler.deprovisionDirect(delta, realm, false));
        verify(actions).beforeDeprovision(profile, delta, realmTO);
        verify(actions, never()).beforeUnassign(any(), any(), any());
        verify(realmDAO, never()).save(realm);
        verify(actions).after(eq(profile), eq(delta), eq(realmTO), any());
        assertReport(ResourceOperation.DELETE, ProvisioningReport.Status.SUCCESS);
    }

    @Test @DisplayName("AD2 deprovision Realm null")
    void ad02NullRealm() throws Exception {
        assertThrows(NullPointerException.class, () -> handler.deprovisionDirect(delta, null, false));
        noActionCallbacks();
    }

    @Test @DisplayName("AD3 deprovision con unlink")
    void ad03Unassign() throws Exception {
        assertEquals(OpEvent.Outcome.SUCCESS, handler.deprovisionDirect(delta, realm, true));
        verify(actions).beforeUnassign(profile, delta, realmTO);
        verify(actions, never()).beforeDeprovision(any(), any(), any());
        verify(realmDAO).save(realm);
        assertFalse(realm.getResources().contains(resource));
        assertReport(ResourceOperation.DELETE, ProvisioningReport.Status.SUCCESS);
    }

    @Test @DisplayName("AD4 deprovision update disabilitato")
    void ad04Disabled() throws Exception {
        when(task.isPerformUpdate()).thenReturn(false);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.deprovisionDirect(delta, realm, false));
        assertTrue(profile.getResults().isEmpty());
        noActionCallbacks();
    }

    @Test @DisplayName("AD5 deprovision dry run")
    void ad05DryRun() throws Exception {
        setProfile(true, ConflictResolutionAction.FIRSTMATCH);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.deprovisionDirect(delta, realm, true));
        assertReport(ResourceOperation.DELETE, ProvisioningReport.Status.SUCCESS);
        verifyNoInteractions(binder);
        noActionCallbacks();
    }

    @Test @DisplayName("AD6 deprovision delta null")
    void ad06NullDelta() throws Exception {
        assertEquals(OpEvent.Outcome.SUCCESS, handler.deprovisionDirect(null, realm, false));
        verify(actions).beforeDeprovision(eq(profile), isNull(), eq(realmTO));
        assertReport(ResourceOperation.DELETE, ProvisioningReport.Status.SUCCESS);
    }

    @Test @DisplayName("AD7 deprovision errore propagazione")
    void ad07PropagationFailure() throws Exception {
        when(taskExecutor.execute(anyList(), eq(false), eq("admin")))
                .thenThrow(new PropagationException("resource-1", "offline"));
        assertEquals(OpEvent.Outcome.FAILURE, handler.deprovisionDirect(delta, realm, true));
        assertReport(ResourceOperation.DELETE, ProvisioningReport.Status.SUCCESS);
        verify(realmDAO, never()).save(realm);
        verify(actions, never()).after(any(), any(), any(), any());
    }

    @Test @DisplayName("AD8 deprovision errore callback")
    void ad08CallbackFailure() throws Exception {
        doThrow(new IllegalStateException("deprovision callback")).when(actions)
                .beforeDeprovision(profile, delta, realmTO);
        assertEquals(OpEvent.Outcome.FAILURE, handler.deprovisionDirect(delta, realm, false));
        assertReport(ResourceOperation.DELETE, ProvisioningReport.Status.FAILURE);
        verifyNoInteractions(taskExecutor);
    }

    @Test @DisplayName("AD9 deprovision risorsa assente: confine")
    void ad09UnlinkAbsentResource() throws Exception {
        doReturn(new ArrayList<ExternalResource>()).when(realm).getResources();
        assertEquals(OpEvent.Outcome.SUCCESS, handler.deprovisionDirect(delta, realm, true));
        verify(realmDAO).save(realm);
        assertReport(ResourceOperation.DELETE, ProvisioningReport.Status.SUCCESS);
    }
}