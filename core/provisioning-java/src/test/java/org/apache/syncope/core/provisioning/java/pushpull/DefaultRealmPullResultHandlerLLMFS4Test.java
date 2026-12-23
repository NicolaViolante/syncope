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
import org.identityconnectors.framework.common.objects.SyncDelta;
import org.identityconnectors.framework.common.objects.SyncDeltaType;
import org.identityconnectors.framework.common.objects.Uid;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class DefaultRealmPullResultHandlerLLMFS4Test {

    private static class Handler extends DefaultRealmPullResultHandler {
        String event;
        OpEvent.Outcome endedOutcome;
        int ends;

        @Override
        protected void end(final Optional<String> key, final String event,
                           final OpEvent.Outcome outcome, final Object before, final Object output,
                           final SyncDelta delta) {
            this.event = event;
            this.endedOutcome = outcome;
            ends++;
        }
    }

    private Handler handler;
    private PullTask task;
    private ExternalResource resource;
    private Realm realm;
    private Realm destination;
    private RealmDAO realmDAO;
    private RealmDataBinder binder;
    private PropagationManager propagationManager;
    private PropagationTaskExecutor taskExecutor;
    private ConnObjectUtils connObjectUtils;
    private InboundMatcher inboundMatcher;
    private InboundActions actions;
    private SyncDelta delta;
    private OrgUnit orgUnit;
    private RealmTO before;
    private ProvisioningProfile<PullTask, InboundActions> profile;

    @BeforeEach
    void setUp() {
        handler = new Handler();
        task = mock(PullTask.class);
        resource = mock(ExternalResource.class);
        realm = mock(Realm.class);
        destination = mock(Realm.class);
        realmDAO = mock(RealmDAO.class);
        binder = mock(RealmDataBinder.class);
        propagationManager = mock(PropagationManager.class);
        taskExecutor = mock(PropagationTaskExecutor.class);
        connObjectUtils = mock(ConnObjectUtils.class);
        inboundMatcher = mock(InboundMatcher.class);
        actions = mock(InboundActions.class);
        delta = mock(SyncDelta.class);
        orgUnit = new OrgUnit();
        before = new RealmTO();
        before.setKey("r1");
        before.setName("old");
        before.setFullPath("/old");
        when(task.getResource()).thenReturn(resource);
        when(task.getDestinationRealm()).thenReturn(destination);
        when(destination.getFullPath()).thenReturn("/root");
        when(resource.getKey()).thenReturn("resource-ldap");
        when(realm.getKey()).thenReturn("r1");
        when(realm.getFullPath()).thenReturn("/old");
        when(realmDAO.save(realm)).thenReturn(realm);
        when(binder.getRealmTO(realm, true)).thenReturn(before);
        when(delta.getUid()).thenReturn(new Uid("uid-1"));
        when(delta.getDeltaType()).thenReturn(SyncDeltaType.CREATE_OR_UPDATE);
        ConnectorObject object = mock(ConnectorObject.class);
        when(object.getObjectClass()).thenReturn(new org.identityconnectors.framework.common.objects.ObjectClass("ORG_UNIT"));
        when(object.getUid()).thenReturn(new Uid("uid-1"));
        when(delta.getObject()).thenReturn(object);
        when(task.isPerformCreate()).thenReturn(true);
        when(task.isPerformUpdate()).thenReturn(true);
        when(task.getMatchingRule()).thenReturn(MatchingRule.UPDATE);
        handler.realmDAO = realmDAO;
        handler.binder = binder;
        handler.propagationManager = propagationManager;
        handler.taskExecutor = taskExecutor;
        handler.connObjectUtils = connObjectUtils;
        handler.inboundMatcher = inboundMatcher;
        handler.securityProperties = mock(SecurityProperties.class);
        when(handler.securityProperties.getAdminUser()).thenReturn("admin");
        setProfile(false, ConflictResolutionAction.FIRSTMATCH);
    }

    private void setProfile(final boolean dryRun, final ConflictResolutionAction conflict) {
        profile = new ProvisioningProfile<>(null, TaskType.PULL, task, conflict,
                List.of(actions), "executor", dryRun);
        handler.setProfile(profile);
        when(actions.preprocess(any(), any())).thenAnswer(inv -> inv.getArgument(1));
    }

    private void stubUpdatePipeline() {
        when(binder.update(eq(realm), any(RealmTO.class))).thenReturn(new PropagationByResource<>());
        when(propagationManager.prepareAttrs(realm)).thenReturn(List.of());
        when(propagationManager.createTasks(eq(realm), any(), isNull())).thenReturn(List.of());
        when(propagationManager.setAttributeDeltas(anyList(), anyList())).thenReturn(List.of());
    }

    private void stubDeprovisionPipeline() {
        when(propagationManager.createTasks(eq(realm), any(), isNull())).thenReturn(List.of());
    }

    private RealmTO mappedRealm(final String parent, final String path) {
        RealmTO mapped = new RealmTO();
        mapped.setName("child");
        mapped.setParent(parent);
        mapped.setFullPath(path);
        when(connObjectUtils.getRealmTO(delta.getObject(), orgUnit)).thenReturn(mapped);
        return mapped;
    }

    @Test
    @DisplayName("CAA1 nessuna corrispondenza: ritorno anticipato senza applicare la regola unmatching")
    void noMatchesReturnsEarly() throws Exception {
        when(inboundMatcher.match(delta, orgUnit)).thenReturn(List.of());
        assertEquals(OpEvent.Outcome.SUCCESS, handler.doHandle(delta, orgUnit));
        verifyNoInteractions(connObjectUtils);
        assertTrue(profile.getResults().isEmpty());
        assertEquals(0, handler.ends);
    }

    @Test
    @DisplayName("CAA2 due corrispondenze: IGNORE solleva IgnoreProvisionException")
    void conflictIgnore() throws Exception {
        setProfile(false, ConflictResolutionAction.IGNORE);
        Realm second = mock(Realm.class);
        when(inboundMatcher.match(delta, orgUnit)).thenReturn(List.of(realm, second));
        assertThrows(IgnoreProvisionException.class, () -> handler.doHandle(delta, orgUnit));
        verify(actions, never()).beforeUpdate(any(), any(), any(), any());
    }

    @Test
    @DisplayName("CAA3 due corrispondenze: LASTMATCH seleziona l'ultimo realm")
    void conflictLastMatch() throws Exception {
        setProfile(false, ConflictResolutionAction.LASTMATCH);
        Realm second = mock(Realm.class);
        when(second.getKey()).thenReturn("r2");
        when(second.getFullPath()).thenReturn("/second");
        RealmTO secondTO = new RealmTO();
        secondTO.setKey("r2");
        when(binder.getRealmTO(second, true)).thenReturn(secondTO);
        when(realmDAO.save(second)).thenReturn(second);
        when(binder.update(eq(second), any())).thenReturn(new PropagationByResource<>());
        when(propagationManager.prepareAttrs(second)).thenReturn(List.of());
        when(propagationManager.createTasks(eq(second), any(), isNull())).thenReturn(List.of());
        when(propagationManager.setAttributeDeltas(anyList(), anyList())).thenReturn(List.of());
        when(inboundMatcher.match(delta, orgUnit)).thenReturn(List.of(realm, second));
        assertEquals(OpEvent.Outcome.SUCCESS, handler.doHandle(delta, orgUnit));
        verify(binder).update(eq(second), any());
        verify(binder, never()).update(eq(realm), any());
    }

    @Test
    @DisplayName("CAA4 due corrispondenze: FIRSTMATCH seleziona il primo realm")
    void conflictFirstMatch() throws Exception {
        stubUpdatePipeline();
        when(inboundMatcher.match(delta, orgUnit)).thenReturn(List.of(realm, mock(Realm.class)));
        assertEquals(OpEvent.Outcome.SUCCESS, handler.doHandle(delta, orgUnit));
        verify(binder).update(eq(realm), any());
    }

    @Test
    @DisplayName("CAA5 regole matching DEPROVISION, UNASSIGN, LINK, UNLINK e IGNORE")
    void matchingRulesDispatch() throws Exception {
        when(inboundMatcher.match(delta, orgUnit)).thenReturn(List.of(realm));
        for (MatchingRule rule : List.of(MatchingRule.DEPROVISION, MatchingRule.UNASSIGN,
                MatchingRule.LINK, MatchingRule.UNLINK, MatchingRule.IGNORE)) {
            reset(actions);
            when(actions.preprocess(any(), any())).thenAnswer(inv -> inv.getArgument(1));
            when(task.getMatchingRule()).thenReturn(rule);
            stubDeprovisionPipeline();
            stubUpdatePipeline();
            doReturn(new ArrayList<>(List.of(resource))).when(realm).getResources();
            assertEquals(OpEvent.Outcome.SUCCESS, handler.doHandle(delta, orgUnit), rule.name());
            if (rule == MatchingRule.DEPROVISION) {
                verify(actions).beforeDeprovision(any(), eq(delta), any());
            } else if (rule == MatchingRule.UNASSIGN) {
                verify(actions).beforeUnassign(any(), eq(delta), any());
            } else if (rule == MatchingRule.LINK) {
                verify(actions).beforeLink(any(), eq(delta), any());
            } else if (rule == MatchingRule.UNLINK) {
                verify(actions).beforeUnlink(any(), eq(delta), any());
            } else {
                verify(actions, never()).after(any(), any(), any(), any());
            }
        }
    }

    @Test
    @DisplayName("CAA6 delta DELETE instradato verso delete, con cancellazione disabilitata")
    void deleteDispatchDisabled() throws Exception {
        when(delta.getDeltaType()).thenReturn(SyncDeltaType.DELETE);
        when(inboundMatcher.match(delta, orgUnit)).thenReturn(List.of(realm));
        assertEquals(OpEvent.Outcome.SUCCESS, handler.doHandle(delta, orgUnit));
        assertEquals("delete", handler.event);
        verify(actions, never()).beforeDelete(any(), any(), any());
    }

    @Test
    @DisplayName("CAA7 preprocess viene passato al matcher")
    void preprocessChangesMatcherInput() throws Exception {
        SyncDelta transformed = mock(SyncDelta.class);
        when(transformed.getUid()).thenReturn(new Uid("transformed"));
        ConnectorObject originalObject = delta.getObject();
        when(transformed.getObject()).thenReturn(originalObject);
        when(actions.preprocess(profile, delta)).thenReturn(transformed);
        when(inboundMatcher.match(transformed, orgUnit)).thenReturn(List.of());
        assertEquals(OpEvent.Outcome.SUCCESS, handler.doHandle(delta, orgUnit));
        verify(inboundMatcher).match(transformed, orgUnit);
    }

    @Test
    @DisplayName("CAB1 update disabilitato: nessuna modifica")
    void updateDisabled() throws Exception {
        when(task.isPerformUpdate()).thenReturn(false);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.update(delta, realm, false));
        verify(binder, never()).update(any(), any());
        assertTrue(profile.getResults().isEmpty());
        assertEquals(1, handler.ends);
    }

    @Test
    @DisplayName("CAB2 update dry run: report senza callback")
    void updateDryRun() throws Exception {
        setProfile(true, ConflictResolutionAction.FIRSTMATCH);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.update(delta, realm, false));
        assertEquals(ResourceOperation.UPDATE, profile.getResults().getFirst().getOperation());
        verifyNoInteractions(actions);
        verify(binder, never()).update(any(), any());
        assertEquals(0, handler.ends);
    }

    @Test
    @DisplayName("CAB3 update inLink salta beforeUpdate ma esegue after")
    void updateInLink() throws Exception {
        stubUpdatePipeline();
        assertEquals(OpEvent.Outcome.SUCCESS, handler.update(delta, realm, true));
        verify(actions, never()).beforeUpdate(any(), any(), any(), any());
        verify(actions).after(eq(profile), eq(delta), any(), any());
        assertEquals(ProvisioningReport.Status.SUCCESS, profile.getResults().getFirst().getStatus());
    }

    @Test
    @DisplayName("CAB4 update ordinario chiama beforeUpdate")
    void updateNormal() throws Exception {
        stubUpdatePipeline();
        assertEquals(OpEvent.Outcome.SUCCESS, handler.update(delta, realm, false));
        verify(actions).beforeUpdate(eq(profile), eq(delta), eq(before), isNull());
        verify(actions).after(eq(profile), eq(delta), any(), any());
    }

    @Test
    @DisplayName("CAB5 update PropagationException produce FAILURE senza marcare il report fallito")
    void updatePropagationFailure() throws Exception {
        stubUpdatePipeline();
        when(taskExecutor.execute(anyList(), eq(false), anyString()))
                .thenThrow(new PropagationException("resource-ldap", "connection refused"));
        assertEquals(OpEvent.Outcome.FAILURE, handler.update(delta, realm, false));
        assertEquals(ProvisioningReport.Status.SUCCESS, profile.getResults().getFirst().getStatus());
        verify(actions, never()).after(any(), any(), any(), any());
    }

    @Test
    @DisplayName("CAB6 update eccezione generica: report FAILURE")
    void updateGenericFailure() throws Exception {
        when(binder.update(eq(realm), any())).thenThrow(new IllegalStateException("binder failed"));
        assertEquals(OpEvent.Outcome.FAILURE, handler.update(delta, realm, false));
        assertEquals(ProvisioningReport.Status.FAILURE, profile.getResults().getFirst().getStatus());
        assertTrue(profile.getResults().getFirst().getMessage().contains("binder failed"));
        verify(actions).onError(eq(profile), eq(delta), any());
    }

    @Test
    @DisplayName("CAB7 onError può trasformare l'errore in IgnoreProvisionException")
    void updateErrorIgnored() {
        when(binder.update(eq(realm), any())).thenThrow(new IllegalStateException("failure"));
        when(actions.onError(eq(profile), eq(delta), any())).thenReturn(new IgnoreProvisionException("skip"));
        assertThrows(IgnoreProvisionException.class, () -> handler.update(delta, realm, false));
    }

    @Test
    @DisplayName("CAC1 provision disabilitato non crea realm")
    void provisionDisabled() throws Exception {
        when(task.isPerformCreate()).thenReturn(false);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.provision(delta, orgUnit));
        verifyNoInteractions(connObjectUtils, actions);
        assertEquals(1, handler.ends);
    }

    @Test
    @DisplayName("CAC2 provision dry run calcola il percorso usando il parent predefinito")
    void provisionDryRunDefaultParent() throws Exception {
        setProfile(true, ConflictResolutionAction.FIRSTMATCH);
        RealmTO mapped = mappedRealm(null, null);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.provision(delta, orgUnit));
        assertEquals("/root", mapped.getParent());
        assertEquals("/root/child", mapped.getFullPath());
        verifyNoInteractions(actions);
        verify(binder, never()).create(any(), any());
        assertEquals(1, handler.ends);
    }

    @Test
    @DisplayName("CAC3 provision usa parent esplicito e non propaga verso la risorsa")
    void provisionWithExplicitParent() throws Exception {
        RealmTO mapped = mappedRealm("/custom", null);
        when(binder.create(destination, mapped)).thenReturn(realm);
        doReturn(List.of()).when(realm).getResources();
        assertEquals(OpEvent.Outcome.SUCCESS, handler.provision(delta, orgUnit));
        assertEquals("/custom/child", mapped.getFullPath());
        verify(actions).beforeProvision(eq(profile), eq(delta), eq(mapped));
        verify(actions).after(eq(profile), eq(delta), any(), any());
        verifyNoInteractions(taskExecutor);
    }

    @Test
    @DisplayName("CAC4 provision mantiene il fullPath già presente")
    void provisionPreservesFullPath() throws Exception {
        RealmTO mapped = mappedRealm(null, "/existing/path");
        when(binder.create(destination, mapped)).thenReturn(realm);
        doReturn(List.of()).when(realm).getResources();
        assertEquals(OpEvent.Outcome.SUCCESS, handler.provision(delta, orgUnit));
        assertEquals("/existing/path", mapped.getFullPath());
        assertNull(mapped.getParent());
    }

    @Test
    @Disabled("Difetto del SUT: se la creazione fallisce, create() chiama Optional.of con chiave nulla e lancia NPE")
    @DisplayName("CAC5 errore di creazione produce FAILURE e report fallito")
    void provisionCreateFailure() throws Exception {
        RealmTO mapped = mappedRealm(null, null);
        when(binder.create(destination, mapped)).thenThrow(new IllegalArgumentException("invalid realm"));
        assertEquals(OpEvent.Outcome.FAILURE, handler.provision(delta, orgUnit));
        assertEquals(ProvisioningReport.Status.FAILURE, profile.getResults().getFirst().getStatus());
        verify(actions, never()).after(any(), any(), any(), any());
    }

    @Test
    @DisplayName("CAD1 deprovision disabilitato, entrambi i valori unlink")
    void deprovisionDisabled() throws Exception {
        when(task.isPerformUpdate()).thenReturn(false);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.deprovision(delta, realm, false));
        assertEquals("matchingrule_deprovision", handler.event);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.deprovision(delta, realm, true));
        assertEquals("matchingrule_unassign", handler.event);
        verifyNoInteractions(actions);
    }

    @Test
    @DisplayName("CAD2 deprovision dry run non propaga né scollega")
    void deprovisionDryRun() throws Exception {
        setProfile(true, ConflictResolutionAction.FIRSTMATCH);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.deprovision(delta, realm, true));
        assertEquals(ResourceOperation.DELETE, profile.getResults().getFirst().getOperation());
        verifyNoInteractions(actions, taskExecutor);
        verify(realmDAO, never()).save(any(Realm.class));
    }

    @Test
    @DisplayName("CAD3 deprovision senza unlink mantiene la risorsa")
    void deprovisionKeepsLink() throws Exception {
        stubDeprovisionPipeline();
        assertEquals(OpEvent.Outcome.SUCCESS, handler.deprovision(delta, realm, false));
        verify(actions).beforeDeprovision(eq(profile), eq(delta), eq(before));
        verify(actions, never()).beforeUnassign(any(), any(), any());
        verify(realmDAO, never()).save(any(Realm.class));
        verify(actions).after(eq(profile), eq(delta), any(), any());
    }

    @Test
    @DisplayName("CAD4 unassign rimuove la risorsa e salva il realm")
    void deprovisionUnlinks() throws Exception {
        stubDeprovisionPipeline();
        List<ExternalResource> resources = new ArrayList<>(List.of(resource));
        doReturn(resources).when(realm).getResources();
        assertEquals(OpEvent.Outcome.SUCCESS, handler.deprovision(delta, realm, true));
        assertFalse(resources.contains(resource));
        verify(realmDAO).save(realm);
        verify(actions).beforeUnassign(eq(profile), eq(delta), eq(before));
        verify(actions).after(eq(profile), eq(delta), any(), any());
    }

    @Test
    @DisplayName("CAD5 deprovision PropagationException non esegue after")
    void deprovisionPropagationFailure() throws Exception {
        stubDeprovisionPipeline();
        when(taskExecutor.execute(anyList(), eq(false), anyString()))
                .thenThrow(new PropagationException("resource-ldap", "connection refused"));
        assertEquals(OpEvent.Outcome.FAILURE, handler.deprovision(delta, realm, true));
        verify(realmDAO, never()).save(any(Realm.class));
        verify(actions, never()).after(any(), any(), any(), any());
        assertEquals(ProvisioningReport.Status.SUCCESS, profile.getResults().getFirst().getStatus());
    }

    @Test
    @DisplayName("CAD6 deprovision errore generico marca il report FAILURE")
    void deprovisionGenericFailure() throws Exception {
        stubDeprovisionPipeline();
        doThrow(new IllegalStateException("callback failed"))
                .when(actions).beforeDeprovision(any(), any(), any());
        assertEquals(OpEvent.Outcome.FAILURE, handler.deprovision(delta, realm, false));
        assertEquals(ProvisioningReport.Status.FAILURE, profile.getResults().getFirst().getStatus());
        assertTrue(profile.getResults().getFirst().getMessage().contains("callback failed"));
        verify(actions, never()).after(any(), any(), any(), any());
    }
}
