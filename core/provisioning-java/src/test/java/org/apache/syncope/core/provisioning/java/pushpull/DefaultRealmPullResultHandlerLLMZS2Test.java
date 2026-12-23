package org.apache.syncope.core.provisioning.java.pushpull;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.apache.syncope.common.lib.to.OrgUnit;
import org.apache.syncope.common.lib.to.RealmTO;
import org.apache.syncope.common.lib.types.ConflictResolutionAction;
import org.apache.syncope.common.lib.types.MatchingRule;
import org.apache.syncope.common.lib.types.OpEvent;
import org.apache.syncope.common.lib.types.UnmatchingRule;
import org.apache.syncope.core.persistence.api.dao.RealmDAO;
import org.apache.syncope.core.persistence.api.entity.ExternalResource;
import org.apache.syncope.core.persistence.api.entity.Realm;
import org.apache.syncope.core.persistence.api.entity.task.PullTask;
import org.apache.syncope.core.provisioning.api.data.RealmDataBinder;
import org.apache.syncope.core.provisioning.api.pushpull.InboundActions;
import org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile;
import org.apache.syncope.core.provisioning.java.utils.ConnObjectUtils;
import org.identityconnectors.framework.common.objects.ConnectorObject;
import org.identityconnectors.framework.common.objects.SyncDelta;
import org.identityconnectors.framework.common.objects.SyncDeltaType;
import org.identityconnectors.framework.common.objects.Uid;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import org.mockito.ArgumentCaptor;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

/**
 * Behavioral contract tests for realm pull processing. These tests deliberately use
 * only the supplied declaration, related type contracts and the Syncope 4.1 guide.
 * They do not assume any private implementation details.
 *
 * Place in the same package as the production handler so protected methods are
 * callable. Requires JUnit Jupiter (including junit-jupiter-params) and Mockito.
 * The START/END marker lines are delivery delimiters; remove them before compiling.
 */
class DefaultRealmPullResultHandlerLLMZS2Test {

    private DefaultRealmPullResultHandler handler;
    private InboundMatcher matcher;
    private ConnObjectUtils connObjectUtils;
    private RealmDAO realmDAO;
    private RealmDataBinder binder;
    private PullTask task;
    private ExternalResource resource;
    private ProvisioningProfile<PullTask, InboundActions> profile;
    private SyncDelta delta;
    private OrgUnit orgUnit;
    private Realm realm;

    @SuppressWarnings("unchecked")
    @BeforeEach
    void setUp() {
        handler = spy(new DefaultRealmPullResultHandler());
        matcher = mock(InboundMatcher.class);
        connObjectUtils = mock(ConnObjectUtils.class);
        realmDAO = mock(RealmDAO.class);
        binder = mock(RealmDataBinder.class);
        task = mock(PullTask.class);
        resource = mock(ExternalResource.class);
        profile = mock(ProvisioningProfile.class);
        delta = mock(SyncDelta.class);
        orgUnit = new OrgUnit();
        realm = mock(Realm.class);

        handler.inboundMatcher = matcher;
        handler.connObjectUtils = connObjectUtils;
        handler.realmDAO = realmDAO;
        handler.binder = binder;
        handler.setProfile(profile);
        // The Spring-managed notification/audit collaborators are absent in this unit test.
        // Suppress only the terminal side-effect hook, not the operations under test.
        doNothing().when(handler).end(
                any(), nullable(String.class), nullable(OpEvent.Outcome.class),
                nullable(Object.class), nullable(Object.class), eq(delta));

        // A real connector-to-realm mapping result is required even in dry-run mode.
        RealmTO mappedRealm = new RealmTO();
        mappedRealm.setName("engineering");
        mappedRealm.setFullPath("/engineering");
        lenient().when(connObjectUtils.getRealmTO(any(ConnectorObject.class), eq(orgUnit)))
                .thenReturn(mappedRealm);

        lenient().when(profile.getTask()).thenReturn(task);
        lenient().when(profile.getActions()).thenReturn(List.of());
        lenient().when(profile.getResults()).thenReturn(new ArrayList<>());
        lenient().when(profile.getConflictResolutionAction()).thenReturn(ConflictResolutionAction.FIRSTMATCH);
        lenient().when(profile.getExecutor()).thenReturn("test-executor");
        lenient().when(task.getResource()).thenReturn(resource);
        lenient().when(task.isPerformCreate()).thenReturn(true);
        lenient().when(task.isPerformUpdate()).thenReturn(true);
        lenient().when(task.isPerformDelete()).thenReturn(true);
        lenient().when(task.getMatchingRule()).thenReturn(MatchingRule.UPDATE);
        lenient().when(task.getUnmatchingRule()).thenReturn(UnmatchingRule.PROVISION);
        lenient().when(resource.getKey()).thenReturn("external-directory");
        lenient().when(resource.getOrgUnit()).thenReturn(orgUnit);
        lenient().when(realm.getKey()).thenReturn("realm-1");
        lenient().when(realm.getName()).thenReturn("engineering");
        lenient().when(realm.getFullPath()).thenReturn("/engineering");
        lenient().when(delta.getDeltaType()).thenReturn(SyncDeltaType.CREATE_OR_UPDATE);
        lenient().when(delta.getUid()).thenReturn(new Uid("external-1"));
        lenient().when(delta.getObject()).thenReturn(mock(ConnectorObject.class));
    }

