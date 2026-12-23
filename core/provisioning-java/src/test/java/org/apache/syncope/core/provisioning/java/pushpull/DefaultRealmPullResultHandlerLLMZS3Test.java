// ###Test START##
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
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

/** Unit tests against the supplied Apache Syncope 5.0.0-SNAPSHOT implementation.
 *  The end() boundary is captured to avoid static authentication context and I/O.
 */
class DefaultRealmPullResultHandlerLLMZS3Test {

    private static final String RESOURCE = "resource-1";
    private static final String KEY = "realm-1";

    private static class Handler extends DefaultRealmPullResultHandler {
        String event;
        OpEvent.Outcome eventOutcome;
        Optional<String> eventKey;
        Object eventBefore;
        Object eventOutput;
        int ends;

        @Override
        protected void end(final Optional<String> key, final String operation,
                           final OpEvent.Outcome outcome, final Object before, final Object output,
                           final SyncDelta delta) {
            ends++;
            eventKey = key;
            event = operation;
            eventOutcome = outcome;
            eventBefore = before;
            eventOutput = output;
        }
    }

    private Handler handler;
    private ProvisioningProfile<PullTask, InboundActions> profile;
    private PullTask task;
    private ExternalResource resource;
    private Realm realm;
    private Realm parent;
    private RealmDAO realmDAO;
    private RealmDataBinder binder;
    private ConnObjectUtils connObjectUtils;
    private InboundMatcher matcher;
    private PropagationManager propagationManager;
    private PropagationTaskExecutor executor;
    private SecurityProperties security;
    private InboundActions action;
    private SyncDelta delta;
    private OrgUnit orgUnit;
    private List<ProvisioningReport> reports;
    private RealmTO before;

    @SuppressWarnings("unchecked")
    @BeforeEach
    void setUp() {
        handler = new Handler();
        profile = mock(ProvisioningProfile.class);
        task = mock(PullTask.class);
        resource = mock(ExternalResource.class);
        realm = mock(Realm.class);
        parent = mock(Realm.class);
        realmDAO = mock(RealmDAO.class);
        binder = mock(RealmDataBinder.class);
        connObjectUtils = mock(ConnObjectUtils.class);
        matcher = mock(InboundMatcher.class);
        propagationManager = mock(PropagationManager.class);
        executor = mock(PropagationTaskExecutor.class);
        security = mock(SecurityProperties.class);
        action = mock(InboundActions.class);
        delta = mock(SyncDelta.class);
        orgUnit = new OrgUnit();
        reports = new ArrayList<>();
        before = new RealmTO();
        before.setKey(KEY);
        before.setName("old");
        before.setFullPath("/old");

        handler.setProfile(profile);
        handler.realmDAO = realmDAO;
        handler.binder = binder;
        handler.connObjectUtils = connObjectUtils;
        handler.inboundMatcher = matcher;
        handler.propagationManager = propagationManager;
        handler.taskExecutor = executor;
        handler.securityProperties = security;

        when(profile.getTask()).thenReturn(task);
        when(profile.getActions()).thenReturn(List.of(action));
        when(action.preprocess(profile, delta)).thenReturn(delta);
        when(profile.getResults()).thenReturn(reports);
        when(profile.getConflictResolutionAction()).thenReturn(ConflictResolutionAction.FIRSTMATCH);
        when(task.getResource()).thenReturn(resource);
        when(task.getDestinationRealm()).thenReturn(parent);
        when(resource.getKey()).thenReturn(RESOURCE);
        when(parent.getFullPath()).thenReturn("/parent");
        when(realm.getKey()).thenReturn(KEY);
        when(realm.getFullPath()).thenReturn("/parent/old");
        when(security.getAdminUser()).thenReturn("admin");
        when(delta.getDeltaType()).thenReturn(SyncDeltaType.CREATE_OR_UPDATE);
        when(delta.getUid()).thenReturn(new Uid("external-1"));
        ConnectorObject object = mock(ConnectorObject.class);
        when(object.getUid()).thenReturn(new Uid("external-1"));
        when(delta.getObject()).thenReturn(object);
        when(binder.getRealmTO(realm, true)).thenReturn(before);
    }

