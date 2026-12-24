package org.apache.syncope.core.provisioning.java.pushpull;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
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
import org.apache.syncope.common.lib.types.EntityViolationType;
import org.apache.syncope.common.lib.types.MappingPurpose;
import org.apache.syncope.common.lib.types.MatchingRule;
import org.apache.syncope.common.lib.types.OpEvent;
import org.apache.syncope.common.lib.types.TaskType;
import org.apache.syncope.common.lib.types.UnmatchingRule;
import org.apache.syncope.core.persistence.api.attrvalue.InvalidEntityException;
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

    @Nested
    @DisplayName("doHandle: ogni test cambia una sola variabile rispetto al caso base AA1")
    class DoHandle {
        @Test
        @DisplayName("AA1 base: delta valido CREATE_OR_UPDATE, OrgUnit valida, realm presente, regola matching UPDATE")
        void aa01Base() throws Exception {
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
        @DisplayName("AA2 SyncDelta null")
        void aa02DeltaNull() throws Exception {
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

        @ParameterizedTest(name = "AA3 SyncDelta non valido: {0}")
        @MethodSource("invalidDeltas")
        void aa03InvalidDelta(final SyncDelta invalidDelta) throws Exception {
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
        @DisplayName("AA4 tipo CREATE")
        void aa04CreateType() throws Exception {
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
        @DisplayName("AA5 tipo UPDATE")
        void aa05UpdateType() throws Exception {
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
        @DisplayName("AA6 tipo DELETE")
        void aa06DeleteType() throws Exception {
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
        @DisplayName("AA7 OrgUnit null")
        void aa07OrgUnitNull() throws Exception {
            lenient().when(inboundMatcher.match(eq(delta), isNull())).thenThrow(new NullPointerException());

            Object exit = runDoHandle(delta, null);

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
        @Disabled("Bug del SUT: senza realm trovato, la regola unmatching PROVISION non crea il realm")
        @DisplayName("AA8 realm corrispondente non presente, regola unmatching PROVISION")
        void aa08RealmNotPresent() throws Exception {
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
        @Disabled("Bug del SUT: senza realm trovato, la regola unmatching null non viene letta e l'esito è SUCCESS")
        @DisplayName("AA9 regola unmatching null, realm corrispondente non presente")
        void aa09UnmatchingRuleNull() throws Exception {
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
        @Disabled("Bug del SUT: senza realm trovato, la regola unmatching ASSIGN non crea il realm")
        @DisplayName("AA10 regola unmatching ASSIGN, realm corrispondente non presente")
        void aa10UnmatchingRuleAssign() throws Exception {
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

        @ParameterizedTest(name = "AA11 regola unmatching {0}, realm corrispondente non presente")
        @MethodSource("ignoringUnmatchingRules")
        void aa11UnmatchingRuleIgnore(final UnmatchingRule ignoringRule) throws Exception {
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
        @DisplayName("AA12 regola matching null, realm corrispondente presente")
        void aa12MatchingRuleNull() throws Exception {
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
        @DisplayName("AA13 regola matching DEPROVISION, realm corrispondente presente")
        void aa13MatchingRuleDeprovision() throws Exception {
            lenient().when(task.getMatchingRule()).thenReturn(MatchingRule.DEPROVISION);
            lenient().when(task.isPerformDelete()).thenReturn(true);
            lenient().when(matchingRealm.getKey()).thenReturn(REALM_KEY);
            stubRealmUpdateSupport();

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
        @DisplayName("AA14 regola matching UNASSIGN, realm corrispondente presente")
        void aa14MatchingRuleUnassign() throws Exception {
            lenient().when(task.getMatchingRule()).thenReturn(MatchingRule.UNASSIGN);
            lenient().when(task.isPerformDelete()).thenReturn(true);
            lenient().when(matchingRealm.getKey()).thenReturn(REALM_KEY);
            stubRealmUpdateSupport();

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
        @DisplayName("AA15 regola matching LINK, realm corrispondente presente")
        void aa15MatchingRuleLink() throws Exception {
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
        @DisplayName("AA16 regola matching UNLINK, realm corrispondente presente")
        void aa16MatchingRuleUnlink() throws Exception {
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
        @DisplayName("AA17 regola matching IGNORE, realm corrispondente presente")
        void aa17MatchingRuleIgnore() throws Exception {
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
        @DisplayName("AA18 ignoreCaseMatch true, nome esterno uguale al realm tranne le maiuscole")
        void aa18IgnoreCaseMatchTrue() throws Exception {
            ConnectorObject upperDeltaObject = new ConnectorObjectBuilder().
                    setObjectClass(OU).
                    setUid("VENDITE").
                    setName("VENDITE").
                    build();
            SyncDelta upperDelta = new SyncDeltaBuilder().
                    setDeltaType(SyncDeltaType.CREATE_OR_UPDATE).
                    setToken(new SyncToken(1)).
                    setObject(upperDeltaObject).
                    build();
            orgUnit.setIgnoreCaseMatch(true);
            lenient().when(inboundMatcher.match(upperDelta, orgUnit)).thenReturn(List.of(matchingRealm));
            stubRealmUpdateSupport();

            OpEvent.Outcome outcome = handler.doHandle(upperDelta, orgUnit);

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
        @DisplayName("AA19 ignoreCaseMatch false, regola unmatching IGNORE, nome uguale al realm tranne le maiuscole")
        void aa19IgnoreCaseMatchFalse() throws Exception {
            ConnectorObject upperDeltaObject = new ConnectorObjectBuilder().
                    setObjectClass(OU).
                    setUid("VENDITE").
                    setName("VENDITE").
                    build();
            SyncDelta upperDelta = new SyncDeltaBuilder().
                    setDeltaType(SyncDeltaType.CREATE_OR_UPDATE).
                    setToken(new SyncToken(1)).
                    setObject(upperDeltaObject).
                    build();
            orgUnit.setIgnoreCaseMatch(false);
            lenient().when(inboundMatcher.match(upperDelta, orgUnit)).thenReturn(List.of());
            lenient().when(task.getUnmatchingRule()).thenReturn(UnmatchingRule.IGNORE);

            OpEvent.Outcome outcome = handler.doHandle(upperDelta, orgUnit);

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
    @DisplayName("update: ogni test cambia una sola variabile rispetto al caso base AB1")
    class Update {
        @Test
        @DisplayName("AB1 base: delta CREATE_OR_UPDATE, realm non radice, inLink false, update consentito, no dry run")
        void ab01Base() throws Exception {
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
        @Disabled("Assunzione errata: update non usa il delta, lo inoltra soltanto, vedi AB2rev")
        @DisplayName("AB2 SyncDelta null")
        void ab02DeltaNull() throws Exception {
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

        @Test
        @DisplayName("AB2rev SyncDelta null: attesa rivista, aggiornamento eseguito con SUCCESS")
        void ab02revDeltaNull() throws Exception {
            stubRealmUpdateSupport();

            OpEvent.Outcome outcome = handler.update(null, matchingRealm, false);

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
        @DisplayName("AB3 Realm null")
        void ab03RealmNull() throws Exception {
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
        @DisplayName("AB4 Realm non valido: nome null")
        void ab04RealmNameNull() throws Exception {
            stubRealmUpdateSupport();
            lenient().when(matchingRealm.getName()).thenReturn(null);
            lenient().when(realmDAO.save(matchingRealm)).thenThrow(
                    new InvalidEntityException(Realm.class, EntityViolationType.InvalidRealm, "invalid realm"));

            Object exit = runUpdate(delta, matchingRealm, false);

            assertEquals(OpEvent.Outcome.FAILURE, exit);

            verify(actions, times(1)).beforeUpdate(any(), any(), any(), any());

            verify(actions, never()).beforeProvision(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeAssign(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeDeprovision(any(), any(), any());
            verify(actions, never()).beforeUnassign(any(), any(), any());
            verify(actions, never()).beforeLink(any(), any(), any());
            verify(actions, never()).beforeUnlink(any(), any(), any());
            verify(actions, never()).beforeDelete(any(), any(), any());

            verify(actions, never()).after(any(), any(), any(), any());
        }

        @Test
        @DisplayName("AB5 Realm non valido: nome \"\"")
        void ab05RealmNameEmpty() throws Exception {
            stubRealmUpdateSupport();
            lenient().when(matchingRealm.getName()).thenReturn("");
            lenient().when(realmDAO.save(matchingRealm)).thenThrow(
                    new InvalidEntityException(Realm.class, EntityViolationType.InvalidRealm, "invalid realm"));

            Object exit = runUpdate(delta, matchingRealm, false);

            assertEquals(OpEvent.Outcome.FAILURE, exit);

            verify(actions, times(1)).beforeUpdate(any(), any(), any(), any());

            verify(actions, never()).beforeProvision(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeAssign(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeDeprovision(any(), any(), any());
            verify(actions, never()).beforeUnassign(any(), any(), any());
            verify(actions, never()).beforeLink(any(), any(), any());
            verify(actions, never()).beforeUnlink(any(), any(), any());
            verify(actions, never()).beforeDelete(any(), any(), any());

            verify(actions, never()).after(any(), any(), any(), any());
        }

        @Test
        @DisplayName("AB6 Realm non valido: senza padre con nome diverso da /")
        void ab06RealmWithoutParent() throws Exception {
            stubRealmUpdateSupport();
            lenient().when(matchingRealm.getParent()).thenReturn(null);
            lenient().when(realmDAO.save(matchingRealm)).thenThrow(
                    new InvalidEntityException(Realm.class, EntityViolationType.InvalidRealm, "invalid realm"));

            Object exit = runUpdate(delta, matchingRealm, false);

            assertEquals(OpEvent.Outcome.FAILURE, exit);

            verify(actions, times(1)).beforeUpdate(any(), any(), any(), any());

            verify(actions, never()).beforeProvision(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeAssign(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeDeprovision(any(), any(), any());
            verify(actions, never()).beforeUnassign(any(), any(), any());
            verify(actions, never()).beforeLink(any(), any(), any());
            verify(actions, never()).beforeUnlink(any(), any(), any());
            verify(actions, never()).beforeDelete(any(), any(), any());

            verify(actions, never()).after(any(), any(), any(), any());
        }

        @Test
        @DisplayName("AB7 Realm radice: /, senza padre")
        void ab07RootRealm() throws Exception {
            lenient().when(matchingRealm.getName()).thenReturn("/");
            lenient().when(matchingRealm.getParent()).thenReturn(null);
            stubRealmUpdateSupport();

            Object exit = runUpdate(delta, matchingRealm, false);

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
        @DisplayName("AB8 inLink true")
        void ab08InLinkTrue() throws Exception {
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
        @DisplayName("AB9 aggiornamento non consentito dal task")
        void ab09UpdateNotAllowed() throws Exception {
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
        @DisplayName("AB10 dry run attivo")
        void ab10DryRun() throws Exception {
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
    @DisplayName("provision: ogni test cambia una sola variabile rispetto al caso base AC1")
    class Provision {
        @Test
        @DisplayName("AC1 base: delta CREATE_OR_UPDATE, OrgUnit valida, creazione consentita, no dry run")
        void ac01Base() throws Exception {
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
        @DisplayName("AC2 SyncDelta null")
        void ac02DeltaNull() throws Exception {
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

        @Test
        @DisplayName("AC3 OrgUnit null")
        void ac03OrgUnitNull() throws Exception {
            lenient().when(task.isPerformCreate()).thenReturn(true);
            lenient().when(connObjectUtils.getRealmTO(any(), isNull())).thenThrow(new NullPointerException());

            Object exit = runProvision(delta, null);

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
        @DisplayName("AC4 creazione non consentita dal task")
        void ac04CreateNotAllowed() throws Exception {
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
        @DisplayName("AC5 dry run attivo")
        void ac05DryRun() throws Exception {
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

        @Test
        @DisplayName("AC6 SyncDelta non valido: CREATE_OR_UPDATE senza oggetto")
        void ac06DeltaWithoutObject() throws Exception {
            SyncDelta noObjectDelta = mockedDelta(
                    SyncDeltaType.CREATE_OR_UPDATE, new Uid(REALM_NAME), new SyncToken(1), null);
            lenient().when(task.isPerformCreate()).thenReturn(true);
            lenient().when(connObjectUtils.getRealmTO(isNull(), eq(orgUnit))).thenThrow(new NullPointerException());

            Object exit = runProvision(noObjectDelta, orgUnit);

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
    }

    @Nested
    @DisplayName("deprovision: ogni test cambia una sola variabile rispetto al caso base AD1")
    class Deprovision {
        private void stubDeprovisionBase() {
            lenient().when(task.isPerformDelete()).thenReturn(true);
            lenient().when(matchingRealm.getKey()).thenReturn(REALM_KEY);
            lenient().doReturn(new ArrayList<>(List.of(resource))).when(matchingRealm).getResources();
            lenient().when(realmDAO.save(matchingRealm)).thenReturn(matchingRealm);
            RealmTO matchingRealmTO = new RealmTO();
            matchingRealmTO.setKey(REALM_KEY);
            lenient().when(binder.getRealmTO(eq(matchingRealm), anyBoolean())).thenReturn(matchingRealmTO);
        }

        @Test
        @DisplayName("AD1 base: delta CREATE_OR_UPDATE, realm non radice, unlink false, risorsa del task, no dry run")
        void ad01Base() throws Exception {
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
        @DisplayName("AD2 Realm null")
        void ad02RealmNull() throws Exception {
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
        @DisplayName("AD3 Realm radice: /, senza padre")
        void ad03RootRealm() throws Exception {
            stubDeprovisionBase();
            lenient().when(matchingRealm.getName()).thenReturn("/");
            lenient().when(matchingRealm.getParent()).thenReturn(null);

            Object exit = runDeprovision(delta, matchingRealm, false);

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
        @DisplayName("AD4 unlink true: UNASSIGN, de-provisioning con scollegamento")
        void ad04UnlinkTrue() throws Exception {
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
        @DisplayName("AD5 dry run attivo")
        void ad05DryRun() throws Exception {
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

    }
}