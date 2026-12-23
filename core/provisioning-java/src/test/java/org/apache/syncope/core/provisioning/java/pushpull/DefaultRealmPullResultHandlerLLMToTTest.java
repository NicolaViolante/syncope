        /*
         * JUnit 5 / Mockito tests for Apache Syncope 5.0.0-SNAPSHOT (commit df49462).
         * Remove the two required ###Test marker lines before compiling as Java.
         * Place in core/provisioning-java/src/test/java/org/apache/syncope/core/provisioning/java/pushpull/.
         *
         * Methods under test:
         * protected OpEvent.Outcome doHandle(SyncDelta delta, OrgUnit orgUnit) throws JobExecutionException
         * protected OpEvent.Outcome update(SyncDelta delta, Realm realm, boolean inLink) throws JobExecutionException
         * protected OpEvent.Outcome provision(SyncDelta delta, OrgUnit orgUnit) throws JobExecutionException
         * protected OpEvent.Outcome deprovision(SyncDelta delta, Realm realm, boolean unlink) throws JobExecutionException
         *
         * Specification expert: allowed-operation flags, dry-run, action hooks, reports, link semantics.
         * Source expert: conflict choices, all matching rules, exception branches and unreachable
         * unmatching dispatch (the early return on empty matches makes PROVISION unreachable via doHandle).
         * Harness expert: protected methods called from the same package, end() intercepted so
         * notification/audit infrastructure is not needed, and dependencies mocked with Mockito.
         */
        package org.apache.syncope.core.provisioning.java.pushpull;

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
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import org.mockito.ArgumentCaptor;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

class DefaultRealmPullResultHandlerLLMToTTest {

    /** Intercept end() while retaining production implementations of the four target methods. */
    static class Handler extends DefaultRealmPullResultHandler {
        final List<String> events = new ArrayList<>();
        final List<OpEvent.Outcome> outcomes = new ArrayList<>();
        @Override
        protected void end(final Optional<String> key, final String event,
                           final OpEvent.Outcome outcome, final Object before,
                           final Object output, final SyncDelta delta) {
            events.add(event);
            outcomes.add(outcome);
        }
    }

    private Handler handler;
    private ProvisioningProfile<PullTask, InboundActions> profile;
    private PullTask task;
    private InboundActions action;
    private SyncDelta delta;
    private ConnectorObject object;
    private OrgUnit orgUnit;
    private Realm realm;
    private RealmTO before;
    private ExternalResource resource;
    private List<ProvisioningReport> reports;

    @SuppressWarnings("unchecked")
    @BeforeEach
    void setup() {
        handler = spy(new Handler());
        profile = mock(ProvisioningProfile.class);
        task = mock(PullTask.class);
        action = mock(InboundActions.class);
        delta = mock(SyncDelta.class);
        object = mock(ConnectorObject.class);
        orgUnit = new OrgUnit();
        realm = mock(Realm.class);
        before = new RealmTO();
        before.setKey("realm-1");
        before.setName("old");
        before.setFullPath("/old");
        resource = mock(ExternalResource.class);
        reports = new ArrayList<>();
        when(profile.getTask()).thenReturn(task);
        when(profile.getActions()).thenReturn(List.of(action));
        when(action.preprocess(profile, delta)).thenReturn(delta);
        when(profile.getResults()).thenReturn(reports);
        when(task.getResource()).thenReturn(resource);
        when(resource.getKey()).thenReturn("resource-1");
        when(task.getDestinationRealm()).thenReturn(realm);
        when(realm.getKey()).thenReturn("realm-1");
        when(realm.getFullPath()).thenReturn("/old");
        when(delta.getObject()).thenReturn(object);
        when(delta.getUid()).thenReturn(new Uid("uid-1"));
        when(object.getUid()).thenReturn(new Uid("uid-1"));
        when(delta.getDeltaType()).thenReturn(SyncDeltaType.CREATE_OR_UPDATE);
        when(profile.getConflictResolutionAction()).thenReturn(ConflictResolutionAction.FIRSTMATCH);
        handler.setProfile(profile);
        handler.inboundMatcher = mock(InboundMatcher.class);
        handler.connObjectUtils = mock(ConnObjectUtils.class);
        handler.binder = mock(RealmDataBinder.class);
        handler.realmDAO = mock(RealmDAO.class);
        handler.propagationManager = mock(PropagationManager.class);
        handler.taskExecutor = mock(PropagationTaskExecutor.class);
        handler.securityProperties = mock(SecurityProperties.class);
        when(handler.securityProperties.getAdminUser()).thenReturn("admin");
        when(handler.binder.getRealmTO(realm, true)).thenReturn(before);
        when(handler.realmDAO.save(realm)).thenReturn(realm);
    }