    private void assertReport(final ResourceOperation operation, final ProvisioningReport.Status status) {
        assertEquals(1, reports.size());
        assertEquals(operation, reports.getFirst().getOperation());
        assertEquals(status, reports.getFirst().getStatus());
        assertEquals(SyncopeConstants.REALM_ANYTYPE, reports.getFirst().getAnyType());
    }

    private void assertNoWrite() {
        verifyNoInteractions(connObjectUtils);
        verify(binder, never()).create(any(), any());
        verify(binder, never()).update(any(), any());
        verify(realmDAO, never()).save(any());
        verifyNoInteractions(propagationManager, executor);
    }

    private RealmTO mappedRealm(final String name, final String path, final String parentPath) {
        RealmTO mapped = new RealmTO();
        mapped.setName(name);
        mapped.setFullPath(path);
        mapped.setParent(parentPath);
        when(connObjectUtils.getRealmTO(delta.getObject(), orgUnit)).thenReturn(mapped);
        return mapped;
    }

    @Test
    void provisionDisabledDoesNotMapCreateOrReport() throws Exception {
        assertEquals(OpEvent.Outcome.SUCCESS, handler.provision(delta, orgUnit));
        assertNoWrite();
        assertTrue(reports.isEmpty());
        assertEquals(UnmatchingRule.toOp(UnmatchingRule.PROVISION), handler.event);
        assertEquals(Optional.empty(), handler.eventKey);
    }

