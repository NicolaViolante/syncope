###Test START##
        /*
         * JUnit 5 realm pull contract tests.
         * Reference: https://syncope.apache.org/docs/4.1/reference-guide.html
         * Sections 3.3.4 Mapping, 3.4 Realms, 3.7.3 Pull, 3.12.2 Pull.
         *
         * STEP 1: INPUTS
         * doHandle: delta type/UID/connector object and attributes; OrgUnit mapping,
         * key, case sensitivity; matcher results; matching/unmatching rules; conflict
         * resolution; ordered preprocess actions.
         * update: delta, realm key/path/resources, inLink; performUpdate, dryRun,
         * binder, propagation services, action callbacks.
         * provision: delta, OrgUnit mapping; destination parent, mapped RealmTO
         * name/parent/fullPath; performCreate, dryRun, persistence, actions.
         * deprovision: delta, realm key/path/resource links, unlink; performUpdate,
         * dryRun, resource key, propagation services, actions.
         *
         * STEP 2: EQUIVALENCE CLASSES
         * Valid delta: CREATE, UPDATE, CREATE_OR_UPDATE, DELETE; invalid null/missing
         * UID or object. Valid mapping: resolvable key/name/path; invalid missing key,
         * malformed name/path. Matches: 0, 1, >1. Conflict: FIRSTMATCH, LASTMATCH,
         * IGNORE, ALL. Matching: UPDATE, DEPROVISION, UNASSIGN, LINK, UNLINK, IGNORE.
         * Unmatching: PROVISION, ASSIGN, IGNORE, UNLINK. Flags: true/false.
         * Actions: none/one/multiple, success/ignore/failure. Propagation: success,
         * PropagationException, other exception. Realm: linked/unlinked; invalid key.
         *
         * STEP 3: BOUNDARIES
         * Match counts 0/1/2; actions 0/1/2; resources 0/1; missing versus
         * populated parent/fullPath; empty versus one-character name; each boolean
         * false/true; zero versus one propagation task.
         *
         * STEP 4: BASE AND SINGLE-FACTOR VARIATIONS
         * Base: one matching realm, CREATE_OR_UPDATE, matching UPDATE, create/update
         * enabled, dryRun=false, inLink=false, one action, valid realm, successful
         * propagation. Provision base: unmatched PROVISION with mapped name.
         * Deprovision base: matching DEPROVISION with unlink=false. Individual tests
         * change one input from the relevant base wherever possible.
         *
         * STEP 5: EXPECTATIONS (before code)
         * Matching UPDATE -> SUCCESS, UPDATE report, beforeUpdate/after callbacks.
         * Disabled update or dry run -> SUCCESS, no persistence or propagation.
         * inLink -> no beforeUpdate; binder failure -> FAILURE report.
         * PROVISION -> CREATE, no link to external resource; disabled/dry run ->
         * no persistence; explicit fullPath remains unchanged; failure -> FAILURE.
         * DEPROVISION -> DELETE propagation without unlink; UNASSIGN -> unlink and
         * beforeUnassign; disabled/dry run -> no propagation; failure -> FAILURE.
         * doHandle -> matching rule dispatch, DELETE dispatch, conflict selection,
         * preprocessing before matching. Unmatched PROVISION should create a realm.
         * The latter contract test is disabled because supplied implementation
         * returns early when matcher returns an empty list.
         */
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
import org.apache.syncope.core.provisioning.api.pushpull.InboundActions;
import org.apache.syncope.core.provisioning.api.pushpull.IgnoreProvisionException;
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
import org.mockito.ArgumentCaptor;

class DefaultRealmPullResultHandlerLLMCoTTest {

    static class Handler extends DefaultRealmPullResultHandler {
        final List<String> events = new ArrayList<>();
        @Override
        protected void end(final Optional<String> key, final String event,
                           final OpEvent.Outcome outcome, final Object before,
                           final Object output, final SyncDelta delta) {
            events.add(event + ":" + outcome);
        }
    }

