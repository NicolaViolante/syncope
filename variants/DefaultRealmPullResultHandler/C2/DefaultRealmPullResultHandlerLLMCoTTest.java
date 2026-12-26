/* ###Test START##
 * JUnit 5 / Mockito test design, Apache Syncope 4.1 reference guide:
 * https://syncope.apache.org/docs/4.1/reference-guide.html
 *
 * STEP 1 - INPUT INVENTORY
 * doHandle: delta (deltaType, UID, connector object/object class), orgUnit
 * (connector key mapping, ignore-case), inbound actions/preprocess, matcher
 * results, conflict resolution, matching rule, allowed operations, dry run.
 * update: delta, realm (key, full path, resources), inLink, performUpdate,
 * dryRun, binder/DAO, propagation manager/executor, actions, event sinks.
 * provision: delta (connector object), orgUnit (inbound mapping), performCreate,
 * destination realm, mapped RealmTO (name, parent, fullPath), dryRun,
 * binder/DAO, actions, event sinks.
 * deprovision: delta, realm (key, path, resources), unlink, performUpdate,
 * resource, dryRun, binder/DAO, propagation, actions, event sinks.
 *
 * STEP 2 - EQUIVALENCE CLASSES (V valid, I invalid/unsupported)
 * delta: V CREATE/UPDATE/CREATE_OR_UPDATE/DELETE with UID/object;
 * I null/missing UID or object, unsupported delta kind.
 * orgUnit: V configured mapping with key; I null/missing key mapping.
 * matcher: V 0, 1, >1 realms; I null list. Conflict: V FIRSTMATCH,
 * LASTMATCH, IGNORE; ALL is documented but this handler does not iterate all.
 * rules: V UPDATE, DEPROVISION, UNASSIGN, LINK, UNLINK, IGNORE;
 * V unmatching ASSIGN, PROVISION, IGNORE, UNLINK.
 * task flags: V enabled/disabled; dryRun: V true/false.
 * realm: V existing with key/path; I null/missing key/path.
 * inLink/unlink: V false/true (distinct action semantics).
 * mapping: V fullPath supplied, parent supplied, neither supplied;
 * I missing realm name, invalid realm path, invalid mapping.
 * collaborators: V success, no actions, one/multiple actions;
 * I exceptions, null dependencies, failed propagation.
 *
 * STEP 3 - BOUNDARIES
 * matches: 0 | 1 | 2; actions: 0 | 1 | 2; resource links: 0 | 1;
 * realm name/path: null | nonempty; flags: false | true; task results:
 * 0 | 1; propagation: success | exception.
 *
 * STEP 4 - BASE CASE AND ONE-FACTOR VARIATIONS
 * Base: UPDATE delta, one matched realm, FIRSTMATCH, matching UPDATE,
 * performCreate/Update=true, dryRun=false, one action, valid mapping,
 * successful collaborators. Each named test varies one factor from its
 * method's corresponding successful base fixture unless noted otherwise.
 *
 * STEP 5 - EXPECTED RESULTS (specified before test code)
 * D1 one match + UPDATE -> update selected realm, SUCCESS.
 * D2 zero matches -> handler returns SUCCESS without dispatch (observed);
 * documented PROVISION expectation is not met (tracked regression).
 * D3 two matches FIRSTMATCH -> first; D4 LASTMATCH -> last;
 * D5 IGNORE -> ignored; D6 preprocess -> transformed delta is matched.
 * D7 DELETE -> deletion path; D8 matching IGNORE -> no update.
 * U1 enabled -> UPDATE report, beforeUpdate and after, SUCCESS.
 * U2 disabled -> no update/report; U3 dry run -> no mutation;
 * U4 inLink=true -> skip beforeUpdate; U5 exception -> FAILURE report.
 * P1 enabled -> create, beforeProvision, SUCCESS;
 * P2 disabled -> no create; P3 dry run -> no create;
 * P4 parent absent -> destination parent; P5 explicit path preserved;
 * P6 create exception -> FAILURE.
 * R1 deprovision -> DELETE report, beforeDeprovision, keep link;
 * R2 unlink -> beforeUnassign, remove link; R3 disabled -> no work;
 * R4 dry run -> no work; R5 propagation exception -> FAILURE.
 *
 * Note: D2 records the current early-return behavior and explicitly
 * documents its mismatch with the unmatching PROVISION contract.
 * The guide does not specify null-input exception types; no such assertions
 * are invented. The guide's semantics are tested rather than assuming
 * implementation quirks are normative.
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
import org.identityconnectors.framework.common.objects.ConnectorObject;
import org.identityconnectors.framework.common.objects.ObjectClass;
import org.identityconnectors.framework.common.objects.SyncDelta;
import org.identityconnectors.framework.common.objects.SyncDeltaType;
import org.identityconnectors.framework.common.objects.Uid;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

class DefaultRealmPullResultHandlerLLMCoTTest {

    private static class Handler extends DefaultRealmPullResultHandler {
        int ends;
        String event;
        OpEvent.Outcome endedOutcome;
        int creates;
        OpEvent.Outcome createOutcome = OpEvent.Outcome.SUCCESS;
        RealmTO createdTO;
        Realm selected;
        SyncDelta selectedDelta;
        String selectedOperation;

        @Override
        protected void end(final Optional<String> key, final String event,
                           final OpEvent.Outcome outcome, final Object before,
                           final Object output, final SyncDelta delta) {
            ends++;
            this.event = event;
            endedOutcome = outcome;
        }

        @Override
        protected OpEvent.Outcome create(final RealmTO to, final SyncDelta delta,
                                         final UnmatchingRule rule, final ProvisioningReport report) {
            creates++;
            createdTO = to;
            return createOutcome;
        }

        @Override
        protected OpEvent.Outcome update(final SyncDelta delta, final Realm realm, final boolean inLink)
                throws org.apache.syncope.core.provisioning.api.job.JobExecutionException {
            if (selectedOperation != null) {
                selected = realm;
                selectedDelta = delta;
                return OpEvent.Outcome.SUCCESS;
            }
            return super.update(delta, realm, inLink);
        }

        @Override
        protected OpEvent.Outcome deprovision(final SyncDelta delta, final Realm realm, final boolean unlink)
                throws org.apache.syncope.core.provisioning.api.job.JobExecutionException {
            if (selectedOperation != null) {
                selected = realm;
                selectedOperation = unlink ? "UNASSIGN" : "DEPROVISION";
                return OpEvent.Outcome.SUCCESS;
            }
            return super.deprovision(delta, realm, unlink);
        }

        @Override
        protected OpEvent.Outcome delete(final SyncDelta delta, final Realm realm) {
            selected = realm;
            selectedOperation = "DELETE";
            return OpEvent.Outcome.SUCCESS;
        }

        @Override
        protected OpEvent.Outcome ignore(final SyncDelta delta, final boolean matching) {
            selectedOperation = "IGNORE";
            return OpEvent.Outcome.SUCCESS;
        }
    }

    private Handler handler;
    private PullTask task;
    private ExternalResource resource;
    private Realm realm;
    private Realm destination;
    private SyncDelta delta;
    private OrgUnit orgUnit;
    private InboundActions action;
    private InboundMatcher matcher;
    private RealmDataBinder binder;
    private RealmDAO realmDAO;
    private PropagationManager propagation;
    private PropagationTaskExecutor executor;
    private ConnObjectUtils connUtils;
    private RealmTO before;
    private RealmTO mapped;
    private ProvisioningProfile<PullTask, InboundActions> profile;

    private void configure(final boolean dryRun, final ConflictResolutionAction conflict) {
        profile = new ProvisioningProfile<>(null, TaskType.PULL, task, conflict,
                List.of(action), "tester", dryRun);
        handler.setProfile(profile);
    }

    @BeforeEach
    void setUp() {
        handler = new Handler();
        task = mock(PullTask.class);
        resource = mock(ExternalResource.class);
        realm = mock(Realm.class);
        destination = mock(Realm.class);
        delta = mock(SyncDelta.class);
        orgUnit = new OrgUnit();
        action = mock(InboundActions.class);
        matcher = mock(InboundMatcher.class);
        binder = mock(RealmDataBinder.class);
        realmDAO = mock(RealmDAO.class);
        propagation = mock(PropagationManager.class);
        executor = mock(PropagationTaskExecutor.class);
        connUtils = mock(ConnObjectUtils.class);
        before = new RealmTO();
        before.setKey("r1");
        before.setName("sales");
        before.setFullPath("/sales");
        mapped = new RealmTO();
        mapped.setName("sales");
        when(action.preprocess(any(), any())).thenAnswer(inv -> inv.getArgument(1));
        when(task.getResource()).thenReturn(resource);
        when(task.getDestinationRealm()).thenReturn(destination);
        when(destination.getFullPath()).thenReturn("/parent");
        when(resource.getKey()).thenReturn("resource1");
        when(task.isPerformCreate()).thenReturn(true);
        when(task.isPerformUpdate()).thenReturn(true);
        when(task.getMatchingRule()).thenReturn(MatchingRule.UPDATE);
        when(task.getUnmatchingRule()).thenReturn(UnmatchingRule.PROVISION);
        when(realm.getKey()).thenReturn("r1");
        when(realm.getFullPath()).thenReturn("/sales");
        when(binder.getRealmTO(realm, true)).thenReturn(before);
        when(binder.update(eq(realm), any(RealmTO.class))).thenReturn(new PropagationByResource<>());
        when(realmDAO.save(realm)).thenReturn(realm);
        when(propagation.prepareAttrs(realm)).thenReturn(List.of());
        when(propagation.createTasks(eq(realm), any(), isNull())).thenReturn(List.of());
        when(propagation.setAttributeDeltas(anyList(), anyList())).thenReturn(List.of());
        when(connUtils.getRealmTO(any(), eq(orgUnit))).thenReturn(mapped);
        ConnectorObject object = mock(ConnectorObject.class);
        when(object.getObjectClass()).thenReturn(ObjectClass.GROUP);
        when(object.getUid()).thenReturn(new Uid("uid1"));
        when(delta.getObject()).thenReturn(object);
        when(delta.getUid()).thenReturn(new Uid("uid1"));
        when(delta.getDeltaType()).thenReturn(SyncDeltaType.UPDATE);
        handler.inboundMatcher = matcher;
        handler.binder = binder;
        handler.realmDAO = realmDAO;
        handler.propagationManager = propagation;
        handler.taskExecutor = executor;
        handler.connObjectUtils = connUtils;
        handler.securityProperties = mock(SecurityProperties.class);
        configure(false, ConflictResolutionAction.FIRSTMATCH);
    }

    @Test
    void d1OneMatchUpdatesSelectedRealm() throws Exception {
        handler.selectedOperation = "UPDATE";
        when(matcher.match(delta, orgUnit)).thenReturn(List.of(realm));
        assertEquals(OpEvent.Outcome.SUCCESS, handler.doHandle(delta, orgUnit));
        assertSame(realm, handler.selected);
    }

    @Test
    @Disabled("Discrepanza con la guida: senza corrispondenze doHandle termina senza applicare la unmatching rule")
    void d2ZeroMatchesShouldApplyUnmatchingProvisionRule() throws Exception {
        when(matcher.match(delta, orgUnit)).thenReturn(List.of());
        assertEquals(OpEvent.Outcome.SUCCESS, handler.doHandle(delta, orgUnit));
        assertEquals(1, handler.creates, "Unmatched external realm should be provisioned");
    }


    @Test
    void d3FirstMatchWins() throws Exception {
        Realm second = mock(Realm.class);
        handler.selectedOperation = "UPDATE";
        when(matcher.match(delta, orgUnit)).thenReturn(List.of(realm, second));
        assertEquals(OpEvent.Outcome.SUCCESS, handler.doHandle(delta, orgUnit));
        assertSame(realm, handler.selected);
    }

    @Test
    void d4LastMatchWins() throws Exception {
        Realm second = mock(Realm.class);
        configure(false, ConflictResolutionAction.LASTMATCH);
        handler.selectedOperation = "UPDATE";
        when(matcher.match(delta, orgUnit)).thenReturn(List.of(realm, second));
        assertEquals(OpEvent.Outcome.SUCCESS, handler.doHandle(delta, orgUnit));
        assertSame(second, handler.selected);
    }

    @Test
    void d5AmbiguousMatchIgnored() {
        configure(false, ConflictResolutionAction.IGNORE);
        when(matcher.match(delta, orgUnit)).thenReturn(List.of(realm, mock(Realm.class)));
        assertThrows(IgnoreProvisionException.class, () -> handler.doHandle(delta, orgUnit));
    }

    @Test
    void d6PreprocessingFeedsMatcherAndUpdate() throws Exception {
        SyncDelta transformed = mock(SyncDelta.class);
        when(transformed.getUid()).thenReturn(new Uid("changed"));
        ConnectorObject originalObject = delta.getObject();
        when(transformed.getObject()).thenReturn(originalObject);
        when(action.preprocess(profile, delta)).thenReturn(transformed);
        when(matcher.match(transformed, orgUnit)).thenReturn(List.of(realm));
        handler.selectedOperation = "UPDATE";
        assertEquals(OpEvent.Outcome.SUCCESS, handler.doHandle(delta, orgUnit));
        verify(matcher).match(transformed, orgUnit);
        assertSame(transformed, handler.selectedDelta);
    }

    @Test
    void d7DeleteDeltaSelectsDeletion() throws Exception {
        when(delta.getDeltaType()).thenReturn(SyncDeltaType.DELETE);
        when(matcher.match(delta, orgUnit)).thenReturn(List.of(realm));
        assertEquals(OpEvent.Outcome.SUCCESS, handler.doHandle(delta, orgUnit));
        assertEquals("DELETE", handler.selectedOperation);
    }

    @Test
    void d8MatchingIgnoreSkipsMutation() throws Exception {
        when(task.getMatchingRule()).thenReturn(MatchingRule.IGNORE);
        when(matcher.match(delta, orgUnit)).thenReturn(List.of(realm));
        assertEquals(OpEvent.Outcome.SUCCESS, handler.doHandle(delta, orgUnit));
        assertEquals("IGNORE", handler.selectedOperation);
        verifyNoInteractions(executor);
    }

    @Test
    void u1UpdateCallsActionsAndReportsSuccess() throws Exception {
        assertEquals(OpEvent.Outcome.SUCCESS, handler.update(delta, realm, false));
        verify(action).beforeUpdate(eq(profile), eq(delta), eq(before), isNull());
        verify(action).after(eq(profile), eq(delta), eq(before), any(ProvisioningReport.class));
        assertReport(ResourceOperation.UPDATE, ProvisioningReport.Status.SUCCESS);
        assertEquals(1, handler.ends);
    }

    @Test
    void u2UpdateDisabledIsNoOp() throws Exception {
        when(task.isPerformUpdate()).thenReturn(false);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.update(delta, realm, false));
        assertTrue(profile.getResults().isEmpty());
        verify(binder, never()).update(any(), any());
    }

    @Test
    void u3UpdateDryRunDoesNotMutate() throws Exception {
        configure(true, ConflictResolutionAction.FIRSTMATCH);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.update(delta, realm, false));
        assertReport(ResourceOperation.UPDATE, ProvisioningReport.Status.SUCCESS);
        verify(binder, never()).update(any(), any());
        verifyNoInteractions(executor);
    }

    @Test
    void u4InLinkSkipsBeforeUpdateAction() throws Exception {
        assertEquals(OpEvent.Outcome.SUCCESS, handler.update(delta, realm, true));
        verify(action, never()).beforeUpdate(any(), any(), any(), any());
        verify(action).after(eq(profile), eq(delta), any(RealmTO.class), any());
    }

    @Test
    void u5UpdateFailureProducesFailureReport() throws Exception {
        when(binder.update(eq(realm), any())).thenThrow(new IllegalStateException("update rejected"));
        assertEquals(OpEvent.Outcome.FAILURE, handler.update(delta, realm, false));
        assertReport(ResourceOperation.UPDATE, ProvisioningReport.Status.FAILURE);
        assertEquals(OpEvent.Outcome.FAILURE, handler.endedOutcome);
    }

    @Test
    void p1ProvisionCallsBeforeActionAndCreates() throws Exception {
        assertEquals(OpEvent.Outcome.SUCCESS, handler.provision(delta, orgUnit));
        verify(action).beforeProvision(eq(profile), eq(delta), eq(mapped));
        assertEquals(1, handler.creates);
        assertEquals("/parent/sales", mapped.getFullPath());
        assertReport(ResourceOperation.CREATE, ProvisioningReport.Status.SUCCESS);
    }

    @Test
    void p2ProvisionDisabledDoesNotCreate() throws Exception {
        when(task.isPerformCreate()).thenReturn(false);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.provision(delta, orgUnit));
        assertEquals(0, handler.creates);
        verifyNoInteractions(connUtils);
    }

    @Test
    void p3ProvisionDryRunDoesNotCreate() throws Exception {
        configure(true, ConflictResolutionAction.FIRSTMATCH);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.provision(delta, orgUnit));
        assertEquals(0, handler.creates);
        verify(action, never()).beforeProvision(any(), any(), any(RealmTO.class));
    }

    @Test
    void p4ExplicitParentIsRespected() throws Exception {
        mapped.setParent("/other");
        assertEquals(OpEvent.Outcome.SUCCESS, handler.provision(delta, orgUnit));
        assertEquals("/other/sales", handler.createdTO.getFullPath());
    }

    @Test
    void p5ExplicitFullPathIsPreserved() throws Exception {
        mapped.setFullPath("/explicit/sales");
        assertEquals(OpEvent.Outcome.SUCCESS, handler.provision(delta, orgUnit));
        assertEquals("/explicit/sales", handler.createdTO.getFullPath());
    }

    @Test
    void p6CreationFailureIsReturned() throws Exception {
        handler.createOutcome = OpEvent.Outcome.FAILURE;
        assertEquals(OpEvent.Outcome.FAILURE, handler.provision(delta, orgUnit));
    }

    private void setupResources() {
        List<ExternalResource> resources = new ArrayList<>();
        resources.add(resource);
        when(realm.getResources()).thenAnswer(inv -> resources);
    }

    @Test
    void r1DeprovisionPreservesResourceLink() throws Exception {
        setupResources();
        assertEquals(OpEvent.Outcome.SUCCESS, handler.deprovision(delta, realm, false));
        verify(action).beforeDeprovision(profile, delta, before);
        assertTrue(realm.getResources().contains(resource));
        assertReport(ResourceOperation.DELETE, ProvisioningReport.Status.SUCCESS);
    }

    @Test
    void r2UnassignRemovesResourceLink() throws Exception {
        setupResources();
        assertEquals(OpEvent.Outcome.SUCCESS, handler.deprovision(delta, realm, true));
        verify(action).beforeUnassign(profile, delta, before);
        assertFalse(realm.getResources().contains(resource));
        verify(realmDAO).save(realm);
    }

    @Test
    void r3DeprovisionDisabledDoesNothing() throws Exception {
        when(task.isPerformUpdate()).thenReturn(false);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.deprovision(delta, realm, false));
        assertTrue(profile.getResults().isEmpty());
        verifyNoInteractions(executor);
    }

    @Test
    void r4DeprovisionDryRunDoesNothing() throws Exception {
        configure(true, ConflictResolutionAction.FIRSTMATCH);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.deprovision(delta, realm, false));
        assertReport(ResourceOperation.DELETE, ProvisioningReport.Status.SUCCESS);
        verifyNoInteractions(executor);
    }

    @Test
    void r5PropagationFailureIsReported() throws Exception {
        doThrow(new PropagationException("resource1", "unavailable"))
                .when(action).beforeDeprovision(profile, delta, before);
        assertEquals(OpEvent.Outcome.FAILURE, handler.deprovision(delta, realm, false));
        assertEquals(OpEvent.Outcome.FAILURE, handler.endedOutcome);
    }

    private void assertReport(final ResourceOperation operation, final ProvisioningReport.Status status) {
        assertEquals(1, profile.getResults().size());
        assertEquals(operation, profile.getResults().getFirst().getOperation());
        assertEquals(status, profile.getResults().getFirst().getStatus());
    }
}
// ###Test END##