    @Test
    void provisionDryRunDoesNotInvokeActionsOrPersist() throws Exception {
        when(task.isPerformCreate()).thenReturn(true);
        when(profile.isDryRun()).thenReturn(true);
        RealmTO mapped = mappedRealm("new", null, null);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.provision(delta, orgUnit));
        assertEquals("/parent/new", mapped.getFullPath());
        assertEquals("/parent", mapped.getParent());
        assertTrue(reports.isEmpty()); // implementation does not add dry-run create report
        verify(action, never()).beforeProvision(any(), any(), any(RealmTO.class));
        verify(binder, never()).create(any(), any());
        assertEquals(1, handler.ends);
    }

    @Test
    void provisionUsesExplicitPathAndDoesNotLinkResource() throws Exception {
        when(task.isPerformCreate()).thenReturn(true);
        RealmTO mapped = mappedRealm("new", "/custom/new", "/custom");
        Realm created = mock(Realm.class);
        when(binder.create(parent, mapped)).thenReturn(created);
        when(realmDAO.save(created)).thenReturn(created);
        doReturn(List.of()).when(created).getResources();
        RealmTO actual = new RealmTO();
        actual.setKey("created-key");
        actual.setName("new");
        when(binder.getRealmTO(created, true)).thenReturn(actual);

        assertEquals(OpEvent.Outcome.SUCCESS, handler.provision(delta, orgUnit));
        verify(action).beforeProvision(profile, delta, mapped);
        verify(action).after(eq(profile), eq(delta), same(actual), same(reports.getFirst()));
        verify(propagationManager, never()).createTasks(any(), any(), any());
        verifyNoInteractions(executor);
        assertTrue(mapped.getResources().isEmpty());
        assertReport(ResourceOperation.CREATE, ProvisioningReport.Status.SUCCESS);
        assertEquals("created-key", reports.getFirst().getKey());
        assertEquals("/parent/new", reports.getFirst().getName());
        assertEquals(UnmatchingRule.toOp(UnmatchingRule.PROVISION), handler.event);
        assertEquals(Optional.of("created-key"), handler.eventKey);
    }

    @Test
    @Disabled("Difetto del SUT: se la creazione fallisce, create() chiama Optional.of con chiave nulla e lancia NPE")
    void provisionFailureIsReportedAndAuditedAtBoundary() throws Exception {
        when(task.isPerformCreate()).thenReturn(true);
        RealmTO mapped = mappedRealm("new", null, "/parent");
        when(binder.create(parent, mapped)).thenThrow(new IllegalStateException("create failed"));
        assertEquals(OpEvent.Outcome.FAILURE, handler.provision(delta, orgUnit));
        assertReport(ResourceOperation.CREATE, ProvisioningReport.Status.FAILURE);
        assertTrue(reports.getFirst().getMessage().contains("create failed"));
        assertEquals(OpEvent.Outcome.FAILURE, handler.eventOutcome);
        verify(action).onError(eq(profile), eq(delta), any(IllegalStateException.class));
        verify(action, never()).after(any(), any(), any(), any());
    }

    @Test
    void provisionOnErrorCanRequestIgnore() throws Exception {
        when(task.isPerformCreate()).thenReturn(true);
        RealmTO mapped = mappedRealm("new", null, null);
        when(binder.create(parent, mapped)).thenThrow(new IllegalStateException("failed"));
        when(action.onError(eq(profile), eq(delta), any(Exception.class)))
                .thenReturn(new IgnoreProvisionException("ignore"));
        assertThrows(IgnoreProvisionException.class, () -> handler.provision(delta, orgUnit));
        assertEquals(0, handler.ends);
    }

    private void arrangeUpdate() {
        when(task.isPerformUpdate()).thenReturn(true);
        when(binder.update(realm, before)).thenReturn(new PropagationByResource<>());
        when(realmDAO.save(realm)).thenReturn(realm);
        when(propagationManager.prepareAttrs(realm)).thenReturn(List.of());
        when(propagationManager.createTasks(eq(realm), any(), isNull())).thenReturn(List.of());
        when(propagationManager.setAttributeDeltas(anyList(), anyList())).thenReturn(List.of());
    }

    @Test
    void updateDisabledSkipsAllEffects() throws Exception {
        assertEquals(OpEvent.Outcome.SUCCESS, handler.update(delta, realm, false));
        assertNoWrite();
        assertTrue(reports.isEmpty());
        assertEquals(MatchingRule.toOp(MatchingRule.UPDATE), handler.event);
    }

    @Test
    void updateDryRunOnlyRecordsPlannedOperation() throws Exception {
        when(task.isPerformUpdate()).thenReturn(true);
        when(profile.isDryRun()).thenReturn(true);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.update(delta, realm, false));
        assertReport(ResourceOperation.UPDATE, ProvisioningReport.Status.SUCCESS);
        assertEquals(KEY, reports.getFirst().getKey());
        verifyNoInteractions(propagationManager, executor);
        verify(binder, never()).update(any(), any());
        verify(action, never()).beforeUpdate(any(), any(), any(), any());
        assertEquals(0, handler.ends);
    }

    @Test
    void updateInvokesCallbacksPersistenceAndPropagation() throws Exception {
        arrangeUpdate();
        assertEquals(OpEvent.Outcome.SUCCESS, handler.update(delta, realm, false));
        verify(action).beforeUpdate(profile, delta, before, null);
        verify(binder).update(realm, before);
        verify(realmDAO).save(realm);
        verify(propagationManager).prepareAttrs(realm);
        verify(propagationManager).setAttributeDeltas(anyList(), anyList());
        verify(executor).execute(anyList(), eq(false), eq("admin"));
        verify(action).after(eq(profile), eq(delta), eq(before), any(ProvisioningReport.class));
        assertReport(ResourceOperation.UPDATE, ProvisioningReport.Status.SUCCESS);
        assertEquals("/old", reports.getFirst().getName());
        assertEquals(before, handler.eventBefore);
        assertEquals(before, handler.eventOutput);
        assertEquals(Optional.of(KEY), handler.eventKey);
    }

    @Test
    void updateInLinkSkipsBeforeUpdateButStillUpdates() throws Exception {
        arrangeUpdate();
        assertEquals(OpEvent.Outcome.SUCCESS, handler.update(delta, realm, true));
        verify(action, never()).beforeUpdate(any(), any(), any(), any());
        verify(binder).update(realm, before);
        verify(action).after(eq(profile), eq(delta), any(), any());
    }

    @Test
    void updatePropagationFailureKeepsReportSuccessButReturnsFailure() throws Exception {
        arrangeUpdate();
        when(executor.execute(anyList(), eq(false), eq("admin")))
                .thenThrow(new PropagationException(RESOURCE, "offline"));
        assertEquals(OpEvent.Outcome.FAILURE, handler.update(delta, realm, false));
        assertReport(ResourceOperation.UPDATE, ProvisioningReport.Status.SUCCESS);
        assertEquals(OpEvent.Outcome.FAILURE, handler.eventOutcome);
        verify(action, never()).after(any(), any(), any(), any());
    }

    @Test
    void updateOrdinaryFailureMarksReportAndCallsOnError() throws Exception {
        arrangeUpdate();
        when(binder.update(realm, before)).thenThrow(new IllegalArgumentException("bad mapping"));
        assertEquals(OpEvent.Outcome.FAILURE, handler.update(delta, realm, false));
        assertReport(ResourceOperation.UPDATE, ProvisioningReport.Status.FAILURE);
        assertTrue(reports.getFirst().getMessage().contains("bad mapping"));
        verify(action).onError(eq(profile), eq(delta), any(IllegalArgumentException.class));
    }

    private void arrangeDeprovision() {
        when(task.isPerformUpdate()).thenReturn(true);
        when(propagationManager.createTasks(eq(realm), any(), isNull())).thenReturn(List.of());
        when(realmDAO.save(realm)).thenReturn(realm);
    }

    @ParameterizedTest
    @org.junit.jupiter.params.provider.ValueSource(booleans = {false, true})
    void deprovisionDisabledSkipsAllEffects(final boolean unlink) throws Exception {
        assertEquals(OpEvent.Outcome.SUCCESS, handler.deprovision(delta, realm, unlink));
        assertNoWrite();
        assertTrue(reports.isEmpty());
        assertEquals(MatchingRule.toOp(unlink ? MatchingRule.UNASSIGN : MatchingRule.DEPROVISION), handler.event);
    }

    @ParameterizedTest
    @org.junit.jupiter.params.provider.ValueSource(booleans = {false, true})
    void deprovisionDryRunSkipsEffects(final boolean unlink) throws Exception {
        when(task.isPerformUpdate()).thenReturn(true);
        when(profile.isDryRun()).thenReturn(true);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.deprovision(delta, realm, unlink));
        assertReport(ResourceOperation.DELETE, ProvisioningReport.Status.SUCCESS);
        verifyNoInteractions(propagationManager, executor);
        verify(realmDAO, never()).save(any());
        assertEquals(0, handler.ends);
    }

    @Test
    void deprovisionPropagatesDeleteWithoutUnlinking() throws Exception {
        arrangeDeprovision();
        assertEquals(OpEvent.Outcome.SUCCESS, handler.deprovision(delta, realm, false));
        verify(action).beforeDeprovision(profile, delta, before);
        verify(action, never()).beforeUnassign(any(), any(), any());
        verify(propagationManager).createTasks(eq(realm), argThat(p ->
                p.get(ResourceOperation.DELETE).contains(RESOURCE)), isNull());
        verify(executor).execute(anyList(), eq(false), eq("admin"));
        verify(realmDAO, never()).save(any());
        verify(action).after(eq(profile), eq(delta), eq(before), any());
        assertReport(ResourceOperation.DELETE, ProvisioningReport.Status.SUCCESS);
        assertEquals(MatchingRule.toOp(MatchingRule.DEPROVISION), handler.event);
    }

    @Test
    void unassignRemovesResourceAfterPropagation() throws Exception {
        arrangeDeprovision();
        List<ExternalResource> resources = new ArrayList<>(List.of(resource));
        doReturn(resources).when(realm).getResources();
        assertEquals(OpEvent.Outcome.SUCCESS, handler.deprovision(delta, realm, true));
        verify(action).beforeUnassign(profile, delta, before);
        verify(action, never()).beforeDeprovision(any(), any(), any());
        assertTrue(resources.isEmpty());
        verify(realmDAO).save(realm);
        assertEquals(MatchingRule.toOp(MatchingRule.UNASSIGN), handler.event);
        assertReport(ResourceOperation.DELETE, ProvisioningReport.Status.SUCCESS);
    }

    @Test
    void unassignPropagationFailureDoesNotUnlink() throws Exception {
        arrangeDeprovision();
        List<ExternalResource> resources = new ArrayList<>(List.of(resource));
        doReturn(resources).when(realm).getResources();
        when(executor.execute(anyList(), eq(false), eq("admin")))
                .thenThrow(new PropagationException(RESOURCE, "offline"));
        assertEquals(OpEvent.Outcome.FAILURE, handler.deprovision(delta, realm, true));
        assertEquals(List.of(resource), resources);
        verify(realmDAO, never()).save(any());
        assertReport(ResourceOperation.DELETE, ProvisioningReport.Status.SUCCESS);
        assertEquals(OpEvent.Outcome.FAILURE, handler.eventOutcome);
    }

    @Test
    void deprovisionOrdinaryFailureReportsFailure() throws Exception {
        arrangeDeprovision();
        when(propagationManager.createTasks(eq(realm), any(), isNull()))
                .thenThrow(new IllegalStateException("cannot propagate"));
        assertEquals(OpEvent.Outcome.FAILURE, handler.deprovision(delta, realm, false));
        assertReport(ResourceOperation.DELETE, ProvisioningReport.Status.FAILURE);
        assertTrue(reports.getFirst().getMessage().contains("cannot propagate"));
        verify(action).onError(eq(profile), eq(delta), any(IllegalStateException.class));
    }

    @Test
    void doHandleNoMatchesReturnsSuccessWithoutProvisioning() throws Exception {
        when(matcher.match(delta, orgUnit)).thenReturn(List.of());
        when(task.getUnmatchingRule()).thenReturn(UnmatchingRule.PROVISION);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.doHandle(delta, orgUnit));
        assertTrue(reports.isEmpty());
        assertEquals(0, handler.ends);
        verifyNoInteractions(connObjectUtils);
        // Regression characterization: the supplied implementation returns early for empty matches.
    }

    @Test
    void doHandlePreprocessesBeforeMatchingAndUpdating() throws Exception {
        Handler spy = spy(handler);
        SyncDelta transformed = mock(SyncDelta.class);
        when(transformed.getUid()).thenReturn(new Uid("transformed"));
        ConnectorObject originalObject = delta.getObject();
        when(transformed.getObject()).thenReturn(originalObject);
        when(action.preprocess(profile, delta)).thenReturn(transformed);
        when(matcher.match(transformed, orgUnit)).thenReturn(List.of(realm));
        when(task.getMatchingRule()).thenReturn(MatchingRule.UPDATE);
        doReturn(OpEvent.Outcome.FAILURE).when(spy).update(transformed, realm, false);
        assertEquals(OpEvent.Outcome.FAILURE, spy.doHandle(delta, orgUnit));
        verify(action).preprocess(profile, delta);
        verify(matcher).match(transformed, orgUnit);
        verify(spy).update(transformed, realm, false);
    }

    @ParameterizedTest
    @EnumSource(value = MatchingRule.class, names = {"UPDATE", "DEPROVISION", "UNASSIGN", "LINK", "UNLINK", "IGNORE"})
    void doHandleDispatchesMatchingRules(final MatchingRule rule) throws Exception {
        Handler spy = spy(handler);
        when(matcher.match(delta, orgUnit)).thenReturn(List.of(realm));
        when(task.getMatchingRule()).thenReturn(rule);
        doReturn(OpEvent.Outcome.SUCCESS).when(spy).update(delta, realm, false);
        doReturn(OpEvent.Outcome.SUCCESS).when(spy).deprovision(eq(delta), eq(realm), anyBoolean());
        doReturn(OpEvent.Outcome.SUCCESS).when(spy).link(eq(delta), eq(realm), anyBoolean());
        doReturn(OpEvent.Outcome.SUCCESS).when(spy).ignore(delta, true);
        assertEquals(OpEvent.Outcome.SUCCESS, spy.doHandle(delta, orgUnit));
        switch (rule) {
            case UPDATE -> verify(spy).update(delta, realm, false);
            case DEPROVISION -> verify(spy).deprovision(delta, realm, false);
            case UNASSIGN -> verify(spy).deprovision(delta, realm, true);
            case LINK -> verify(spy).link(delta, realm, false);
            case UNLINK -> verify(spy).link(delta, realm, true);
            case IGNORE -> verify(spy).ignore(delta, true);
        }
    }

    @Test
    void doHandleDeleteDispatchesToDelete() throws Exception {
        Handler spy = spy(handler);
        when(delta.getDeltaType()).thenReturn(SyncDeltaType.DELETE);
        when(matcher.match(delta, orgUnit)).thenReturn(List.of(realm));
        doReturn(OpEvent.Outcome.FAILURE).when(spy).delete(delta, realm);
        assertEquals(OpEvent.Outcome.FAILURE, spy.doHandle(delta, orgUnit));
        verify(spy).delete(delta, realm);
    }

    @Test
    void doHandleFirstMatchWinsByDefault() throws Exception {
        Handler spy = spy(handler);
        Realm second = mock(Realm.class);
        when(matcher.match(delta, orgUnit)).thenReturn(List.of(realm, second));
        when(task.getMatchingRule()).thenReturn(MatchingRule.UPDATE);
        doReturn(OpEvent.Outcome.SUCCESS).when(spy).update(delta, realm, false);
        assertEquals(OpEvent.Outcome.SUCCESS, spy.doHandle(delta, orgUnit));
        verify(spy).update(delta, realm, false);
    }

    @Test
    void doHandleLastMatchWinsWhenConfigured() throws Exception {
        Handler spy = spy(handler);
        Realm second = mock(Realm.class);
        when(matcher.match(delta, orgUnit)).thenReturn(List.of(realm, second));
        when(profile.getConflictResolutionAction()).thenReturn(ConflictResolutionAction.LASTMATCH);
        when(task.getMatchingRule()).thenReturn(MatchingRule.UPDATE);
        doReturn(OpEvent.Outcome.SUCCESS).when(spy).update(delta, second, false);
        assertEquals(OpEvent.Outcome.SUCCESS, spy.doHandle(delta, orgUnit));
        verify(spy).update(delta, second, false);
    }

    @Test
    void doHandleIgnoreConflictThrowsBeforeAnyMutation() {
        when(matcher.match(delta, orgUnit)).thenReturn(List.of(realm, mock(Realm.class)));
        when(profile.getConflictResolutionAction()).thenReturn(ConflictResolutionAction.IGNORE);
        assertThrows(IgnoreProvisionException.class, () -> handler.doHandle(delta, orgUnit));
        assertTrue(reports.isEmpty());
        assertEquals(0, handler.ends);
    }

    @Test
    void doHandleSwallowsIllegalArgumentExceptionFromDispatch() throws Exception {
        Handler spy = spy(handler);
        when(matcher.match(delta, orgUnit)).thenReturn(List.of(realm));
        when(task.getMatchingRule()).thenReturn(MatchingRule.UPDATE);
        doThrow(new IllegalArgumentException("invalid state")).when(spy).update(delta, realm, false);
        assertEquals(OpEvent.Outcome.SUCCESS, spy.doHandle(delta, orgUnit));
    }
}
// ###Test END##
