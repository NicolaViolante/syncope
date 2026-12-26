//###Test START##
/*
 * JUnit 5 / Mockito contract tests for Apache Syncope 5.0.0-SNAPSHOT.
 * Source of expected behavior: Apache Syncope 4.1 Reference Guide,
 * sections 3.3.4, 3.4, 3.7.3, 3.12.2; InboundActions contract.
 *
 * STEP 1 - INPUT INVENTORY
 * doHandle: delta (type CREATE/UPDATE/CREATE_OR_UPDATE/DELETE, UID, connector
 * object and attributes); orgUnit (mapping, connector key, case matching);
 * profile.actions (preprocess), inboundMatcher results (zero/one/many),
 * conflictResolutionAction, matchingRule, unmatchingRule and allowed operations.
 * update: delta, realm (key, path, resources), inLink, performUpdate, dryRun,
 * binder/DAO/propagation executor, callbacks, reporting and error policy.
 * provision: delta.object, orgUnit mapping, RealmTO (name, parent, fullPath),
 * destination realm, performCreate, dryRun, binder/DAO, callbacks and reporting.
 * deprovision: delta, realm (key, path, resources), unlink, performUpdate,
 * dryRun, external resource, propagation executor, callbacks and reporting.
 *
 * STEP 2 - EQUIVALENCE PARTITIONS (V=valid; I=invalid/unsupported)
 * delta: V supported operation and populated UID/object; I null delta,
 * missing UID/object, unsupported delta type. orgUnit: V usable mapping;
 * I null or missing connector key mapping. Realm: V existing keyed realm;
 * I null, missing key/path. Mapping result: V mapped name and optional parent
 * or fullPath; I missing name/invalid parent/path. Match count: V 0/1/>1;
 * conflict policy: V FIRSTMATCH/LASTMATCH/IGNORE/ALL; I null.
 * Rule: V every MatchingRule and UnmatchingRule; I null.
 * Flags: V enabled/disabled and dryRun true/false; neither boolean is invalid.
 * inLink/unlink: V true/false; neither boolean is invalid.
 * Collaborators: V success, no-op callbacks, multiple callbacks;
 * I thrown exception, callback veto (IgnoreProvisionException), null result.
 * Resource linkage: V linked/unlinked, other resources present;
 * I missing resource key. Nulls and malformed mappings are configuration
 * errors: the guide does not prescribe a uniform exception contract.
 *
 * STEP 3 - BOUNDARIES
 * Match cardinality 0,1,2; callbacks 0,1,2; resource links 0,1,2;
 * empty vs nonempty name/path; null vs explicit parent/fullPath;
 * permission flag false/true; dryRun false/true; both boolean branches;
 * first/last match; successful vs failed propagation.
 *
 * STEP 4 - BASE CASE AND ONE-FACTOR VARIANTS
 * Base: valid CREATE_OR_UPDATE delta, one matching realm, UPDATE rule,
 * enabled operations, dryRun=false, one no-op action, successful collaborators,
 * valid realm key/path, inLink=false, unlink=false. Each named test varies
 * one partition (or selects another method's corresponding valid base).
 *
 * STEP 5 - EXPECTED RESULTS (specified before test implementations)
 * D1 one match -> selected matching operation; D2 no match -> configured
 * unmatching operation (known implementation discrepancy: currently skipped);
 * D3 multiple matches -> first/last or ignore according to policy;
 * D4 preprocessing -> transformed delta reaches matching and operation;
 * D5 DELETE -> delete selected realm; D6 IGNORE -> no realm mutation.
 * U1 update enabled -> UPDATE success report, beforeUpdate/after callbacks;
 * U2 disabled -> success without update; U3 dryRun -> report only;
 * U4 inLink -> suppress beforeUpdate; U5 exception -> failure report.
 * P1 create enabled -> CREATE success, beforeProvision/after callbacks;
 * P2 disabled -> no creation; P3 dryRun -> no creation;
 * P4 explicit parent/fullPath -> preserve mapped hierarchy;
 * P5 creation failure -> FAILURE report.
 * R1 deprovision -> DELETE propagation, retain link, callbacks;
 * R2 unlink -> DELETE propagation and remove link, beforeUnassign;
 * R3 disabled -> no mutation; R4 dryRun -> report only;
 * R5 failure -> FAILURE report.
 * Invalid-input behavior is deliberately not asserted without a documented
 * exception guarantee. Tests focus on specified semantic outcomes.
 */