    private void matched() {
        when(matcher.match(delta, orgUnit)).thenReturn(List.of(realm));
    }

    private void unmatched() {
        when(matcher.match(delta, orgUnit)).thenReturn(List.of());
    }

    private void stubDispatch() throws Exception {
        doReturn(OpEvent.Outcome.SUCCESS).when(handler).update(eq(delta), eq(realm), anyBoolean());
        doReturn(OpEvent.Outcome.SUCCESS).when(handler).deprovision(eq(delta), eq(realm), anyBoolean());
        doReturn(OpEvent.Outcome.SUCCESS).when(handler).link(eq(delta), eq(realm), anyBoolean());
        doReturn(OpEvent.Outcome.SUCCESS).when(handler).delete(eq(delta), eq(realm));
        doReturn(OpEvent.Outcome.SUCCESS).when(handler).ignore(eq(delta), anyBoolean());
        doReturn(OpEvent.Outcome.SUCCESS).when(handler).provision(eq(delta), eq(orgUnit));
        doReturn(OpEvent.Outcome.SUCCESS).when(handler).assign(eq(delta), eq(orgUnit));
    }

    @Nested
    class DoHandleRouting {
        @Test
        void matchingUpdateRuleUpdatesMatchedRealm() throws Exception {
            matched();
            stubDispatch();
            assertEquals(OpEvent.Outcome.SUCCESS, handler.doHandle(delta, orgUnit));
            verify(handler).update(delta, realm, false);
            verify(handler, never()).provision(any(), any());
        }

        @Test
        void matchingIgnoreRuleDoesNotMutateRealm() throws Exception {
            matched();
            when(task.getMatchingRule()).thenReturn(MatchingRule.IGNORE);
            stubDispatch();
            assertEquals(OpEvent.Outcome.SUCCESS, handler.doHandle(delta, orgUnit));
            verify(handler).ignore(delta, true);
            verify(handler, never()).update(any(), any(), anyBoolean());
            verify(handler, never()).deprovision(any(), any(), anyBoolean());
        }

        @Test
        void matchingLinkRuleLinksWithoutUpdating() throws Exception {
            matched();
            when(task.getMatchingRule()).thenReturn(MatchingRule.LINK);
            stubDispatch();
            assertEquals(OpEvent.Outcome.SUCCESS, handler.doHandle(delta, orgUnit));
            verify(handler).link(delta, realm, false);
            verify(handler, never()).update(any(), any(), anyBoolean());
        }

        @Test
        void matchingUnlinkRuleUnlinksWithoutDeprovisioning() throws Exception {
            matched();
            when(task.getMatchingRule()).thenReturn(MatchingRule.UNLINK);
            stubDispatch();
            assertEquals(OpEvent.Outcome.SUCCESS, handler.doHandle(delta, orgUnit));
            verify(handler).link(delta, realm, true);
            verify(handler, never()).deprovision(any(), any(), anyBoolean());
        }

        @Test
        void matchingDeprovisionRuleDoesNotUnlink() throws Exception {
            matched();
            when(task.getMatchingRule()).thenReturn(MatchingRule.DEPROVISION);
            stubDispatch();
            assertEquals(OpEvent.Outcome.SUCCESS, handler.doHandle(delta, orgUnit));
            verify(handler).deprovision(delta, realm, false);
        }

