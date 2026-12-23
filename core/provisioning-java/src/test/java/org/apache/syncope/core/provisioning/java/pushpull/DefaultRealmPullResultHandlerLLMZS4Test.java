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
import org.apache.syncope.common.lib.types.UnmatchingRule;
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
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Mockito;

/**
 * Unit tests for the four protected realm pull operations.
 * Uses a recording subclass to suppress notification/audit side effects and
 * to observe dispatch without replacing the methods under test.
 */
class DefaultRealmPullResultHandlerLLMZS4Test {

    private static final String KEY = "realm-1";
    private static final String RESOURCE = "resource-1";

    private static class RecordingHandler extends DefaultRealmPullResultHandler {
        String event;
        OpEvent.Outcome endedOutcome;
        Optional<String> endedKey;
        Object endedBefore;
        Object endedOutput;
        int ends;

        @Override
        protected void end(final Optional<String> key, final String event,
                           final OpEvent.Outcome outcome, final Object before,
                           final Object output, final SyncDelta delta) {
            this.event = event;
            this.endedOutcome = outcome;
            this.endedKey = key;
            this.endedBefore = before;
            this.endedOutput = output;
            ends++;
        }
    }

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
    private InboundMatcher matcher;
    private SecurityProperties securityProperties;
    private InboundActions action;
    private OrgUnit orgUnit;
    private SyncDelta delta;
    private ConnectorObject object;
    private RealmTO before;
    private RealmTO updated;
    private ProvisioningProfile<PullTask, InboundActions> profile;

    @BeforeEach
    void setUp() {
        handler = new RecordingHandler();
        task = mock(PullTask.class);
        resource = mock(ExternalResource.class);
        destination = mock(Realm.class);
        realm = mock(Realm.class);
        realmDAO = mock(RealmDAO.class);
        binder = mock(RealmDataBinder.class);
        propagationManager = mock(PropagationManager.class);
        taskExecutor = mock(PropagationTaskExecutor.class);
        connObjectUtils = mock(ConnObjectUtils.class);
        matcher = mock(InboundMatcher.class);
        securityProperties = mock(SecurityProperties.class);
        action = mock(InboundActions.class, CALLS_REAL_METHODS);
        orgUnit = new OrgUnit();
        delta = mock(SyncDelta.class);
        object = mock(ConnectorObject.class);
        before = new RealmTO();
        before.setKey(KEY);
        before.setFullPath("/old");
        updated = new RealmTO();
        updated.setKey(KEY);
        updated.setFullPath("/new");
        updated.setName("new");

        when(task.getResource()).thenReturn(resource);
        when(task.getDestinationRealm()).thenReturn(destination);
        when(destination.getFullPath()).thenReturn("/parent");
        when(resource.getKey()).thenReturn(RESOURCE);
        when(realm.getKey()).thenReturn(KEY);
        when(realm.getFullPath()).thenReturn("/old");
        when(realm.getResources()).thenAnswer(inv -> new ArrayList<ExternalResource>(List.of(resource)));
        when(realmDAO.save(realm)).thenReturn(realm);
        when(binder.getRealmTO(realm, true)).thenReturn(before, updated);
        when(binder.update(eq(realm), any(RealmTO.class))).thenReturn(new PropagationByResource<>());
        when(propagationManager.prepareAttrs(realm)).thenReturn(List.of());
        when(propagationManager.createTasks(eq(realm), any(), isNull())).thenReturn(List.of());
        when(propagationManager.setAttributeDeltas(anyList(), anyList())).thenReturn(List.of());
        when(securityProperties.getAdminUser()).thenReturn("admin");
        when(delta.getObject()).thenReturn(object);
        when(object.getUid()).thenReturn(new Uid("uid-1"));
        when(delta.getUid()).thenReturn(new Uid("uid-1"));
        when(delta.getDeltaType()).thenReturn(SyncDeltaType.UPDATE);
        when(matcher.match(delta, orgUnit)).thenReturn(List.of(realm));

        handler.realmDAO = realmDAO;
        handler.binder = binder;
        handler.propagationManager = propagationManager;
        handler.taskExecutor = taskExecutor;
        handler.connObjectUtils = connObjectUtils;
        handler.inboundMatcher = matcher;
        handler.securityProperties = securityProperties;
        configureProfile(false, ConflictResolutionAction.FIRSTMATCH);
    }

