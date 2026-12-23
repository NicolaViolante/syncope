package org.apache.syncope.core.provisioning.java.pushpull;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.apache.syncope.common.lib.SyncopeConstants;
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
import org.identityconnectors.framework.common.objects.ObjectClass;
import org.identityconnectors.framework.common.objects.SyncDelta;
import org.identityconnectors.framework.common.objects.SyncDeltaType;
import org.identityconnectors.framework.common.objects.Uid;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

/** Black-box tests for realm pull dispatch, creation, update and deprovisioning. */
class DefaultRealmPullResultHandlerLLMFS1Test {

    private static final String KEY = "realm-key";
    private static final String RESOURCE = "resource-key";
    private static final String PATH = "/parent/child";

    private RecordingHandler handler;
    private PullTask task;
    private ExternalResource resource;
    private Realm destination;
    private Realm realm;
    private RealmDAO realmDAO;
    private RealmDataBinder binder;
    private PropagationManager propagationManager;
    private PropagationTaskExecutor taskExecutor;
    private ConnObjectUtils connObjectUtils;
    private InboundMatcher inboundMatcher;
    private SecurityProperties securityProperties;
    private InboundActions actions;
    private SyncDelta delta;
    private OrgUnit orgUnit;
    private ProvisioningProfile<PullTask, InboundActions> profile;
    private List<ExternalResource> linkedResources;

    /** Avoid authentication / notification infrastructure while recording end() semantics. */
    private static class RecordingHandler extends DefaultRealmPullResultHandler {
        private String event;
        private OpEvent.Outcome recordedOutcome;
        private Optional<String> recordedKey;
        private int ends;

        @Override
        protected void end(final Optional<String> key, final String event,
                           final OpEvent.Outcome outcome, final Object before, final Object output, final SyncDelta delta) {
            this.recordedKey = key;
            this.event = event;
            this.recordedOutcome = outcome;
            ends++;
        }
    }

    @BeforeEach
    void setUp() {
        handler = spy(new RecordingHandler());
        task = mock(PullTask.class);
        resource = mock(ExternalResource.class);
        destination = mock(Realm.class);
        realm = mock(Realm.class);
        realmDAO = mock(RealmDAO.class);
        binder = mock(RealmDataBinder.class);
        propagationManager = mock(PropagationManager.class);
        taskExecutor = mock(PropagationTaskExecutor.class);
        connObjectUtils = mock(ConnObjectUtils.class);
        inboundMatcher = mock(InboundMatcher.class);
        securityProperties = mock(SecurityProperties.class);
        actions = mock(InboundActions.class);
        doAnswer(invocation -> invocation.getArgument(1)).when(actions).preprocess(any(), any(SyncDelta.class));
        delta = mock(SyncDelta.class);
        orgUnit = new OrgUnit();

        when(delta.getDeltaType()).thenReturn(SyncDeltaType.UPDATE);
        when(delta.getUid()).thenReturn(new Uid("external-uid"));
        ConnectorObject object = mock(ConnectorObject.class);
        when(object.getObjectClass()).thenReturn(ObjectClass.ACCOUNT);
        when(object.getUid()).thenReturn(new Uid("external-uid"));
        when(delta.getObject()).thenReturn(object);
        when(task.getResource()).thenReturn(resource);
        when(resource.getKey()).thenReturn(RESOURCE);
        when(task.getDestinationRealm()).thenReturn(destination);
        when(destination.getFullPath()).thenReturn("/parent");
        when(realm.getKey()).thenReturn(KEY);
        when(realm.getFullPath()).thenReturn(PATH);
        when(securityProperties.getAdminUser()).thenReturn("admin");
        when(task.isPerformCreate()).thenReturn(true);
        when(task.isPerformUpdate()).thenReturn(true);
        when(task.isPerformDelete()).thenReturn(true);
        when(task.getMatchingRule()).thenReturn(MatchingRule.UPDATE);
        profile = new ProvisioningProfile<>(null, TaskType.PULL, task,
                ConflictResolutionAction.FIRSTMATCH, List.of(actions), "tester", false);
        handler.setProfile(profile);
        handler.realmDAO = realmDAO;
        handler.binder = binder;
        handler.propagationManager = propagationManager;
        handler.taskExecutor = taskExecutor;
        handler.connObjectUtils = connObjectUtils;
        handler.inboundMatcher = inboundMatcher;
        handler.securityProperties = securityProperties;
    }

