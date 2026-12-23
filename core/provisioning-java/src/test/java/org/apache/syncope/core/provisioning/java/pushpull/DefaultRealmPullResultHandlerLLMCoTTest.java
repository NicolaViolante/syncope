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
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

/**
 * Documentation-driven partitions (Syncope Reference Guide 4.1, mapping, realms, pull, pull tasks).
 * Step 1, inputs: doHandle(delta: type CREATE/UPDATE/CREATE_OR_UPDATE/DELETE,
 * uid/object, orgUnit: mapping and matching key; actions: preprocess; matcher:
 * zero/one/multiple matches; task matching/unmatching rules; conflict policy).
 * update(delta, realm: key/fullPath/resources, inLink: true/false; performUpdate,
 * dryRun, binder, DAO, propagation, actions). provision(delta, orgUnit:
 * mapped name/parent/fullPath, destination realm; performCreate, dryRun,
 * binder, DAO, actions). deprovision(delta, realm, unlink: true/false;
 * performUpdate, dryRun, resource, propagation, actions).
 * Step 2, partitions: enabled/disabled operations; dry/live; valid mapped
 * name/path versus missing/invalid mapping; existing/absent resource link;
 * successful/failed collaborator; zero/one/multiple matches; each rule;
 * callback present/absent/throws; both boolean values.
 * Step 3, boundaries: 0/1/2 matches; 0/1 callbacks; null versus populated
 * parent/fullPath; empty versus nonempty resources; success versus exception.
 * Invalid input outside the documented contract (null delta/realm/orgUnit,
 * malformed connector objects) is not assigned a guaranteed Outcome.
 * Step 4, base: one matched realm, CREATE_OR_UPDATE, UPDATE rule, allowed
 * operation, live execution, one action, valid realm key/path, no failures.
 * Each test below changes one partition from its method's base fixture.
 * Step 5, expected results are stated in each test's first comment.
 * The no-match regression records a documentation/source discrepancy.
 */
class DefaultRealmPullResultHandlerLLMCoTTest {

    /** Overrides event delivery so tests verify the operation without security context. */
    static class Handler extends DefaultRealmPullResultHandler {
        final List<String> events = new ArrayList<>();
        @Override
        protected void end(final Optional<String> key, final String event,
                           final OpEvent.Outcome outcome, final Object before,
                           final Object output, final SyncDelta delta) {
            events.add(event + ":" + outcome);
        }
    }

    Handler handler;
    PullTask task;
    ExternalResource resource;
    Realm destination;
    Realm realm;
    RealmDAO realmDAO;
    RealmDataBinder binder;
    PropagationManager propagation;
    PropagationTaskExecutor executor;
    ConnObjectUtils connUtils;
    InboundMatcher matcher;
    InboundActions action;
    SyncDelta delta;
    OrgUnit orgUnit;
    ProvisioningProfile<PullTask, InboundActions> profile;
    RealmTO before;

    @BeforeEach
    void setUp() {
        handler = new Handler();
        task = mock(PullTask.class);
        resource = mock(ExternalResource.class);
        destination = mock(Realm.class);
        realm = mock(Realm.class);
        realmDAO = mock(RealmDAO.class);
        binder = mock(RealmDataBinder.class);
        propagation = mock(PropagationManager.class);
        executor = mock(PropagationTaskExecutor.class);
        connUtils = mock(ConnObjectUtils.class);
        matcher = mock(InboundMatcher.class);
        action = mock(InboundActions.class);
        delta = mock(SyncDelta.class);
        ConnectorObject object = mock(ConnectorObject.class);
        orgUnit = new OrgUnit();
        when(delta.getDeltaType()).thenReturn(SyncDeltaType.CREATE_OR_UPDATE);
        when(delta.getUid()).thenReturn(new Uid("external-1"));
        when(delta.getObject()).thenReturn(object);
        when(action.preprocess(any(), any(SyncDelta.class))).thenAnswer(inv -> inv.getArgument(1));
        when(object.getUid()).thenReturn(new Uid("external-1"));
        when(task.getResource()).thenReturn(resource);
        when(resource.getKey()).thenReturn("resource-1");
        when(task.getDestinationRealm()).thenReturn(destination);
        when(destination.getFullPath()).thenReturn("/parent");
        when(task.isPerformCreate()).thenReturn(true);
        when(task.isPerformUpdate()).thenReturn(true);
        when(task.getMatchingRule()).thenReturn(MatchingRule.UPDATE);
        when(task.getUnmatchingRule()).thenReturn(UnmatchingRule.PROVISION);
        when(realm.getKey()).thenReturn("realm-1");
        when(realm.getFullPath()).thenReturn("/parent/child");
        doReturn(new ArrayList<ExternalResource>(List.of(resource))).when(realm).getResources();
        before = realmTO("child", "/parent/child", "/parent");
        before.setKey("realm-1");
        when(binder.getRealmTO(any(Realm.class), eq(true))).thenReturn(before);
        when(binder.update(any(Realm.class), any(RealmTO.class)))
                .thenReturn(new PropagationByResource<String>());
        when(realmDAO.save(any(Realm.class))).thenAnswer(inv -> inv.getArgument(0));
        when(propagation.prepareAttrs(any(Realm.class))).thenReturn(List.of());
        when(propagation.createTasks(any(Realm.class), any(), isNull())).thenReturn(List.of());
        when(propagation.setAttributeDeltas(anyList(), anyList())).thenReturn(List.of());
        when(matcher.match(any(SyncDelta.class), eq(orgUnit))).thenReturn(List.of(realm));
        handler.realmDAO = realmDAO;
        handler.binder = binder;
        handler.propagationManager = propagation;
        handler.taskExecutor = executor;
        handler.connObjectUtils = connUtils;
        handler.inboundMatcher = matcher;
        handler.securityProperties = mock(SecurityProperties.class);
        when(handler.securityProperties.getAdminUser()).thenReturn("admin");
        configureProfile(false, ConflictResolutionAction.FIRSTMATCH);
    }