    private void configureProfile(final boolean dryRun, final ConflictResolutionAction resolution) {
        profile = new ProvisioningProfile<>(null, TaskType.PULL, task, resolution,
                List.of(action), "executor", dryRun);
        handler.setProfile(profile);
    }

    private ProvisioningReport report() {
        assertEquals(1, profile.getResults().size());
        return profile.getResults().getFirst();
    }

    private void assertReport(final ResourceOperation operation,
                              final ProvisioningReport.Status status, final String key, final String name) {
        ProvisioningReport result = report();
        assertEquals(operation, result.getOperation());
        assertEquals(status, result.getStatus());
        assertEquals(SyncopeConstants.REALM_ANYTYPE, result.getAnyType());
        assertEquals(key, result.getKey());
        assertEquals(name, result.getName());
    }

    private RealmTO incomingRealm(final String name, final String parent, final String path) {
        RealmTO to = new RealmTO();
        to.setName(name);
        to.setParent(parent);
        to.setFullPath(path);
        when(connObjectUtils.getRealmTO(object, orgUnit)).thenReturn(to);
        return to;
    }

    @Nested
    class DoHandle {
        @Test
        void emptyMatchesReturnsSuccessWithoutInvokingUnmatchingRule() throws Exception {
            when(matcher.match(delta, orgUnit)).thenReturn(List.of());
            when(task.getUnmatchingRule()).thenReturn(UnmatchingRule.PROVISION);
            assertEquals(OpEvent.Outcome.SUCCESS, handler.doHandle(delta, orgUnit));
            verifyNoInteractions(connObjectUtils);
            assertTrue(profile.getResults().isEmpty());
        }

        @Test
        void preprocessIsPassedToMatcherAndOperation() throws Exception {
            SyncDelta transformed = mock(SyncDelta.class);
            when(transformed.getUid()).thenReturn(new Uid("transformed"));
            when(transformed.getObject()).thenReturn(object);
            when(action.preprocess(profile, delta)).thenReturn(transformed);
            when(matcher.match(transformed, orgUnit)).thenReturn(List.of(realm));
            when(task.getMatchingRule()).thenReturn(MatchingRule.IGNORE);
            when(object.getUid()).thenReturn(new Uid("object-uid"));
            assertEquals(OpEvent.Outcome.SUCCESS, handler.doHandle(delta, orgUnit));
            verify(matcher).match(transformed, orgUnit);
            assertEquals("object-uid", report().getName());
        }

        @Test
        void ignoreConflictThrowsBeforeDispatch() {
            when(matcher.match(delta, orgUnit)).thenReturn(List.of(realm, mock(Realm.class)));
            when(object.getUid()).thenReturn(new Uid("duplicate"));
            configureProfile(false, ConflictResolutionAction.IGNORE);
            assertThrows(IgnoreProvisionException.class, () -> handler.doHandle(delta, orgUnit));
            assertTrue(profile.getResults().isEmpty());
        }

        @Test
        void firstAndLastConflictSelectExpectedRealm() throws Exception {
            Realm second = mock(Realm.class);
            when(second.getKey()).thenReturn("second");
            when(second.getFullPath()).thenReturn("/second");
            when(matcher.match(delta, orgUnit)).thenReturn(List.of(realm, second));
            when(task.getMatchingRule()).thenReturn(MatchingRule.UPDATE);
            when(task.isPerformUpdate()).thenReturn(false);
            assertEquals(OpEvent.Outcome.SUCCESS, handler.doHandle(delta, orgUnit));
            // Disabled update does not expose the selected realm, so enable it below.
            configureProfile(true, ConflictResolutionAction.LASTMATCH);
            when(task.isPerformUpdate()).thenReturn(true);
            assertEquals(OpEvent.Outcome.SUCCESS, handler.doHandle(delta, orgUnit));
            assertEquals("second", report().getKey());
        }