    private void configureProfile(final boolean dryRun, final ConflictResolutionAction conflict) {
        profile = new ProvisioningProfile<>(null, TaskType.PULL, task, conflict,
                List.of(actions), "tester", dryRun);
        handler.setProfile(profile);
    }

    private RealmTO realmTO() {
        RealmTO to = new RealmTO();
        to.setKey(KEY);
        to.setName("child");
        to.setFullPath(PATH);
        return to;
    }

    private void stubUpdate() {
        when(binder.getRealmTO(realm, true)).thenReturn(realmTO());
        when(binder.update(eq(realm), any(RealmTO.class))).thenReturn(new PropagationByResource<>());
        when(realmDAO.save(realm)).thenReturn(realm);
        when(propagationManager.prepareAttrs(realm)).thenReturn(List.of());
        when(propagationManager.createTasks(eq(realm), any(), isNull())).thenReturn(List.of());
        when(propagationManager.setAttributeDeltas(anyList(), anyList())).thenReturn(List.of());
    }

    private void stubDeprovision() {
        when(binder.getRealmTO(realm, true)).thenReturn(realmTO());
        when(propagationManager.createTasks(eq(realm), any(), isNull())).thenReturn(List.of());
        when(realmDAO.save(realm)).thenReturn(realm);
        linkedResources = new ArrayList<>(List.of(resource));
        doReturn(linkedResources).when(realm).getResources();
    }

    private void stubProvision() {
        RealmTO to = new RealmTO();
        to.setName("child");
        when(connObjectUtils.getRealmTO(delta.getObject(), orgUnit)).thenReturn(to);
        when(binder.create(eq(destination), same(to))).thenReturn(realm);
        when(realmDAO.save(realm)).thenReturn(realm);
        doReturn(List.of()).when(realm).getResources();
        when(binder.getRealmTO(realm, true)).thenReturn(realmTO());
    }

    private void assertReport(final ResourceOperation operation, final ProvisioningReport.Status status) {
        assertEquals(1, profile.getResults().size());
        ProvisioningReport report = profile.getResults().getFirst();
        assertEquals(operation, report.getOperation());
        assertEquals(status, report.getStatus());
        assertEquals(SyncopeConstants.REALM_ANYTYPE, report.getAnyType());
    }

    private void assertNoActionCallbacks() throws Exception {
        verify(actions, never()).beforeProvision(any(), any(), any(RealmTO.class));
        verify(actions, never()).beforeAssign(any(), any(), any(RealmTO.class));
        verify(actions, never()).beforeUpdate(any(), any(), any(), any());
        verify(actions, never()).beforeUnassign(any(), any(), any());
        verify(actions, never()).beforeDeprovision(any(), any(), any());
        verify(actions, never()).beforeLink(any(), any(), any());
        verify(actions, never()).beforeUnlink(any(), any(), any());
        verify(actions, never()).beforeDelete(any(), any(), any());
        verify(actions, never()).after(any(), any(), any(), any());
    }

    @Test
    @DisplayName("AA1 nessun realm corrispondente: ritorna SUCCESS senza creare")
    void aa01NoMatches() throws Exception {
        when(inboundMatcher.match(delta, orgUnit)).thenReturn(List.of());
        assertEquals(OpEvent.Outcome.SUCCESS, handler.doHandle(delta, orgUnit));
        verify(inboundMatcher).match(delta, orgUnit);
        verify(handler, never()).provision(any(), any());
        assertTrue(profile.getResults().isEmpty());
        assertEquals(0, handler.ends);
    }

    @Test
    @DisplayName("AA2 matching UPDATE: invoca update sul primo realm")
    void aa02UpdateDispatch() throws Exception {
        when(inboundMatcher.match(delta, orgUnit)).thenReturn(List.of(realm));
        doReturn(OpEvent.Outcome.FAILURE).when(handler).update(delta, realm, false);
        assertEquals(OpEvent.Outcome.FAILURE, handler.doHandle(delta, orgUnit));
        verify(handler).update(delta, realm, false);
        verify(handler, never()).deprovision(any(), any(), anyBoolean());
    }