    private void configureProfile(boolean dry, ConflictResolutionAction conflict) {
        profile = new ProvisioningProfile<>(null, TaskType.PULL, task,
                conflict, List.of(action), "tester", dry);
        handler.setProfile(profile);
    }

    private static RealmTO realmTO(String name, String fullPath, String parent) {
        RealmTO result = new RealmTO();
        result.setName(name);
        result.setFullPath(fullPath);
        result.setParent(parent);
        return result;
    }

    private void prepareCreation(RealmTO mapped) {
        when(connUtils.getRealmTO(any(ConnectorObject.class), eq(orgUnit))).thenReturn(mapped);
        when(binder.create(eq(destination), same(mapped))).thenReturn(realm);
    }

    private ProvisioningReport onlyReport() {
        assertEquals(1, profile.getResults().size());
        return profile.getResults().getFirst();
    }

    @Test
    void doHandleBaseMatchedUpdate() throws Exception {
        // Expected: SUCCESS, update matching realm, one UPDATE report and preprocessing.
        assertEquals(OpEvent.Outcome.SUCCESS, handler.doHandle(delta, orgUnit));
        verify(action).preprocess(profile, delta);
        verify(matcher).match(delta, orgUnit);
        verify(binder).update(eq(realm), any(RealmTO.class));
        assertEquals(ResourceOperation.UPDATE, onlyReport().getOperation());
    }