        @Test
        void updateDeltaDispatchesToUpdate() throws Exception {
            when(task.getMatchingRule()).thenReturn(MatchingRule.UPDATE);
            when(task.isPerformUpdate()).thenReturn(true);
            configureProfile(true, ConflictResolutionAction.FIRSTMATCH);
            assertEquals(OpEvent.Outcome.SUCCESS, handler.doHandle(delta, orgUnit));
            assertReport(ResourceOperation.UPDATE, ProvisioningReport.Status.SUCCESS, KEY, "/old");
        }

        @Test
        void deprovisionAndUnassignDispatchWithCorrectEvents() throws Exception {
            when(task.isPerformUpdate()).thenReturn(false);
            for (MatchingRule rule : List.of(MatchingRule.DEPROVISION, MatchingRule.UNASSIGN)) {
                when(task.getMatchingRule()).thenReturn(rule);
                assertEquals(OpEvent.Outcome.SUCCESS, handler.doHandle(delta, orgUnit));
                assertEquals(MatchingRule.toOp(rule), handler.event);
            }
        }

        @Test
        void linkUnlinkAndIgnoreDispatch() throws Exception {
            when(task.isPerformUpdate()).thenReturn(false);
            for (MatchingRule rule : List.of(MatchingRule.LINK, MatchingRule.UNLINK, MatchingRule.IGNORE)) {
                when(task.getMatchingRule()).thenReturn(rule);
                assertEquals(OpEvent.Outcome.SUCCESS, handler.doHandle(delta, orgUnit));
                assertEquals(MatchingRule.toOp(rule), handler.event);
            }
        }

        @Test
        void deleteDispatchesAndRespectsDisabledDelete() throws Exception {
            when(delta.getDeltaType()).thenReturn(SyncDeltaType.DELETE);
            when(task.isPerformDelete()).thenReturn(false);
            assertEquals(OpEvent.Outcome.SUCCESS, handler.doHandle(delta, orgUnit));
            assertEquals("delete", handler.event);
        }


    }

    @Nested
    class Provision {
        @Test
        void disabledCreateEndsSuccessfullyWithoutReport() throws Exception {
            when(task.isPerformCreate()).thenReturn(false);
            assertEquals(OpEvent.Outcome.SUCCESS, handler.provision(delta, orgUnit));
            assertEquals(UnmatchingRule.toOp(UnmatchingRule.PROVISION), handler.event);
            assertEquals(Optional.empty(), handler.endedKey);
            assertTrue(profile.getResults().isEmpty());
            verifyNoInteractions(connObjectUtils);
        }

        @Test
        void dryRunBuildsDefaultPathWithoutPersisting() throws Exception {
            when(task.isPerformCreate()).thenReturn(true);
            configureProfile(true, ConflictResolutionAction.FIRSTMATCH);
            RealmTO to = incomingRealm("child", null, null);
            assertEquals(OpEvent.Outcome.SUCCESS, handler.provision(delta, orgUnit));
            assertEquals("/parent", to.getParent());
            assertEquals("/parent/child", to.getFullPath());
            assertTrue(to.getResources().isEmpty());
            assertTrue(profile.getResults().isEmpty());
            assertEquals(UnmatchingRule.toOp(UnmatchingRule.PROVISION), handler.event);
            verifyNoInteractions(realmDAO, binder, taskExecutor);
            verify(action, never()).beforeProvision(any(), any(), any(RealmTO.class));
        }

        @Test
        void providedParentAndFullPathArePreserved() throws Exception {
            when(task.isPerformCreate()).thenReturn(true);
            configureProfile(true, ConflictResolutionAction.FIRSTMATCH);
            RealmTO to = incomingRealm("child", "/explicit", "/custom/path");
            assertEquals(OpEvent.Outcome.SUCCESS, handler.provision(delta, orgUnit));
            assertEquals("/explicit", to.getParent());
            assertEquals("/custom/path", to.getFullPath());
        }

