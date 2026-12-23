package org.apache.syncope.core.provisioning.java.pushpull;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;
import org.apache.syncope.common.lib.to.OrgUnit;
import org.apache.syncope.common.lib.to.ProvisioningReport;
import org.apache.syncope.common.lib.to.RealmTO;
import org.apache.syncope.common.lib.types.MatchingRule;
import org.apache.syncope.common.lib.types.OpEvent;
import org.apache.syncope.common.lib.types.ResourceOperation;
import org.apache.syncope.common.lib.types.UnmatchingRule;
import org.apache.syncope.core.persistence.api.entity.ExternalResource;
import org.apache.syncope.core.persistence.api.entity.Realm;
import org.apache.syncope.core.persistence.api.entity.task.PullTask;
import org.apache.syncope.core.provisioning.api.PropagationByResource;
import org.apache.syncope.core.provisioning.api.pushpull.IgnoreProvisionException;
import org.apache.syncope.core.provisioning.api.pushpull.InboundActions;
import org.identityconnectors.framework.common.objects.SyncDelta;
import org.identityconnectors.framework.common.objects.SyncDeltaType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import org.mockito.Answers;
import org.mockito.Mockito;
import org.mockito.stubbing.Answer;

/**
 * Unit tests for the supplied DefaultRealmPullResultHandler implementation.
 * Place in the same package as the production class to access protected methods.
 * Mockito inline mocking may be needed if the project's domain classes are final.
 */
class DefaultRealmPullResultHandlerLLMZS1Test {

    private static final OpEvent.Outcome OK = OpEvent.Outcome.SUCCESS;
    private static final OpEvent.Outcome FAIL = OpEvent.Outcome.FAILURE;

    /** Suppress external notification/audit side effects while observing end calls. */
    private static class Subject extends DefaultRealmPullResultHandler {
        final List<String> events = new ArrayList<>();
        final List<OpEvent.Outcome> outcomes = new ArrayList<>();
        final List<Optional<String>> endedKeys = new ArrayList<>();
        UnmatchingRule createdRule;
        RealmTO createdTO;
        OpEvent.Outcome createOutcome = OK;

        @Override
        protected void end(final Optional<String> key, final String event,
                           final OpEvent.Outcome outcome, final Object before,
                           final Object output, final SyncDelta delta) {
            endedKeys.add(key);
            events.add(event);
            outcomes.add(outcome);
        }

        @Override
        protected OpEvent.Outcome create(final RealmTO to, final SyncDelta delta,
                                         final UnmatchingRule rule, final ProvisioningReport report) {
            createdTO = to;
            createdRule = rule;
            return createOutcome;
        }
    }

    private Subject handler;
    private SyncDelta delta;
    private OrgUnit orgUnit;
    private Realm realm;
    private PullTask task;
    private ExternalResource resource;
    private InboundActions action;
    private List<ProvisioningReport> reports;
    private boolean dryRun;
    private boolean performCreate;
    private boolean performUpdate;
    private MatchingRule matchingRule;
    private UnmatchingRule unmatchingRule;
    private RealmTO before;
    private RealmTO updated;
    private RealmTO incoming;
    private List<ExternalResource> resources;
    private final AtomicInteger binderUpdates = new AtomicInteger();
    private final AtomicInteger propagationExecutions = new AtomicInteger();
    private final AtomicInteger realmSaves = new AtomicInteger();
    private RuntimeException updateFailure;
    private RuntimeException executionFailure;

    /** Locate inherited protected fields without depending on superclass implementation details. */
    private static Field field(final Class<?> type, final String name) {
        for (Class<?> current = type; current != null; current = current.getSuperclass()) {
            try {
                Field result = current.getDeclaredField(name);
                result.setAccessible(true);
                return result;
            } catch (NoSuchFieldException ignored) {
                // Continue with superclass.
            }
        }
        throw new AssertionError("Missing field: " + name);
    }

