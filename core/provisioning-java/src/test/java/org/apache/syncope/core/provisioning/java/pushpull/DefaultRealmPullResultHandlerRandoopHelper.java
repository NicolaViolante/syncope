package org.apache.syncope.core.provisioning.java.pushpull;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyBoolean;
import static org.mockito.ArgumentMatchers.notNull;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;
import org.apache.syncope.common.lib.to.RealmTO;
import org.apache.syncope.common.lib.types.ConflictResolutionAction;
import org.apache.syncope.common.lib.types.MatchingRule;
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
import org.apache.syncope.core.provisioning.api.data.RealmDataBinder;
import org.apache.syncope.core.provisioning.api.notification.NotificationManager;
import org.apache.syncope.core.provisioning.api.propagation.PropagationException;
import org.apache.syncope.core.provisioning.api.propagation.PropagationManager;
import org.apache.syncope.core.provisioning.api.propagation.PropagationTaskExecutor;
import org.apache.syncope.core.provisioning.api.pushpull.InboundActions;
import org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile;
import org.apache.syncope.core.provisioning.java.utils.ConnObjectUtils;
import org.apache.syncope.core.spring.security.SecurityProperties;
import org.identityconnectors.framework.common.objects.ConnectorObjectBuilder;
import org.identityconnectors.framework.common.objects.ObjectClass;
import org.identityconnectors.framework.common.objects.SyncDelta;
import org.identityconnectors.framework.common.objects.SyncDeltaBuilder;
import org.identityconnectors.framework.common.objects.SyncDeltaType;
import org.identityconnectors.framework.common.objects.SyncToken;

public final class DefaultRealmPullResultHandlerRandoopHelper {

    private DefaultRealmPullResultHandlerRandoopHelper() {
    }

    public static DefaultRealmPullResultHandler handler(
            final int matchingRealms,
            final ConflictResolutionAction conflict,
            final MatchingRule rule,
            final UnmatchingRule unmatching,
            final boolean performCreate,
            final boolean performUpdate,
            final boolean dryRun,
            final boolean propagationFails,
            final String remoteFullPath) {

        List<Realm> found = new ArrayList<>();
        for (int i = 0; i < matchingRealms; i++) {
            found.add(realm(remoteFullPath));
        }

        PullTask task = mock(PullTask.class);
        ExternalResource resource = mock(ExternalResource.class);
        when(task.getResource()).thenReturn(resource);
        Realm destination = mock(Realm.class);
        when(task.getDestinationRealm()).thenReturn(destination);
        when(task.getMatchingRule()).thenReturn(rule);
        when(task.getUnmatchingRule()).thenReturn(unmatching);
        when(task.isPerformCreate()).thenReturn(performCreate);
        when(task.isPerformUpdate()).thenReturn(performUpdate);

        DefaultRealmPullResultHandler handler = new DefaultRealmPullResultHandler();
        handler.inboundMatcher = mock(InboundMatcher.class);
        handler.connObjectUtils = mock(ConnObjectUtils.class);
        handler.searchDAO = mock(AnySearchDAO.class);
        handler.taskDAO = mock(TaskDAO.class);
        handler.casSPClientAppDAO = mock(CASSPClientAppDAO.class);
        handler.oidcRPClientAppDAO = mock(OIDCRPClientAppDAO.class);
        handler.saml2SPClientAppDAO = mock(SAML2SPClientAppDAO.class);
        handler.realmDAO = mock(RealmDAO.class);
        handler.realmSearchDAO = mock(RealmSearchDAO.class);
        handler.binder = mock(RealmDataBinder.class);
        handler.notificationManager = mock(NotificationManager.class);
        handler.auditManager = mock(AuditManager.class);
        handler.propagationManager = mock(PropagationManager.class);
        handler.taskExecutor = mock(PropagationTaskExecutor.class);
        handler.securityProperties = mock(SecurityProperties.class);

        when(handler.inboundMatcher.match(any(), any())).thenReturn(found);
        RealmTO remote = new RealmTO();
        remote.setFullPath(remoteFullPath);
        when(handler.connObjectUtils.getRealmTO(notNull(), any())).thenReturn(remote);
        Realm created = realm(remoteFullPath);
        when(handler.binder.create(any(), any())).thenReturn(created);
        when(handler.realmDAO.save(any())).thenAnswer(inv -> inv.getArgument(0));
        RealmTO stored = new RealmTO();
        stored.setKey("key");
        when(handler.binder.getRealmTO(any(), anyBoolean())).thenReturn(stored);
        if (propagationFails) {
            when(handler.taskExecutor.execute(any(), anyBoolean(), any())).
                    thenThrow(new PropagationException("resource", "propagazione fallita"));
        }

        handler.setProfile(new ProvisioningProfile<>(
                null, TaskType.PULL, task, conflict, List.<InboundActions>of(), null, dryRun));
        return handler;
    }

    public static Realm realm(final String fullPath) {
        Realm realm = mock(Realm.class);
        when(realm.getKey()).thenReturn("key");
        when(realm.getFullPath()).thenReturn(fullPath);
        doReturn(new ArrayList<>()).when(realm).getResources();
        return realm;
    }

    public static SyncDelta delta(final SyncDeltaType type, final String name) {
        return new SyncDeltaBuilder().
                setDeltaType(type).
                setToken(new SyncToken(1)).
                setObject(new ConnectorObjectBuilder().
                        setObjectClass(new ObjectClass("organizationalUnit")).
                        setUid(name).
                        setName(name).
                        build()).
                build();
    }
}