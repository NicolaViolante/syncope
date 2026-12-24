package org.apache.syncope.core.provisioning.java.pushpull;

import static org.junit.jupiter.api.Assertions.assertThrows;

import org.apache.syncope.common.lib.to.OrgUnit;
import org.apache.syncope.core.persistence.api.entity.Realm;
import org.identityconnectors.framework.common.objects.SyncDelta;
import org.junit.jupiter.api.Test;

class DefaultRealmPullResultHandlerESTest {

    @Test
    void test00() {
        DefaultRealmPullResultHandler handler = new DefaultRealmPullResultHandler();
        assertThrows(NullPointerException.class, () -> handler.update((SyncDelta) null, (Realm) null, false));
    }

    @Test
    void test02() {
        DefaultRealmPullResultHandler handler = new DefaultRealmPullResultHandler();
        OrgUnit orgUnit = new OrgUnit();
        assertThrows(NullPointerException.class, () -> handler.provision((SyncDelta) null, orgUnit));
    }

    @Test
    void test06() {
        DefaultRealmPullResultHandler handler = new DefaultRealmPullResultHandler();
        OrgUnit orgUnit = new OrgUnit();
        assertThrows(NullPointerException.class, () -> handler.doHandle((SyncDelta) null, orgUnit));
    }

    @Test
    void test07() {
        DefaultRealmPullResultHandler handler = new DefaultRealmPullResultHandler();
        assertThrows(NullPointerException.class, () -> handler.deprovision((SyncDelta) null, (Realm) null, true));
    }
}