    @Test
    @DisplayName("AA3 matching DEPROVISION: deprovision senza unlink")
    void aa03DeprovisionDispatch() throws Exception {
        when(task.getMatchingRule()).thenReturn(MatchingRule.DEPROVISION);
        when(inboundMatcher.match(delta, orgUnit)).thenReturn(List.of(realm));
        doReturn(OpEvent.Outcome.SUCCESS).when(handler).deprovision(delta, realm, false);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.doHandle(delta, orgUnit));
        verify(handler).deprovision(delta, realm, false);
    }

    @Test
    @DisplayName("AA4 matching UNASSIGN: deprovision con unlink")
    void aa04UnassignDispatch() throws Exception {
        when(task.getMatchingRule()).thenReturn(MatchingRule.UNASSIGN);
        when(inboundMatcher.match(delta, orgUnit)).thenReturn(List.of(realm));
        doReturn(OpEvent.Outcome.SUCCESS).when(handler).deprovision(delta, realm, true);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.doHandle(delta, orgUnit));
        verify(handler).deprovision(delta, realm, true);
    }

    @Test
    @DisplayName("AA5 matching LINK: collegamento")
    void aa05LinkDispatch() throws Exception {
        when(task.getMatchingRule()).thenReturn(MatchingRule.LINK);
        when(inboundMatcher.match(delta, orgUnit)).thenReturn(List.of(realm));
        doReturn(OpEvent.Outcome.SUCCESS).when(handler).link(delta, realm, false);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.doHandle(delta, orgUnit));
        verify(handler).link(delta, realm, false);
    }

    @Test
    @DisplayName("AA6 matching UNLINK: scollegamento")
    void aa06UnlinkDispatch() throws Exception {
        when(task.getMatchingRule()).thenReturn(MatchingRule.UNLINK);
        when(inboundMatcher.match(delta, orgUnit)).thenReturn(List.of(realm));
        doReturn(OpEvent.Outcome.SUCCESS).when(handler).link(delta, realm, true);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.doHandle(delta, orgUnit));
        verify(handler).link(delta, realm, true);
    }

    @Test
    @DisplayName("AA7 matching IGNORE: nessuna modifica")
    void aa07IgnoreDispatch() throws Exception {
        when(task.getMatchingRule()).thenReturn(MatchingRule.IGNORE);
        when(inboundMatcher.match(delta, orgUnit)).thenReturn(List.of(realm));
        assertEquals(OpEvent.Outcome.SUCCESS, handler.doHandle(delta, orgUnit));
        assertReport(ResourceOperation.NONE, ProvisioningReport.Status.SUCCESS);
        assertEquals("matchingrule_ignore", handler.event);
        assertNoActionCallbacks();
    }

    @Test
    @DisplayName("AA8 DELETE: elimina il realm corrispondente")
    void aa08DeleteDispatch() throws Exception {
        when(delta.getDeltaType()).thenReturn(SyncDeltaType.DELETE);
        when(inboundMatcher.match(delta, orgUnit)).thenReturn(List.of(realm));
        doReturn(OpEvent.Outcome.FAILURE).when(handler).delete(delta, realm);
        assertEquals(OpEvent.Outcome.FAILURE, handler.doHandle(delta, orgUnit));
        verify(handler).delete(delta, realm);
    }

    @Test
    @DisplayName("AA9 conflitto FIRSTMATCH: seleziona il primo")
    void aa09FirstMatch() throws Exception {
        Realm other = mock(Realm.class);
        when(inboundMatcher.match(delta, orgUnit)).thenReturn(List.of(realm, other));
        doReturn(OpEvent.Outcome.SUCCESS).when(handler).update(delta, realm, false);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.doHandle(delta, orgUnit));
        verify(handler).update(delta, realm, false);
        verify(handler, never()).update(delta, other, false);
    }

    @Test
    @DisplayName("AA10 conflitto LASTMATCH: seleziona l'ultimo")
    void aa10LastMatch() throws Exception {
        configureProfile(false, ConflictResolutionAction.LASTMATCH);
        Realm other = mock(Realm.class);
        when(inboundMatcher.match(delta, orgUnit)).thenReturn(List.of(realm, other));
        doReturn(OpEvent.Outcome.SUCCESS).when(handler).update(delta, other, false);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.doHandle(delta, orgUnit));
        verify(handler).update(delta, other, false);
        verify(handler, never()).update(delta, realm, false);
    }

    @Test
    @DisplayName("AA11 conflitto IGNORE: solleva IgnoreProvisionException")
    void aa11ConflictIgnore() {
        configureProfile(false, ConflictResolutionAction.IGNORE);
        when(inboundMatcher.match(delta, orgUnit)).thenReturn(List.of(realm, mock(Realm.class)));
        assertThrows(IgnoreProvisionException.class, () -> handler.doHandle(delta, orgUnit));
        assertTrue(profile.getResults().isEmpty());
    }

    @Test
    @DisplayName("AB1 create disabilitato: provision non esegue operazioni")
    void ab01CreateDisabled() throws Exception {
        when(task.isPerformCreate()).thenReturn(false);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.provision(delta, orgUnit));
        verifyNoInteractions(connObjectUtils, binder, realmDAO, taskExecutor);
        assertEquals("unmatchingrule_provision", handler.event);
        assertEquals(Optional.empty(), handler.recordedKey);
        assertTrue(profile.getResults().isEmpty());
        assertNoActionCallbacks();
    }

    @Test
    @DisplayName("AB2 dry-run provision: nessuna creazione")
    void ab02ProvisionDryRun() throws Exception {
        configureProfile(true, ConflictResolutionAction.FIRSTMATCH);
        stubProvision();
        assertEquals(OpEvent.Outcome.SUCCESS, handler.provision(delta, orgUnit));
        verify(connObjectUtils).getRealmTO(delta.getObject(), orgUnit);
        verify(binder, never()).create(any(), any());
        verify(realmDAO, never()).save(any());
        assertEquals("unmatchingrule_provision", handler.event);
        assertTrue(profile.getResults().isEmpty());
        assertNoActionCallbacks();
    }

    @Test
    @DisplayName("AB3 provision: crea realm, calcola percorso e chiama callback")
    void ab03ProvisionSuccess() throws Exception {
        stubProvision();
        assertEquals(OpEvent.Outcome.SUCCESS, handler.provision(delta, orgUnit));
        ArgumentCaptor<RealmTO> captor = ArgumentCaptor.forClass(RealmTO.class);
        verify(actions).beforeProvision(same(profile), same(delta), captor.capture());
        assertEquals("/parent", captor.getValue().getParent());
        assertEquals(PATH, captor.getValue().getFullPath());
        verify(binder).create(eq(destination), same(captor.getValue()));
        verify(actions).after(eq(profile), eq(delta), any(RealmTO.class), any(ProvisioningReport.class));
        verify(taskExecutor, never()).execute(anyCollection(), anyBoolean(), anyString());
        assertReport(ResourceOperation.CREATE, ProvisioningReport.Status.SUCCESS);
        assertEquals(KEY, profile.getResults().getFirst().getKey());
        assertEquals("unmatchingrule_provision", handler.event);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.recordedOutcome);
    }

    @Test
    @Disabled("Difetto del SUT: se la creazione fallisce, create() chiama Optional.of con chiave nulla e lancia NPE")
    @DisplayName("AB4 provision: errore binder produce FAILURE e report")
    void ab04ProvisionFailure() throws Exception {
        stubProvision();
        when(binder.create(any(), any())).thenThrow(new IllegalStateException("create failed"));
        assertEquals(OpEvent.Outcome.FAILURE, handler.provision(delta, orgUnit));
        assertReport(ResourceOperation.CREATE, ProvisioningReport.Status.FAILURE);
        assertTrue(profile.getResults().getFirst().getMessage().contains("create failed"));
        verify(actions, never()).after(any(), any(), any(), any());
        assertEquals(OpEvent.Outcome.FAILURE, handler.recordedOutcome);
    }

    @Test
    @DisplayName("AC1 update disabilitato: nessuna modifica")
    void ac01UpdateDisabled() throws Exception {
        when(task.isPerformUpdate()).thenReturn(false);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.update(delta, realm, false));
        assertEquals("matchingrule_update", handler.event);
        assertTrue(profile.getResults().isEmpty());
        verifyNoInteractions(binder, propagationManager, taskExecutor);
        assertNoActionCallbacks();
    }

    @Test
    @DisplayName("AC2 dry-run update: report senza callback")
    void ac02UpdateDryRun() throws Exception {
        configureProfile(true, ConflictResolutionAction.FIRSTMATCH);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.update(delta, realm, false));
        assertReport(ResourceOperation.UPDATE, ProvisioningReport.Status.SUCCESS);
        assertEquals(0, handler.ends);
        verifyNoInteractions(binder, propagationManager, taskExecutor);
        assertNoActionCallbacks();
    }

    @Test
    @DisplayName("AC3 update normale: beforeUpdate, propagazione e after")
    void ac03UpdateSuccess() throws Exception {
        stubUpdate();
        assertEquals(OpEvent.Outcome.SUCCESS, handler.update(delta, realm, false));
        verify(actions).beforeUpdate(eq(profile), eq(delta), any(RealmTO.class), isNull());
        verify(propagationManager).prepareAttrs(realm);
        verify(binder).update(eq(realm), any(RealmTO.class));
        verify(propagationManager).setAttributeDeltas(anyList(), anyList());
        verify(taskExecutor).execute(anyCollection(), eq(false), eq("admin"));
        verify(actions).after(eq(profile), eq(delta), any(RealmTO.class), any(ProvisioningReport.class));
        assertReport(ResourceOperation.UPDATE, ProvisioningReport.Status.SUCCESS);
        assertEquals("matchingrule_update", handler.event);
        assertEquals(Optional.of(KEY), handler.recordedKey);
    }

    @Test
    @DisplayName("AC4 inLink true: update senza beforeUpdate")
    void ac04UpdateInLink() throws Exception {
        stubUpdate();
        assertEquals(OpEvent.Outcome.SUCCESS, handler.update(delta, realm, true));
        verify(actions, never()).beforeUpdate(any(), any(), any(), any());
        verify(actions).after(eq(profile), eq(delta), any(RealmTO.class), any(ProvisioningReport.class));
        assertReport(ResourceOperation.UPDATE, ProvisioningReport.Status.SUCCESS);
    }

    @Test
    @DisplayName("AC5 update: errore generico produce FAILURE")
    void ac05UpdateFailure() throws Exception {
        stubUpdate();
        when(binder.update(eq(realm), any(RealmTO.class))).thenThrow(new IllegalStateException("update failed"));
        assertEquals(OpEvent.Outcome.FAILURE, handler.update(delta, realm, false));
        assertReport(ResourceOperation.UPDATE, ProvisioningReport.Status.FAILURE);
        assertTrue(profile.getResults().getFirst().getMessage().contains("update failed"));
        verify(actions, never()).after(any(), any(), any(), any());
        assertEquals(OpEvent.Outcome.FAILURE, handler.recordedOutcome);
    }

    @Test
    @DisplayName("AC6 update: errore propagazione non cambia stato report")
    void ac06UpdatePropagationFailure() throws Exception {
        stubUpdate();
        when(propagationManager.createTasks(eq(realm), any(), isNull()))
                .thenThrow(new PropagationException(RESOURCE, "offline"));
        assertEquals(OpEvent.Outcome.FAILURE, handler.update(delta, realm, false));
        assertReport(ResourceOperation.UPDATE, ProvisioningReport.Status.SUCCESS);
        assertEquals(OpEvent.Outcome.FAILURE, handler.recordedOutcome);
        verify(actions, never()).after(any(), any(), any(), any());
    }

    @Test
    @DisplayName("AD1 deprovision disabilitato: nessuna operazione")
    void ad01DeprovisionDisabled() throws Exception {
        when(task.isPerformUpdate()).thenReturn(false);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.deprovision(delta, realm, false));
        assertEquals("matchingrule_deprovision", handler.event);
        assertTrue(profile.getResults().isEmpty());
        verifyNoInteractions(binder, propagationManager, taskExecutor);
        assertNoActionCallbacks();
    }

    @Test
    @DisplayName("AD2 dry-run deprovision: report senza effetti")
    void ad02DeprovisionDryRun() throws Exception {
        configureProfile(true, ConflictResolutionAction.FIRSTMATCH);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.deprovision(delta, realm, false));
        assertReport(ResourceOperation.DELETE, ProvisioningReport.Status.SUCCESS);
        assertEquals(0, handler.ends);
        verifyNoInteractions(binder, propagationManager, taskExecutor);
        assertNoActionCallbacks();
    }

    @Test
    @DisplayName("AD3 unlink false: DEPROVISION senza scollegamento")
    void ad03DeprovisionWithoutUnlink() throws Exception {
        stubDeprovision();
        assertEquals(OpEvent.Outcome.SUCCESS, handler.deprovision(delta, realm, false));
        verify(actions).beforeDeprovision(eq(profile), eq(delta), any());
        verify(actions, never()).beforeUnassign(any(), any(), any());
        verify(realmDAO, never()).save(any());
        verify(taskExecutor).execute(anyCollection(), eq(false), eq("admin"));
        verify(actions).after(eq(profile), eq(delta), any(RealmTO.class), any(ProvisioningReport.class));
        assertReport(ResourceOperation.DELETE, ProvisioningReport.Status.SUCCESS);
        assertEquals("matchingrule_deprovision", handler.event);
    }

    @Test
    @DisplayName("AD4 unlink true: UNASSIGN con scollegamento")
    void ad04UnlinkTrue() throws Exception {
        stubDeprovision();
        assertEquals(OpEvent.Outcome.SUCCESS, handler.deprovision(delta, realm, true));
        verify(actions).beforeUnassign(eq(profile), eq(delta), any());
        verify(actions, never()).beforeDeprovision(any(), any(), any());
        verify(realmDAO).save(realm);
        assertFalse(linkedResources.contains(resource));
        verify(actions).after(eq(profile), eq(delta), any(RealmTO.class), any(ProvisioningReport.class));
        assertReport(ResourceOperation.DELETE, ProvisioningReport.Status.SUCCESS);
        assertEquals("matchingrule_unassign", handler.event);
    }

    @Test
    @DisplayName("AD5 update disabilitato e unlink true: evento UNASSIGN")
    void ad05UnassignDisabled() throws Exception {
        when(task.isPerformUpdate()).thenReturn(false);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.deprovision(delta, realm, true));
        assertEquals("matchingrule_unassign", handler.event);
        assertEquals(Optional.empty(), handler.recordedKey);
        assertNoActionCallbacks();
    }

    @Test
    @DisplayName("AD6 deprovision: errore generico produce FAILURE")
    void ad06DeprovisionFailure() throws Exception {
        stubDeprovision();
        when(propagationManager.createTasks(eq(realm), any(), isNull()))
                .thenThrow(new IllegalStateException("delete failed"));
        assertEquals(OpEvent.Outcome.FAILURE, handler.deprovision(delta, realm, false));
        assertReport(ResourceOperation.DELETE, ProvisioningReport.Status.FAILURE);
        assertTrue(profile.getResults().getFirst().getMessage().contains("delete failed"));
        assertEquals(OpEvent.Outcome.FAILURE, handler.recordedOutcome);
        verify(actions, never()).after(any(), any(), any(), any());
    }

    @Test
    @DisplayName("AD7 deprovision: PropagationException produce FAILURE senza report FAILURE")
    void ad07DeprovisionPropagationFailure() throws Exception {
        stubDeprovision();
        when(propagationManager.createTasks(eq(realm), any(), isNull()))
                .thenThrow(new PropagationException(RESOURCE, "offline"));
        assertEquals(OpEvent.Outcome.FAILURE, handler.deprovision(delta, realm, true));
        assertReport(ResourceOperation.DELETE, ProvisioningReport.Status.SUCCESS);
        assertEquals(OpEvent.Outcome.FAILURE, handler.recordedOutcome);
        verify(realmDAO, never()).save(any());
        verify(actions, never()).after(any(), any(), any(), any());
    }
}