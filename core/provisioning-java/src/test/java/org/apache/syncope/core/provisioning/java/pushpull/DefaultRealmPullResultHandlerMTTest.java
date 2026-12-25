package org.apache.syncope.core.provisioning.java.pushpull;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyBoolean;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.notNull;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.spy;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

import java.util.List;
import org.apache.syncope.common.lib.SyncopeConstants;
import org.apache.syncope.common.lib.to.Item;
import org.apache.syncope.common.lib.to.OrgUnit;
import org.apache.syncope.common.lib.to.ProvisioningReport;
import org.apache.syncope.common.lib.to.RealmTO;
import org.apache.syncope.common.lib.types.ConflictResolutionAction;
import org.apache.syncope.common.lib.types.EntityViolationType;
import org.apache.syncope.common.lib.types.MappingPurpose;
import org.apache.syncope.common.lib.types.MatchingRule;
import org.apache.syncope.common.lib.types.OpEvent;
import org.apache.syncope.common.lib.types.ResourceOperation;
import org.apache.syncope.common.lib.types.TaskType;
import org.apache.syncope.common.lib.types.UnmatchingRule;
import org.apache.syncope.core.persistence.api.attrvalue.InvalidEntityException;
import org.apache.syncope.core.persistence.api.dao.RealmDAO;
import org.apache.syncope.core.persistence.api.entity.ExternalResource;
import org.apache.syncope.core.persistence.api.entity.Realm;
import org.apache.syncope.core.persistence.api.entity.task.PullTask;
import org.apache.syncope.core.provisioning.api.AuditManager;
import org.apache.syncope.core.provisioning.api.Connector;
import org.apache.syncope.core.provisioning.api.data.RealmDataBinder;
import org.apache.syncope.core.provisioning.api.notification.NotificationManager;
import org.apache.syncope.core.provisioning.api.propagation.PropagationManager;
import org.apache.syncope.core.provisioning.api.propagation.PropagationTaskExecutor;
import org.apache.syncope.core.provisioning.api.pushpull.IgnoreProvisionException;
import org.apache.syncope.core.provisioning.api.pushpull.InboundActions;
import org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile;
import org.apache.syncope.core.provisioning.java.utils.ConnObjectUtils;
import org.apache.syncope.core.spring.security.SecurityProperties;
import org.identityconnectors.framework.common.objects.ConnectorObject;
import org.identityconnectors.framework.common.objects.ConnectorObjectBuilder;
import org.identityconnectors.framework.common.objects.Name;
import org.identityconnectors.framework.common.objects.ObjectClass;
import org.identityconnectors.framework.common.objects.SyncDelta;
import org.identityconnectors.framework.common.objects.SyncDeltaBuilder;
import org.identityconnectors.framework.common.objects.SyncDeltaType;
import org.identityconnectors.framework.common.objects.SyncToken;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class DefaultRealmPullResultHandlerMTTest {

    private static final String REALM_NAME = "vendite";

    private static final String REALM_KEY = "r1";

    private static final String REALM_PATH = "/vendite";

    private static final ObjectClass OU = new ObjectClass("organizationalUnit");

    @Mock
    private InboundMatcher inboundMatcher;

    @Mock
    private ConnObjectUtils connObjectUtils;

    @Mock
    private RealmDAO realmDAO;

    @Mock
    private RealmDataBinder binder;

    @Mock
    private NotificationManager notificationManager;

    @Mock
    private AuditManager auditManager;

    @Mock
    private PropagationManager propagationManager;

    @Mock
    private PropagationTaskExecutor taskExecutor;

    @Mock
    private SecurityProperties securityProperties;

    @Mock
    private Connector connector;

    @Mock
    private PullTask task;

    @Mock
    private ExternalResource resource;

    @Mock
    private Realm rootRealm;

    @Mock
    private Realm matchingRealm;

    @InjectMocks
    private DefaultRealmPullResultHandler handler;

    private InboundActions actions;

    private ProvisioningProfile<PullTask, InboundActions> profile;

    private SyncDelta delta;

    private OrgUnit orgUnit;

    @BeforeEach
    void setUp() {
        actions = spy(new InboundActions() {
        });
        useProfile(ConflictResolutionAction.FIRSTMATCH, false);

        delta = new SyncDeltaBuilder().
                setDeltaType(SyncDeltaType.CREATE_OR_UPDATE).
                setToken(new SyncToken(1)).
                setObject(externalObject()).
                build();

        orgUnit = new OrgUnit();
        orgUnit.setObjectClass(OU.getObjectClassValue());
        Item keyItem = new Item();
        keyItem.setIntAttrName("name");
        keyItem.setExtAttrName(Name.NAME);
        keyItem.setConnObjectKey(true);
        keyItem.setPurpose(MappingPurpose.PULL);
        orgUnit.add(keyItem);

        lenient().when(inboundMatcher.match(delta, orgUnit)).thenReturn(List.of(matchingRealm));
        lenient().when(task.getMatchingRule()).thenReturn(MatchingRule.UPDATE);
        lenient().when(task.isPerformUpdate()).thenReturn(true);
        lenient().when(task.getResource()).thenReturn(resource);
        lenient().when(matchingRealm.getName()).thenReturn(REALM_NAME);
        lenient().when(matchingRealm.getParent()).thenReturn(rootRealm);
    }

    private void useProfile(final ConflictResolutionAction conflictResolutionAction, final boolean dryRun) {
        profile = new ProvisioningProfile<>(connector, TaskType.PULL, task,
                conflictResolutionAction, List.of(actions), "admin", dryRun);
        handler.setProfile(profile);
    }

    private static ConnectorObject externalObject() {
        return new ConnectorObjectBuilder().
                setObjectClass(OU).
                setUid(REALM_NAME).
                setName(REALM_NAME).
                build();
    }

    private static RealmTO realmTO(final String fullPath) {
        RealmTO realmTO = new RealmTO();
        realmTO.setKey(REALM_KEY);
        realmTO.setName(REALM_NAME);
        realmTO.setFullPath(fullPath);
        return realmTO;
    }

    private void stubRealmUpdate(final String fullPathAfterUpdate) {
        lenient().when(matchingRealm.getKey()).thenReturn(REALM_KEY);
        lenient().when(matchingRealm.getFullPath()).thenReturn(REALM_PATH);
        lenient().when(realmDAO.save(matchingRealm)).thenReturn(matchingRealm);
        lenient().when(binder.getRealmTO(eq(matchingRealm), anyBoolean())).
                thenReturn(realmTO(REALM_PATH), realmTO(fullPathAfterUpdate));
    }

    private void stubRealmCreation() {
        lenient().when(task.isPerformCreate()).thenReturn(true);
        lenient().when(task.getDestinationRealm()).thenReturn(rootRealm);
        lenient().when(rootRealm.getFullPath()).thenReturn("/");

        RealmTO converted = new RealmTO();
        converted.setName(REALM_NAME);
        converted.setFullPath(REALM_PATH);
        lenient().when(connObjectUtils.getRealmTO(notNull(), eq(orgUnit))).thenReturn(converted);

        Realm createdRealm = mock(Realm.class);
        lenient().when(createdRealm.getKey()).thenReturn("r2");
        lenient().when(binder.create(any(), eq(converted))).thenReturn(createdRealm);
        lenient().when(realmDAO.save(createdRealm)).thenReturn(createdRealm);
        RealmTO createdRealmTO = new RealmTO();
        createdRealmTO.setKey("r2");
        createdRealmTO.setName(REALM_NAME);
        createdRealmTO.setFullPath(REALM_PATH);
        lenient().when(binder.getRealmTO(eq(createdRealm), anyBoolean())).thenReturn(createdRealmTO);
    }

    private ProvisioningReport singleReport() {
        assertEquals(1, profile.getResults().size());
        return profile.getResults().getFirst();
    }

    private void verifyEndEvent(final String op, final OpEvent.Outcome outcome) {
        verify(notificationManager).createTasks(
                any(), eq(OpEvent.CategoryType.PULL), any(), any(), eq(op), eq(outcome), any(), any(), any());
        verify(auditManager).audit(
                any(), any(), eq(OpEvent.CategoryType.PULL), any(), any(), eq(op), eq(outcome), any(), any(), any());
    }

    @Nested
    @DisplayName("doHandle: test sui mutanti sopravvissuti ai test BB e CF")
    class DoHandle {

        @Test
        @DisplayName("MAA1 un solo realm corrispondente, politica dei conflitti IGNORE: realm aggiornato")
        void maa1SingleMatchWithIgnorePolicy() throws Exception {
            useProfile(ConflictResolutionAction.IGNORE, false);
            stubRealmUpdate(REALM_PATH);

            OpEvent.Outcome outcome = handler.doHandle(delta, orgUnit);

            verify(actions, times(1)).beforeUpdate(any(), any(), any(), any());

            assertEquals(OpEvent.Outcome.SUCCESS, outcome);
        }
    }

    @Nested
    @DisplayName("update: test sui mutanti sopravvissuti ai test BB e CF")
    class Update {

        @Test
        @DisplayName("MAB1 percorso del realm modificato dall'aggiornamento: report UPDATE ed evento SUCCESS")
        void mab1UpdateSucceeded() throws Exception {
            stubRealmUpdate("/commerciale");

            OpEvent.Outcome outcome = handler.update(delta, matchingRealm, false);

            ProvisioningReport report = singleReport();
            assertEquals(ResourceOperation.UPDATE, report.getOperation());
            assertEquals(SyncopeConstants.REALM_ANYTYPE, report.getAnyType());
            assertEquals(ProvisioningReport.Status.SUCCESS, report.getStatus());
            assertEquals(REALM_KEY, report.getKey());
            assertEquals("/commerciale", report.getName());

            verifyEndEvent(MatchingRule.toOp(MatchingRule.UPDATE), OpEvent.Outcome.SUCCESS);

            assertEquals(OpEvent.Outcome.SUCCESS, outcome);
        }

        @Test
        @DisplayName("MAB2 realm non valido, nome null: report FAILURE ed evento FAILURE")
        void mab2UpdateFailed() throws Exception {
            stubRealmUpdate(REALM_PATH);
            lenient().when(matchingRealm.getName()).thenReturn(null);
            lenient().when(realmDAO.save(matchingRealm)).thenThrow(
                    new InvalidEntityException(Realm.class, EntityViolationType.InvalidRealm, "invalid realm"));

            OpEvent.Outcome outcome = handler.update(delta, matchingRealm, false);

            ProvisioningReport report = singleReport();
            assertEquals(ProvisioningReport.Status.FAILURE, report.getStatus());
            assertTrue(report.getMessage().contains("invalid realm"), "messaggio: " + report.getMessage());
            assertEquals(REALM_PATH, report.getName());

            verifyEndEvent(MatchingRule.toOp(MatchingRule.UPDATE), OpEvent.Outcome.FAILURE);

            assertEquals(OpEvent.Outcome.FAILURE, outcome);
        }

        @Test
        @DisplayName("MAB3 action che chiede di ignorare il realm: IgnoreProvisionException propagata")
        void mab3ActionRequestsIgnore() throws Exception {
            stubRealmUpdate(REALM_PATH);
            doThrow(new IgnoreProvisionException("da ignorare")).
                    when(actions).beforeUpdate(any(), any(), any(), any());

            assertThrows(IgnoreProvisionException.class, () -> handler.update(delta, matchingRealm, false));
        }

        @Test
        @DisplayName("MAB4 aggiornamento non consentito dal task: evento di fine SUCCESS")
        void mab4UpdateNotPerformed() throws Exception {
            lenient().when(task.isPerformUpdate()).thenReturn(false);

            OpEvent.Outcome outcome = handler.update(delta, matchingRealm, false);

            verifyEndEvent(MatchingRule.toOp(MatchingRule.UPDATE), OpEvent.Outcome.SUCCESS);

            assertEquals(OpEvent.Outcome.SUCCESS, outcome);
        }
    }

    @Nested
    @DisplayName("provision: test sui mutanti sopravvissuti ai test BB e CF")
    class Provision {

        @Test
        @DisplayName("MAC1 creazione non consentita dal task: evento di fine SUCCESS")
        void mac1CreateNotPerformed() throws Exception {
            lenient().when(task.isPerformCreate()).thenReturn(false);

            OpEvent.Outcome outcome = handler.provision(delta, orgUnit);

            verifyEndEvent(UnmatchingRule.toOp(UnmatchingRule.PROVISION), OpEvent.Outcome.SUCCESS);

            assertEquals(OpEvent.Outcome.SUCCESS, outcome);
        }

        @Test
        @DisplayName("MAC2 dry run attivo: evento di fine SUCCESS e nessuna creazione")
        void mac2DryRun() throws Exception {
            useProfile(ConflictResolutionAction.FIRSTMATCH, true);
            stubRealmCreation();

            OpEvent.Outcome outcome = handler.provision(delta, orgUnit);

            verifyEndEvent(UnmatchingRule.toOp(UnmatchingRule.PROVISION), OpEvent.Outcome.SUCCESS);
            verify(binder, never()).create(any(), any());

            assertEquals(OpEvent.Outcome.SUCCESS, outcome);
        }

        @Test
        @DisplayName("MAC3 creazione riuscita: report CREATE con stato SUCCESS")
        void mac3CreateSucceeded() throws Exception {
            stubRealmCreation();

            OpEvent.Outcome outcome = handler.provision(delta, orgUnit);

            ProvisioningReport report = singleReport();
            assertEquals(ResourceOperation.CREATE, report.getOperation());
            assertEquals(SyncopeConstants.REALM_ANYTYPE, report.getAnyType());
            assertEquals(ProvisioningReport.Status.SUCCESS, report.getStatus());

            assertEquals(OpEvent.Outcome.SUCCESS, outcome);
        }

        @Test
        @Disabled("Bug del SUT: con la creazione fallita create lancia NullPointerException invece di FAILURE")
        @DisplayName("MAC4 creazione rifiutata dal binder: report FAILURE con il nome del realm")
        void mac4CreateFailed() throws Exception {
            stubRealmCreation();
            lenient().when(binder.create(any(), any())).thenThrow(new RuntimeException("percorso non valido"));

            OpEvent.Outcome outcome = handler.provision(delta, orgUnit);

            ProvisioningReport report = singleReport();
            assertEquals(ResourceOperation.CREATE, report.getOperation());
            assertEquals(SyncopeConstants.REALM_ANYTYPE, report.getAnyType());
            assertEquals(ProvisioningReport.Status.FAILURE, report.getStatus());
            assertEquals(REALM_PATH, report.getName());
            assertTrue(report.getMessage().contains("percorso non valido"), "messaggio: " + report.getMessage());

            assertEquals(OpEvent.Outcome.FAILURE, outcome);
        }
    }

    @Nested
    @DisplayName("deprovision: test sui mutanti sopravvissuti ai test BB e CF")
    class Deprovision {

        @Test
        @DisplayName("MAD1 deprovision riuscito: report DELETE, evento DEPROVISION e realm non salvato")
        void mad1DeprovisionSucceeded() throws Exception {
            stubRealmUpdate(REALM_PATH);

            OpEvent.Outcome outcome = handler.deprovision(delta, matchingRealm, false);

            ProvisioningReport report = singleReport();
            assertEquals(ResourceOperation.DELETE, report.getOperation());
            assertEquals(SyncopeConstants.REALM_ANYTYPE, report.getAnyType());
            assertEquals(ProvisioningReport.Status.SUCCESS, report.getStatus());
            assertEquals(REALM_KEY, report.getKey());
            assertEquals(REALM_PATH, report.getName());

            verifyEndEvent(MatchingRule.toOp(MatchingRule.DEPROVISION), OpEvent.Outcome.SUCCESS);
            verify(realmDAO, never()).save(any());

            assertEquals(OpEvent.Outcome.SUCCESS, outcome);
        }

        @Test
        @DisplayName("MAD2 aggiornamento non consentito dal task, unlink true: evento di fine UNASSIGN")
        void mad2UnassignNotPerformed() throws Exception {
            lenient().when(task.isPerformUpdate()).thenReturn(false);

            OpEvent.Outcome outcome = handler.deprovision(delta, matchingRealm, true);

            verifyEndEvent(MatchingRule.toOp(MatchingRule.UNASSIGN), OpEvent.Outcome.SUCCESS);

            assertEquals(OpEvent.Outcome.SUCCESS, outcome);
        }

        @Test
        @DisplayName("MAD3 errore generico nella propagazione: report FAILURE ed evento FAILURE")
        void mad3DeprovisionFailed() throws Exception {
            stubRealmUpdate(REALM_PATH);
            lenient().when(taskExecutor.execute(any(), anyBoolean(), any())).
                    thenThrow(new IllegalStateException("risorsa non disponibile"));

            OpEvent.Outcome outcome = handler.deprovision(delta, matchingRealm, false);

            ProvisioningReport report = singleReport();
            assertEquals(ProvisioningReport.Status.FAILURE, report.getStatus());
            assertTrue(report.getMessage().contains("risorsa non disponibile"), "messaggio: " + report.getMessage());

            verifyEndEvent(MatchingRule.toOp(MatchingRule.DEPROVISION), OpEvent.Outcome.FAILURE);

            assertEquals(OpEvent.Outcome.FAILURE, outcome);
        }
    }
}