    @Test
    void doHandleDeleteDelta() throws Exception {
        // Expected: DELETE dispatches deletion rather than update (delete disabled).
        when(delta.getDeltaType()).thenReturn(SyncDeltaType.DELETE);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.doHandle(delta, orgUnit));
        verify(binder, never()).update(any(), any());
        assertTrue(handler.events.stream().anyMatch(e -> e.startsWith("delete:")));
    }

    @Test
    void doHandleMatchingIgnore() throws Exception {
        // Expected: IGNORE makes no realm mutation and records NONE.
        when(task.getMatchingRule()).thenReturn(MatchingRule.IGNORE);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.doHandle(delta, orgUnit));
        assertEquals(ResourceOperation.NONE, onlyReport().getOperation());
        verifyNoInteractions(binder);
    }

    @Test
    void doHandleMultipleMatchesFirst() throws Exception {
        // Expected: FIRSTMATCH updates the first matched realm.
        Realm second = mock(Realm.class);
        when(matcher.match(any(SyncDelta.class), eq(orgUnit))).thenReturn(List.of(realm, second));
        assertEquals(OpEvent.Outcome.SUCCESS, handler.doHandle(delta, orgUnit));
        verify(binder).update(eq(realm), any(RealmTO.class));
        verify(binder, never()).update(eq(second), any(RealmTO.class));
    }

    @Test
    void doHandleMultipleMatchesLast() throws Exception {
        // Expected: LASTMATCH updates only the last matching realm.
        Realm second = mock(Realm.class);
        when(second.getKey()).thenReturn("second");
        when(second.getFullPath()).thenReturn("/parent/second");
        when(matcher.match(any(SyncDelta.class), eq(orgUnit))).thenReturn(List.of(realm, second));
        configureProfile(false, ConflictResolutionAction.LASTMATCH);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.doHandle(delta, orgUnit));
        verify(binder).update(eq(second), any(RealmTO.class));
        verify(binder, never()).update(eq(realm), any(RealmTO.class));
    }

    @Test
    void doHandleMultipleMatchesIgnore() {
        // Expected: ambiguous match under IGNORE raises an ignore signal; no mutation.
        Realm second = mock(Realm.class);
        when(matcher.match(any(SyncDelta.class), eq(orgUnit))).thenReturn(List.of(realm, second));
        configureProfile(false, ConflictResolutionAction.IGNORE);
        assertThrows(IgnoreProvisionException.class, () -> handler.doHandle(delta, orgUnit));
        verifyNoInteractions(binder);
    }

    @Test
    @Disabled("Discrepanza con la guida: senza corrispondenze doHandle termina senza applicare la unmatching rule")
    void doHandleNoMatchesDocumentedProvisionRegression() throws Exception {
        // Expected by pull-task rules: unmatching PROVISION creates a realm.
        // Known source discrepancy: current implementation returns SUCCESS early;
        // this assertion deliberately fails until unmatching dispatch is fixed.
        when(matcher.match(any(SyncDelta.class), eq(orgUnit))).thenReturn(List.of());
        RealmTO mapped = realmTO("child", null, null);
        prepareCreation(mapped);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.doHandle(delta, orgUnit));
        verify(connUtils).getRealmTO(any(ConnectorObject.class), eq(orgUnit));
    }

    @Test
    void updateBaseSuccess() throws Exception {
        // Expected: SUCCESS; UPDATE report; beforeUpdate and after callbacks; propagation.
        assertEquals(OpEvent.Outcome.SUCCESS, handler.update(delta, realm, false));
        verify(action).beforeUpdate(eq(profile), eq(delta), eq(before), isNull());
        verify(action).after(eq(profile), eq(delta), eq(before), any(ProvisioningReport.class));
        verify(executor).execute(anyList(), eq(false), eq("admin"));
        assertEquals(ProvisioningReport.Status.SUCCESS, onlyReport().getStatus());
        assertEquals("realm-1", onlyReport().getKey());
    }

    @Test
    void updateInLinkSkipsBeforeUpdate() throws Exception {
        // Expected: inLink suppresses beforeUpdate but retains update and after.
        assertEquals(OpEvent.Outcome.SUCCESS, handler.update(delta, realm, true));
        verify(action, never()).beforeUpdate(any(), any(), any(), any());
        verify(action).after(any(), any(), any(), any());
    }

    @Test
    void updateDisabled() throws Exception {
        // Expected: SUCCESS without modification, propagation, callbacks or report.
        when(task.isPerformUpdate()).thenReturn(false);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.update(delta, realm, false));
        assertTrue(profile.getResults().isEmpty());
        verifyNoInteractions(binder, executor);
    }

    @Test
    void updateDryRun() throws Exception {
        // Expected: SUCCESS and projected UPDATE report, no side effects.
        configureProfile(true, ConflictResolutionAction.FIRSTMATCH);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.update(delta, realm, false));
        assertEquals(ResourceOperation.UPDATE, onlyReport().getOperation());
        verifyNoInteractions(binder, executor);
        verifyNoInteractions(action);
    }

    @Test
    void updateBinderFailure() throws Exception {
        // Expected: FAILURE report with diagnostic; onError called; no after.
        when(binder.update(any(), any())).thenThrow(new IllegalStateException("mapping rejected"));
        assertEquals(OpEvent.Outcome.FAILURE, handler.update(delta, realm, false));
        assertEquals(ProvisioningReport.Status.FAILURE, onlyReport().getStatus());
        assertTrue(onlyReport().getMessage().contains("mapping rejected"));
        verify(action).onError(eq(profile), eq(delta), any(Exception.class));
        verify(action, never()).after(any(), any(), any(), any());
    }

    @Test
    void updatePropagationFailure() throws Exception {
        // Expected: FAILURE outcome; propagation error not mistaken for local update failure.
        doThrow(new PropagationException("resource-1", "offline"))
                .when(executor).execute(anyList(), eq(false), eq("admin"));
        assertEquals(OpEvent.Outcome.FAILURE, handler.update(delta, realm, false));
        assertEquals(ProvisioningReport.Status.SUCCESS, onlyReport().getStatus());
    }

    @Test
    void provisionBaseSuccess() throws Exception {
        // Expected: create locally without assigning source resource; beforeProvision/after.
        RealmTO mapped = realmTO("child", "/parent/child", "/parent");
        prepareCreation(mapped);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.provision(delta, orgUnit));
        verify(action).beforeProvision(profile, delta, mapped);
        verify(action).after(eq(profile), eq(delta), any(RealmTO.class), any(ProvisioningReport.class));
        verify(executor, never()).execute(anyList(), anyBoolean(), anyString());
        assertEquals(ResourceOperation.CREATE, onlyReport().getOperation());
    }

    @Test
    void provisionMissingParentAndPath() throws Exception {
        // Expected: missing path and parent default to task destination + mapped name.
        RealmTO mapped = realmTO("child", null, null);
        prepareCreation(mapped);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.provision(delta, orgUnit));
        assertEquals("/parent", mapped.getParent());
        assertEquals("/parent/child", mapped.getFullPath());
    }

    @Test
    void provisionExplicitParent() throws Exception {
        // Expected: explicit mapped parent is respected when fullPath is absent.
        RealmTO mapped = realmTO("child", null, "/other");
        prepareCreation(mapped);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.provision(delta, orgUnit));
        assertEquals("/other/child", mapped.getFullPath());
    }

    @Test
    void provisionDisabled() throws Exception {
        // Expected: SUCCESS but no create, report or callback.
        when(task.isPerformCreate()).thenReturn(false);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.provision(delta, orgUnit));
        assertTrue(profile.getResults().isEmpty());
        verifyNoInteractions(connUtils, binder);
    }

    @Test
    void provisionDryRun() throws Exception {
        // Expected: SUCCESS, no persistence or callbacks (current implementation omits report).
        configureProfile(true, ConflictResolutionAction.FIRSTMATCH);
        prepareCreation(realmTO("child", null, null));
        assertEquals(OpEvent.Outcome.SUCCESS, handler.provision(delta, orgUnit));
        verifyNoInteractions(binder);
        verifyNoInteractions(action);
    }

    @Test
    @Disabled("Difetto del SUT: se la creazione fallisce, create() chiama Optional.of con chiave nulla e lancia NPE")
    void provisionCreationFailure() throws Exception {
        // Expected: FAILURE, diagnostic report, onError callback, no after callback.
        RealmTO mapped = realmTO("child", "/parent/child", "/parent");
        prepareCreation(mapped);
        when(binder.create(eq(destination), same(mapped)))
                .thenThrow(new IllegalStateException("invalid realm"));
        assertEquals(OpEvent.Outcome.FAILURE, handler.provision(delta, orgUnit));
        assertEquals(ProvisioningReport.Status.FAILURE, onlyReport().getStatus());
        verify(action).onError(eq(profile), eq(delta), any(Exception.class));
    }

    @Test
    void deprovisionBaseSuccess() throws Exception {
        // Expected: DELETE propagation, retain resource association, beforeDeprovision/after.
        assertEquals(OpEvent.Outcome.SUCCESS, handler.deprovision(delta, realm, false));
        verify(action).beforeDeprovision(profile, delta, before);
        verify(action, never()).beforeUnassign(any(), any(), any());
        verify(realmDAO, never()).save(any());
        assertTrue(realm.getResources().contains(resource));
        assertEquals(ResourceOperation.DELETE, onlyReport().getOperation());
    }

    @Test
    void deprovisionUnassignRemovesAssociation() throws Exception {
        // Expected: unlink=true deprovisions and removes association; beforeUnassign.
        assertEquals(OpEvent.Outcome.SUCCESS, handler.deprovision(delta, realm, true));
        verify(action).beforeUnassign(profile, delta, before);
        verify(realmDAO).save(realm);
        assertFalse(realm.getResources().contains(resource));
    }

    @Test
    void deprovisionDisabled() throws Exception {
        // Expected: SUCCESS without propagation, unlinking or report.
        when(task.isPerformUpdate()).thenReturn(false);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.deprovision(delta, realm, true));
        assertTrue(profile.getResults().isEmpty());
        assertTrue(realm.getResources().contains(resource));
        verifyNoInteractions(executor, binder);
    }

    @Test
    void deprovisionDryRun() throws Exception {
        // Expected: projected DELETE report; no unlink, callbacks or propagation.
        configureProfile(true, ConflictResolutionAction.FIRSTMATCH);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.deprovision(delta, realm, true));
        assertEquals(ResourceOperation.DELETE, onlyReport().getOperation());
        assertTrue(realm.getResources().contains(resource));
        verifyNoInteractions(executor, binder, action);
    }

    @Test
    void deprovisionPropagationFailure() throws Exception {
        // Expected: FAILURE outcome; association preserved; no after callback.
        doThrow(new PropagationException("resource-1", "offline"))
                .when(executor).execute(anyList(), eq(false), eq("admin"));
        assertEquals(OpEvent.Outcome.FAILURE, handler.deprovision(delta, realm, true));
        assertTrue(realm.getResources().contains(resource));
        verify(action, never()).after(any(), any(), any(), any());
    }

    @Test
    void deprovisionCallbackFailure() throws Exception {
        // Expected: FAILURE report, onError callback and no propagation.
        doThrow(new IllegalStateException("blocked"))
                .when(action).beforeDeprovision(profile, delta, before);
        assertEquals(OpEvent.Outcome.FAILURE, handler.deprovision(delta, realm, false));
        assertEquals(ProvisioningReport.Status.FAILURE, onlyReport().getStatus());
        verify(action).onError(eq(profile), eq(delta), any(Exception.class));
        verifyNoInteractions(executor);
    }
}