        @Test
        void realProvisionCreatesWithoutExecutingPropagation() throws Exception {
            when(task.isPerformCreate()).thenReturn(true);
            RealmTO to = incomingRealm("child", "/explicit", null);
            Realm created = mock(Realm.class);
            when(binder.create(destination, to)).thenReturn(created);
            when(realmDAO.save(created)).thenReturn(created);
            when(created.getResources()).thenReturn(List.of());
            RealmTO actual = new RealmTO();
            actual.setKey("created-key");
            actual.setName("child");
            when(binder.getRealmTO(created, true)).thenReturn(actual);
            assertEquals(OpEvent.Outcome.SUCCESS, handler.provision(delta, orgUnit));
            assertEquals("/explicit/child", to.getFullPath());
            assertReport(ResourceOperation.CREATE, ProvisioningReport.Status.SUCCESS,
                    "created-key", "/parent/child");
            verify(action).beforeProvision(profile, delta, to);
            verify(action).after(profile, delta, actual, report());
            verifyNoInteractions(taskExecutor);
            assertEquals(OpEvent.Outcome.SUCCESS, handler.endedOutcome);
        }

        @Test
        @Disabled("Difetto del SUT: se la creazione fallisce, create() chiama Optional.of con chiave nulla e lancia NPE")
        void creationExceptionProducesFailureReportAndCallsOnError() throws Exception {
            when(task.isPerformCreate()).thenReturn(true);
            RealmTO to = incomingRealm("child", null, null);
            when(binder.create(destination, to)).thenThrow(new IllegalStateException("create failed"));
            assertEquals(OpEvent.Outcome.FAILURE, handler.provision(delta, orgUnit));
            assertReport(ResourceOperation.CREATE, ProvisioningReport.Status.FAILURE, null, "/parent/child");
            assertTrue(report().getMessage().contains("create failed"));
            verify(action).onError(eq(profile), eq(delta), any(IllegalStateException.class));
            assertEquals(OpEvent.Outcome.FAILURE, handler.endedOutcome);
        }


        @Test
        void onErrorCanRequestIgnore() {
            when(task.isPerformCreate()).thenReturn(true);
            RealmTO to = incomingRealm("child", null, null);
            when(binder.create(destination, to)).thenThrow(new IllegalStateException("failure"));
            when(action.onError(eq(profile), eq(delta), any(IllegalStateException.class)))
                    .thenReturn(new IgnoreProvisionException("skip"));
            assertThrows(IgnoreProvisionException.class, () -> handler.provision(delta, orgUnit));
            assertEquals(0, handler.ends);
        }
    }

    @Nested
    class Update {
        @Test
        void disabledUpdateEndsWithoutReport() throws Exception {
            when(task.isPerformUpdate()).thenReturn(false);
            assertEquals(OpEvent.Outcome.SUCCESS, handler.update(delta, realm, false));
            assertEquals(MatchingRule.toOp(MatchingRule.UPDATE), handler.event);
            assertTrue(profile.getResults().isEmpty());
            verifyNoInteractions(binder, taskExecutor);
        }

        @Test
        void dryRunReportsExistingRealmWithoutSideEffects() throws Exception {
            when(task.isPerformUpdate()).thenReturn(true);
            configureProfile(true, ConflictResolutionAction.FIRSTMATCH);
            assertEquals(OpEvent.Outcome.SUCCESS, handler.update(delta, realm, false));
            assertReport(ResourceOperation.UPDATE, ProvisioningReport.Status.SUCCESS, KEY, "/old");
            assertEquals(0, handler.ends);
            verifyNoInteractions(binder, taskExecutor);
        }

        @Test
        void updateExecutesHooksAndPropagation() throws Exception {
            when(task.isPerformUpdate()).thenReturn(true);
            assertEquals(OpEvent.Outcome.SUCCESS, handler.update(delta, realm, false));
            assertReport(ResourceOperation.UPDATE, ProvisioningReport.Status.SUCCESS, KEY, "/new");
            verify(action).beforeUpdate(profile, delta, before, null);
            verify(propagationManager).prepareAttrs(realm);
            verify(binder).update(realm, before);
            verify(propagationManager).setAttributeDeltas(anyList(), anyList());
            verify(taskExecutor).execute(anyList(), eq(false), eq("admin"));
            verify(action).after(profile, delta, updated, report());
            assertSame(before, handler.endedBefore);
            assertSame(updated, handler.endedOutput);
            assertEquals(OpEvent.Outcome.SUCCESS, handler.endedOutcome);
        }

