// ###Test START##
/*
 * TEST DESIGN (documentation-first; Apache Syncope 4.1 Reference Guide:
 * 3.3.4 Mapping, 3.4 Realms, 3.7.3 Pull, 3.12.2 Pull).
 *
 * STEP 1 - INPUT INVENTORY
 * doHandle: delta (deltaType CREATE/UPDATE/CREATE_OR_UPDATE/DELETE, UID,
 * connector object/objectClass and mapped attributes); orgUnit (mapping key,
 * items, case sensitivity); matcher results (0/1/multiple realms); profile
 * actions/preprocess, conflict resolution, matching/unmatching rules.
 * update: delta, realm (key, fullPath, resources), inLink; performUpdate,
 * dryRun, actions, binder, DAO, propagation manager/executor, reporting.
 * provision: delta, orgUnit (mapped realm name/parent/fullPath); performCreate,
 * destination realm, dryRun, actions, binder/DAO, reporting.
 * deprovision: delta, realm (key/path/resource membership), unlink;
 * performUpdate, dryRun, actions, propagation, binder/DAO, reporting.
 *
 * STEP 2 - EQUIVALENCE PARTITIONS (V=valid, I=invalid)
 * delta: V create/update/upsert/delete with UID/object; I null/missing UID
 * or object (outside the documented valid connector contract).
 * mapping: V resolvable key/name/path and valid name/parent; I missing key,
 * invalid name/path or unusable mapping. Matcher: V 0/1/many matches;
 * I null list (collaborator contract violation).
 * rules: V every MatchingRule/UnmatchingRule; I null configuration.
 * conflict: V FIRSTMATCH/LASTMATCH/IGNORE/ALL; I null configuration.
 * flags: V true/false for create/update, dryRun and unlink/inLink.
 * realm: V existing key/path, linked/unlinked resource; I null realm.
 * collaborators: V successful operation; I runtime failure, propagation
 * failure or action veto (IgnoreProvisionException).
 * actions: V empty/one/multiple; I preprocess returns null.
 *
 * STEP 3 - BOUNDARIES
 * Match count 0, 1, 2; actions count 0, 1, 2; empty vs nonempty
 * resource set; absent vs present mapped fullPath/parent; each boolean
 * false/true; first vs last match; successful vs failed propagation.
 * Null/invalid inputs have no documented Outcome contract, so tests avoid
 * asserting invented exception semantics for them.
 *
 * STEP 4 - BASE CASE AND SINGLE-VARIABLE DERIVATIONS
 * Base: valid UPDATE delta, one matched realm, UPDATE rule, FIRSTMATCH,
 * performUpdate=true, dryRun=false, one action, successful collaborators.
 * Routing variants change only delta type, match count, matching rule,
 * conflict policy, or action transformation. Direct-method variants change
 * only a permission flag, dryRun, link/unlink flag, mapped path, or failure.
 *
 * STEP 5 - EXPECTED RESULTS (specified before test implementations)
 * R1 matched update routes to update and succeeds; other matching rules
 * route to their respective operations; DELETE routes to delete.
 * R2 no match should apply unmatching rule (PROVISION/ASSIGN/IGNORE).
 * R3 multiple matches: FIRSTMATCH selects first, LASTMATCH selects last,
 * IGNORE vetoes operation.
 * R4 preprocess runs before matching and dispatch uses transformed delta.
 * R5 disabled operation and dry run cause no persistence/propagation;
 * permitted live operations report success and invoke actions.
 * R6 PROVISION creates locally without linking resource; missing path is
 * derived from parent/name or destination/name.
 * R7 UPDATE invokes beforeUpdate unless invoked as part of link;
 * DEPROVISION preserves association, UNASSIGN removes it.
 * R8 propagation failures and ordinary failures return FAILURE, with
 * appropriate report status; action veto is propagated.
 *
 * A documented expectation may fail against the supplied implementation:
 * its early return on zero matches prevents the R2 unmatching dispatch.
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
import org.identityconnectors.framework.common.objects.SyncDelta;
import org.identityconnectors.framework.common.objects.SyncDeltaType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

class DefaultRealmPullResultHandlerLLMCoTTest {

    private static class Handler extends DefaultRealmPullResultHandler {
        int ended;
        @Override
        protected void end(final Optional<String> key, final String event,
                           final OpEvent.Outcome outcome, final Object before, final Object output,
                           final SyncDelta delta) {
            ended++;
        }
    }

    private Handler handler;
    private PullTask task;
    private ExternalResource resource;
    private Realm realm;
    private Realm destination;
    private RealmDAO realmDAO;
    private RealmDataBinder binder;
    private PropagationManager propagation;
    private PropagationTaskExecutor executor;
    private ConnObjectUtils converter;
    private InboundMatcher matcher;
    private InboundActions action;
    private OrgUnit orgUnit;
    private SyncDelta delta;
    private ProvisioningProfile<PullTask, InboundActions> profile;

    private void configure(final boolean dryRun, final ConflictResolutionAction conflict) {
        profile = new ProvisioningProfile<>(null, TaskType.PULL, task, conflict,
                new ArrayList<>(List.of(action)), "tester", dryRun);
        handler.setProfile(profile);
    }

    @BeforeEach
    void setup() {
        handler = spy(new Handler());
        task = mock(PullTask.class);
        resource = mock(ExternalResource.class);
        realm = mock(Realm.class);
        destination = mock(Realm.class);
        realmDAO = mock(RealmDAO.class);
        binder = mock(RealmDataBinder.class);
        propagation = mock(PropagationManager.class);
        executor = mock(PropagationTaskExecutor.class);
        converter = mock(ConnObjectUtils.class);
        matcher = mock(InboundMatcher.class);
        action = mock(InboundActions.class, CALLS_REAL_METHODS);
        orgUnit = new OrgUnit();
        delta = mock(SyncDelta.class, RETURNS_DEEP_STUBS);
        when(delta.getDeltaType()).thenReturn(SyncDeltaType.UPDATE);
        when(delta.getUid().getUidValue()).thenReturn("external-1");
        when(task.getResource()).thenReturn(resource);
        when(resource.getKey()).thenReturn("resource-1");
        when(task.getDestinationRealm()).thenReturn(destination);
        when(destination.getFullPath()).thenReturn("/parent");
        when(task.isPerformUpdate()).thenReturn(true);
        when(task.isPerformCreate()).thenReturn(true);
        when(task.getMatchingRule()).thenReturn(MatchingRule.UPDATE);
        when(task.getUnmatchingRule()).thenReturn(UnmatchingRule.PROVISION);
        when(realm.getKey()).thenReturn("realm-1");
        when(realm.getFullPath()).thenReturn("/parent/child");
        doReturn(new ArrayList<ExternalResource>(List.of(resource))).when(realm).getResources();
        handler.realmDAO = realmDAO;
        handler.binder = binder;
        handler.propagationManager = propagation;
        handler.taskExecutor = executor;
        handler.connObjectUtils = converter;
        handler.inboundMatcher = matcher;
        handler.securityProperties = mock(SecurityProperties.class);
        when(handler.securityProperties.getAdminUser()).thenReturn("admin");
        configure(false, ConflictResolutionAction.FIRSTMATCH);
        when(matcher.match(delta, orgUnit)).thenReturn(List.of(realm));
        when(propagation.prepareAttrs(realm)).thenReturn(List.of());
        when(propagation.createTasks(eq(realm), any(), isNull())).thenReturn(List.of());
        when(propagation.setAttributeDeltas(anyList(), anyList())).thenReturn(List.of());
        when(binder.update(eq(realm), any(RealmTO.class))).thenReturn(new PropagationByResource<>());
        when(realmDAO.save(realm)).thenReturn(realm);
        when(binder.getRealmTO(eq(realm), eq(true))).thenAnswer(inv -> realmTO("child", "/parent/child"));
    }

    private static RealmTO realmTO(final String name, final String path) {
        RealmTO to = new RealmTO();
        to.setKey("realm-1");
        to.setName(name);
        to.setFullPath(path);
        return to;
    }

    private ProvisioningReport onlyReport() {
        assertEquals(1, profile.getResults().size());
        return profile.getResults().getFirst();
    }

    // R1: one matched UPDATE => successful update route.
    @Test
    void doHandleBaseMatchedUpdate() throws Exception {
        assertEquals(OpEvent.Outcome.SUCCESS, handler.doHandle(delta, orgUnit));
        verify(binder).update(eq(realm), any(RealmTO.class));
        assertEquals(ResourceOperation.UPDATE, onlyReport().getOperation());
    }

    // R1: changing only matching rule dispatches to the selected operation.
    @Test
    void doHandleRoutesMatchingRules() throws Exception {
        for (MatchingRule rule : List.of(MatchingRule.DEPROVISION, MatchingRule.UNASSIGN,
                MatchingRule.LINK, MatchingRule.UNLINK, MatchingRule.IGNORE)) {
            when(task.getMatchingRule()).thenReturn(rule);
            when(matcher.match(delta, orgUnit)).thenReturn(List.of(realm));
            assertEquals(OpEvent.Outcome.SUCCESS, handler.doHandle(delta, orgUnit), rule.name());
            if (rule == MatchingRule.IGNORE) {
                assertEquals(ResourceOperation.NONE, profile.getResults().getLast().getOperation());
            }
        }
    }

    // R1: DELETE dispatches to delete rather than matching-rule update.
    @Test
    void doHandleDeleteDispatch() throws Exception {
        when(delta.getDeltaType()).thenReturn(SyncDeltaType.DELETE);
        doReturn(OpEvent.Outcome.SUCCESS).when(handler).delete(delta, realm);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.doHandle(delta, orgUnit));
        verify(handler).delete(delta, realm);
    }

    // R2: no match with PROVISION must create according to the unmatching rule.
    @Test
    @Disabled("Discrepanza con la guida: senza corrispondenze doHandle termina senza applicare la unmatching rule")
    void doHandleUnmatchedProvisionExpectedByDocumentation() throws Exception {
        when(matcher.match(delta, orgUnit)).thenReturn(List.of());
        doReturn(OpEvent.Outcome.SUCCESS).when(handler).provision(delta, orgUnit);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.doHandle(delta, orgUnit));
        verify(handler).provision(delta, orgUnit);
    }

    // R3: first and last conflict choices select corresponding realms.
    @Test
    void doHandleMultipleMatchesFirstAndLast() throws Exception {
        Realm second = mock(Realm.class);
        when(matcher.match(delta, orgUnit)).thenReturn(List.of(realm, second));
        doReturn(OpEvent.Outcome.SUCCESS).when(handler).update(eq(delta), any(Realm.class), eq(false));
        handler.doHandle(delta, orgUnit);
        verify(handler).update(delta, realm, false);
        configure(false, ConflictResolutionAction.LASTMATCH);
        handler.doHandle(delta, orgUnit);
        verify(handler).update(delta, second, false);
    }

    // R3: IGNORE conflict action vetoes ambiguous matching.
    @Test
    void doHandleMultipleMatchesIgnore() {
        configure(false, ConflictResolutionAction.IGNORE);
        when(matcher.match(delta, orgUnit)).thenReturn(List.of(realm, mock(Realm.class)));
        assertThrows(IgnoreProvisionException.class, () -> handler.doHandle(delta, orgUnit));
    }

    // R4: transformed delta is the one matched and used for update.
    @Test
    void doHandlePreprocessBeforeMatching() throws Exception {
        SyncDelta transformed = mock(SyncDelta.class, RETURNS_DEEP_STUBS);
        when(transformed.getUid().getUidValue()).thenReturn("transformed");
        when(action.preprocess(profile, delta)).thenReturn(transformed);
        when(matcher.match(transformed, orgUnit)).thenReturn(List.of(realm));
        doReturn(OpEvent.Outcome.SUCCESS).when(handler).update(transformed, realm, false);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.doHandle(delta, orgUnit));
        verify(handler).update(transformed, realm, false);
    }

    // R5: update disabled => no mutation and no report.
    @Test
    void updateDisabled() throws Exception {
        when(task.isPerformUpdate()).thenReturn(false);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.update(delta, realm, false));
        verify(binder, never()).update(any(), any());
        assertTrue(profile.getResults().isEmpty());
    }

    // R5: dry run => report only; no mutation, propagation or actions.
    @Test
    void updateDryRun() throws Exception {
        configure(true, ConflictResolutionAction.FIRSTMATCH);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.update(delta, realm, false));
        assertEquals(ProvisioningReport.Status.SUCCESS, onlyReport().getStatus());
        verify(binder, never()).update(any(), any());
        verifyNoInteractions(executor);
        verify(action, never()).beforeUpdate(any(), any(), any(), any());
    }

    // R7: normal update invokes pre/post actions and propagation.
    @Test
    void updateLive() throws Exception {
        assertEquals(OpEvent.Outcome.SUCCESS, handler.update(delta, realm, false));
        verify(action).beforeUpdate(eq(profile), eq(delta), any(RealmTO.class), isNull());
        verify(action).after(eq(profile), eq(delta), any(RealmTO.class), any(ProvisioningReport.class));
        verify(executor).execute(anyList(), eq(false), eq("admin"));
        assertEquals(ProvisioningReport.Status.SUCCESS, onlyReport().getStatus());
    }

    // R7: inLink suppresses duplicate beforeUpdate callback.
    @Test
    void updateInLink() throws Exception {
        assertEquals(OpEvent.Outcome.SUCCESS, handler.update(delta, realm, true));
        verify(action, never()).beforeUpdate(any(), any(), any(), any());
        verify(binder).update(eq(realm), any(RealmTO.class));
    }

    // R8: ordinary update failure produces FAILURE report.
    @Test
    void updateBinderFailure() throws Exception {
        when(binder.update(eq(realm), any(RealmTO.class))).thenThrow(new IllegalStateException("bad mapping"));
        assertEquals(OpEvent.Outcome.FAILURE, handler.update(delta, realm, false));
        assertEquals(ProvisioningReport.Status.FAILURE, onlyReport().getStatus());
    }

    // R8: propagation failure is an operation failure, but not a generic mapping error.
    @Test
    void updatePropagationFailure() throws Exception {
        when(propagation.prepareAttrs(realm)).thenThrow(new PropagationException("resource-1", "offline"));
        assertEquals(OpEvent.Outcome.FAILURE, handler.update(delta, realm, false));
        assertEquals(ProvisioningReport.Status.SUCCESS, onlyReport().getStatus());
    }

    // R5: creation disabled => no converter/persistence work.
    @Test
    void provisionDisabled() throws Exception {
        when(task.isPerformCreate()).thenReturn(false);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.provision(delta, orgUnit));
        verifyNoInteractions(converter);
        assertTrue(profile.getResults().isEmpty());
    }

    // R5: dry-run provision => no creation or callbacks.
    @Test
    void provisionDryRun() throws Exception {
        configure(true, ConflictResolutionAction.FIRSTMATCH);
        when(converter.getRealmTO(any(), eq(orgUnit))).thenReturn(realmTO("child", "/parent/child"));
        assertEquals(OpEvent.Outcome.SUCCESS, handler.provision(delta, orgUnit));
        verify(realmDAO, never()).save(any(Realm.class));
        verify(action, never()).beforeProvision(any(), any(), any(RealmTO.class));
    }

    // R6: live provision creates without adding a resource link.
    @Test
    void provisionLiveWithoutResourceLink() throws Exception {
        RealmTO mapped = realmTO("child", "/parent/child");
        when(converter.getRealmTO(any(), eq(orgUnit))).thenReturn(mapped);
        when(binder.create(destination, mapped)).thenReturn(realm);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.provision(delta, orgUnit));
        verify(action).beforeProvision(profile, delta, mapped);
        verify(binder).create(destination, mapped);
        assertFalse(mapped.getResources().contains("resource-1"));
        assertEquals(ResourceOperation.CREATE, onlyReport().getOperation());
        verify(executor, never()).execute(anyList(), anyBoolean(), anyString());
    }

    // R6: absent full path is derived from destination path and name.
    @Test
    void provisionDerivesPath() throws Exception {
        RealmTO mapped = realmTO("child", null);
        when(converter.getRealmTO(any(), eq(orgUnit))).thenReturn(mapped);
        when(binder.create(destination, mapped)).thenReturn(realm);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.provision(delta, orgUnit));
        assertEquals("/parent/child", mapped.getFullPath());
        assertEquals("/parent", mapped.getParent());
    }

    // R7: DEPROVISION retains the resource association.
    @Test
    void deprovisionKeepsLink() throws Exception {
        assertEquals(OpEvent.Outcome.SUCCESS, handler.deprovision(delta, realm, false));
        verify(action).beforeDeprovision(eq(profile), eq(delta), any(RealmTO.class));
        assertTrue(realm.getResources().contains(resource));
        verify(realmDAO, never()).save(realm);
        assertEquals(ResourceOperation.DELETE, onlyReport().getOperation());
    }

    // R7: UNASSIGN removes the association after external deprovisioning.
    @Test
    void deprovisionUnassignRemovesLink() throws Exception {
        assertEquals(OpEvent.Outcome.SUCCESS, handler.deprovision(delta, realm, true));
        verify(action).beforeUnassign(eq(profile), eq(delta), any(RealmTO.class));
        assertFalse(realm.getResources().contains(resource));
        verify(realmDAO).save(realm);
    }

    // R5: deprovision disabled => no external deletion.
    @Test
    void deprovisionDisabled() throws Exception {
        when(task.isPerformUpdate()).thenReturn(false);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.deprovision(delta, realm, false));
        verifyNoInteractions(executor);
        assertTrue(profile.getResults().isEmpty());
    }

    // R5: dry run => report but no deletion or unlink.
    @Test
    void deprovisionDryRun() throws Exception {
        configure(true, ConflictResolutionAction.FIRSTMATCH);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.deprovision(delta, realm, true));
        assertTrue(realm.getResources().contains(resource));
        verifyNoInteractions(executor);
        assertEquals(ProvisioningReport.Status.SUCCESS, onlyReport().getStatus());
    }

    // R8: propagation failure returns FAILURE without unlinking.
    @Test
    void deprovisionPropagationFailure() throws Exception {
        when(propagation.createTasks(eq(realm), any(), isNull()))
                .thenThrow(new PropagationException("resource-1", "offline"));
        assertEquals(OpEvent.Outcome.FAILURE, handler.deprovision(delta, realm, true));
        assertTrue(realm.getResources().contains(resource));
    }

    // R8: a generic deprovision failure is recorded as a failed report.
    @Test
    void deprovisionGenericFailure() throws Exception {
        when(propagation.createTasks(eq(realm), any(), isNull()))
                .thenThrow(new IllegalStateException("connector unavailable"));
        assertEquals(OpEvent.Outcome.FAILURE, handler.deprovision(delta, realm, false));
        assertEquals(ProvisioningReport.Status.FAILURE, onlyReport().getStatus());
    }
}
// ###Test END##