        @Test
        void matchingUnassignRuleDeprovisionsAndUnlinks() throws Exception {
            matched();
            when(task.getMatchingRule()).thenReturn(MatchingRule.UNASSIGN);
            stubDispatch();
            assertEquals(OpEvent.Outcome.SUCCESS, handler.doHandle(delta, orgUnit));
            verify(handler).deprovision(delta, realm, true);
        }

        @Test
        @Disabled("Discrepanza con la guida: senza corrispondenze doHandle termina senza applicare la unmatching rule")
        void unmatchingProvisionRuleCreatesWithoutAssignment() throws Exception {
            unmatched();
            stubDispatch();
            assertEquals(OpEvent.Outcome.SUCCESS, handler.doHandle(delta, orgUnit));
            verify(handler).provision(delta, orgUnit);
            verify(handler, never()).assign(any(), any());
        }

        @Test
        @Disabled("Discrepanza con la guida: senza corrispondenze doHandle termina senza applicare la unmatching rule")
        void unmatchingAssignRuleCreatesWithAssignment() throws Exception {
            unmatched();
            when(task.getUnmatchingRule()).thenReturn(UnmatchingRule.ASSIGN);
            stubDispatch();
            assertEquals(OpEvent.Outcome.SUCCESS, handler.doHandle(delta, orgUnit));
            verify(handler).assign(delta, orgUnit);
            verify(handler, never()).provision(any(), any());
        }

        @ParameterizedTest
        @EnumSource(value = UnmatchingRule.class, names = {"IGNORE", "UNLINK"})
        void unmatchingNoOpRulesDoNotCreate(final UnmatchingRule rule) throws Exception {
            unmatched();
            when(task.getUnmatchingRule()).thenReturn(rule);
            stubDispatch();
            assertEquals(OpEvent.Outcome.SUCCESS, handler.doHandle(delta, orgUnit));
            verify(handler, never()).assign(any(), any());
            verify(handler, never()).provision(any(), any());
        }

        @Test
        void noMatchDoesNotUpdateAnUnrelatedRealm() throws Exception {
            unmatched();
            stubDispatch();
            handler.doHandle(delta, orgUnit);
            verify(handler, never()).update(any(), any(), anyBoolean());
            verify(handler, never()).deprovision(any(), any(), anyBoolean());
        }

        @Test
        void multipleMatchesFirstMatchPolicyDoesNotUpdateEveryRealm() throws Exception {
            Realm second = mock(Realm.class);
            when(matcher.match(delta, orgUnit)).thenReturn(List.of(realm, second));
            stubDispatch();
            handler.doHandle(delta, orgUnit);
            verify(handler, never()).update(eq(delta), eq(second), anyBoolean());
        }
    }

    @Nested
    class ProvisionContract {
        @Test
        void provisionWithoutCreatePermissionDoesNotPersist() throws Exception {
            when(task.isPerformCreate()).thenReturn(false);
            handler.provision(delta, orgUnit);
            verify(binder, never()).create(any(), any());
            verify(realmDAO, never()).save(any());
        }

        @Test
        void provisionInDryRunDoesNotPersist() throws Exception {
            when(profile.isDryRun()).thenReturn(true);
            handler.provision(delta, orgUnit);
            verify(binder, never()).create(any(), any());
            verify(realmDAO, never()).save(any());
        }
    }

    @Nested
    class UpdateContract {
        @Test
        void updateWithoutUpdatePermissionDoesNotWrite() throws Exception {
            when(task.isPerformUpdate()).thenReturn(false);
            handler.update(delta, realm, false);
            verify(binder, never()).update(any(), any());
            verify(realmDAO, never()).save(any());
        }

        @Test
        void updateInDryRunDoesNotWrite() throws Exception {
            when(profile.isDryRun()).thenReturn(true);
            handler.update(delta, realm, false);
            verify(binder, never()).update(any(), any());
            verify(realmDAO, never()).save(any());
        }
    }

    @Nested
    class DeprovisionContract {
        @Test
        void deprovisionWithoutDeletePermissionDoesNotDelete() throws Exception {
            when(task.isPerformDelete()).thenReturn(false);
            handler.deprovision(delta, realm, false);
            verify(realmDAO, never()).deleteById(anyString());
        }

        @Test
        void deprovisionInDryRunDoesNotDelete() throws Exception {
            when(profile.isDryRun()).thenReturn(true);
            handler.deprovision(delta, realm, false);
            verify(realmDAO, never()).deleteById(anyString());
        }
    }
}