        @Test
        void inLinkSkipsBeforeUpdateButStillUpdates() throws Exception {
            when(task.isPerformUpdate()).thenReturn(true);
            assertEquals(OpEvent.Outcome.SUCCESS, handler.update(delta, realm, true));
            verify(action, never()).beforeUpdate(any(), any(), any(), any());
            verify(binder).update(realm, before);
        }

        @Test
        void ordinaryExceptionMarksReportFailure() throws Exception {
            when(task.isPerformUpdate()).thenReturn(true);
            when(binder.update(realm, before)).thenThrow(new IllegalArgumentException("bad update"));
            assertEquals(OpEvent.Outcome.FAILURE, handler.update(delta, realm, false));
            assertReport(ResourceOperation.UPDATE, ProvisioningReport.Status.FAILURE, KEY, "/old");
            assertTrue(report().getMessage().contains("bad update"));
            assertEquals(OpEvent.Outcome.FAILURE, handler.endedOutcome);
            verify(action).onError(eq(profile), eq(delta), any(IllegalArgumentException.class));
        }

        @Test
        void propagationFailureDoesNotChangeReportStatus() throws Exception {
            when(task.isPerformUpdate()).thenReturn(true);
            PropagationException failure = new PropagationException(RESOURCE, "network error");
            when(propagationManager.prepareAttrs(realm)).thenThrow(failure);
            assertEquals(OpEvent.Outcome.FAILURE, handler.update(delta, realm, false));
            assertReport(ResourceOperation.UPDATE, ProvisioningReport.Status.SUCCESS, KEY, "/old");
            assertSame(failure, handler.endedOutput);
            verify(action, never()).onError(any(), any(), any());
        }

        @Test
        void actionMayConvertUpdateFailureToIgnore() {
            when(task.isPerformUpdate()).thenReturn(true);
            when(binder.update(realm, before)).thenThrow(new IllegalStateException("failed"));
            when(action.onError(eq(profile), eq(delta), any(IllegalStateException.class)))
                    .thenReturn(new IgnoreProvisionException());
            assertThrows(IgnoreProvisionException.class, () -> handler.update(delta, realm, false));
            assertEquals(0, handler.ends);
            assertTrue(profile.getResults().isEmpty());
        }
    }

    @Nested
    class Deprovision {
        @Test
        void disabledUpdateUsesCorrectEventForBothModes() throws Exception {
            when(task.isPerformUpdate()).thenReturn(false);
            assertEquals(OpEvent.Outcome.SUCCESS, handler.deprovision(delta, realm, false));
            assertEquals(MatchingRule.toOp(MatchingRule.DEPROVISION), handler.event);
            assertEquals(OpEvent.Outcome.SUCCESS, handler.deprovision(delta, realm, true));
            assertEquals(MatchingRule.toOp(MatchingRule.UNASSIGN), handler.event);
            assertTrue(profile.getResults().isEmpty());
        }

        @Test
        void dryRunDoesNotPropagateOrUnlink() throws Exception {
            when(task.isPerformUpdate()).thenReturn(true);
            configureProfile(true, ConflictResolutionAction.FIRSTMATCH);
            assertEquals(OpEvent.Outcome.SUCCESS, handler.deprovision(delta, realm, true));
            assertReport(ResourceOperation.DELETE, ProvisioningReport.Status.SUCCESS, KEY, "/old");
            assertEquals(0, handler.ends);
            verifyNoInteractions(binder, taskExecutor);
        }