    private void inject(final String name, final Object value) {
        try {
            field(handler.getClass(), name).set(handler, value);
        } catch (IllegalAccessException e) {
            throw new AssertionError(e);
        }
    }

    @SuppressWarnings({ "rawtypes", "unchecked" })
    private Object dependency(final String name, final Answer<?> answer) {
        Class<?> type = field(handler.getClass(), name).getType();
        Object mock = Mockito.mock((Class) type, (Answer) answer);
        inject(name, mock);
        return mock;
    }

    private static Object defaultValue(final org.mockito.invocation.InvocationOnMock invocation) throws Throwable {
        return Answers.RETURNS_DEFAULTS.answer(invocation);
    }

    @BeforeEach
    void setUp() {
        handler = new Subject();
        reports = new ArrayList<>();
        dryRun = false;
        performCreate = true;
        performUpdate = true;
        matchingRule = MatchingRule.UPDATE;
        unmatchingRule = UnmatchingRule.PROVISION;
        updateFailure = null;
        executionFailure = null;
        binderUpdates.set(0);
        propagationExecutions.set(0);
        realmSaves.set(0);

        delta = mock(SyncDelta.class, RETURNS_DEEP_STUBS);
        when(delta.getDeltaType()).thenReturn(SyncDeltaType.UPDATE);
        when(delta.getUid().getUidValue()).thenReturn("remote-1");
        when(delta.getObject().getUid().getUidValue()).thenReturn("remote-1");
        orgUnit = mock(OrgUnit.class);
        realm = mock(Realm.class);
        when(realm.getKey()).thenReturn("realm-1");
        when(realm.getFullPath()).thenReturn("/parent/child");
        resources = new ArrayList<>();
        doReturn(resources).when(realm).getResources();
        resource = mock(ExternalResource.class);
        when(resource.getKey()).thenReturn("resource-1");
        resources.add(resource);
        task = mock(PullTask.class, invocation -> {
            switch (invocation.getMethod().getName()) {
                case "isPerformCreate": return performCreate;
                case "isPerformUpdate": return performUpdate;
                case "getMatchingRule": return matchingRule;
                case "getUnmatchingRule": return unmatchingRule;
                case "getResource": return resource;
                case "getDestinationRealm": return realm;
                default: return defaultValue(invocation);
            }
        });
        action = mock(InboundActions.class);
        when(action.preprocess(any(), same(delta))).thenReturn(delta);
        before = new RealmTO();
        before.setFullPath("/parent/child");
        updated = new RealmTO();
        updated.setFullPath("/parent/renamed");
        incoming = new RealmTO();
        incoming.setName("new-child");

        dependency("profile", invocation -> {
            switch (invocation.getMethod().getName()) {
                case "getTask": return task;
                case "getActions": return List.of(action);
                case "getResults": return reports;
                case "isDryRun": return dryRun;
                case "getConflictResolutionAction":
                    @SuppressWarnings({ "unchecked", "rawtypes" })
                    Object first = Enum.valueOf((Class) invocation.getMethod().getReturnType(), "FIRSTMATCH");
                    return first;
                default: return defaultValue(invocation);
            }
        });
        dependency("connObjectUtils", invocation ->
                "getRealmTO".equals(invocation.getMethod().getName()) ? incoming : defaultValue(invocation));
        dependency("binder", invocation -> {
            switch (invocation.getMethod().getName()) {
                case "getRealmTO": return binderUpdates.get() == 0 ? before : updated;
                case "update":
                    if (updateFailure != null) throw updateFailure;
                    binderUpdates.incrementAndGet();
                    return new PropagationByResource<String>();
                default: return defaultValue(invocation);
            }
        });
        dependency("realmDAO", invocation -> {
            if ("save".equals(invocation.getMethod().getName())) {
                realmSaves.incrementAndGet();
                return invocation.getArgument(0);
            }
            return defaultValue(invocation);
        });
        dependency("propagationManager", invocation -> {
            switch (invocation.getMethod().getName()) {
                case "prepareAttrs": return List.of();
                case "createTasks": return List.of();
                case "setAttributeDeltas": return List.of();
                default: return defaultValue(invocation);
            }
        });
        dependency("taskExecutor", invocation -> {
            if ("execute".equals(invocation.getMethod().getName())) {
                propagationExecutions.incrementAndGet();
                if (executionFailure != null) throw executionFailure;
            }
            return defaultValue(invocation);
        });
        dependency("securityProperties", invocation ->
                "getAdminUser".equals(invocation.getMethod().getName()) ? "admin" : defaultValue(invocation));
    }