    private void assertReport(final ResourceOperation operation, final ProvisioningReport.Status status) {
        assertEquals(1, reports.size());
        assertEquals(operation, reports.get(0).getOperation());
        assertEquals(status, reports.get(0).getStatus());
        assertEquals("REALM", reports.get(0).getAnyType());
    }

    private void assertEvent(final String event, final OpEvent.Outcome outcome) {
        assertEquals(List.of(event), handler.events);
        assertEquals(List.of(outcome), handler.outcomes);
    }

    // Expert 1: specification-driven and boundary tests for provision.
    @Test
    void provisionDisabledDoesNothing() throws Exception {
        assertEquals(OpEvent.Outcome.SUCCESS, handler.provision(delta, orgUnit));
        assertEvent("unmatchingrule_provision", OpEvent.Outcome.SUCCESS);
        assertTrue(reports.isEmpty());
        verifyNoInteractions(handler.connObjectUtils, handler.binder);
    }

    @Test
    void provisionDryRunDoesNotPersistOrCallActions() throws Exception {
        when(task.isPerformCreate()).thenReturn(true);
        when(profile.isDryRun()).thenReturn(true);
        RealmTO to = new RealmTO();
        to.setName("new");
        when(handler.connObjectUtils.getRealmTO(object, orgUnit)).thenReturn(to);
        when(realm.getFullPath()).thenReturn("/destination");
        assertEquals(OpEvent.Outcome.SUCCESS, handler.provision(delta, orgUnit));
        assertEquals("/destination/new", to.getFullPath());
        assertEquals("/destination", to.getParent());
        assertEvent("unmatchingrule_provision", OpEvent.Outcome.SUCCESS);
        assertTrue(reports.isEmpty()); // current implementation does not append dry-run create reports
        verify(action, never()).beforeProvision(any(), any(), any(RealmTO.class));
        verifyNoInteractions(handler.binder);
    }

    @Test
    void provisionPreservesExplicitPathAndCallsCreate() throws Exception {
        when(task.isPerformCreate()).thenReturn(true);
        RealmTO to = new RealmTO();
        to.setName("new");
        to.setFullPath("/explicit/new");
        when(handler.connObjectUtils.getRealmTO(object, orgUnit)).thenReturn(to);
        doReturn(OpEvent.Outcome.SUCCESS).when(handler).create(same(to), same(delta),
                eq(org.apache.syncope.common.lib.types.UnmatchingRule.PROVISION), any(ProvisioningReport.class));
        assertEquals(OpEvent.Outcome.SUCCESS, handler.provision(delta, orgUnit));
        assertEquals("/explicit/new", to.getFullPath());
        verify(action).beforeProvision(profile, delta, to);
        assertReport(ResourceOperation.CREATE, ProvisioningReport.Status.SUCCESS);
        verify(handler).create(same(to), same(delta),
                eq(org.apache.syncope.common.lib.types.UnmatchingRule.PROVISION), same(reports.get(0)));
    }

    @Test
    void provisionUsesExplicitParentWhenPathMissing() throws Exception {
        when(task.isPerformCreate()).thenReturn(true);
        RealmTO to = new RealmTO();
        to.setParent("/chosen");
        to.setName("child");
        when(handler.connObjectUtils.getRealmTO(object, orgUnit)).thenReturn(to);
        doReturn(OpEvent.Outcome.SUCCESS).when(handler).create(any(), any(), any(), any());
        handler.provision(delta, orgUnit);
        assertEquals("/chosen/child", to.getFullPath());
        verify(realm, never()).getFullPath();
    }