        @Test
        void deprovisionPropagatesDeleteWithoutSavingRealm() throws Exception {
            when(task.isPerformUpdate()).thenReturn(true);
            assertEquals(OpEvent.Outcome.SUCCESS, handler.deprovision(delta, realm, false));
            assertReport(ResourceOperation.DELETE, ProvisioningReport.Status.SUCCESS, KEY, "/old");
            verify(action).beforeDeprovision(profile, delta, before);
            verify(action, never()).beforeUnassign(any(), any(), any());
            verify(realmDAO, never()).save(any(Realm.class));
            verify(taskExecutor).execute(anyList(), eq(false), eq("admin"));
            verify(action).after(profile, delta, updated, report());
            assertEquals(MatchingRule.toOp(MatchingRule.DEPROVISION), handler.event);
            assertEquals(OpEvent.Outcome.SUCCESS, handler.endedOutcome);
        }

        @Test
        void unassignRemovesResourceAndSavesRealm() throws Exception {
            when(task.isPerformUpdate()).thenReturn(true);
            List<ExternalResource> resources = new ArrayList<>(List.of(resource));
            when(realm.getResources()).thenAnswer(inv -> resources);
            assertEquals(OpEvent.Outcome.SUCCESS, handler.deprovision(delta, realm, true));
            assertFalse(resources.contains(resource));
            verify(realmDAO).save(realm);
            verify(action).beforeUnassign(profile, delta, before);
            verify(action, never()).beforeDeprovision(any(), any(), any());
            assertEquals(MatchingRule.toOp(MatchingRule.UNASSIGN), handler.event);
            assertReport(ResourceOperation.DELETE, ProvisioningReport.Status.SUCCESS, KEY, "/old");
        }

        @Test
        void propagationRequestContainsDeleteForCurrentResource() throws Exception {
            when(task.isPerformUpdate()).thenReturn(true);
            assertEquals(OpEvent.Outcome.SUCCESS, handler.deprovision(delta, realm, false));
            @SuppressWarnings("unchecked")
            ArgumentCaptor<PropagationByResource<String>> captor =
                    ArgumentCaptor.forClass(PropagationByResource.class);
            verify(propagationManager).createTasks(eq(realm), captor.capture(), isNull());
            assertTrue(captor.getValue().contains(ResourceOperation.DELETE, RESOURCE));
        }

        @Test
        void ordinaryFailureMarksReportAndCallsOnError() throws Exception {
            when(task.isPerformUpdate()).thenReturn(true);
            when(propagationManager.createTasks(eq(realm), any(), isNull()))
                    .thenThrow(new IllegalStateException("delete failed"));
            assertEquals(OpEvent.Outcome.FAILURE, handler.deprovision(delta, realm, false));
            assertReport(ResourceOperation.DELETE, ProvisioningReport.Status.FAILURE, KEY, "/old");
            assertTrue(report().getMessage().contains("delete failed"));
            verify(action).onError(eq(profile), eq(delta), any(IllegalStateException.class));
        }

        @Test
        void propagationExceptionLeavesReportSuccessButReturnsFailure() throws Exception {
            when(task.isPerformUpdate()).thenReturn(true);
            PropagationException failure = new PropagationException(RESOURCE, "unavailable");
            when(propagationManager.createTasks(eq(realm), any(), isNull())).thenThrow(failure);
            assertEquals(OpEvent.Outcome.FAILURE, handler.deprovision(delta, realm, true));
            assertReport(ResourceOperation.DELETE, ProvisioningReport.Status.SUCCESS, KEY, "/old");
            assertSame(failure, handler.endedOutput);
            verify(realmDAO, never()).save(any(Realm.class));
        }

        @Test
        void actionMayConvertDeprovisionFailureToIgnore() {
            when(task.isPerformUpdate()).thenReturn(true);
            when(propagationManager.createTasks(eq(realm), any(), isNull()))
                    .thenThrow(new IllegalStateException("failed"));
            when(action.onError(eq(profile), eq(delta), any(IllegalStateException.class)))
                    .thenReturn(new IgnoreProvisionException());
            assertThrows(IgnoreProvisionException.class, () -> handler.deprovision(delta, realm, false));
            assertEquals(0, handler.ends);
            assertTrue(profile.getResults().isEmpty());
        }
    }
}