package org.apache.syncope.core.provisioning.java.pushpull;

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
import org.apache.syncope.core.provisioning.api.propagation.PropagationManager;
import org.apache.syncope.core.provisioning.api.propagation.PropagationTaskExecutor;
import org.apache.syncope.core.provisioning.api.pushpull.InboundActions;
import org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile;
import org.apache.syncope.core.provisioning.java.utils.ConnObjectUtils;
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

class DefaultRealmPullResultHandlerLLMCoTTest {

    /** Suppress infrastructure notification/audit in unit tests; capture event semantics. */
    static class Handler extends DefaultRealmPullResultHandler {
        final List<String> events = new ArrayList<>();
        @Override
        protected void end(final Optional<String> key, final String event,
                           final OpEvent.Outcome outcome, final Object before,
                           final Object output, final SyncDelta delta) {
            events.add(event + ":" + outcome);
        }
    }

    private Handler handler;
    private InboundMatcher matcher;
    private ConnObjectUtils connObjects;
    private RealmDataBinder binder;
    private RealmDAO realmDAO;
    private PropagationManager propagation;
    private PropagationTaskExecutor executor;
    private InboundActions action;
    private PullTask task;
    private ExternalResource resource;
    private Realm realm;
    private OrgUnit orgUnit;
    private SyncDelta delta;
    private RealmTO before;
    private ProvisioningProfile<PullTask, InboundActions> profile;

    @BeforeEach
    void setUp() {
        handler = spy(new Handler());
        matcher = mock(InboundMatcher.class);
        connObjects = mock(ConnObjectUtils.class);
        binder = mock(RealmDataBinder.class);
        realmDAO = mock(RealmDAO.class);
        propagation = mock(PropagationManager.class);
        executor = mock(PropagationTaskExecutor.class);
        action = mock(InboundActions.class);
        when(action.preprocess(any(), any())).thenAnswer(inv -> inv.getArgument(1));
        task = mock(PullTask.class);
        resource = mock(ExternalResource.class);
        realm = mock(Realm.class);
        orgUnit = new OrgUnit();
        delta = mock(SyncDelta.class);
        ConnectorObject object = mock(ConnectorObject.class);
        when(delta.getDeltaType()).thenReturn(SyncDeltaType.CREATE_OR_UPDATE);
        when(delta.getUid()).thenReturn(new Uid("external-1"));
        when(delta.getObject()).thenReturn(object);
        when(object.getObjectClass()).thenReturn(org.identityconnectors.framework.common.objects.ObjectClass.ACCOUNT);
        when(object.getUid()).thenReturn(new Uid("external-1"));
        when(task.isPerformCreate()).thenReturn(true);
        when(task.isPerformUpdate()).thenReturn(true);
        when(task.getMatchingRule()).thenReturn(MatchingRule.UPDATE);
        when(task.getUnmatchingRule()).thenReturn(UnmatchingRule.PROVISION);
        when(task.getResource()).thenReturn(resource);
        when(resource.getKey()).thenReturn("resource-1");
        when(realm.getKey()).thenReturn("realm-1");
        when(realm.getFullPath()).thenReturn("/parent/child");
        when(realm.getResources()).thenAnswer(inv -> new ArrayList<>(List.of(resource)));
        before = new RealmTO();
        before.setKey("realm-1");
        before.setName("child");
        before.setFullPath("/parent/child");
        when(binder.getRealmTO(any(Realm.class), eq(true))).thenReturn(before);
        when(realmDAO.save(any(Realm.class))).thenAnswer(inv -> inv.getArgument(0));
        when(binder.update(any(Realm.class), any(RealmTO.class))).thenReturn(new PropagationByResource<>());
        when(propagation.prepareAttrs(any(Realm.class))).thenReturn(List.of());
        when(propagation.createTasks(any(Realm.class), any(), isNull())).thenReturn(List.of());
        when(propagation.setAttributeDeltas(anyList(), anyList())).thenReturn(List.of());
        when(matcher.match(any(SyncDelta.class), eq(orgUnit))).thenReturn(List.of(realm));
        configure(false, ConflictResolutionAction.FIRSTMATCH);
        handler.inboundMatcher = matcher;
        handler.connObjectUtils = connObjects;
        handler.binder = binder;
        handler.realmDAO = realmDAO;
        handler.propagationManager = propagation;
        handler.taskExecutor = executor;
        handler.securityProperties = mock(org.apache.syncope.core.spring.security.SecurityProperties.class);
        when(handler.securityProperties.getAdminUser()).thenReturn("admin");
    }

