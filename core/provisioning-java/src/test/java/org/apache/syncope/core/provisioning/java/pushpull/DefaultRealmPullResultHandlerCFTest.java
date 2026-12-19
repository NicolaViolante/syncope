package org.apache.syncope.core.provisioning.java.pushpull;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyBoolean;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.nullable;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.spy;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

import java.util.ArrayList;
import java.util.List;
import org.apache.syncope.common.lib.to.EntityTO;
import org.apache.syncope.common.lib.to.Item;
import org.apache.syncope.common.lib.to.OrgUnit;
import org.apache.syncope.common.lib.to.RealmTO;
import org.apache.syncope.common.lib.types.ConflictResolutionAction;
import org.apache.syncope.common.lib.types.MappingPurpose;
import org.apache.syncope.common.lib.types.MatchingRule;
import org.apache.syncope.common.lib.types.OpEvent;
import org.apache.syncope.common.lib.types.TaskType;
import org.apache.syncope.core.persistence.api.dao.RealmDAO;
import org.apache.syncope.core.persistence.api.entity.ExternalResource;
import org.apache.syncope.core.persistence.api.entity.Realm;
import org.apache.syncope.core.persistence.api.entity.task.PullTask;
import org.apache.syncope.core.provisioning.api.AuditManager;
import org.apache.syncope.core.provisioning.api.Connector;
import org.apache.syncope.core.provisioning.api.data.RealmDataBinder;
import org.apache.syncope.core.provisioning.api.notification.NotificationManager;
import org.apache.syncope.core.provisioning.api.propagation.PropagationException;
import org.apache.syncope.core.provisioning.api.propagation.PropagationManager;
import org.apache.syncope.core.provisioning.api.propagation.PropagationTaskExecutor;
import org.apache.syncope.core.provisioning.api.pushpull.IgnoreProvisionException;
import org.apache.syncope.core.provisioning.api.pushpull.InboundActions;
import org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile;
import org.apache.syncope.core.provisioning.java.utils.ConnObjectUtils;
import org.apache.syncope.core.spring.security.SecurityProperties;
import org.identityconnectors.framework.common.objects.ConnectorObjectBuilder;
import org.identityconnectors.framework.common.objects.Name;
import org.identityconnectors.framework.common.objects.ObjectClass;
import org.identityconnectors.framework.common.objects.SyncDelta;
import org.identityconnectors.framework.common.objects.SyncDeltaBuilder;
import org.identityconnectors.framework.common.objects.SyncDeltaType;
import org.identityconnectors.framework.common.objects.SyncToken;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class DefaultRealmPullResultHandlerCFTest {
    private static final String REALM_NAME = "vendite";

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
    private Realm firstRealm;

    @Mock
    private Realm secondRealm;

    @InjectMocks
    private DefaultRealmPullResultHandler handler;

    private InboundActions actions;

    private SyncDelta delta;

    private OrgUnit orgUnit;

    @BeforeEach
    void setUp() {
        actions = spy(new InboundActions() {
        });

        useConflictResolution(ConflictResolutionAction.FIRSTMATCH);

        delta = new SyncDeltaBuilder().
                setDeltaType(SyncDeltaType.CREATE_OR_UPDATE).
                setToken(new SyncToken(1)).
                setObject(new ConnectorObjectBuilder().
                        setObjectClass(OU).
                        setUid(REALM_NAME).
                        setName(REALM_NAME).
                        build()).
                build();

        orgUnit = new OrgUnit();
        orgUnit.setObjectClass(OU.getObjectClassValue());
        Item keyItem = new Item();
        keyItem.setIntAttrName("name");
        keyItem.setExtAttrName(Name.NAME);
        keyItem.setConnObjectKey(true);
        keyItem.setPurpose(MappingPurpose.PULL);
        orgUnit.add(keyItem);

        lenient().when(task.getMatchingRule()).thenReturn(MatchingRule.UPDATE);
        lenient().when(task.isPerformUpdate()).thenReturn(true);
        lenient().when(task.getResource()).thenReturn(resource);

        stubUpdatableRealm(firstRealm, "r1", "/a/" + REALM_NAME);
        stubUpdatableRealm(secondRealm, "r2", "/b/" + REALM_NAME);
    }

    private void useConflictResolution(final ConflictResolutionAction action) {
        handler.setProfile(new ProvisioningProfile<>(
                connector, TaskType.PULL, task, action, List.of(actions), "admin", false));
    }

    private void stubUpdatableRealm(final Realm realm, final String key, final String fullPath) {
        lenient().when(realm.getKey()).thenReturn(key);
        lenient().when(realm.getName()).thenReturn(REALM_NAME);
        lenient().when(realm.getFullPath()).thenReturn(fullPath);
        lenient().when(realm.getParent()).thenReturn(rootRealm);
        lenient().when(realmDAO.save(realm)).thenReturn(realm);
        RealmTO realmTO = new RealmTO();
        realmTO.setKey(key);
        realmTO.setName(REALM_NAME);
        realmTO.setFullPath(fullPath);
        lenient().when(binder.getRealmTO(eq(realm), anyBoolean())).thenReturn(realmTO);
    }

    private Object runDoHandle() {
        try {
            return handler.doHandle(delta, orgUnit);
        } catch (Throwable t) {
            return t;
        }
    }

    private Object runUpdate(final Realm realm) {
        try {
            return handler.update(delta, realm, false);
        } catch (Throwable t) {
            return t;
        }
    }

    private Object runDeprovision(final boolean unlink) {
        lenient().doReturn(new ArrayList<>(List.of(resource))).when(firstRealm).getResources();
        try {
            return handler.deprovision(delta, firstRealm, unlink);
        } catch (Throwable t) {
            return t;
        }
    }

    private Object runProvision(final RealmTO converted) {
        Realm destination = mock(Realm.class);
        lenient().when(destination.getFullPath()).thenReturn("/destination");
        lenient().when(task.isPerformCreate()).thenReturn(true);
        lenient().when(task.getDestinationRealm()).thenReturn(destination);
        lenient().when(connObjectUtils.getRealmTO(delta.getObject(), orgUnit)).thenReturn(converted);

        Realm createdRealm = mock(Realm.class);
        lenient().when(createdRealm.getKey()).thenReturn("r3");
        lenient().when(createdRealm.getName()).thenReturn(REALM_NAME);
        lenient().when(createdRealm.getParent()).thenReturn(destination);
        lenient().when(binder.create(any(), eq(converted))).thenReturn(createdRealm);
        lenient().when(realmDAO.save(createdRealm)).thenReturn(createdRealm);
        RealmTO createdRealmTO = new RealmTO();
        createdRealmTO.setKey("r3");
        createdRealmTO.setName(REALM_NAME);
        lenient().when(binder.getRealmTO(eq(createdRealm), anyBoolean())).thenReturn(createdRealmTO);

        try {
            return handler.provision(delta, orgUnit);
        } catch (Throwable t) {
            return t;
        }
    }

    @Nested
    @DisplayName("doHandle: test white-box su righe e rami non coperti dai test BB")
    class DoHandle {

        @Test
        @DisplayName("CAA1 due realm corrispondenti, conflict resolution IGNORE")
        void caa01TwoMatchesIgnore() throws Exception {
            useConflictResolution(ConflictResolutionAction.IGNORE);
            lenient().when(inboundMatcher.match(delta, orgUnit)).thenReturn(List.of(firstRealm, secondRealm));

            Object exit = runDoHandle();

            assertInstanceOf(IgnoreProvisionException.class, exit);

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
        @DisplayName("CAA2 due realm corrispondenti, conflict resolution LASTMATCH")
        void caa02TwoMatchesLastMatch() throws Exception {
            useConflictResolution(ConflictResolutionAction.LASTMATCH);
            lenient().when(inboundMatcher.match(delta, orgUnit)).thenReturn(List.of(firstRealm, secondRealm));

            Object exit = runDoHandle();

            assertEquals(OpEvent.Outcome.SUCCESS, exit);

            ArgumentCaptor<EntityTO> updated = ArgumentCaptor.forClass(EntityTO.class);
            verify(actions, times(1)).beforeUpdate(any(), any(), updated.capture(), any());
            assertEquals("r2", ((RealmTO) updated.getValue()).getKey());

            verify(actions, never()).beforeProvision(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeAssign(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeDeprovision(any(), any(), any());
            verify(actions, never()).beforeUnassign(any(), any(), any());
            verify(actions, never()).beforeLink(any(), any(), any());
            verify(actions, never()).beforeUnlink(any(), any(), any());
            verify(actions, never()).beforeDelete(any(), any(), any());

            verify(actions, times(1)).after(any(), any(), any(), any());
        }

        @Test
        @DisplayName("CAA3 due realm corrispondenti, conflict resolution FIRSTMATCH")
        void caa03TwoMatchesFirstMatch() throws Exception {
            useConflictResolution(ConflictResolutionAction.FIRSTMATCH);
            lenient().when(inboundMatcher.match(delta, orgUnit)).thenReturn(List.of(firstRealm, secondRealm));

            Object exit = runDoHandle();

            assertEquals(OpEvent.Outcome.SUCCESS, exit);

            ArgumentCaptor<EntityTO> updated = ArgumentCaptor.forClass(EntityTO.class);
            verify(actions, times(1)).beforeUpdate(any(), any(), updated.capture(), any());
            assertEquals("r1", ((RealmTO) updated.getValue()).getKey());

            verify(actions, never()).beforeProvision(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeAssign(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeDeprovision(any(), any(), any());
            verify(actions, never()).beforeUnassign(any(), any(), any());
            verify(actions, never()).beforeLink(any(), any(), any());
            verify(actions, never()).beforeUnlink(any(), any(), any());
            verify(actions, never()).beforeDelete(any(), any(), any());

            verify(actions, times(1)).after(any(), any(), any(), any());
        }

        @Test
        @DisplayName("CAA4 un realm corrispondente, il binder lancia IllegalStateException nel convertire il realm")
        void caa04IllegalStateFromCollaborator() throws Exception {
            lenient().when(inboundMatcher.match(delta, orgUnit)).thenReturn(List.of(firstRealm));
            lenient().when(binder.getRealmTO(eq(firstRealm), anyBoolean())).
                    thenThrow(new IllegalStateException("stato del realm non valido"));

            Object exit = runDoHandle();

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
    }
    @Nested
    @DisplayName("update: test white-box su righe e rami non coperti dai test BB")
    class Update {

        @Test
        @DisplayName("CAB1 la propagazione verso la risorsa esterna lancia PropagationException")
        void cab01PropagationFailure() throws Exception {
            lenient().when(taskExecutor.execute(any(), anyBoolean(), any())).
                    thenThrow(new PropagationException("resource-ldap", "connessione rifiutata"));

            Object exit = runUpdate(firstRealm);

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
    }
    @Nested
    @DisplayName("provision: test white-box su righe e rami non coperti dai test BB")
    class Provision {

        @Test
        @DisplayName("CAC1 realm vendite senza padre e senza percorso, destinazione del task /destination")
        void cac01WithoutParent() throws Exception {
            RealmTO converted = new RealmTO();
            converted.setName(REALM_NAME);

            Object exit = runProvision(converted);

            assertEquals(OpEvent.Outcome.SUCCESS, exit);

            ArgumentCaptor<RealmTO> provisioned = ArgumentCaptor.forClass(RealmTO.class);
            verify(actions, times(1)).beforeProvision(any(), any(), provisioned.capture());
            assertEquals("/destination", provisioned.getValue().getParent());
            assertEquals("/destination/" + REALM_NAME, provisioned.getValue().getFullPath());

            verify(actions, never()).beforeAssign(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeUpdate(any(), any(), any(), any());
            verify(actions, never()).beforeDeprovision(any(), any(), any());
            verify(actions, never()).beforeUnassign(any(), any(), any());
            verify(actions, never()).beforeLink(any(), any(), any());
            verify(actions, never()).beforeUnlink(any(), any(), any());
            verify(actions, never()).beforeDelete(any(), any(), any());

            verify(actions, times(1)).after(any(), any(), any(), any());
        }

        @Test
        @DisplayName("CAC2 realm vendite con padre /parent e senza percorso, destinazione del task /destination")
        void cac02WithParent() throws Exception {
            RealmTO converted = new RealmTO();
            converted.setName(REALM_NAME);
            converted.setParent("/parent");

            Object exit = runProvision(converted);

            assertEquals(OpEvent.Outcome.SUCCESS, exit);

            ArgumentCaptor<RealmTO> provisioned = ArgumentCaptor.forClass(RealmTO.class);
            verify(actions, times(1)).beforeProvision(any(), any(), provisioned.capture());
            assertEquals("/parent", provisioned.getValue().getParent());
            assertEquals("/parent/" + REALM_NAME, provisioned.getValue().getFullPath());

            verify(actions, never()).beforeAssign(any(), any(), nullable(RealmTO.class));
            verify(actions, never()).beforeUpdate(any(), any(), any(), any());
            verify(actions, never()).beforeDeprovision(any(), any(), any());
            verify(actions, never()).beforeUnassign(any(), any(), any());
            verify(actions, never()).beforeLink(any(), any(), any());
            verify(actions, never()).beforeUnlink(any(), any(), any());
            verify(actions, never()).beforeDelete(any(), any(), any());

            verify(actions, times(1)).after(any(), any(), any(), any());
        }
    }
    @Nested
    @DisplayName("deprovision: test white-box su righe e rami non coperti dai test BB")
    class Deprovision {

        @Test
        @DisplayName("CAD1 aggiornamento non consentito dal task, unlink false")
        void cad01UpdateNotAllowedWithoutUnlink() throws Exception {
            lenient().when(task.isPerformUpdate()).thenReturn(false);

            Object exit = runDeprovision(false);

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
        @DisplayName("CAD2 aggiornamento non consentito dal task, unlink true")
        void cad02UpdateNotAllowedWithUnlink() throws Exception {
            lenient().when(task.isPerformUpdate()).thenReturn(false);

            Object exit = runDeprovision(true);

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
        @DisplayName("CAD3 la propagazione verso la risorsa esterna lancia PropagationException")
        void cad03PropagationFailure() throws Exception {
            lenient().when(taskExecutor.execute(any(), anyBoolean(), any())).
                    thenThrow(new PropagationException("resource-ldap", "connessione rifiutata"));

            Object exit = runDeprovision(false);

            assertEquals(OpEvent.Outcome.FAILURE, exit);

            verify(actions, times(1)).beforeDeprovision(any(), any(), any());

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

    @Test
    @DisplayName("CAD4 la propagazione verso la risorsa esterna lancia un'eccezione generica")
    void cad04GenericFailure() throws Exception {
        lenient().when(taskExecutor.execute(any(), anyBoolean(), any())).
                thenThrow(new IllegalStateException("risorsa non disponibile"));

        Object exit = runDeprovision(false);

        assertEquals(OpEvent.Outcome.FAILURE, exit);

        verify(actions, times(1)).beforeDeprovision(any(), any(), any());
        verify(actions, times(1)).onError(any(), any(), any());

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