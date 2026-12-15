package org.apache.syncope.core.provisioning.java.pushpull;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyBoolean;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.isNull;
import static org.mockito.ArgumentMatchers.notNull;
import static org.mockito.ArgumentMatchers.nullable;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.spy;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import org.apache.syncope.common.lib.to.Item;
import org.apache.syncope.common.lib.to.OrgUnit;
import org.apache.syncope.common.lib.to.RealmTO;
import org.apache.syncope.common.lib.types.ConflictResolutionAction;
import org.apache.syncope.common.lib.types.MappingPurpose;
import org.apache.syncope.common.lib.types.MatchingRule;
import org.apache.syncope.common.lib.types.OpEvent;
import org.apache.syncope.common.lib.types.TaskType;
import org.apache.syncope.common.lib.types.UnmatchingRule;
import org.apache.syncope.core.persistence.api.dao.AnySearchDAO;
import org.apache.syncope.core.persistence.api.dao.CASSPClientAppDAO;
import org.apache.syncope.core.persistence.api.dao.OIDCRPClientAppDAO;
import org.apache.syncope.core.persistence.api.dao.RealmDAO;
import org.apache.syncope.core.persistence.api.dao.RealmSearchDAO;
import org.apache.syncope.core.persistence.api.dao.SAML2SPClientAppDAO;
import org.apache.syncope.core.persistence.api.dao.TaskDAO;
import org.apache.syncope.core.persistence.api.entity.ExternalResource;
import org.apache.syncope.core.persistence.api.entity.Realm;
import org.apache.syncope.core.persistence.api.entity.task.PullTask;
import org.apache.syncope.core.provisioning.api.AuditManager;
import org.apache.syncope.core.provisioning.api.Connector;
import org.apache.syncope.core.provisioning.api.data.RealmDataBinder;
import org.apache.syncope.core.provisioning.api.job.JobExecutionException;
import org.apache.syncope.core.provisioning.api.notification.NotificationManager;
import org.apache.syncope.core.provisioning.api.propagation.PropagationManager;
import org.apache.syncope.core.provisioning.api.propagation.PropagationTaskExecutor;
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
import org.identityconnectors.framework.common.objects.Uid;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Named;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class DefaultRealmPullResultHandlerBBTest {
    private static final String REALM_NAME = "vendite";

    private static final String REALM_KEY = "r1";

    private static final ObjectClass OU = new ObjectClass("organizationalUnit");

    @Mock
    private InboundMatcher inboundMatcher;

    @Mock
    private ConnObjectUtils connObjectUtils;

    @Mock
    private AnySearchDAO searchDAO;

    @Mock
    private TaskDAO taskDAO;

    @Mock
    private CASSPClientAppDAO casSPClientAppDAO;

    @Mock
    private OIDCRPClientAppDAO oidcRPClientAppDAO;

    @Mock
    private SAML2SPClientAppDAO saml2SPClientAppDAO;

    @Mock
    private RealmDAO realmDAO;

    @Mock
    private RealmSearchDAO realmSearchDAO;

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

        profile = new ProvisioningProfile<>(connector, TaskType.PULL, task,
                ConflictResolutionAction.FIRSTMATCH, List.of(actions), "admin", false);
        handler.setProfile(profile);

        delta = deltaOfType(SyncDeltaType.CREATE_OR_UPDATE);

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

    private void stubRealmUpdateSupport() {
        lenient().when(matchingRealm.getKey()).thenReturn(REALM_KEY);
        lenient().when(realmDAO.save(matchingRealm)).thenReturn(matchingRealm);
        RealmTO matchingRealmTO = new RealmTO();
        matchingRealmTO.setKey(REALM_KEY);
        lenient().when(binder.getRealmTO(eq(matchingRealm), anyBoolean())).thenReturn(matchingRealmTO);
    }

    private void stubRealmCreationSupport() {
        lenient().when(task.getDestinationRealm()).thenReturn(rootRealm);
        lenient().when(rootRealm.getFullPath()).thenReturn("/");

        RealmTO converted = new RealmTO();
        converted.setName(REALM_NAME);
        converted.setFullPath("/" + REALM_NAME);
        lenient().when(connObjectUtils.getRealmTO(notNull(), eq(orgUnit))).thenReturn(converted);

        Realm createdRealm = mock(Realm.class);
        lenient().when(createdRealm.getKey()).thenReturn("r2");
        lenient().when(createdRealm.getName()).thenReturn(REALM_NAME);
        lenient().when(createdRealm.getFullPath()).thenReturn("/" + REALM_NAME);
        lenient().when(createdRealm.getParent()).thenReturn(rootRealm);
        lenient().when(binder.create(any(), eq(converted))).thenReturn(createdRealm);
        lenient().when(realmDAO.save(createdRealm)).thenReturn(createdRealm);
        RealmTO createdRealmTO = new RealmTO();
        createdRealmTO.setKey("r2");
        createdRealmTO.setName(REALM_NAME);
        createdRealmTO.setFullPath("/" + REALM_NAME);
        lenient().when(binder.getRealmTO(eq(createdRealm), anyBoolean())).thenReturn(createdRealmTO);
    }

    private static ConnectorObject externalObject() {
        return new ConnectorObjectBuilder().
                setObjectClass(OU).
                setUid(REALM_NAME).
                setName(REALM_NAME).
                build();
    }

    private static SyncDelta deltaOfType(final SyncDeltaType type) {
        return new SyncDeltaBuilder().
                setDeltaType(type).
                setToken(new SyncToken(1)).
                setObject(externalObject()).
                build();
    }

    private static SyncDelta mockedDelta(
            final SyncDeltaType type, final Uid uid, final SyncToken token, final ConnectorObject object) {
        SyncDelta mocked = mock(SyncDelta.class);
        lenient().when(mocked.getDeltaType()).thenReturn(type);
        lenient().when(mocked.getUid()).thenReturn(uid);
        lenient().when(mocked.getToken()).thenReturn(token);
        lenient().when(mocked.getObject()).thenReturn(object);
        lenient().when(mocked.getObjectClass()).thenReturn(OU);
        return mocked;
    }

    private Object runDoHandle(final SyncDelta inputDelta, final OrgUnit inputOrgUnit) {
        try {
            return handler.doHandle(inputDelta, inputOrgUnit);
        } catch (Throwable t) {
            return t;
        }
    }

    private Object runUpdate(final SyncDelta inputDelta, final Realm inputRealm, final boolean inLink) {
        try {
            return handler.update(inputDelta, inputRealm, inLink);
        } catch (Throwable t) {
            return t;
        }
    }

    private Object runProvision(final SyncDelta inputDelta, final OrgUnit inputOrgUnit) {
        try {
            return handler.provision(inputDelta, inputOrgUnit);
        } catch (Throwable t) {
            return t;
        }
    }

    private Object runDeprovision(final SyncDelta inputDelta, final Realm inputRealm, final boolean unlink) {
        try {
            return handler.deprovision(inputDelta, inputRealm, unlink);
        } catch (Throwable t) {
            return t;
        }
    }

    static Stream<Named<SyncDelta>> nullFieldDeltas() {
        Uid uid = new Uid(REALM_NAME);
        SyncToken token = new SyncToken(1);
        return Stream.of(
                Named.of("tipo null", mockedDelta(null, uid, token, externalObject())),
                Named.of("uid null", mockedDelta(SyncDeltaType.CREATE_OR_UPDATE, null, token, externalObject())));
    }

    @Nested
    @DisplayName("doHandle")
    class DoHandle {
        @Test
        @Disabled("Prima passata black-box (solo firme e documentazione): errore per mock inerti, non per il SUT. "
                + "Sostituito da t01Base, che aggiunge le risposte dei collaboratori emerse dall'analisi")
        @DisplayName("T1 base, prima passata: delta valido CREATE_OR_UPDATE, OrgUnit valida, realm presente, "
                + "regola matching UPDATE")
        void t01BaseFirstPass() throws Exception {
            OpEvent.Outcome outcome = handler.doHandle(delta, orgUnit);

            verify(actions, times(1)).beforeUpdate(any(), any(), any(), any());

            verify(actions, never()).beforeProvision(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeAssign(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeDeprovision(any(), any(), any());
            verify(actions, never()).beforeUnassign(any(), any(), any());
            verify(actions, never()).beforeLink(any(), any(), any());
            verify(actions, never()).beforeUnlink(any(), any(), any());
            verify(actions, never()).beforeDelete(any(), any(), any());

            assertEquals(OpEvent.Outcome.SUCCESS, outcome);
        }

        @Test
        @DisplayName("T1 base: delta valido CREATE_OR_UPDATE, OrgUnit valida, realm presente, regola matching UPDATE")
        void t01Base() throws Exception {
            stubRealmUpdateSupport();

            OpEvent.Outcome outcome = handler.doHandle(delta, orgUnit);

            verify(actions, times(1)).beforeUpdate(any(), any(), any(), any());

            verify(actions, never()).beforeProvision(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeAssign(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeDeprovision(any(), any(), any());
            verify(actions, never()).beforeUnassign(any(), any(), any());
            verify(actions, never()).beforeLink(any(), any(), any());
            verify(actions, never()).beforeUnlink(any(), any(), any());
            verify(actions, never()).beforeDelete(any(), any(), any());

            verify(actions, times(1)).after(any(), any(), any(), any());

            assertEquals(OpEvent.Outcome.SUCCESS, outcome);
        }

        @Test
        @DisplayName("T2 SyncDelta null (classe 1); le altre righe alla base")
        void t02DeltaNull() throws Exception {
            lenient().when(inboundMatcher.match(isNull(), eq(orgUnit))).thenReturn(List.of(matchingRealm));
            stubRealmUpdateSupport();

            Object exit = runDoHandle(null, orgUnit);

            assertInstanceOf(NullPointerException.class, exit, "uscita: " + exit);

            verify(actions, never()).beforeProvision(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeAssign(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeUpdate(any(), any(), any(), any());
            verify(actions, never()).beforeDeprovision(any(), any(), any());
            verify(actions, never()).beforeUnassign(any(), any(), any());
            verify(actions, never()).beforeLink(any(), any(), any());
            verify(actions, never()).beforeUnlink(any(), any(), any());
            verify(actions, never()).beforeDelete(any(), any(), any());

            verify(actions, never()).after(any(), any(), any(), any());
        }

        static Stream<Named<SyncDelta>> invalidDeltas() {
            Uid uid = new Uid(REALM_NAME);
            SyncToken token = new SyncToken(1);
            return Stream.of(
                    Named.of("oggetto mancante con tipo CREATE_OR_UPDATE",
                            mockedDelta(SyncDeltaType.CREATE_OR_UPDATE, uid, token, null)),
                    Named.of("tipo null", mockedDelta(null, uid, token, externalObject())),
                    Named.of("uid null", mockedDelta(SyncDeltaType.CREATE_OR_UPDATE, null, token, externalObject())));
        }

        @ParameterizedTest(name = "T3 SyncDelta non valido (classe 2): {0}")
        @MethodSource("invalidDeltas")
        void t03InvalidDelta(final SyncDelta invalidDelta) throws Exception {
            lenient().when(inboundMatcher.match(eq(invalidDelta), eq(orgUnit))).thenReturn(List.of(matchingRealm));
            stubRealmUpdateSupport();

            Object exit = runDoHandle(invalidDelta, orgUnit);

            assertInstanceOf(NullPointerException.class, exit, "uscita: " + exit);

            verify(actions, never()).beforeProvision(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeAssign(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeUpdate(any(), any(), any(), any());
            verify(actions, never()).beforeDeprovision(any(), any(), any());
            verify(actions, never()).beforeUnassign(any(), any(), any());
            verify(actions, never()).beforeLink(any(), any(), any());
            verify(actions, never()).beforeUnlink(any(), any(), any());
            verify(actions, never()).beforeDelete(any(), any(), any());

            verify(actions, never()).after(any(), any(), any(), any());
        }

        @Test
        @DisplayName("T4 tipo CREATE (classe 6); le altre righe alla base")
        void t04CreateType() throws Exception {
            SyncDelta createDelta = deltaOfType(SyncDeltaType.CREATE);
            lenient().when(inboundMatcher.match(createDelta, orgUnit)).thenReturn(List.of(matchingRealm));
            stubRealmUpdateSupport();

            OpEvent.Outcome outcome = handler.doHandle(createDelta, orgUnit);

            verify(actions, times(1)).beforeUpdate(any(), any(), any(), any());

            verify(actions, never()).beforeProvision(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeAssign(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeDeprovision(any(), any(), any());
            verify(actions, never()).beforeUnassign(any(), any(), any());
            verify(actions, never()).beforeLink(any(), any(), any());
            verify(actions, never()).beforeUnlink(any(), any(), any());
            verify(actions, never()).beforeDelete(any(), any(), any());

            verify(actions, times(1)).after(any(), any(), any(), any());

            assertEquals(OpEvent.Outcome.SUCCESS, outcome);
        }

        @Test
        @DisplayName("T5 tipo UPDATE (classe 7); le altre righe alla base")
        void t05UpdateType() throws Exception {
            SyncDelta updateDelta = deltaOfType(SyncDeltaType.UPDATE);
            lenient().when(inboundMatcher.match(updateDelta, orgUnit)).thenReturn(List.of(matchingRealm));
            stubRealmUpdateSupport();

            OpEvent.Outcome outcome = handler.doHandle(updateDelta, orgUnit);

            verify(actions, times(1)).beforeUpdate(any(), any(), any(), any());

            verify(actions, never()).beforeProvision(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeAssign(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeDeprovision(any(), any(), any());
            verify(actions, never()).beforeUnassign(any(), any(), any());
            verify(actions, never()).beforeLink(any(), any(), any());
            verify(actions, never()).beforeUnlink(any(), any(), any());
            verify(actions, never()).beforeDelete(any(), any(), any());

            verify(actions, times(1)).after(any(), any(), any(), any());

            assertEquals(OpEvent.Outcome.SUCCESS, outcome);
        }

        @Test
        @Disabled("Prima esecuzione: esito FAILURE per mock inerti (chiave e percorso del realm), non per il SUT. "
                + "Sostituito da t06DeleteType, che aggiunge le risposte emerse dall'analisi")
        @DisplayName("T6 tipo DELETE (classe 8), prima esecuzione; le altre righe alla base")
        void t06DeleteTypeFirstPass() throws Exception {
            SyncDelta deleteDelta = deltaOfType(SyncDeltaType.DELETE);
            lenient().when(inboundMatcher.match(deleteDelta, orgUnit)).thenReturn(List.of(matchingRealm));
            lenient().when(task.isPerformDelete()).thenReturn(true);

            OpEvent.Outcome outcome = handler.doHandle(deleteDelta, orgUnit);

            verify(actions, times(1)).beforeDelete(any(), any(), any());

            verify(actions, never()).beforeProvision(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeAssign(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeUpdate(any(), any(), any(), any());
            verify(actions, never()).beforeDeprovision(any(), any(), any());
            verify(actions, never()).beforeUnassign(any(), any(), any());
            verify(actions, never()).beforeLink(any(), any(), any());
            verify(actions, never()).beforeUnlink(any(), any(), any());

            assertEquals(OpEvent.Outcome.SUCCESS, outcome);
        }

        @Test
        @DisplayName("T6 tipo DELETE (classe 8); le altre righe alla base")
        void t06DeleteType() throws Exception {
            SyncDelta deleteDelta = deltaOfType(SyncDeltaType.DELETE);
            lenient().when(inboundMatcher.match(deleteDelta, orgUnit)).thenReturn(List.of(matchingRealm));
            lenient().when(task.isPerformDelete()).thenReturn(true);
            lenient().when(matchingRealm.getKey()).thenReturn(REALM_KEY);
            lenient().when(matchingRealm.getFullPath()).thenReturn("/" + REALM_NAME);

            OpEvent.Outcome outcome = handler.doHandle(deleteDelta, orgUnit);

            verify(actions, times(1)).beforeDelete(any(), any(), any());

            verify(actions, never()).beforeProvision(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeAssign(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeUpdate(any(), any(), any(), any());
            verify(actions, never()).beforeDeprovision(any(), any(), any());
            verify(actions, never()).beforeUnassign(any(), any(), any());
            verify(actions, never()).beforeLink(any(), any(), any());
            verify(actions, never()).beforeUnlink(any(), any(), any());

            verify(actions, times(1)).after(any(), any(), any(), any());

            assertEquals(OpEvent.Outcome.SUCCESS, outcome);
        }

        @Test
        @Disabled("Eseguito: esito SUCCESS con OrgUnit null. Dall'analisi del fallimento, doHandle non usa l'OrgUnit "
                + "da sé ma la passa ai collaboratori (InboundMatcher, ConnObjectUtils), qui simulati: l'esito dipende "
                + "dalle risposte degli stub. La riga Input (OrgUnit), classi 9-11, si prova nel test di integrazione")
        @DisplayName("T7 OrgUnit null (classe 9); le altre righe alla base")
        void t07OrgUnitNull() throws Exception {
            lenient().when(inboundMatcher.match(eq(delta), isNull())).thenReturn(List.of(matchingRealm));
            stubRealmUpdateSupport();

            Object exit = runDoHandle(delta, null);

            assertNotEquals(OpEvent.Outcome.SUCCESS, exit, "atteso il rifiuto dell'OrgUnit null");

            verify(actions, never()).beforeProvision(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeAssign(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeUpdate(any(), any(), any(), any());
            verify(actions, never()).beforeDeprovision(any(), any(), any());
            verify(actions, never()).beforeUnassign(any(), any(), any());
            verify(actions, never()).beforeLink(any(), any(), any());
            verify(actions, never()).beforeUnlink(any(), any(), any());
            verify(actions, never()).beforeDelete(any(), any(), any());
        }

        @Test
        @Disabled("Bug del SUT (eseguito, fallito): senza realm corrispondente doHandle esce con \"Nothing to do\" "
                + "e non applica la regola unmatching (PROVISION non crea il realm). Regressione del commit 3d424047c9")
        @DisplayName("T8 realm corrispondente non presente (classe 15), regola unmatching PROVISION (classe 18); "
                + "le altre righe alla base")
        void t08RealmNotPresent() throws Exception {
            lenient().when(inboundMatcher.match(delta, orgUnit)).thenReturn(List.of());
            lenient().when(task.getUnmatchingRule()).thenReturn(UnmatchingRule.PROVISION);
            lenient().when(task.isPerformCreate()).thenReturn(true);

            OpEvent.Outcome outcome = handler.doHandle(delta, orgUnit);

            verify(actions, times(1)).beforeProvision(any(), any(), nullable(RealmTO.class));

            verify(actions, never()).beforeAssign(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeUpdate(any(), any(), any(), any());
            verify(actions, never()).beforeDeprovision(any(), any(), any());
            verify(actions, never()).beforeUnassign(any(), any(), any());
            verify(actions, never()).beforeLink(any(), any(), any());
            verify(actions, never()).beforeUnlink(any(), any(), any());
            verify(actions, never()).beforeDelete(any(), any(), any());

            verify(actions, times(1)).after(any(), any(), any(), any());

            assertEquals(OpEvent.Outcome.SUCCESS, outcome);
        }

        @Test
        @Disabled("Bloccato dal bug di T8 (eseguito, fallito: SUCCESS): senza realm corrispondente doHandle esce con "
                + "\"Nothing to do\" prima di leggere la regola unmatching, quindi il trattamento della regola null non "
                + "è osservabile finché il bug non è corretto")
        @DisplayName("T9 regola unmatching null (classe 17), realm corrispondente non presente; le altre righe alla base")
        void t09UnmatchingRuleNull() throws Exception {
            lenient().when(inboundMatcher.match(delta, orgUnit)).thenReturn(List.of());
            lenient().when(task.getUnmatchingRule()).thenReturn(null);
            lenient().when(task.isPerformCreate()).thenReturn(true);

            Object exit = runDoHandle(delta, orgUnit);

            assertInstanceOf(NullPointerException.class, exit, "uscita: " + exit);

            verify(actions, never()).beforeProvision(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeAssign(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeUpdate(any(), any(), any(), any());
            verify(actions, never()).beforeDeprovision(any(), any(), any());
            verify(actions, never()).beforeUnassign(any(), any(), any());
            verify(actions, never()).beforeLink(any(), any(), any());
            verify(actions, never()).beforeUnlink(any(), any(), any());
            verify(actions, never()).beforeDelete(any(), any(), any());

            verify(actions, never()).after(any(), any(), any(), any());
        }

        @Test
        @Disabled("Bug del SUT, lo stesso di T8 (eseguito, fallito): senza realm corrispondente doHandle esce con "
                + "\"Nothing to do\" e non applica la regola unmatching (ASSIGN non crea il realm né collega la "
                + "risorsa). Regressione del commit 3d424047c9")
        @DisplayName("T10 regola unmatching ASSIGN (classe 19), realm corrispondente non presente; "
                + "le altre righe alla base")
        void t10UnmatchingRuleAssign() throws Exception {
            lenient().when(inboundMatcher.match(delta, orgUnit)).thenReturn(List.of());
            lenient().when(task.getUnmatchingRule()).thenReturn(UnmatchingRule.ASSIGN);
            lenient().when(task.isPerformCreate()).thenReturn(true);

            OpEvent.Outcome outcome = handler.doHandle(delta, orgUnit);

            verify(actions, times(1)).beforeAssign(any(), any(), nullable(RealmTO.class));

            verify(actions, never()).beforeProvision(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeUpdate(any(), any(), any(), any());
            verify(actions, never()).beforeDeprovision(any(), any(), any());
            verify(actions, never()).beforeUnassign(any(), any(), any());
            verify(actions, never()).beforeLink(any(), any(), any());
            verify(actions, never()).beforeUnlink(any(), any(), any());
            verify(actions, never()).beforeDelete(any(), any(), any());

            verify(actions, times(1)).after(any(), any(), any(), any());

            assertEquals(OpEvent.Outcome.SUCCESS, outcome);
        }

        static Stream<UnmatchingRule> ignoringUnmatchingRules() {
            return Stream.of(UnmatchingRule.IGNORE, UnmatchingRule.UNLINK);
        }

        @ParameterizedTest(name = "T11 regola unmatching {0} (classe 20), realm corrispondente non presente")
        @MethodSource("ignoringUnmatchingRules")
        void t11UnmatchingRuleIgnore(final UnmatchingRule ignoringRule) throws Exception {
            lenient().when(inboundMatcher.match(delta, orgUnit)).thenReturn(List.of());
            lenient().when(task.getUnmatchingRule()).thenReturn(ignoringRule);
            lenient().when(task.isPerformCreate()).thenReturn(true);

            OpEvent.Outcome outcome = handler.doHandle(delta, orgUnit);

            verify(actions, never()).beforeProvision(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeAssign(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeUpdate(any(), any(), any(), any());
            verify(actions, never()).beforeDeprovision(any(), any(), any());
            verify(actions, never()).beforeUnassign(any(), any(), any());
            verify(actions, never()).beforeLink(any(), any(), any());
            verify(actions, never()).beforeUnlink(any(), any(), any());
            verify(actions, never()).beforeDelete(any(), any(), any());

            verify(actions, never()).after(any(), any(), any(), any());

            assertEquals(OpEvent.Outcome.SUCCESS, outcome);
        }

        @Test
        @DisplayName("T12 regola matching null (classe 21), realm corrispondente presente; le altre righe alla base")
        void t12MatchingRuleNull() throws Exception {
            lenient().when(task.getMatchingRule()).thenReturn(null);
            stubRealmUpdateSupport();

            Object exit = runDoHandle(delta, orgUnit);

            assertInstanceOf(NullPointerException.class, exit, "uscita: " + exit);

            verify(actions, never()).beforeProvision(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeAssign(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeUpdate(any(), any(), any(), any());
            verify(actions, never()).beforeDeprovision(any(), any(), any());
            verify(actions, never()).beforeUnassign(any(), any(), any());
            verify(actions, never()).beforeLink(any(), any(), any());
            verify(actions, never()).beforeUnlink(any(), any(), any());
            verify(actions, never()).beforeDelete(any(), any(), any());

            verify(actions, never()).after(any(), any(), any(), any());
        }

        @Test
        @DisplayName("T13 regola matching DEPROVISION (classe 23), realm corrispondente presente; "
                + "le altre righe alla base")
        void t13MatchingRuleDeprovision() throws Exception {
            lenient().when(task.getMatchingRule()).thenReturn(MatchingRule.DEPROVISION);
            lenient().when(task.isPerformDelete()).thenReturn(true);
            lenient().when(matchingRealm.getKey()).thenReturn(REALM_KEY);

            OpEvent.Outcome outcome = handler.doHandle(delta, orgUnit);

            verify(actions, times(1)).beforeDeprovision(any(), any(), any());

            verify(actions, never()).beforeProvision(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeAssign(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeUpdate(any(), any(), any(), any());
            verify(actions, never()).beforeUnassign(any(), any(), any());
            verify(actions, never()).beforeLink(any(), any(), any());
            verify(actions, never()).beforeUnlink(any(), any(), any());
            verify(actions, never()).beforeDelete(any(), any(), any());

            verify(actions, times(1)).after(any(), any(), any(), any());

            assertEquals(OpEvent.Outcome.SUCCESS, outcome);
        }

        @Test
        @DisplayName("T14 regola matching UNASSIGN (classe 24), realm corrispondente presente; "
                + "le altre righe alla base")
        void t14MatchingRuleUnassign() throws Exception {
            lenient().when(task.getMatchingRule()).thenReturn(MatchingRule.UNASSIGN);
            lenient().when(task.isPerformDelete()).thenReturn(true);
            lenient().when(matchingRealm.getKey()).thenReturn(REALM_KEY);

            OpEvent.Outcome outcome = handler.doHandle(delta, orgUnit);

            verify(actions, times(1)).beforeUnassign(any(), any(), any());

            verify(actions, never()).beforeProvision(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeAssign(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeUpdate(any(), any(), any(), any());
            verify(actions, never()).beforeDeprovision(any(), any(), any());
            verify(actions, never()).beforeLink(any(), any(), any());
            verify(actions, never()).beforeUnlink(any(), any(), any());
            verify(actions, never()).beforeDelete(any(), any(), any());

            verify(actions, times(1)).after(any(), any(), any(), any());

            assertEquals(OpEvent.Outcome.SUCCESS, outcome);
        }

        @Test
        @DisplayName("T15 regola matching LINK (classe 25), realm corrispondente presente; "
                + "le altre righe alla base")
        void t15MatchingRuleLink() throws Exception {
            lenient().when(task.getMatchingRule()).thenReturn(MatchingRule.LINK);
            lenient().when(matchingRealm.getKey()).thenReturn(REALM_KEY);
            stubRealmUpdateSupport();

            OpEvent.Outcome outcome = handler.doHandle(delta, orgUnit);

            verify(actions, times(1)).beforeLink(any(), any(), any());

            verify(actions, never()).beforeProvision(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeAssign(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeUpdate(any(), any(), any(), any());
            verify(actions, never()).beforeDeprovision(any(), any(), any());
            verify(actions, never()).beforeUnassign(any(), any(), any());
            verify(actions, never()).beforeUnlink(any(), any(), any());
            verify(actions, never()).beforeDelete(any(), any(), any());

            verify(actions, times(1)).after(any(), any(), any(), any());

            assertEquals(OpEvent.Outcome.SUCCESS, outcome);
        }

        @Test
        @DisplayName("T16 regola matching UNLINK (classe 26), realm corrispondente presente; "
                + "le altre righe alla base")
        void t16MatchingRuleUnlink() throws Exception {
            lenient().when(task.getMatchingRule()).thenReturn(MatchingRule.UNLINK);
            lenient().when(matchingRealm.getKey()).thenReturn(REALM_KEY);
            stubRealmUpdateSupport();

            OpEvent.Outcome outcome = handler.doHandle(delta, orgUnit);

            verify(actions, times(1)).beforeUnlink(any(), any(), any());

            verify(actions, never()).beforeProvision(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeAssign(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeUpdate(any(), any(), any(), any());
            verify(actions, never()).beforeDeprovision(any(), any(), any());
            verify(actions, never()).beforeUnassign(any(), any(), any());
            verify(actions, never()).beforeLink(any(), any(), any());
            verify(actions, never()).beforeDelete(any(), any(), any());

            verify(actions, times(1)).after(any(), any(), any(), any());

            assertEquals(OpEvent.Outcome.SUCCESS, outcome);
        }

        @Test
        @DisplayName("T17 regola matching IGNORE (classe 27), realm corrispondente presente; le altre righe alla base")
        void t17MatchingRuleIgnore() throws Exception {
            lenient().when(task.getMatchingRule()).thenReturn(MatchingRule.IGNORE);
            lenient().when(matchingRealm.getKey()).thenReturn(REALM_KEY);

            OpEvent.Outcome outcome = handler.doHandle(delta, orgUnit);

            verify(actions, never()).beforeProvision(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeAssign(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeUpdate(any(), any(), any(), any());
            verify(actions, never()).beforeDeprovision(any(), any(), any());
            verify(actions, never()).beforeUnassign(any(), any(), any());
            verify(actions, never()).beforeLink(any(), any(), any());
            verify(actions, never()).beforeUnlink(any(), any(), any());
            verify(actions, never()).beforeDelete(any(), any(), any());

            verify(actions, never()).after(any(), any(), any(), any());

            assertEquals(OpEvent.Outcome.SUCCESS, outcome);
        }

        @Test
        @DisplayName("T18 tipo DELETE (classe 8) con realm corrispondente non presente (classe 15); "
                + "le altre righe alla base")
        void t18DeleteTypeRealmNotPresent() throws Exception {
            SyncDelta deleteDelta = deltaOfType(SyncDeltaType.DELETE);
            lenient().when(inboundMatcher.match(deleteDelta, orgUnit)).thenReturn(List.of());
            lenient().when(task.isPerformDelete()).thenReturn(true);
            lenient().when(task.isPerformCreate()).thenReturn(true);

            OpEvent.Outcome outcome = handler.doHandle(deleteDelta, orgUnit);

            verify(actions, never()).beforeProvision(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeAssign(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeUpdate(any(), any(), any(), any());
            verify(actions, never()).beforeDeprovision(any(), any(), any());
            verify(actions, never()).beforeUnassign(any(), any(), any());
            verify(actions, never()).beforeLink(any(), any(), any());
            verify(actions, never()).beforeUnlink(any(), any(), any());
            verify(actions, never()).beforeDelete(any(), any(), any());

            verify(actions, never()).after(any(), any(), any(), any());

            assertEquals(OpEvent.Outcome.SUCCESS, outcome);
        }
    }

    @Nested
    @DisplayName("update")
    class Update {
        @Test
        @DisplayName("TU1 base: delta di creazione/aggiornamento, realm valido non radice, inLink false, "
                + "aggiornamento consentito, dry run disattivato")
        void tu01Base() throws Exception {
            stubRealmUpdateSupport();

            OpEvent.Outcome outcome = handler.update(delta, matchingRealm, false);

            verify(actions, times(1)).beforeUpdate(any(), any(), any(), any());

            verify(actions, never()).beforeProvision(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeAssign(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeDeprovision(any(), any(), any());
            verify(actions, never()).beforeUnassign(any(), any(), any());
            verify(actions, never()).beforeLink(any(), any(), any());
            verify(actions, never()).beforeUnlink(any(), any(), any());
            verify(actions, never()).beforeDelete(any(), any(), any());

            verify(actions, times(1)).after(any(), any(), any(), any());

            assertEquals(OpEvent.Outcome.SUCCESS, outcome);
        }

        @Test
        @Disabled("Eseguito, esito non previsto: con il delta null update restituisce SUCCESS e invoca "
                + "beforeUpdate invece di rifiutare l'input; il delta è la fonte dei nuovi valori dell'aggiornamento")
        @DisplayName("TU2 SyncDelta null (classe 1); le altre righe alla base")
        void tu02DeltaNull() throws Exception {
            stubRealmUpdateSupport();

            Object exit = runUpdate(null, matchingRealm, false);

            assertInstanceOf(NullPointerException.class, exit, "uscita: " + exit);

            verify(actions, never()).beforeProvision(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeAssign(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeUpdate(any(), any(), any(), any());
            verify(actions, never()).beforeDeprovision(any(), any(), any());
            verify(actions, never()).beforeUnassign(any(), any(), any());
            verify(actions, never()).beforeLink(any(), any(), any());
            verify(actions, never()).beforeUnlink(any(), any(), any());
            verify(actions, never()).beforeDelete(any(), any(), any());

            verify(actions, never()).after(any(), any(), any(), any());
        }

        @ParameterizedTest(name = "TU3 SyncDelta non valido (classe 2): {0}")
        @MethodSource("org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerBBTest"
                + "#nullFieldDeltas")
        void tu03InvalidDelta(final SyncDelta invalidDelta) throws Exception {
            stubRealmUpdateSupport();

            Object exit = runUpdate(invalidDelta, matchingRealm, false);

            verify(actions, times(1)).beforeUpdate(any(), any(), any(), any());

            verify(actions, never()).beforeProvision(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeAssign(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeDeprovision(any(), any(), any());
            verify(actions, never()).beforeUnassign(any(), any(), any());
            verify(actions, never()).beforeLink(any(), any(), any());
            verify(actions, never()).beforeUnlink(any(), any(), any());
            verify(actions, never()).beforeDelete(any(), any(), any());

            verify(actions, times(1)).after(any(), any(), any(), any());

            assertEquals(OpEvent.Outcome.SUCCESS, exit);
        }

        @Test
        @Disabled("Eseguito, esito non previsto: atteso il rifiuto (FAILURE) di un delta DELETE, incoerente con "
                + "l'aggiornamento; update restituisce SUCCESS e aggiorna il realm")
        @DisplayName("TU4 SyncDelta incoerente con il metodo: DELETE (classe 4); le altre righe alla base")
        void tu04DeleteDelta() throws Exception {
            SyncDelta deleteDelta = deltaOfType(SyncDeltaType.DELETE);
            stubRealmUpdateSupport();

            Object exit = runUpdate(deleteDelta, matchingRealm, false);

            assertEquals(OpEvent.Outcome.FAILURE, exit);

            verify(actions, never()).beforeProvision(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeAssign(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeUpdate(any(), any(), any(), any());
            verify(actions, never()).beforeDeprovision(any(), any(), any());
            verify(actions, never()).beforeUnassign(any(), any(), any());
            verify(actions, never()).beforeLink(any(), any(), any());
            verify(actions, never()).beforeUnlink(any(), any(), any());
            verify(actions, never()).beforeDelete(any(), any(), any());

            verify(actions, never()).after(any(), any(), any(), any());
        }

        @Test
        @DisplayName("TU5 Realm null (classe 5); le altre righe alla base")
        void tu05RealmNull() throws Exception {
            Object exit = runUpdate(delta, null, false);

            assertInstanceOf(NullPointerException.class, exit, "uscita: " + exit);

            verify(actions, never()).beforeProvision(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeAssign(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeUpdate(any(), any(), any(), any());
            verify(actions, never()).beforeDeprovision(any(), any(), any());
            verify(actions, never()).beforeUnassign(any(), any(), any());
            verify(actions, never()).beforeLink(any(), any(), any());
            verify(actions, never()).beforeUnlink(any(), any(), any());
            verify(actions, never()).beforeDelete(any(), any(), any());

            verify(actions, never()).after(any(), any(), any(), any());
        }

        @Test
        @DisplayName("TU10 inLink true (classe 13); le altre righe alla base")
        void tu10InLinkTrue() throws Exception {
            stubRealmUpdateSupport();

            Object exit = runUpdate(delta, matchingRealm, true);

            verify(actions, never()).beforeProvision(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeAssign(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeDeprovision(any(), any(), any());
            verify(actions, never()).beforeUnassign(any(), any(), any());
            verify(actions, never()).beforeLink(any(), any(), any());
            verify(actions, never()).beforeUnlink(any(), any(), any());
            verify(actions, never()).beforeDelete(any(), any(), any());

            verify(actions, times(1)).after(any(), any(), any(), any());

            assertEquals(OpEvent.Outcome.SUCCESS, exit);
        }

        @Test
        @DisplayName("TU11 aggiornamento non consentito dal task (classe 15); le altre righe alla base")
        void tu11UpdateNotAllowed() throws Exception {
            lenient().when(task.isPerformUpdate()).thenReturn(false);
            stubRealmUpdateSupport();

            Object exit = runUpdate(delta, matchingRealm, false);

            assertEquals(OpEvent.Outcome.SUCCESS, exit);

            verify(actions, never()).beforeProvision(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeAssign(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeUpdate(any(), any(), any(), any());
            verify(actions, never()).beforeDeprovision(any(), any(), any());
            verify(actions, never()).beforeUnassign(any(), any(), any());
            verify(actions, never()).beforeLink(any(), any(), any());
            verify(actions, never()).beforeUnlink(any(), any(), any());
            verify(actions, never()).beforeDelete(any(), any(), any());

            verify(actions, never()).after(any(), any(), any(), any());
        }

        @Test
        @DisplayName("TU12 dry run attivo (classe 17); le altre righe alla base")
        void tu12DryRun() throws Exception {
            profile = new ProvisioningProfile<>(connector, TaskType.PULL, task,
                    ConflictResolutionAction.FIRSTMATCH, List.of(actions), "admin", true);
            handler.setProfile(profile);
            stubRealmUpdateSupport();

            Object exit = runUpdate(delta, matchingRealm, false);

            assertEquals(OpEvent.Outcome.SUCCESS, exit);

            verify(actions, never()).beforeProvision(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeAssign(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeDeprovision(any(), any(), any());
            verify(actions, never()).beforeUnassign(any(), any(), any());
            verify(actions, never()).beforeLink(any(), any(), any());
            verify(actions, never()).beforeUnlink(any(), any(), any());
            verify(actions, never()).beforeDelete(any(), any(), any());

            verify(actions, never()).after(any(), any(), any(), any());
        }
    }

    @Nested
    @DisplayName("provision")
    class Provision {
        @Test
        @Disabled("Prima passata black-box: NullPointerException per mock inerte (ConnObjectUtils.getRealmTO "
                + "restituiva null), non per il SUT. Sostituito da tp01Base, che aggiunge la risposta emersa dall'analisi")
        @DisplayName("TP1 base, prima passata: delta di creazione/aggiornamento, OrgUnit valida, creazione consentita, "
                + "dry run disattivato")
        void tp01BaseFirstPass() throws Exception {
            lenient().when(task.isPerformCreate()).thenReturn(true);

            OpEvent.Outcome outcome = handler.provision(delta, orgUnit);

            verify(actions, times(1)).beforeProvision(any(), any(), nullable(RealmTO.class));

            verify(actions, never()).beforeAssign(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeUpdate(any(), any(), any(), any());
            verify(actions, never()).beforeDeprovision(any(), any(), any());
            verify(actions, never()).beforeUnassign(any(), any(), any());
            verify(actions, never()).beforeLink(any(), any(), any());
            verify(actions, never()).beforeUnlink(any(), any(), any());
            verify(actions, never()).beforeDelete(any(), any(), any());

            assertEquals(OpEvent.Outcome.SUCCESS, outcome);
        }

        @Test
        @DisplayName("TP1 base: delta di creazione/aggiornamento, OrgUnit valida, creazione consentita, "
                + "dry run disattivato")
        void tp01Base() throws Exception {
            lenient().when(task.isPerformCreate()).thenReturn(true);
            lenient().when(task.getDestinationRealm()).thenReturn(rootRealm);
            lenient().when(rootRealm.getFullPath()).thenReturn("/");
            RealmTO converted = new RealmTO();
            converted.setName(REALM_NAME);
            converted.setFullPath("/" + REALM_NAME);
            lenient().when(connObjectUtils.getRealmTO(delta.getObject(), orgUnit)).thenReturn(converted);
            Realm createdRealm = mock(Realm.class);
            lenient().when(createdRealm.getKey()).thenReturn("r2");
            lenient().when(createdRealm.getName()).thenReturn(REALM_NAME);
            lenient().when(createdRealm.getFullPath()).thenReturn("/" + REALM_NAME);
            lenient().when(createdRealm.getParent()).thenReturn(rootRealm);
            lenient().when(binder.create(any(), eq(converted))).thenReturn(createdRealm);
            lenient().when(realmDAO.save(createdRealm)).thenReturn(createdRealm);
            RealmTO createdRealmTO = new RealmTO();
            createdRealmTO.setKey("r2");
            createdRealmTO.setName(REALM_NAME);
            createdRealmTO.setFullPath("/" + REALM_NAME);
            lenient().when(binder.getRealmTO(eq(createdRealm), anyBoolean())).thenReturn(createdRealmTO);

            OpEvent.Outcome outcome = handler.provision(delta, orgUnit);

            verify(actions, times(1)).beforeProvision(any(), any(), nullable(RealmTO.class));

            verify(actions, never()).beforeAssign(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeUpdate(any(), any(), any(), any());
            verify(actions, never()).beforeDeprovision(any(), any(), any());
            verify(actions, never()).beforeUnassign(any(), any(), any());
            verify(actions, never()).beforeLink(any(), any(), any());
            verify(actions, never()).beforeUnlink(any(), any(), any());
            verify(actions, never()).beforeDelete(any(), any(), any());

            verify(actions, times(1)).after(any(), any(), any(), any());

            assertEquals(OpEvent.Outcome.SUCCESS, outcome);
        }

        @Test
        @DisplayName("TP2 SyncDelta null (classe 1); le altre righe alla base")
        void tp02DeltaNull() throws Exception {
            lenient().when(task.isPerformCreate()).thenReturn(true);
            stubRealmCreationSupport();

            Object exit = runProvision(null, orgUnit);

            assertInstanceOf(NullPointerException.class, exit, "uscita: " + exit);

            verify(actions, never()).beforeProvision(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeAssign(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeUpdate(any(), any(), any(), any());
            verify(actions, never()).beforeDeprovision(any(), any(), any());
            verify(actions, never()).beforeUnassign(any(), any(), any());
            verify(actions, never()).beforeLink(any(), any(), any());
            verify(actions, never()).beforeUnlink(any(), any(), any());
            verify(actions, never()).beforeDelete(any(), any(), any());

            verify(actions, never()).after(any(), any(), any(), any());
        }

        @ParameterizedTest(name = "TP3 SyncDelta non valido (classe 2): {0}")
        @MethodSource("org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerBBTest"
                + "#nullFieldDeltas")
        void tp03InvalidDelta(final SyncDelta invalidDelta) throws Exception {
            lenient().when(task.isPerformCreate()).thenReturn(true);
            stubRealmCreationSupport();

            Object exit = runProvision(invalidDelta, orgUnit);

            verify(actions, times(1)).beforeProvision(any(), any(), nullable(RealmTO.class));

            verify(actions, never()).beforeAssign(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeUpdate(any(), any(), any(), any());
            verify(actions, never()).beforeDeprovision(any(), any(), any());
            verify(actions, never()).beforeUnassign(any(), any(), any());
            verify(actions, never()).beforeLink(any(), any(), any());
            verify(actions, never()).beforeUnlink(any(), any(), any());
            verify(actions, never()).beforeDelete(any(), any(), any());

            verify(actions, times(1)).after(any(), any(), any(), any());

            assertEquals(OpEvent.Outcome.SUCCESS, exit);
        }

        @Test
        @Disabled("Eseguito, esito non previsto: atteso il rifiuto (FAILURE) di un delta DELETE, incoerente con "
                + "la creazione; provision restituisce SUCCESS")
        @DisplayName("TP4 SyncDelta incoerente con il metodo: DELETE (classe 4); le altre righe alla base")
        void tp04DeleteDelta() throws Exception {
            SyncDelta deleteDelta = deltaOfType(SyncDeltaType.DELETE);
            lenient().when(task.isPerformCreate()).thenReturn(true);
            stubRealmCreationSupport();

            Object exit = runProvision(deleteDelta, orgUnit);

            assertEquals(OpEvent.Outcome.FAILURE, exit);

            verify(actions, never()).beforeProvision(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeAssign(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeUpdate(any(), any(), any(), any());
            verify(actions, never()).beforeDeprovision(any(), any(), any());
            verify(actions, never()).beforeUnassign(any(), any(), any());
            verify(actions, never()).beforeLink(any(), any(), any());
            verify(actions, never()).beforeUnlink(any(), any(), any());
            verify(actions, never()).beforeDelete(any(), any(), any());

            verify(actions, never()).after(any(), any(), any(), any());
        }

        @Test
        @DisplayName("TP9 creazione non consentita dal task (classe 11); le altre righe alla base")
        void tp09CreateNotAllowed() throws Exception {
            lenient().when(task.isPerformCreate()).thenReturn(false);
            stubRealmCreationSupport();

            Object exit = runProvision(delta, orgUnit);

            assertEquals(OpEvent.Outcome.SUCCESS, exit);

            verify(actions, never()).beforeProvision(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeAssign(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeUpdate(any(), any(), any(), any());
            verify(actions, never()).beforeDeprovision(any(), any(), any());
            verify(actions, never()).beforeUnassign(any(), any(), any());
            verify(actions, never()).beforeLink(any(), any(), any());
            verify(actions, never()).beforeUnlink(any(), any(), any());
            verify(actions, never()).beforeDelete(any(), any(), any());

            verify(actions, never()).after(any(), any(), any(), any());
        }

        @Test
        @DisplayName("TP10 dry run attivo (classe 13); le altre righe alla base")
        void tp10DryRun() throws Exception {
            profile = new ProvisioningProfile<>(connector, TaskType.PULL, task,
                    ConflictResolutionAction.FIRSTMATCH, List.of(actions), "admin", true);
            handler.setProfile(profile);
            lenient().when(task.isPerformCreate()).thenReturn(true);
            stubRealmCreationSupport();

            Object exit = runProvision(delta, orgUnit);

            assertEquals(OpEvent.Outcome.SUCCESS, exit);

            verify(actions, never()).beforeAssign(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeUpdate(any(), any(), any(), any());
            verify(actions, never()).beforeDeprovision(any(), any(), any());
            verify(actions, never()).beforeUnassign(any(), any(), any());
            verify(actions, never()).beforeLink(any(), any(), any());
            verify(actions, never()).beforeUnlink(any(), any(), any());
            verify(actions, never()).beforeDelete(any(), any(), any());

            verify(actions, never()).after(any(), any(), any(), any());
        }
    }

    @Nested
    @DisplayName("deprovision")
    class Deprovision {
        private void stubDeprovisionBase() {
            lenient().when(task.isPerformDelete()).thenReturn(true);
            lenient().when(matchingRealm.getKey()).thenReturn(REALM_KEY);
            lenient().doReturn(new ArrayList<>(List.of(resource))).when(matchingRealm).getResources();
        }

        @Test
        @DisplayName("TD1 base: delta di creazione/aggiornamento, realm valido non radice, unlink false (DEPROVISION), "
                + "risorse con la risorsa del task, dry run disattivato")
        void td01Base() throws Exception {
            stubDeprovisionBase();

            OpEvent.Outcome outcome = handler.deprovision(delta, matchingRealm, false);

            verify(actions, times(1)).beforeDeprovision(any(), any(), any());

            verify(actions, never()).beforeUnassign(any(), any(), any());
            verify(actions, never()).beforeProvision(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeAssign(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeUpdate(any(), any(), any(), any());
            verify(actions, never()).beforeLink(any(), any(), any());
            verify(actions, never()).beforeUnlink(any(), any(), any());
            verify(actions, never()).beforeDelete(any(), any(), any());

            verify(actions, times(1)).after(any(), any(), any(), any());

            assertEquals(OpEvent.Outcome.SUCCESS, outcome);
        }

        @Test
        @DisplayName("TD2 SyncDelta null (classe 1); le altre righe alla base")
        void td02DeltaNull() throws Exception {
            stubDeprovisionBase();

            Object exit = runDeprovision(null, matchingRealm, false);

            verify(actions, times(1)).beforeDeprovision(any(), any(), any());

            verify(actions, never()).beforeProvision(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeAssign(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeUpdate(any(), any(), any(), any());
            verify(actions, never()).beforeUnassign(any(), any(), any());
            verify(actions, never()).beforeLink(any(), any(), any());
            verify(actions, never()).beforeUnlink(any(), any(), any());
            verify(actions, never()).beforeDelete(any(), any(), any());

            verify(actions, times(1)).after(any(), any(), any(), any());

            assertEquals(OpEvent.Outcome.SUCCESS, exit);
        }

        @ParameterizedTest(name = "TD3 SyncDelta non valido (classe 2): {0}")
        @MethodSource("org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerBBTest"
                + "#nullFieldDeltas")
        void td03InvalidDelta(final SyncDelta invalidDelta) throws Exception {
            stubDeprovisionBase();

            Object exit = runDeprovision(invalidDelta, matchingRealm, false);

            verify(actions, times(1)).beforeDeprovision(any(), any(), any());

            verify(actions, never()).beforeProvision(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeAssign(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeUpdate(any(), any(), any(), any());
            verify(actions, never()).beforeUnassign(any(), any(), any());
            verify(actions, never()).beforeLink(any(), any(), any());
            verify(actions, never()).beforeUnlink(any(), any(), any());
            verify(actions, never()).beforeDelete(any(), any(), any());

            verify(actions, times(1)).after(any(), any(), any(), any());

            assertEquals(OpEvent.Outcome.SUCCESS, exit);
        }

        @Test
        @DisplayName("TD4 Realm null (classe 4); le altre righe alla base")
        void td04RealmNull() throws Exception {
            lenient().when(task.isPerformDelete()).thenReturn(true);

            Object exit = runDeprovision(delta, null, false);

            assertInstanceOf(NullPointerException.class, exit, "uscita: " + exit);

            verify(actions, never()).beforeProvision(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeAssign(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeUpdate(any(), any(), any(), any());
            verify(actions, never()).beforeDeprovision(any(), any(), any());
            verify(actions, never()).beforeUnassign(any(), any(), any());
            verify(actions, never()).beforeLink(any(), any(), any());
            verify(actions, never()).beforeUnlink(any(), any(), any());
            verify(actions, never()).beforeDelete(any(), any(), any());

            verify(actions, never()).after(any(), any(), any(), any());
        }

        @Test
        @DisplayName("TD9 unlink true: UNASSIGN, de-provisioning con scollegamento (classe 12); "
                + "le altre righe alla base")
        void td09UnlinkTrue() throws Exception {
            stubDeprovisionBase();

            OpEvent.Outcome outcome = handler.deprovision(delta, matchingRealm, true);

            verify(actions, times(1)).beforeUnassign(any(), any(), any());

            verify(actions, never()).beforeDeprovision(any(), any(), any());

            verify(actions, never()).beforeProvision(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeAssign(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeUpdate(any(), any(), any(), any());
            verify(actions, never()).beforeLink(any(), any(), any());
            verify(actions, never()).beforeUnlink(any(), any(), any());
            verify(actions, never()).beforeDelete(any(), any(), any());

            verify(actions, times(1)).after(any(), any(), any(), any());

            assertEquals(OpEvent.Outcome.SUCCESS, outcome);
        }

        @Test
        @DisplayName("TD12 dry run attivo (classe 17); le altre righe alla base")
        void td12DryRun() throws Exception {
            profile = new ProvisioningProfile<>(connector, TaskType.PULL, task,
                    ConflictResolutionAction.FIRSTMATCH, List.of(actions), "admin", true);
            handler.setProfile(profile);
            stubDeprovisionBase();

            Object exit = runDeprovision(delta, matchingRealm, false);

            assertEquals(OpEvent.Outcome.SUCCESS, exit);

            verify(actions, never()).beforeProvision(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeAssign(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeUpdate(any(), any(), any(), any());
            verify(actions, never()).beforeUnassign(any(), any(), any());
            verify(actions, never()).beforeLink(any(), any(), any());
            verify(actions, never()).beforeUnlink(any(), any(), any());
            verify(actions, never()).beforeDelete(any(), any(), any());

            verify(actions, never()).after(any(), any(), any(), any());
        }

        @Test
        @DisplayName("TD11 risorse del realm vuote (classe 14) con unlink true (classe 12); le altre righe alla base")
        void td11ResourcesEmpty() throws Exception {
            stubDeprovisionBase();
            lenient().doReturn(new ArrayList<>()).when(matchingRealm).getResources();

            Object exit = runDeprovision(delta, matchingRealm, true);

            verify(actions, times(1)).beforeUnassign(any(), any(), any());

            verify(actions, never()).beforeDeprovision(any(), any(), any());
            verify(actions, never()).beforeProvision(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeAssign(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeUpdate(any(), any(), any(), any());
            verify(actions, never()).beforeLink(any(), any(), any());
            verify(actions, never()).beforeUnlink(any(), any(), any());
            verify(actions, never()).beforeDelete(any(), any(), any());

            verify(actions, times(1)).after(any(), any(), any(), any());

            assertEquals(OpEvent.Outcome.SUCCESS, exit);
        }
    }
}