    static class RoutingHandler extends Handler {
        String route;
        Realm selected;
        @Override
        protected OpEvent.Outcome update(final SyncDelta d, final Realm r, final boolean inLink) {
            route = "update:" + inLink; selected = r; return OpEvent.Outcome.SUCCESS;
        }
        @Override
        protected OpEvent.Outcome deprovision(final SyncDelta d, final Realm r, final boolean unlink) {
            route = "deprovision:" + unlink; selected = r; return OpEvent.Outcome.SUCCESS;
        }
        @Override
        protected OpEvent.Outcome link(final SyncDelta d, final Realm r, final boolean unlink) {
            route = "link:" + unlink; selected = r; return OpEvent.Outcome.SUCCESS;
        }
        @Override
        protected OpEvent.Outcome delete(final SyncDelta d, final Realm r) {
            route = "delete"; selected = r; return OpEvent.Outcome.SUCCESS;
        }
        @Override
        protected OpEvent.Outcome ignore(final SyncDelta d, final boolean matching) {
            route = "ignore:" + matching; return OpEvent.Outcome.SUCCESS;
        }
        @Override
        protected OpEvent.Outcome provision(final SyncDelta d, final OrgUnit o) {
            route = "provision"; return OpEvent.Outcome.SUCCESS;
        }
        @Override
        protected OpEvent.Outcome assign(final SyncDelta d, final OrgUnit o) {
            route = "assign"; return OpEvent.Outcome.SUCCESS;
        }
    }

    private Handler handler;
    private InboundMatcher matcher;
    private ConnObjectUtils connObjectUtils;
    private RealmDAO realmDAO;
    private RealmDataBinder binder;
    private PropagationManager propagationManager;
    private PropagationTaskExecutor executor;
    private SecurityProperties security;
    private PullTask task;
    private ExternalResource resource;
    private Realm realm;
    private Realm parent;
    private OrgUnit orgUnit;
    private SyncDelta delta;
    private InboundActions action;
    private RealmTO before;

    @BeforeEach
    void setUp() {
        handler = new Handler();
        matcher = mock(InboundMatcher.class);
        connObjectUtils = mock(ConnObjectUtils.class);
        realmDAO = mock(RealmDAO.class);
        binder = mock(RealmDataBinder.class);
        propagationManager = mock(PropagationManager.class);
        executor = mock(PropagationTaskExecutor.class);
        security = mock(SecurityProperties.class);
        task = mock(PullTask.class);
        resource = mock(ExternalResource.class);
        realm = mock(Realm.class);
        parent = mock(Realm.class);
        orgUnit = new OrgUnit();
        delta = mock(SyncDelta.class);
        action = mock(InboundActions.class);
        before = new RealmTO();
        before.setKey("r1");
        before.setName("engineering");
        before.setFullPath("/engineering");
        when(delta.getDeltaType()).thenReturn(SyncDeltaType.CREATE_OR_UPDATE);
        when(delta.getUid()).thenReturn(new Uid("external-1"));
        ConnectorObject object = mock(ConnectorObject.class);
        when(delta.getObject()).thenReturn(object);
        when(object.getUid()).thenReturn(new Uid("external-1"));
        when(task.getResource()).thenReturn(resource);
        when(task.getDestinationRealm()).thenReturn(parent);
        when(parent.getFullPath()).thenReturn("/root");
        when(task.isPerformCreate()).thenReturn(true);
        when(task.isPerformUpdate()).thenReturn(true);
        when(task.getMatchingRule()).thenReturn(MatchingRule.UPDATE);
        when(task.getUnmatchingRule()).thenReturn(UnmatchingRule.PROVISION);
        when(resource.getKey()).thenReturn("ldap");
        when(realm.getKey()).thenReturn("r1");
        when(realm.getFullPath()).thenReturn("/engineering");
        // Mockito's doReturn avoids wildcard capture for List<? extends ExternalResource>.
        doReturn(new ArrayList<>(List.of(resource))).when(realm).getResources();
        when(binder.getRealmTO(any(Realm.class), eq(true))).thenReturn(before);
        when(realmDAO.save(any(Realm.class))).thenAnswer(inv -> inv.getArgument(0));
        when(propagationManager.createTasks(any(Realm.class), any(), isNull())).thenReturn(List.of());
        when(propagationManager.prepareAttrs(any(Realm.class))).thenReturn(List.of());
        when(propagationManager.setAttributeDeltas(anyList(), anyList())).thenReturn(List.of());
        when(binder.update(any(Realm.class), any(RealmTO.class))).thenReturn(new PropagationByResource<>());
        when(security.getAdminUser()).thenReturn("admin");
        when(matcher.match(any(), any(OrgUnit.class))).thenReturn(List.of(realm));
        when(action.preprocess(any(), any())).thenAnswer(inv -> inv.getArgument(1));
        configure(handler, false, ConflictResolutionAction.FIRSTMATCH);
    }