    private ProvisioningReport onlyReport() {
        assertEquals(1, reports.size());
        return reports.get(0);
    }

    @Test
    void provisionDisabledEndsSuccessfullyWithoutCreatingReport() throws Exception {
        performCreate = false;
        assertEquals(OK, handler.provision(delta, orgUnit));
        assertNull(handler.createdTO);
        assertTrue(reports.isEmpty());
        assertEquals(List.of(UnmatchingRule.toOp(UnmatchingRule.PROVISION)), handler.events);
        assertEquals(List.of(Optional.empty()), handler.endedKeys);
        verify(action, never()).beforeProvision(any(), any(SyncDelta.class), any(RealmTO.class));
    }

    @Test
    void provisionDryRunComputesPathButSkipsCallbacksAndCreation() throws Exception {
        dryRun = true;
        assertEquals(OK, handler.provision(delta, orgUnit));
        assertEquals("/parent/child/new-child", incoming.getFullPath());
        assertNull(handler.createdTO);
        assertTrue(reports.isEmpty());
        assertEquals(List.of(UnmatchingRule.toOp(UnmatchingRule.PROVISION)), handler.events);
        verify(action, never()).beforeProvision(any(), any(SyncDelta.class), any(RealmTO.class));
    }

    @Test
    void provisionCreatesWithDefaultParentAndDoesNotAssignResource() throws Exception {
        assertEquals(OK, handler.provision(delta, orgUnit));
        assertSame(incoming, handler.createdTO);
        assertEquals(UnmatchingRule.PROVISION, handler.createdRule);
        assertEquals("/parent/child", incoming.getParent());
        assertEquals("/parent/child/new-child", incoming.getFullPath());
        assertTrue(incoming.getResources().isEmpty(), "PROVISION must not implicitly ASSIGN the resource");
        assertEquals(ResourceOperation.CREATE, onlyReport().getOperation());
        assertEquals(ProvisioningReport.Status.SUCCESS, onlyReport().getStatus());
        verify(action).beforeProvision(any(), same(delta), same(incoming));
    }

    @Test
    void provisionPreservesExplicitFullPathAndPropagatesCreateOutcome() throws Exception {
        incoming.setFullPath("/explicit/path");
        handler.createOutcome = FAIL;
        assertEquals(FAIL, handler.provision(delta, orgUnit));
        assertEquals("/explicit/path", incoming.getFullPath());
        assertEquals("/explicit/path", onlyReport().getName());
    }

    @Test
    void provisionUsesExplicitParentWhenPathIsMissing() throws Exception {
        incoming.setParent("/other");
        assertEquals(OK, handler.provision(delta, orgUnit));
        assertEquals("/other/new-child", incoming.getFullPath());
    }

    @Test
    void updateDisabledEndsWithoutSideEffects() throws Exception {
        performUpdate = false;
        assertEquals(OK, handler.update(delta, realm, false));
        assertTrue(reports.isEmpty());
        assertEquals(List.of(MatchingRule.toOp(MatchingRule.UPDATE)), handler.events);
        assertEquals(List.of(Optional.empty()), handler.endedKeys);
        assertEquals(0, binderUpdates.get());
    }