    @Test
    void provisionBeforeHookExceptionPropagatesAndDoesNotCreate() throws Exception {
        when(task.isPerformCreate()).thenReturn(true);
        when(handler.connObjectUtils.getRealmTO(object, orgUnit)).thenReturn(new RealmTO());
        doThrow(new IgnoreProvisionException("skip")).when(action)
                .beforeProvision(eq(profile), eq(delta), any(RealmTO.class));
        assertThrows(IgnoreProvisionException.class, () -> handler.provision(delta, orgUnit));
        verify(handler, never()).create(any(), any(), any(), any());
        assertTrue(reports.isEmpty(), "beforeProvision throws before the report is appended");
    }

    // Expert 2: update statement, condition and exception branches.
    @Test
    void updateDisabledSkipsEverything() throws Exception {
        assertEquals(OpEvent.Outcome.SUCCESS, handler.update(delta, realm, false));
        assertEvent("matchingrule_update", OpEvent.Outcome.SUCCESS);
        assertTrue(reports.isEmpty());
        verifyNoInteractions(handler.binder);
    }

    @Test
    void updateDryRunReportsWithoutSideEffects() throws Exception {
        when(task.isPerformUpdate()).thenReturn(true);
        when(profile.isDryRun()).thenReturn(true);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.update(delta, realm, false));
        assertReport(ResourceOperation.UPDATE, ProvisioningReport.Status.SUCCESS);
        assertEquals("realm-1", reports.get(0).getKey());
        assertTrue(handler.events.isEmpty());
        verifyNoInteractions(handler.propagationManager, handler.taskExecutor);
        verify(action, never()).beforeUpdate(any(), any(), any(), any());
    }

    private void stubUpdatePipeline() {
        when(handler.propagationManager.prepareAttrs(realm)).thenReturn(List.of());
        when(handler.binder.update(eq(realm), any(RealmTO.class)))
                .thenReturn(new PropagationByResource<String>());
        when(handler.propagationManager.createTasks(eq(realm), any(), isNull())).thenReturn(List.of());
        when(handler.propagationManager.setAttributeDeltas(anyList(), anyList())).thenReturn(List.of());
    }

    @Test
    void updateNormalCallsBeforeAfterAndPropagation() throws Exception {
        when(task.isPerformUpdate()).thenReturn(true);
        stubUpdatePipeline();
        assertEquals(OpEvent.Outcome.SUCCESS, handler.update(delta, realm, false));
        verify(action).beforeUpdate(profile, delta, before, null);
        verify(handler.binder).update(realm, before);
        verify(handler.realmDAO).save(realm);
        verify(handler.taskExecutor).execute(eq(List.of()), eq(false), eq("admin"));
        verify(action).after(profile, delta, before, reports.get(0));
        assertReport(ResourceOperation.UPDATE, ProvisioningReport.Status.SUCCESS);
        assertEvent("matchingrule_update", OpEvent.Outcome.SUCCESS);
    }

    @Test
    void updateInLinkSkipsBeforeUpdateButStillUpdates() throws Exception {
        when(task.isPerformUpdate()).thenReturn(true);
        stubUpdatePipeline();
        assertEquals(OpEvent.Outcome.SUCCESS, handler.update(delta, realm, true));
        verify(action, never()).beforeUpdate(any(), any(), any(), any());
        verify(handler.binder).update(realm, before);
        verify(action).after(profile, delta, before, reports.get(0));
    }

    @Test
    void updateBinderExceptionProducesFailureReportAndEvent() throws Exception {
        when(task.isPerformUpdate()).thenReturn(true);
        when(handler.propagationManager.prepareAttrs(realm)).thenReturn(List.of());
        when(handler.binder.update(eq(realm), any(RealmTO.class)))
                .thenThrow(new IllegalStateException("binder failed"));
        assertEquals(OpEvent.Outcome.FAILURE, handler.update(delta, realm, false));
        assertReport(ResourceOperation.UPDATE, ProvisioningReport.Status.FAILURE);
        assertTrue(reports.get(0).getMessage().contains("binder failed"));
        assertEvent("matchingrule_update", OpEvent.Outcome.FAILURE);
        verify(action, never()).after(any(), any(), any(), any());
    }

    @Test
    void updatePropagationExceptionKeepsSuccessReportButReturnsFailure() throws Exception {
        when(task.isPerformUpdate()).thenReturn(true);
        stubUpdatePipeline();
        when(handler.taskExecutor.execute(anyList(), eq(false), eq("admin")))
                .thenThrow(new PropagationException("resource-1", "unavailable"));
        assertEquals(OpEvent.Outcome.FAILURE, handler.update(delta, realm, false));
        assertReport(ResourceOperation.UPDATE, ProvisioningReport.Status.SUCCESS);
        assertEvent("matchingrule_update", OpEvent.Outcome.FAILURE);
    }

    @Test
    void updateIgnoreExceptionFromActionIsRethrown() throws Exception {
        when(task.isPerformUpdate()).thenReturn(true);
        doThrow(new IgnoreProvisionException("ignored")).when(action)
                .beforeUpdate(profile, delta, before, null);
        assertThrows(IgnoreProvisionException.class, () -> handler.update(delta, realm, false));
        assertTrue(reports.isEmpty());
        assertTrue(handler.events.isEmpty());
    }

    // Expert 1 and 2: deprovision/unassign distinction, update flag, dry run, failures.
    @ParameterizedTest
    @org.junit.jupiter.params.provider.ValueSource(booleans = {false, true})
    void deprovisionDisabled(boolean unlink) throws Exception {
        assertEquals(OpEvent.Outcome.SUCCESS, handler.deprovision(delta, realm, unlink));
        assertEvent(unlink ? "matchingrule_unassign" : "matchingrule_deprovision", OpEvent.Outcome.SUCCESS);
        assertTrue(reports.isEmpty());
        verifyNoInteractions(handler.taskExecutor);
    }

    @ParameterizedTest
    @org.junit.jupiter.params.provider.ValueSource(booleans = {false, true})
    void deprovisionDryRun(boolean unlink) throws Exception {
        when(task.isPerformUpdate()).thenReturn(true);
        when(profile.isDryRun()).thenReturn(true);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.deprovision(delta, realm, unlink));
        assertReport(ResourceOperation.DELETE, ProvisioningReport.Status.SUCCESS);
        assertTrue(handler.events.isEmpty());
        verifyNoInteractions(handler.taskExecutor);
        verify(action, never()).beforeUnassign(any(), any(), any());
        verify(action, never()).beforeDeprovision(any(), any(), any());
    }

    @Test
    void deprovisionOnlyPropagatesDeleteWithoutSavingRealm() throws Exception {
        when(task.isPerformUpdate()).thenReturn(true);
        when(handler.propagationManager.createTasks(eq(realm), any(), isNull())).thenReturn(List.of());
        assertEquals(OpEvent.Outcome.SUCCESS, handler.deprovision(delta, realm, false));
        verify(action).beforeDeprovision(profile, delta, before);
        verify(action, never()).beforeUnassign(any(), any(), any());
        @SuppressWarnings({"unchecked", "rawtypes"})
        ArgumentCaptor<PropagationByResource<String>> operations =
                ArgumentCaptor.forClass((Class) PropagationByResource.class);
        verify(handler.propagationManager).createTasks(eq(realm), operations.capture(), isNull());
        assertTrue(operations.getValue().contains(ResourceOperation.DELETE, "resource-1"));
        verify(handler.realmDAO, never()).save(any(Realm.class));
        verify(action).after(profile, delta, before, reports.get(0));
        assertReport(ResourceOperation.DELETE, ProvisioningReport.Status.SUCCESS);
        assertEvent("matchingrule_deprovision", OpEvent.Outcome.SUCCESS);
    }

    @Test
    void unassignRemovesResourceAndSavesRealm() throws Exception {
        when(task.isPerformUpdate()).thenReturn(true);
        List<ExternalResource> resources = new ArrayList<>(List.of(resource));
        doReturn(resources).when(realm).getResources();
        when(handler.propagationManager.createTasks(eq(realm), any(), isNull())).thenReturn(List.of());
        assertEquals(OpEvent.Outcome.SUCCESS, handler.deprovision(delta, realm, true));
        assertTrue(resources.isEmpty());
        verify(action).beforeUnassign(profile, delta, before);
        verify(action, never()).beforeDeprovision(any(), any(), any());
        verify(handler.realmDAO).save(realm);
        assertReport(ResourceOperation.DELETE, ProvisioningReport.Status.SUCCESS);
        assertEvent("matchingrule_unassign", OpEvent.Outcome.SUCCESS);
    }

    @Test
    void deprovisionPropagationFailureDoesNotUnlink() throws Exception {
        when(task.isPerformUpdate()).thenReturn(true);
        List<ExternalResource> resources = new ArrayList<>(List.of(resource));
        doReturn(resources).when(realm).getResources();
        when(handler.propagationManager.createTasks(eq(realm), any(), isNull())).thenReturn(List.of());
        when(handler.taskExecutor.execute(anyList(), eq(false), eq("admin")))
                .thenThrow(new PropagationException("resource-1", "down"));
        assertEquals(OpEvent.Outcome.FAILURE, handler.deprovision(delta, realm, true));
        assertEquals(List.of(resource), resources);
        verify(handler.realmDAO, never()).save(any(Realm.class));
        assertReport(ResourceOperation.DELETE, ProvisioningReport.Status.SUCCESS);
        assertEvent("matchingrule_unassign", OpEvent.Outcome.FAILURE);
    }

    @Test
    void deprovisionUnexpectedExceptionMarksReportFailure() throws Exception {
        when(task.isPerformUpdate()).thenReturn(true);
        doThrow(new IllegalStateException("hook failed")).when(action)
                .beforeDeprovision(profile, delta, before);
        assertEquals(OpEvent.Outcome.FAILURE, handler.deprovision(delta, realm, false));
        assertReport(ResourceOperation.DELETE, ProvisioningReport.Status.FAILURE);
        assertTrue(reports.get(0).getMessage().contains("hook failed"));
        assertEvent("matchingrule_deprovision", OpEvent.Outcome.FAILURE);
    }

    @Test
    void deprovisionOnErrorCanConvertFailureToIgnore() throws Exception {
        when(task.isPerformUpdate()).thenReturn(true);
        doThrow(new IllegalStateException("bad")).when(action)
                .beforeDeprovision(profile, delta, before);
        when(action.onError(eq(profile), eq(delta), any(Exception.class)))
                .thenReturn(new IgnoreProvisionException("skip"));
        assertThrows(IgnoreProvisionException.class, () -> handler.deprovision(delta, realm, false));
        assertTrue(handler.events.isEmpty());
        assertTrue(reports.isEmpty());
    }

    // Expert 2: doHandle dispatch, conflict resolution and an important source-level defect.
    @Test
    void doHandleEmptyMatchesReturnsSuccessWithoutProvisioning() throws Exception {
        when(handler.inboundMatcher.match(delta, orgUnit)).thenReturn(List.of());
        when(task.getUnmatchingRule()).thenReturn(org.apache.syncope.common.lib.types.UnmatchingRule.PROVISION);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.doHandle(delta, orgUnit));
        verify(handler, never()).provision(any(), any());
        verify(handler, never()).assign(any(), any());
        assertTrue(reports.isEmpty());
        // Regression characterization: the source returns before its unmatching switch.
    }

    @ParameterizedTest
    @EnumSource(value = SyncDeltaType.class, names = {"CREATE", "UPDATE", "CREATE_OR_UPDATE"})
    void doHandleUpdatesMatchedRealmForCreateAndUpdateDeltas(SyncDeltaType type) throws Exception {
        when(delta.getDeltaType()).thenReturn(type);
        when(handler.inboundMatcher.match(delta, orgUnit)).thenReturn(List.of(realm));
        when(task.getMatchingRule()).thenReturn(MatchingRule.UPDATE);
        doReturn(OpEvent.Outcome.FAILURE).when(handler).update(delta, realm, false);
        assertEquals(OpEvent.Outcome.FAILURE, handler.doHandle(delta, orgUnit));
        verify(handler).update(delta, realm, false);
    }

    @Test
    void doHandleDispatchesDelete() throws Exception {
        when(delta.getDeltaType()).thenReturn(SyncDeltaType.DELETE);
        when(handler.inboundMatcher.match(delta, orgUnit)).thenReturn(List.of(realm));
        doReturn(OpEvent.Outcome.FAILURE).when(handler).delete(delta, realm);
        assertEquals(OpEvent.Outcome.FAILURE, handler.doHandle(delta, orgUnit));
    }

    @ParameterizedTest
    @EnumSource(value = MatchingRule.class, names = {"DEPROVISION", "UNASSIGN", "LINK", "UNLINK", "IGNORE"})
    void doHandleDispatchesMatchingRules(MatchingRule rule) throws Exception {
        when(handler.inboundMatcher.match(delta, orgUnit)).thenReturn(List.of(realm));
        when(task.getMatchingRule()).thenReturn(rule);
        switch (rule) {
            case DEPROVISION -> doReturn(OpEvent.Outcome.FAILURE).when(handler).deprovision(delta, realm, false);
            case UNASSIGN -> doReturn(OpEvent.Outcome.FAILURE).when(handler).deprovision(delta, realm, true);
            case LINK -> doReturn(OpEvent.Outcome.FAILURE).when(handler).link(delta, realm, false);
            case UNLINK -> doReturn(OpEvent.Outcome.FAILURE).when(handler).link(delta, realm, true);
            case IGNORE -> doReturn(OpEvent.Outcome.FAILURE).when(handler).ignore(delta, true);
            default -> fail("unexpected rule");
        }
        assertEquals(OpEvent.Outcome.FAILURE, handler.doHandle(delta, orgUnit));
    }

    @Test
    void doHandleLastMatchChoosesLastRealm() throws Exception {
        Realm second = mock(Realm.class);
        when(handler.inboundMatcher.match(delta, orgUnit)).thenReturn(List.of(realm, second));
        when(profile.getConflictResolutionAction()).thenReturn(ConflictResolutionAction.LASTMATCH);
        when(task.getMatchingRule()).thenReturn(MatchingRule.UPDATE);
        doReturn(OpEvent.Outcome.SUCCESS).when(handler).update(delta, second, false);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.doHandle(delta, orgUnit));
        verify(handler).update(delta, second, false);
        verify(handler, never()).update(delta, realm, false);
    }

    @Test
    void doHandleFirstMatchChoosesFirstRealm() throws Exception {
        Realm second = mock(Realm.class);
        when(handler.inboundMatcher.match(delta, orgUnit)).thenReturn(List.of(realm, second));
        when(task.getMatchingRule()).thenReturn(MatchingRule.UPDATE);
        doReturn(OpEvent.Outcome.SUCCESS).when(handler).update(delta, realm, false);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.doHandle(delta, orgUnit));
        verify(handler).update(delta, realm, false);
        verify(handler, never()).update(delta, second, false);
    }

    @Test
    void doHandleIgnoreConflictThrowsBeforeDispatch() throws Exception {
        when(handler.inboundMatcher.match(delta, orgUnit)).thenReturn(List.of(realm, mock(Realm.class)));
        when(profile.getConflictResolutionAction()).thenReturn(ConflictResolutionAction.IGNORE);
        assertThrows(IgnoreProvisionException.class, () -> handler.doHandle(delta, orgUnit));
        verify(handler, never()).update(any(), any(), anyBoolean());
    }

    @Test
    void doHandlePreprocessesBeforeMatchingAndDispatch() throws Exception {
        SyncDelta transformed = mock(SyncDelta.class);
        when(transformed.getUid()).thenReturn(new Uid("transformed"));
        when(transformed.getObject()).thenReturn(object);
        when(action.preprocess(profile, delta)).thenReturn(transformed);
        when(handler.inboundMatcher.match(transformed, orgUnit)).thenReturn(List.of(realm));
        when(task.getMatchingRule()).thenReturn(MatchingRule.UPDATE);
        doReturn(OpEvent.Outcome.SUCCESS).when(handler).update(transformed, realm, false);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.doHandle(delta, orgUnit));
        verify(handler.inboundMatcher).match(transformed, orgUnit);
        verify(handler).update(transformed, realm, false);
    }

    @Test
    void doHandleSwallowsIllegalArgumentExceptionFromDispatch() throws Exception {
        when(handler.inboundMatcher.match(delta, orgUnit)).thenReturn(List.of(realm));
        when(task.getMatchingRule()).thenReturn(MatchingRule.UPDATE);
        doThrow(new IllegalArgumentException("invalid")).when(handler).update(delta, realm, false);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.doHandle(delta, orgUnit));
    }

    @Test
    void doHandleDoesNotSwallowMatcherFailure() {
        when(handler.inboundMatcher.match(delta, orgUnit))
                .thenThrow(new IllegalStateException("matcher unavailable"));
        assertThrows(IllegalStateException.class, () -> handler.doHandle(delta, orgUnit));
    }
}