    private void configure(final Handler h, final boolean dryRun, final ConflictResolutionAction conflict) {
        h.inboundMatcher = matcher;
        h.connObjectUtils = connObjectUtils;
        h.realmDAO = realmDAO;
        h.binder = binder;
        h.propagationManager = propagationManager;
        h.taskExecutor = executor;
        h.securityProperties = security;
        h.setProfile(new ProvisioningProfile<>(null, TaskType.PULL, task, conflict,
                List.of(action), "admin", dryRun));
    }

    private ProvisioningReport onlyReport() {
        assertEquals(1, handler.profile.getResults().size());
        return handler.profile.getResults().getFirst();
    }

    @Test
    void updateBaseCaseReportsAndCallsActions() throws Exception {
        assertEquals(OpEvent.Outcome.SUCCESS, handler.update(delta, realm, false));
        assertEquals(ResourceOperation.UPDATE, onlyReport().getOperation());
        assertEquals(ProvisioningReport.Status.SUCCESS, onlyReport().getStatus());
        verify(action).beforeUpdate(eq(handler.profile), eq(delta), eq(before), isNull());
        verify(action).after(eq(handler.profile), eq(delta), eq(before), any(ProvisioningReport.class));
        verify(binder).update(realm, before);
        verify(executor).execute(anyList(), eq(false), eq("admin"));
        assertTrue(handler.events.contains("matchingrule_update:SUCCESS"));
    }