    @Test
    void updateDryRunRecordsSuccessfulUpdateWithoutPersistence() throws Exception {
        dryRun = true;
        assertEquals(OK, handler.update(delta, realm, false));
        assertEquals(ResourceOperation.UPDATE, onlyReport().getOperation());
        assertEquals("realm-1", onlyReport().getKey());
        assertEquals("/parent/child", onlyReport().getName());
        assertTrue(handler.events.isEmpty());
        assertEquals(0, realmSaves.get());
        verify(action, never()).beforeUpdate(any(), any(SyncDelta.class), any(RealmTO.class), any());
    }

    @Test
    void updateSuccessRunsCallbacksPersistsPropagatesAndReportsUpdatedName() throws Exception {
        assertEquals(OK, handler.update(delta, realm, false));
        verify(action).beforeUpdate(any(), same(delta), same(before), isNull());
        verify(action).after(any(), same(delta), same(updated), same(onlyReport()));
        assertEquals(1, binderUpdates.get());
        assertEquals(1, realmSaves.get());
        assertEquals(1, propagationExecutions.get());
        assertEquals("/parent/renamed", onlyReport().getName());
        assertEquals(ProvisioningReport.Status.SUCCESS, onlyReport().getStatus());
        assertEquals(List.of(OK), handler.outcomes);
        assertEquals(List.of(Optional.of("realm-1")), handler.endedKeys);
    }

    @Test
    void updateInLinkSkipsBeforeUpdateButStillUpdates() throws Exception {
        assertEquals(OK, handler.update(delta, realm, true));
        verify(action, never()).beforeUpdate(any(), any(SyncDelta.class), any(RealmTO.class), any());
        verify(action).after(any(), same(delta), same(updated), any());
        assertEquals(1, binderUpdates.get());
    }

    @Test
    void updateUnexpectedFailureMarksReportAndEndsFailure() throws Exception {
        updateFailure = new IllegalStateException("binder broke");
        assertEquals(FAIL, handler.update(delta, realm, false));
        assertEquals(ProvisioningReport.Status.FAILURE, onlyReport().getStatus());
        assertTrue(onlyReport().getMessage().contains("binder broke"));
        assertEquals(List.of(FAIL), handler.outcomes);
        assertEquals(0, realmSaves.get());
        verify(action, never()).after(any(), any(SyncDelta.class), any(RealmTO.class), any(ProvisioningReport.class));
    }

    @Test
    void updateActionCanRequestIgnoreOnFailure() throws Exception {
        updateFailure = new IllegalStateException("binder broke");
        IgnoreProvisionException ignore = new IgnoreProvisionException("ignore");
        when(action.onError(any(), same(delta), any())).thenReturn(ignore);
        assertSame(ignore, assertThrows(IgnoreProvisionException.class,
                () -> handler.update(delta, realm, false)));
        assertTrue(reports.isEmpty());
        assertTrue(handler.events.isEmpty());
    }

    @Test
    void deprovisionDisabledUsesAppropriateEventForBothModes() throws Exception {
        performUpdate = false;
        assertEquals(OK, handler.deprovision(delta, realm, false));
        assertEquals(OK, handler.deprovision(delta, realm, true));
        assertEquals(List.of(MatchingRule.toOp(MatchingRule.DEPROVISION),
                MatchingRule.toOp(MatchingRule.UNASSIGN)), handler.events);
        assertTrue(reports.isEmpty());
        assertEquals(0, propagationExecutions.get());
    }

    @Test
    void deprovisionDryRunRecordsDeleteWithoutCallbacksOrPropagation() throws Exception {
        dryRun = true;
        assertEquals(OK, handler.deprovision(delta, realm, true));
        assertEquals(ResourceOperation.DELETE, onlyReport().getOperation());
        assertEquals(ProvisioningReport.Status.SUCCESS, onlyReport().getStatus());
        assertTrue(handler.events.isEmpty());
        assertEquals(0, propagationExecutions.get());
        assertEquals(0, realmSaves.get());
        assertTrue(resources.contains(resource));
    }