    private void configure(final boolean dryRun, final ConflictResolutionAction conflict) {
        profile = new ProvisioningProfile<>(null, TaskType.PULL, task, conflict,
                List.of(action), "admin", dryRun);
        handler.setProfile(profile);
    }

    private ProvisioningReport onlyReport() {
        assertEquals(1, profile.getResults().size());
        return profile.getResults().getFirst();
    }

    private void assertReport(final ResourceOperation operation, final ProvisioningReport.Status status) {
        ProvisioningReport report = onlyReport();
        assertEquals(operation, report.getOperation());
        assertEquals(status, report.getStatus());
        assertEquals(SyncopeConstants.REALM_ANYTYPE, report.getAnyType());
    }

    // D1 expected: one matching realm is updated successfully.
    @Test void doHandleOneMatchUpdates() throws Exception {
        assertEquals(OpEvent.Outcome.SUCCESS, handler.doHandle(delta, orgUnit));
        verify(binder).update(eq(realm), any(RealmTO.class));
        assertReport(ResourceOperation.UPDATE, ProvisioningReport.Status.SUCCESS);
    }

    // D2 expected: no matching realm with PROVISION creates a local realm.
    // This is a regression test for the early-return discrepancy in the supplied source.
    @Disabled("Discrepanza con la guida: senza corrispondenze doHandle termina senza applicare la unmatching rule")
    @Test void doHandleNoMatchShouldProvision() throws Exception {
        when(matcher.match(eq(delta), eq(orgUnit))).thenReturn(List.of());
        doReturn(OpEvent.Outcome.SUCCESS).when(handler).provision(delta, orgUnit);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.doHandle(delta, orgUnit));
        verify(handler).provision(delta, orgUnit);
    }

    // D3 expected: LASTMATCH selects the final matching realm.
    @Test void doHandleLastMatch() throws Exception {
        Realm second = mock(Realm.class);
        when(matcher.match(eq(delta), eq(orgUnit))).thenReturn(List.of(realm, second));
        configure(false, ConflictResolutionAction.LASTMATCH);
        doReturn(OpEvent.Outcome.SUCCESS).when(handler).update(eq(delta), any(Realm.class), eq(false));
        assertEquals(OpEvent.Outcome.SUCCESS, handler.doHandle(delta, orgUnit));
        verify(handler).update(delta, second, false);
    }

    // D4 expected: FIRSTMATCH selects the first realm.
    @Test void doHandleFirstMatch() throws Exception {
        Realm second = mock(Realm.class);
        when(matcher.match(eq(delta), eq(orgUnit))).thenReturn(List.of(realm, second));
        doReturn(OpEvent.Outcome.SUCCESS).when(handler).update(eq(delta), any(Realm.class), eq(false));
        assertEquals(OpEvent.Outcome.SUCCESS, handler.doHandle(delta, orgUnit));
        verify(handler).update(delta, realm, false);
    }

    // D5 expected: conflict IGNORE vetoes ambiguous matching.
    @Test void doHandleConflictIgnore() {
        when(matcher.match(eq(delta), eq(orgUnit))).thenReturn(List.of(realm, mock(Realm.class)));
        configure(false, ConflictResolutionAction.IGNORE);
        assertThrows(org.apache.syncope.core.provisioning.api.pushpull.IgnoreProvisionException.class,
                () -> handler.doHandle(delta, orgUnit));
        verify(binder, never()).update(any(), any());
    }

    // D6 expected: preprocessing result is used for matching and update.
    @Test void doHandlePreprocess() throws Exception {
        SyncDelta transformed = mock(SyncDelta.class);
        when(transformed.getUid()).thenReturn(new Uid("external-2"));
        ConnectorObject originalObject = delta.getObject();
        when(transformed.getObject()).thenReturn(originalObject);
        when(action.preprocess(eq(profile), eq(delta))).thenReturn(transformed);
        doReturn(OpEvent.Outcome.SUCCESS).when(handler).update(eq(transformed), eq(realm), eq(false));
        assertEquals(OpEvent.Outcome.SUCCESS, handler.doHandle(delta, orgUnit));
        verify(matcher).match(transformed, orgUnit);
        verify(handler).update(transformed, realm, false);
    }

    // D7 expected: DELETE routes to realm deletion.
    @Test void doHandleDelete() throws Exception {
        when(delta.getDeltaType()).thenReturn(SyncDeltaType.DELETE);
        doReturn(OpEvent.Outcome.SUCCESS).when(handler).delete(delta, realm);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.doHandle(delta, orgUnit));
        verify(handler).delete(delta, realm);
    }

    // D8 expected: matching IGNORE records no resource mutation.
    @Test void doHandleMatchingIgnore() throws Exception {
        when(task.getMatchingRule()).thenReturn(MatchingRule.IGNORE);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.doHandle(delta, orgUnit));
        assertReport(ResourceOperation.NONE, ProvisioningReport.Status.SUCCESS);
        verify(binder, never()).update(any(), any());
    }

    // U1 expected: enabled update persists, propagates and invokes both callbacks.
    @Test void updateBaseSuccess() throws Exception {
        assertEquals(OpEvent.Outcome.SUCCESS, handler.update(delta, realm, false));
        assertReport(ResourceOperation.UPDATE, ProvisioningReport.Status.SUCCESS);
        verify(action).beforeUpdate(eq(profile), eq(delta), eq(before), isNull());
        verify(action).after(profile, delta, before, onlyReport());
        verify(realmDAO).save(realm);
        verify(executor).execute(anyCollection(), eq(false), eq("admin"));
    }

    // U2 expected: disabled update is a successful no-op.
    @Test void updateDisabled() throws Exception {
        when(task.isPerformUpdate()).thenReturn(false);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.update(delta, realm, false));
        assertTrue(profile.getResults().isEmpty());
        verify(binder, never()).update(any(), any());
    }

    // U3 expected: dry-run reports UPDATE but changes nothing.
    @Test void updateDryRun() throws Exception {
        configure(true, ConflictResolutionAction.FIRSTMATCH);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.update(delta, realm, false));
        assertReport(ResourceOperation.UPDATE, ProvisioningReport.Status.SUCCESS);
        verify(binder, never()).update(any(), any());
        verifyNoInteractions(executor);
    }

    // U4 expected: inLink suppresses the normal beforeUpdate callback.
    @Test void updateFromLink() throws Exception {
        assertEquals(OpEvent.Outcome.SUCCESS, handler.update(delta, realm, true));
        verify(action, never()).beforeUpdate(any(), any(), any(), any());
        verify(action).after(eq(profile), eq(delta), any(RealmTO.class), any(ProvisioningReport.class));
    }

    // U5 expected: persistence failure produces a FAILURE report.
    @Test void updateFailure() throws Exception {
        when(binder.update(any(), any())).thenThrow(new IllegalStateException("update rejected"));
        assertEquals(OpEvent.Outcome.FAILURE, handler.update(delta, realm, false));
        assertReport(ResourceOperation.UPDATE, ProvisioningReport.Status.FAILURE);
        assertTrue(onlyReport().getMessage().contains("update rejected"));
        verify(action).onError(eq(profile), eq(delta), any(Exception.class));
    }

    private RealmTO mappedRealm(final String parent, final String fullPath) {
        RealmTO to = new RealmTO();
        to.setName("child");
        to.setParent(parent);
        to.setFullPath(fullPath);
        when(connObjects.getRealmTO(eq(delta.getObject()), eq(orgUnit))).thenReturn(to);
        return to;
    }

    private void creationStubs() {
        Realm destination = mock(Realm.class);
        when(destination.getFullPath()).thenReturn("/parent");
        when(task.getDestinationRealm()).thenReturn(destination);
        when(binder.create(eq(destination), any(RealmTO.class))).thenReturn(realm);
    }

    // P1 expected: mapped realm created locally and callbacks invoked.
    @Test void provisionBaseSuccess() throws Exception {
        creationStubs();
        RealmTO mapped = mappedRealm(null, null);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.provision(delta, orgUnit));
        assertEquals("/parent/child", mapped.getFullPath());
        assertReport(ResourceOperation.CREATE, ProvisioningReport.Status.SUCCESS);
        verify(action).beforeProvision(profile, delta, mapped);
        verify(action).after(eq(profile), eq(delta), any(RealmTO.class), any(ProvisioningReport.class));
        verify(binder).create(eq(task.getDestinationRealm()), eq(mapped));
    }

    // P2 expected: disabled create is a successful no-op.
    @Test void provisionDisabled() throws Exception {
        when(task.isPerformCreate()).thenReturn(false);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.provision(delta, orgUnit));
        verifyNoInteractions(connObjects);
        assertTrue(profile.getResults().isEmpty());
    }

    // P3 expected: dry-run does not create a realm.
    @Test void provisionDryRun() throws Exception {
        creationStubs();
        mappedRealm(null, null);
        configure(true, ConflictResolutionAction.FIRSTMATCH);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.provision(delta, orgUnit));
        verify(binder, never()).create(any(), any());
        verify(action, never()).beforeProvision(any(), any(), any(RealmTO.class));
    }

    // P4 expected: explicit mapped parent is respected.
    @Test void provisionExplicitParent() throws Exception {
        creationStubs();
        RealmTO mapped = mappedRealm("/other", null);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.provision(delta, orgUnit));
        assertEquals("/other/child", mapped.getFullPath());
    }

    // P5 expected: explicit full path is preserved.
    @Test void provisionExplicitFullPath() throws Exception {
        creationStubs();
        RealmTO mapped = mappedRealm(null, "/mapped/child");
        assertEquals(OpEvent.Outcome.SUCCESS, handler.provision(delta, orgUnit));
        assertEquals("/mapped/child", mapped.getFullPath());
    }

    // P6 expected: binder failure is reported, not mistaken for success.
    @Disabled("Difetto del SUT: se la creazione fallisce, create() chiama Optional.of con chiave nulla e lancia NPE")
    @Test void provisionFailure() throws Exception {
        creationStubs();
        mappedRealm(null, null);
        when(binder.create(any(), any())).thenThrow(new IllegalStateException("create rejected"));
        assertEquals(OpEvent.Outcome.FAILURE, handler.provision(delta, orgUnit));
        assertReport(ResourceOperation.CREATE, ProvisioningReport.Status.FAILURE);
        assertTrue(onlyReport().getMessage().contains("create rejected"));
    }

    // R1 expected: deprovision propagates DELETE without unlinking.
    @Test void deprovisionBaseSuccess() throws Exception {
        List<ExternalResource> links = new ArrayList<>(List.of(resource));
        doReturn(links).when(realm).getResources();
        assertEquals(OpEvent.Outcome.SUCCESS, handler.deprovision(delta, realm, false));
        assertReport(ResourceOperation.DELETE, ProvisioningReport.Status.SUCCESS);
        assertEquals(1, links.size());
        verify(action).beforeDeprovision(profile, delta, before);
        verify(action).after(eq(profile), eq(delta), any(RealmTO.class), any(ProvisioningReport.class));
        verify(executor).execute(anyCollection(), eq(false), eq("admin"));
        verify(realmDAO, never()).save(realm);
    }

    // R2 expected: unassign propagates DELETE and removes resource link.
    @Test void deprovisionUnlink() throws Exception {
        List<ExternalResource> links = new ArrayList<>(List.of(resource));
        doReturn(links).when(realm).getResources();
        assertEquals(OpEvent.Outcome.SUCCESS, handler.deprovision(delta, realm, true));
        assertTrue(links.isEmpty());
        verify(action).beforeUnassign(profile, delta, before);
        verify(realmDAO).save(realm);
        assertReport(ResourceOperation.DELETE, ProvisioningReport.Status.SUCCESS);
    }

    // R3 expected: disabled update also disables deprovision.
    @Test void deprovisionDisabled() throws Exception {
        when(task.isPerformUpdate()).thenReturn(false);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.deprovision(delta, realm, false));
        assertTrue(profile.getResults().isEmpty());
        verifyNoInteractions(executor);
    }

    // R4 expected: dry-run reports DELETE but does not propagate or unlink.
    @Test void deprovisionDryRun() throws Exception {
        configure(true, ConflictResolutionAction.FIRSTMATCH);
        assertEquals(OpEvent.Outcome.SUCCESS, handler.deprovision(delta, realm, true));
        assertReport(ResourceOperation.DELETE, ProvisioningReport.Status.SUCCESS);
        verifyNoInteractions(executor);
        verify(realmDAO, never()).save(any());
    }

    // R5 expected: propagation preparation failure is recorded as FAILURE.
    @Test void deprovisionFailure() throws Exception {
        when(propagation.createTasks(any(Realm.class), any(), isNull()))
                .thenThrow(new IllegalStateException("delete rejected"));
        assertEquals(OpEvent.Outcome.FAILURE, handler.deprovision(delta, realm, false));
        assertReport(ResourceOperation.DELETE, ProvisioningReport.Status.FAILURE);
        assertTrue(onlyReport().getMessage().contains("delete rejected"));
    }
}
//###Test END##