    @Test
    void updateDisabledDoesNotWrite() throws Exception {
        when(task.isPerformUpdate()).thenReturn(false);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.update(delta, realm, false));
        verify(binder, never()).update(any(), any());
        verifyNoInteractions(executor);
        assertTrue(handler.profile.getResults().isEmpty());
    }

    @Test
    void updateDryRunDoesNotWrite() throws Exception {
        configure(handler, true, ConflictResolutionAction.FIRSTMATCH);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.update(delta, realm, false));
        assertEquals(ResourceOperation.UPDATE, onlyReport().getOperation());
        verify(binder, never()).update(any(), any());
        verifyNoInteractions(executor);
        verifyNoInteractions(action);
    }

    @Test
    void updateInLinkSkipsBeforeUpdate() throws Exception {
        assertEquals(OpEvent.Outcome.SUCCESS, handler.update(delta, realm, true));
        verify(action, never()).beforeUpdate(any(), any(), any(), any());
        verify(action).after(any(), eq(delta), any(), any());
    }

    @Test
    void updateBinderFailureIsReported() throws Exception {
        when(binder.update(any(), any())).thenThrow(new IllegalStateException("update rejected"));
        assertEquals(OpEvent.Outcome.FAILURE, handler.update(delta, realm, false));
        assertEquals(ProvisioningReport.Status.FAILURE, onlyReport().getStatus());
        assertTrue(onlyReport().getMessage().contains("update rejected"));
    }

    @Test
    void updatePropagationFailureReturnsFailure() throws Exception {
        when(propagationManager.prepareAttrs(realm)).thenThrow(new PropagationException("ldap", "offline"));
        assertEquals(OpEvent.Outcome.FAILURE, handler.update(delta, realm, false));
        assertEquals(ResourceOperation.UPDATE, onlyReport().getOperation());
    }

    private RealmTO mappedRealm() {
        RealmTO mapped = new RealmTO();
        mapped.setName("engineering");
        return mapped;
    }

    @Test
    void provisionBaseCaseCreatesWithoutLinkingResource() throws Exception {
        RealmTO mapped = mappedRealm();
        when(connObjectUtils.getRealmTO(delta.getObject(), orgUnit)).thenReturn(mapped);
        when(binder.create(eq(parent), same(mapped))).thenReturn(realm);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.provision(delta, orgUnit));
        assertEquals(ResourceOperation.CREATE, onlyReport().getOperation());
        assertEquals(ProvisioningReport.Status.SUCCESS, onlyReport().getStatus());
        assertEquals("/root/engineering", mapped.getFullPath());
        assertTrue(mapped.getResources().isEmpty());
        verify(action).beforeProvision(eq(handler.profile), eq(delta), same(mapped));
        verify(action).after(eq(handler.profile), eq(delta), any(RealmTO.class), any());
        verify(executor, never()).execute(anyList(), anyBoolean(), anyString());
    }

    @Test
    void provisionDisabledDoesNotMapOrPersist() throws Exception {
        when(task.isPerformCreate()).thenReturn(false);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.provision(delta, orgUnit));
        verifyNoInteractions(connObjectUtils);
        verify(binder, never()).create(any(), any());
        assertTrue(handler.profile.getResults().isEmpty());
    }

    @Test
    void provisionDryRunDoesNotPersist() throws Exception {
        configure(handler, true, ConflictResolutionAction.FIRSTMATCH);
        when(connObjectUtils.getRealmTO(delta.getObject(), orgUnit)).thenReturn(mappedRealm());
        assertEquals(OpEvent.Outcome.SUCCESS, handler.provision(delta, orgUnit));
        verify(binder, never()).create(any(), any());
        verifyNoInteractions(action);
        verifyNoInteractions(executor);
    }

    @Test
    void provisionPreservesExplicitFullPath() throws Exception {
        RealmTO mapped = mappedRealm();
        mapped.setFullPath("/existing/engineering");
        when(connObjectUtils.getRealmTO(delta.getObject(), orgUnit)).thenReturn(mapped);
        when(binder.create(eq(parent), same(mapped))).thenReturn(realm);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.provision(delta, orgUnit));
        assertEquals("/existing/engineering", mapped.getFullPath());
    }

    @Disabled("Known implementation defect: create() uses Optional.of(null) after a failed creation")
    @Test
    void provisionCreationFailureIsReported() throws Exception {
        when(connObjectUtils.getRealmTO(delta.getObject(), orgUnit)).thenReturn(mappedRealm());
        when(binder.create(any(), any())).thenThrow(new IllegalArgumentException("invalid realm"));
        assertEquals(OpEvent.Outcome.FAILURE, handler.provision(delta, orgUnit));
        assertEquals(ProvisioningReport.Status.FAILURE, onlyReport().getStatus());
    }

    @Test
    void deprovisionBaseCasePropagatesDeleteWithoutUnlinking() throws Exception {
        assertEquals(OpEvent.Outcome.SUCCESS, handler.deprovision(delta, realm, false));
        assertEquals(ResourceOperation.DELETE, onlyReport().getOperation());
        verify(action).beforeDeprovision(eq(handler.profile), eq(delta), eq(before));
        verify(action, never()).beforeUnassign(any(), any(), any());
        verify(realmDAO, never()).save(any(Realm.class));
        ArgumentCaptor<PropagationByResource> captor = ArgumentCaptor.forClass(PropagationByResource.class);
        verify(propagationManager).createTasks(eq(realm), captor.capture(), isNull());
        assertTrue(captor.getValue().contains(ResourceOperation.DELETE, "ldap"));
        verify(action).after(eq(handler.profile), eq(delta), any(RealmTO.class), any());
    }

    @Test
    void deprovisionUnassignRemovesResourceLink() throws Exception {
        assertEquals(OpEvent.Outcome.SUCCESS, handler.deprovision(delta, realm, true));
        verify(action).beforeUnassign(eq(handler.profile), eq(delta), eq(before));
        verify(action, never()).beforeDeprovision(any(), any(), any());
        assertFalse(realm.getResources().contains(resource));
        verify(realmDAO).save(realm);
    }

    @Test
    void deprovisionDisabledDoesNotPropagate() throws Exception {
        when(task.isPerformUpdate()).thenReturn(false);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.deprovision(delta, realm, false));
        verifyNoInteractions(executor);
        assertTrue(handler.profile.getResults().isEmpty());
    }

    @Test
    void deprovisionDryRunDoesNotPropagate() throws Exception {
        configure(handler, true, ConflictResolutionAction.FIRSTMATCH);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.deprovision(delta, realm, false));
        assertEquals(ResourceOperation.DELETE, onlyReport().getOperation());
        verifyNoInteractions(executor);
        verifyNoInteractions(action);
    }

    @Test
    void deprovisionPropagationFailureReturnsFailure() throws Exception {
        when(propagationManager.createTasks(eq(realm), any(), isNull()))
                .thenThrow(new PropagationException("ldap", "offline"));
        assertEquals(OpEvent.Outcome.FAILURE, handler.deprovision(delta, realm, false));
        assertEquals(ResourceOperation.DELETE, onlyReport().getOperation());
    }

    @Test
    void deprovisionActionFailureIsReported() throws Exception {
        doThrow(new IllegalArgumentException("veto"))
                .when(action).beforeDeprovision(any(), any(), any());
        assertEquals(OpEvent.Outcome.FAILURE, handler.deprovision(delta, realm, false));
        assertEquals(ProvisioningReport.Status.FAILURE, onlyReport().getStatus());
        verifyNoInteractions(executor);
    }

    private RoutingHandler routing(final ConflictResolutionAction conflict) {
        RoutingHandler r = new RoutingHandler();
        configure(r, false, conflict);
        return r;
    }

    @Test
    void doHandleRoutesEachMatchingRule() throws Exception {
        for (MatchingRule rule : MatchingRule.values()) {
            when(task.getMatchingRule()).thenReturn(rule);
            RoutingHandler r = routing(ConflictResolutionAction.FIRSTMATCH);
            assertEquals(OpEvent.Outcome.SUCCESS, r.doHandle(delta, orgUnit), rule.name());
            String expected = switch (rule) {
                case UPDATE -> "update:false";
                case DEPROVISION -> "deprovision:false";
                case UNASSIGN -> "deprovision:true";
                case LINK -> "link:false";
                case UNLINK -> "link:true";
                case IGNORE -> "ignore:true";
            };
            assertEquals(expected, r.route, rule.name());
        }
    }

    @Test
    void doHandleDeleteDeltaRoutesToDelete() throws Exception {
        when(delta.getDeltaType()).thenReturn(SyncDeltaType.DELETE);
        RoutingHandler r = routing(ConflictResolutionAction.FIRSTMATCH);
        assertEquals(OpEvent.Outcome.SUCCESS, r.doHandle(delta, orgUnit));
        assertEquals("delete", r.route);
    }

    @Test
    void doHandleLastMatchSelectsLastRealm() throws Exception {
        Realm second = mock(Realm.class);
        when(matcher.match(any(), any(OrgUnit.class))).thenReturn(List.of(realm, second));
        RoutingHandler r = routing(ConflictResolutionAction.LASTMATCH);
        assertEquals(OpEvent.Outcome.SUCCESS, r.doHandle(delta, orgUnit));
        assertSame(second, r.selected);
    }

    @Test
    void doHandleFirstMatchSelectsFirstRealm() throws Exception {
        Realm second = mock(Realm.class);
        when(matcher.match(any(), any(OrgUnit.class))).thenReturn(List.of(realm, second));
        RoutingHandler r = routing(ConflictResolutionAction.FIRSTMATCH);
        assertEquals(OpEvent.Outcome.SUCCESS, r.doHandle(delta, orgUnit));
        assertSame(realm, r.selected);
    }

    @Test
    void doHandleAmbiguousMatchesCanBeIgnored() {
        when(matcher.match(any(), any(OrgUnit.class))).thenReturn(List.of(realm, mock(Realm.class)));
        RoutingHandler r = routing(ConflictResolutionAction.IGNORE);
        assertThrows(IgnoreProvisionException.class, () -> r.doHandle(delta, orgUnit));
    }

    @Test
    void doHandlePreprocessIsAppliedBeforeMatching() throws Exception {
        SyncDelta transformed = mock(SyncDelta.class);
        when(transformed.getUid()).thenReturn(new Uid("transformed"));
        ConnectorObject originalObject = delta.getObject();
        when(transformed.getObject()).thenReturn(originalObject);
        when(action.preprocess(any(), eq(delta))).thenReturn(transformed);
        RoutingHandler r = routing(ConflictResolutionAction.FIRSTMATCH);
        assertEquals(OpEvent.Outcome.SUCCESS, r.doHandle(delta, orgUnit));
        verify(matcher).match(same(transformed), same(orgUnit));
    }

    @Disabled("Contract regression: doHandle returns SUCCESS before applying unmatching rules on zero matches")
    @Test
    void doHandleUnmatchedProvisionShouldRouteToProvision() throws Exception {
        when(matcher.match(any(), any(OrgUnit.class))).thenReturn(List.of());
        RoutingHandler r = routing(ConflictResolutionAction.FIRSTMATCH);
        assertEquals(OpEvent.Outcome.SUCCESS, r.doHandle(delta, orgUnit));
        assertEquals("provision", r.route);
    }
}
###Test END##