    @Test
    void deprovisionPropagatesDeleteWithoutUnlinking() throws Exception {
        assertEquals(OK, handler.deprovision(delta, realm, false));
        verify(action).beforeDeprovision(any(), same(delta), same(before));
        verify(action, never()).beforeUnassign(any(), any(SyncDelta.class), any(RealmTO.class));
        verify(action).after(any(), same(delta), same(before), same(onlyReport()));
        assertTrue(resources.contains(resource));
        assertEquals(0, realmSaves.get());
        assertEquals(1, propagationExecutions.get());
        assertEquals(ResourceOperation.DELETE, onlyReport().getOperation());
        assertEquals(List.of(MatchingRule.toOp(MatchingRule.DEPROVISION)), handler.events);
    }

    @Test
    void unassignPropagatesDeleteThenUnlinksAndSavesRealm() throws Exception {
        assertEquals(OK, handler.deprovision(delta, realm, true));
        verify(action).beforeUnassign(any(), same(delta), same(before));
        verify(action, never()).beforeDeprovision(any(), any(SyncDelta.class), any(RealmTO.class));
        assertFalse(resources.contains(resource));
        assertEquals(1, realmSaves.get());
        assertEquals(1, propagationExecutions.get());
        assertEquals(List.of(MatchingRule.toOp(MatchingRule.UNASSIGN)), handler.events);
        assertEquals(ProvisioningReport.Status.SUCCESS, onlyReport().getStatus());
    }

    @Test
    void deprovisionFailureDoesNotUnlinkAndMarksReport() throws Exception {
        executionFailure = new IllegalArgumentException("executor failed");
        assertEquals(FAIL, handler.deprovision(delta, realm, true));
        assertTrue(resources.contains(resource));
        assertEquals(0, realmSaves.get());
        assertEquals(ProvisioningReport.Status.FAILURE, onlyReport().getStatus());
        assertTrue(onlyReport().getMessage().contains("executor failed"));
        assertEquals(List.of(FAIL), handler.outcomes);
        verify(action, never()).after(any(), any(SyncDelta.class), any(RealmTO.class), any(ProvisioningReport.class));
    }

    @Test
    void deprovisionActionCanRequestIgnoreOnFailure() throws Exception {
        executionFailure = new IllegalArgumentException("executor failed");
        IgnoreProvisionException ignore = new IgnoreProvisionException("skip");
        when(action.onError(any(), same(delta), any())).thenReturn(ignore);
        assertSame(ignore, assertThrows(IgnoreProvisionException.class,
                () -> handler.deprovision(delta, realm, false)));
        assertTrue(reports.isEmpty());
        assertTrue(handler.events.isEmpty());
    }

    @Test
    void doHandleNoMatchesReturnsSuccessWithoutInvokingUnmatchingRule() throws Exception {
        // Characterization/regression: the early return makes the unmatching-rule switch unreachable.
        Object matcher = dependency("inboundMatcher", invocation ->
                "match".equals(invocation.getMethod().getName()) ? List.of() : defaultValue(invocation));
        unmatchingRule = UnmatchingRule.PROVISION;
        assertEquals(OK, handler.doHandle(delta, orgUnit));
        assertNull(handler.createdTO);
        assertTrue(reports.isEmpty());
        verify(action).preprocess(any(), same(delta));
        verifyNoMoreInteractions(action);
    }

    @ParameterizedTest
    @EnumSource(value = SyncDeltaType.class, names = { "CREATE", "UPDATE", "CREATE_OR_UPDATE" })
    void doHandleRoutesMatchedDeltasToUpdate(final SyncDeltaType type) throws Exception {
        when(delta.getDeltaType()).thenReturn(type);
        dependency("inboundMatcher", invocation ->
                "match".equals(invocation.getMethod().getName()) ? List.of(realm) : defaultValue(invocation));
        // Spy permits dispatch verification without exercising the update internals here.
        Subject spy = spy(handler);
        doReturn(FAIL).when(spy).update(same(delta), same(realm), eq(false));
        assertEquals(FAIL, spy.doHandle(delta, orgUnit));
        verify(spy).update(same(delta), same(realm), eq(false));
    }

    @Test
    void doHandleRoutesMatchedDeprovisionAndUnassign() throws Exception {
        dependency("inboundMatcher", invocation ->
                "match".equals(invocation.getMethod().getName()) ? List.of(realm) : defaultValue(invocation));
        Subject spy = spy(handler);
        doReturn(FAIL).when(spy).deprovision(same(delta), same(realm), anyBoolean());
        matchingRule = MatchingRule.DEPROVISION;
        assertEquals(FAIL, spy.doHandle(delta, orgUnit));
        verify(spy).deprovision(delta, realm, false);
        matchingRule = MatchingRule.UNASSIGN;
        assertEquals(FAIL, spy.doHandle(delta, orgUnit));
        verify(spy).deprovision(delta, realm, true);
    }

    @Test
    void doHandleRoutesLinkUnlinkAndIgnore() throws Exception {
        dependency("inboundMatcher", invocation ->
                "match".equals(invocation.getMethod().getName()) ? List.of(realm) : defaultValue(invocation));
        Subject spy = spy(handler);
        doReturn(FAIL).when(spy).link(same(delta), same(realm), anyBoolean());
        matchingRule = MatchingRule.LINK;
        assertEquals(FAIL, spy.doHandle(delta, orgUnit));
        verify(spy).link(delta, realm, false);
        matchingRule = MatchingRule.UNLINK;
        assertEquals(FAIL, spy.doHandle(delta, orgUnit));
        verify(spy).link(delta, realm, true);
        matchingRule = MatchingRule.IGNORE;
        assertEquals(OK, spy.doHandle(delta, orgUnit));
        assertEquals(ResourceOperation.NONE, onlyReport().getOperation());
    }

    @Test
    void doHandleRoutesDeleteToDeleteMethod() throws Exception {
        when(delta.getDeltaType()).thenReturn(SyncDeltaType.DELETE);
        dependency("inboundMatcher", invocation ->
                "match".equals(invocation.getMethod().getName()) ? List.of(realm) : defaultValue(invocation));
        Subject spy = spy(handler);
        doReturn(FAIL).when(spy).delete(same(delta), same(realm));
        assertEquals(FAIL, spy.doHandle(delta, orgUnit));
        verify(spy).delete(delta, realm);
    }

    @Test
    void doHandleUsesPreprocessedDeltaForMatchingAndDispatch() throws Exception {
        SyncDelta transformed = mock(SyncDelta.class, RETURNS_DEEP_STUBS);
        when(transformed.getUid().getUidValue()).thenReturn("transformed");
        when(transformed.getDeltaType()).thenReturn(SyncDeltaType.UPDATE);
        when(action.preprocess(any(), same(delta))).thenReturn(transformed);
        dependency("inboundMatcher", invocation -> {
            if ("match".equals(invocation.getMethod().getName())) {
                assertSame(transformed, invocation.getArgument(0));
                return List.of(realm);
            }
            return defaultValue(invocation);
        });
        Subject spy = spy(handler);
        doReturn(OK).when(spy).update(same(transformed), same(realm), eq(false));
        assertEquals(OK, spy.doHandle(delta, orgUnit));
        verify(spy).update(transformed, realm, false);
    }

    @Test
    void doHandleMultipleMatchesDefaultToFirst() throws Exception {
        Realm second = mock(Realm.class);
        dependency("inboundMatcher", invocation ->
                "match".equals(invocation.getMethod().getName())
                        ? List.of(realm, second) : defaultValue(invocation));
        Subject spy = spy(handler);
        doReturn(OK).when(spy).update(same(delta), same(realm), eq(false));
        assertEquals(OK, spy.doHandle(delta, orgUnit));
        verify(spy).update(delta, realm, false);
        verify(spy, never()).update(same(delta), same(second), anyBoolean());
    }
}
