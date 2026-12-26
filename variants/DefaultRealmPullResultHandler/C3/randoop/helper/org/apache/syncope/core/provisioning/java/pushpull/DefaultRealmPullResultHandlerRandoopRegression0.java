package org.apache.syncope.core.provisioning.java.pushpull;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class DefaultRealmPullResultHandlerRandoopRegression0 {

    public static boolean debug = false;

    public void assertBooleanArrayEquals(boolean[] expectedArray, boolean[] actualArray) {
        if (expectedArray.length != actualArray.length) {
            throw new AssertionError("Array lengths differ: " + expectedArray.length + " != " + actualArray.length);
        }
        for (int i = 0; i < expectedArray.length; i++) {
            if (expectedArray[i] != actualArray[i]) {
                throw new AssertionError("Arrays differ at index " + i + ": " + expectedArray[i] + " != " + actualArray[i]);
            }
        }
    }

    @Test
    public void test01() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test01");
        org.apache.syncope.common.lib.types.MatchingRule matchingRule0 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str1 = org.apache.syncope.common.lib.types.MatchingRule.toOp(matchingRule0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.common.lib.types.MatchingRule.name()\" because \"rule\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test02() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test02");
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule0 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        java.lang.String str1 = org.apache.syncope.common.lib.types.UnmatchingRule.toOp(unmatchingRule0);
        org.junit.Assert.assertTrue("'" + unmatchingRule0 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule0.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "unmatchingrule_assign" + "'", str1, "unmatchingrule_assign");
    }

    @Test
    public void test03() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test03");
        org.apache.syncope.common.lib.types.MatchingRule matchingRule0 = org.apache.syncope.common.lib.types.MatchingRule.UNLINK;
        org.junit.Assert.assertTrue("'" + matchingRule0 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNLINK + "'", matchingRule0.equals(org.apache.syncope.common.lib.types.MatchingRule.UNLINK));
    }

    @Test
    public void test04() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test04");
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.identityconnectors.framework.common.objects.SyncDelta syncDelta2 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType0, "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Parameter 'deltaType' must not be null.");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test05() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test05");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction1 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule2 = org.apache.syncope.common.lib.types.MatchingRule.IGNORE;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule3 = org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler9 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction1, matchingRule2, unmatchingRule3, true, false, false, false, "hi!");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction11 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule12 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule13 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler19 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction11, matchingRule12, unmatchingRule13, false, false, true, true, "");
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType20 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta22 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType20, "unmatchingrule_assign");
        org.apache.syncope.core.persistence.api.entity.Realm realm24 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.realm("hi!");
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome26 = defaultRealmPullResultHandler19.deprovision(syncDelta22, realm24, false);
        org.apache.syncope.common.lib.to.OrgUnit orgUnit27 = null;
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome28 = defaultRealmPullResultHandler9.provision(syncDelta22, orgUnit27);
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType29 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta31 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType29, "unmatchingrule_assign");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction33 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule34 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule35 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler41 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction33, matchingRule34, unmatchingRule35, false, false, true, true, "");
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType42 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta44 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType42, "unmatchingrule_assign");
        org.apache.syncope.core.persistence.api.entity.Realm realm46 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.realm("hi!");
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome48 = defaultRealmPullResultHandler41.deprovision(syncDelta44, realm46, false);
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome50 = defaultRealmPullResultHandler9.update(syncDelta31, realm46, false);
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType51 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta53 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType51, "unmatchingrule_assign");
        org.apache.syncope.core.persistence.api.entity.Realm realm55 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.realm("");
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome57 = defaultRealmPullResultHandler9.deprovision(syncDelta53, realm55, true);
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction59 = org.apache.syncope.common.lib.types.ConflictResolutionAction.FIRSTMATCH;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule60 = org.apache.syncope.common.lib.types.MatchingRule.IGNORE;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule61 = null;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler67 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler((int) (byte) 1, conflictResolutionAction59, matchingRule60, unmatchingRule61, false, false, true, false, "unmatchingrule_assign");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction69 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule70 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule71 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler77 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction69, matchingRule70, unmatchingRule71, false, false, true, true, "");
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType78 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta80 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType78, "unmatchingrule_assign");
        org.apache.syncope.core.persistence.api.entity.Realm realm82 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.realm("hi!");
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome84 = defaultRealmPullResultHandler77.deprovision(syncDelta80, realm82, false);
        org.apache.syncope.common.lib.to.OrgUnit orgUnit85 = null;
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome86 = defaultRealmPullResultHandler67.provision(syncDelta80, orgUnit85);
        org.apache.syncope.core.persistence.api.entity.Realm realm88 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.realm("hi!");
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome90 = defaultRealmPullResultHandler9.update(syncDelta80, realm88, true);
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType91 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta93 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType91, "unmatchingrule_assign");
        org.apache.syncope.common.lib.to.OrgUnit orgUnit94 = null;
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome95 = defaultRealmPullResultHandler9.doHandle(syncDelta93, orgUnit94);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction1 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction1.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule2 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.IGNORE + "'", matchingRule2.equals(org.apache.syncope.common.lib.types.MatchingRule.IGNORE));
        org.junit.Assert.assertTrue("'" + unmatchingRule3 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE + "'", unmatchingRule3.equals(org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler9);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction11 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction11.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule12 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule12.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertTrue("'" + unmatchingRule13 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule13.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler19);
        org.junit.Assert.assertTrue("'" + syncDeltaType20 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType20.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta22);
        org.junit.Assert.assertNotNull(realm24);
        org.junit.Assert.assertTrue("'" + outcome26 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome26.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + outcome28 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome28.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + syncDeltaType29 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType29.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta31);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction33 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction33.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule34 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule34.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertTrue("'" + unmatchingRule35 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule35.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler41);
        org.junit.Assert.assertTrue("'" + syncDeltaType42 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType42.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta44);
        org.junit.Assert.assertNotNull(realm46);
        org.junit.Assert.assertTrue("'" + outcome48 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome48.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + outcome50 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome50.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + syncDeltaType51 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType51.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta53);
        org.junit.Assert.assertNotNull(realm55);
        org.junit.Assert.assertTrue("'" + outcome57 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome57.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + conflictResolutionAction59 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.FIRSTMATCH + "'", conflictResolutionAction59.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.FIRSTMATCH));
        org.junit.Assert.assertTrue("'" + matchingRule60 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.IGNORE + "'", matchingRule60.equals(org.apache.syncope.common.lib.types.MatchingRule.IGNORE));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler67);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction69 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction69.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule70 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule70.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertTrue("'" + unmatchingRule71 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule71.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler77);
        org.junit.Assert.assertTrue("'" + syncDeltaType78 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType78.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta80);
        org.junit.Assert.assertNotNull(realm82);
        org.junit.Assert.assertTrue("'" + outcome84 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome84.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + outcome86 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome86.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertNotNull(realm88);
        org.junit.Assert.assertTrue("'" + outcome90 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome90.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + syncDeltaType91 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType91.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta93);
        org.junit.Assert.assertTrue("'" + outcome95 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome95.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
    }

    @Test
    public void test06() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test06");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction2 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule3 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule4 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler10 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction2, matchingRule3, unmatchingRule4, false, false, true, true, "");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction13 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule14 = org.apache.syncope.common.lib.types.MatchingRule.IGNORE;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule15 = org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler21 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction13, matchingRule14, unmatchingRule15, true, false, false, false, "hi!");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction23 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule24 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule25 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler31 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction23, matchingRule24, unmatchingRule25, false, false, true, true, "");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction33 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule34 = org.apache.syncope.common.lib.types.MatchingRule.IGNORE;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule35 = org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler41 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction33, matchingRule34, unmatchingRule35, true, false, false, false, "hi!");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler47 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler((int) (short) 10, conflictResolutionAction13, matchingRule24, unmatchingRule35, true, true, true, false, "unmatchingrule_assign");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction50 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule51 = org.apache.syncope.common.lib.types.MatchingRule.IGNORE;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule52 = org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler58 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction50, matchingRule51, unmatchingRule52, true, false, false, false, "hi!");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction60 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule61 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule62 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler68 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction60, matchingRule61, unmatchingRule62, false, false, true, true, "");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction70 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule71 = org.apache.syncope.common.lib.types.MatchingRule.IGNORE;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule72 = org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler78 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction70, matchingRule71, unmatchingRule72, true, false, false, false, "hi!");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler84 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler((int) (short) 10, conflictResolutionAction50, matchingRule61, unmatchingRule72, true, true, true, false, "unmatchingrule_assign");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler90 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler((int) '4', conflictResolutionAction2, matchingRule24, unmatchingRule72, true, true, true, true, "unmatchingrule_provision");
        org.junit.Assert.assertTrue("'" + conflictResolutionAction2 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction2.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule3 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule3.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertTrue("'" + unmatchingRule4 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule4.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler10);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction13 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction13.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule14 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.IGNORE + "'", matchingRule14.equals(org.apache.syncope.common.lib.types.MatchingRule.IGNORE));
        org.junit.Assert.assertTrue("'" + unmatchingRule15 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE + "'", unmatchingRule15.equals(org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler21);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction23 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction23.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule24 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule24.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertTrue("'" + unmatchingRule25 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule25.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler31);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction33 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction33.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule34 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.IGNORE + "'", matchingRule34.equals(org.apache.syncope.common.lib.types.MatchingRule.IGNORE));
        org.junit.Assert.assertTrue("'" + unmatchingRule35 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE + "'", unmatchingRule35.equals(org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler41);
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler47);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction50 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction50.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule51 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.IGNORE + "'", matchingRule51.equals(org.apache.syncope.common.lib.types.MatchingRule.IGNORE));
        org.junit.Assert.assertTrue("'" + unmatchingRule52 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE + "'", unmatchingRule52.equals(org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler58);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction60 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction60.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule61 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule61.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertTrue("'" + unmatchingRule62 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule62.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler68);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction70 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction70.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule71 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.IGNORE + "'", matchingRule71.equals(org.apache.syncope.common.lib.types.MatchingRule.IGNORE));
        org.junit.Assert.assertTrue("'" + unmatchingRule72 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE + "'", unmatchingRule72.equals(org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler78);
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler84);
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler90);
    }

    @Test
    public void test07() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test07");
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.identityconnectors.framework.common.objects.SyncDelta syncDelta2 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType0, "unmatchingrule_provision");
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Parameter 'deltaType' must not be null.");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test08() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test08");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction1 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule2 = org.apache.syncope.common.lib.types.MatchingRule.IGNORE;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule3 = org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler9 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction1, matchingRule2, unmatchingRule3, true, false, false, false, "hi!");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction11 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule12 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule13 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler19 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction11, matchingRule12, unmatchingRule13, false, false, true, true, "");
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType20 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta22 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType20, "unmatchingrule_assign");
        org.apache.syncope.core.persistence.api.entity.Realm realm24 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.realm("hi!");
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome26 = defaultRealmPullResultHandler19.deprovision(syncDelta22, realm24, false);
        org.apache.syncope.common.lib.to.OrgUnit orgUnit27 = null;
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome28 = defaultRealmPullResultHandler9.provision(syncDelta22, orgUnit27);
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType29 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta31 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType29, "unmatchingrule_assign");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction33 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule34 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule35 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler41 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction33, matchingRule34, unmatchingRule35, false, false, true, true, "");
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType42 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta44 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType42, "unmatchingrule_assign");
        org.apache.syncope.core.persistence.api.entity.Realm realm46 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.realm("hi!");
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome48 = defaultRealmPullResultHandler41.deprovision(syncDelta44, realm46, false);
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome50 = defaultRealmPullResultHandler9.update(syncDelta31, realm46, false);
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType51 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta53 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType51, "unmatchingrule_assign");
        org.apache.syncope.core.persistence.api.entity.Realm realm55 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.realm("");
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome57 = defaultRealmPullResultHandler9.deprovision(syncDelta53, realm55, true);
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType58 = org.identityconnectors.framework.common.objects.SyncDeltaType.UPDATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta60 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType58, "hi!");
        org.apache.syncope.common.lib.to.OrgUnit orgUnit61 = null;
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome62 = defaultRealmPullResultHandler9.doHandle(syncDelta60, orgUnit61);
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction64 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule65 = org.apache.syncope.common.lib.types.MatchingRule.IGNORE;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule66 = org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler72 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction64, matchingRule65, unmatchingRule66, true, false, false, false, "hi!");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction74 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule75 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule76 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler82 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction74, matchingRule75, unmatchingRule76, false, false, true, true, "");
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType83 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta85 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType83, "unmatchingrule_assign");
        org.apache.syncope.core.persistence.api.entity.Realm realm87 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.realm("hi!");
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome89 = defaultRealmPullResultHandler82.deprovision(syncDelta85, realm87, false);
        org.apache.syncope.common.lib.to.OrgUnit orgUnit90 = null;
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome91 = defaultRealmPullResultHandler72.provision(syncDelta85, orgUnit90);
        org.apache.syncope.common.lib.to.OrgUnit orgUnit92 = null;
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome93 = defaultRealmPullResultHandler9.provision(syncDelta85, orgUnit92);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction1 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction1.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule2 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.IGNORE + "'", matchingRule2.equals(org.apache.syncope.common.lib.types.MatchingRule.IGNORE));
        org.junit.Assert.assertTrue("'" + unmatchingRule3 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE + "'", unmatchingRule3.equals(org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler9);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction11 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction11.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule12 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule12.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertTrue("'" + unmatchingRule13 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule13.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler19);
        org.junit.Assert.assertTrue("'" + syncDeltaType20 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType20.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta22);
        org.junit.Assert.assertNotNull(realm24);
        org.junit.Assert.assertTrue("'" + outcome26 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome26.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + outcome28 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome28.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + syncDeltaType29 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType29.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta31);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction33 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction33.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule34 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule34.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertTrue("'" + unmatchingRule35 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule35.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler41);
        org.junit.Assert.assertTrue("'" + syncDeltaType42 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType42.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta44);
        org.junit.Assert.assertNotNull(realm46);
        org.junit.Assert.assertTrue("'" + outcome48 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome48.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + outcome50 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome50.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + syncDeltaType51 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType51.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta53);
        org.junit.Assert.assertNotNull(realm55);
        org.junit.Assert.assertTrue("'" + outcome57 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome57.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + syncDeltaType58 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.UPDATE + "'", syncDeltaType58.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.UPDATE));
        org.junit.Assert.assertNotNull(syncDelta60);
        org.junit.Assert.assertTrue("'" + outcome62 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome62.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + conflictResolutionAction64 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction64.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule65 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.IGNORE + "'", matchingRule65.equals(org.apache.syncope.common.lib.types.MatchingRule.IGNORE));
        org.junit.Assert.assertTrue("'" + unmatchingRule66 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE + "'", unmatchingRule66.equals(org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler72);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction74 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction74.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule75 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule75.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertTrue("'" + unmatchingRule76 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule76.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler82);
        org.junit.Assert.assertTrue("'" + syncDeltaType83 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType83.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta85);
        org.junit.Assert.assertNotNull(realm87);
        org.junit.Assert.assertTrue("'" + outcome89 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome89.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + outcome91 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome91.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + outcome93 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome93.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
    }

    @Test
    public void test09() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test09");
        org.apache.syncope.common.lib.types.MatchingRule matchingRule0 = org.apache.syncope.common.lib.types.MatchingRule.IGNORE;
        java.lang.String str1 = org.apache.syncope.common.lib.types.MatchingRule.toOp(matchingRule0);
        java.lang.String str2 = org.apache.syncope.common.lib.types.MatchingRule.toOp(matchingRule0);
        org.junit.Assert.assertTrue("'" + matchingRule0 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.IGNORE + "'", matchingRule0.equals(org.apache.syncope.common.lib.types.MatchingRule.IGNORE));
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "matchingrule_ignore" + "'", str1, "matchingrule_ignore");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "matchingrule_ignore" + "'", str2, "matchingrule_ignore");
    }

    @Test
    public void test10() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test10");
        org.apache.syncope.core.persistence.api.entity.Realm realm1 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.realm("matchingrule_unassign");
        org.junit.Assert.assertNotNull(realm1);
    }

    @Test
    public void test11() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test11");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction1 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule2 = org.apache.syncope.common.lib.types.MatchingRule.IGNORE;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule3 = org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler9 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction1, matchingRule2, unmatchingRule3, true, false, false, false, "hi!");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction11 = org.apache.syncope.common.lib.types.ConflictResolutionAction.FIRSTMATCH;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule12 = org.apache.syncope.common.lib.types.MatchingRule.IGNORE;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule13 = null;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler19 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler((int) (byte) 1, conflictResolutionAction11, matchingRule12, unmatchingRule13, false, false, true, false, "unmatchingrule_assign");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction21 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule22 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule23 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler29 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction21, matchingRule22, unmatchingRule23, false, false, true, true, "");
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType30 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta32 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType30, "unmatchingrule_assign");
        org.apache.syncope.core.persistence.api.entity.Realm realm34 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.realm("hi!");
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome36 = defaultRealmPullResultHandler29.deprovision(syncDelta32, realm34, false);
        org.apache.syncope.common.lib.to.OrgUnit orgUnit37 = null;
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome38 = defaultRealmPullResultHandler19.provision(syncDelta32, orgUnit37);
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType39 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta41 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType39, "unmatchingrule_assign");
        org.apache.syncope.common.lib.to.OrgUnit orgUnit42 = null;
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome43 = defaultRealmPullResultHandler19.provision(syncDelta41, orgUnit42);
        org.apache.syncope.core.persistence.api.entity.Realm realm45 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.realm("");
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome47 = defaultRealmPullResultHandler9.update(syncDelta41, realm45, false);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction1 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction1.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule2 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.IGNORE + "'", matchingRule2.equals(org.apache.syncope.common.lib.types.MatchingRule.IGNORE));
        org.junit.Assert.assertTrue("'" + unmatchingRule3 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE + "'", unmatchingRule3.equals(org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler9);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction11 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.FIRSTMATCH + "'", conflictResolutionAction11.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.FIRSTMATCH));
        org.junit.Assert.assertTrue("'" + matchingRule12 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.IGNORE + "'", matchingRule12.equals(org.apache.syncope.common.lib.types.MatchingRule.IGNORE));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler19);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction21 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction21.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule22 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule22.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertTrue("'" + unmatchingRule23 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule23.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler29);
        org.junit.Assert.assertTrue("'" + syncDeltaType30 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType30.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta32);
        org.junit.Assert.assertNotNull(realm34);
        org.junit.Assert.assertTrue("'" + outcome36 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome36.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + outcome38 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome38.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + syncDeltaType39 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType39.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta41);
        org.junit.Assert.assertTrue("'" + outcome43 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome43.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertNotNull(realm45);
        org.junit.Assert.assertTrue("'" + outcome47 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome47.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
    }

    @Test
    public void test12() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test12");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction1 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule2 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule3 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler9 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction1, matchingRule2, unmatchingRule3, false, false, true, true, "");
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType10 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta12 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType10, "unmatchingrule_assign");
        org.apache.syncope.core.persistence.api.entity.Realm realm14 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.realm("hi!");
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome16 = defaultRealmPullResultHandler9.deprovision(syncDelta12, realm14, false);
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction18 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule19 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule20 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler26 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction18, matchingRule19, unmatchingRule20, false, false, true, true, "");
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType27 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta29 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType27, "unmatchingrule_assign");
        org.apache.syncope.core.persistence.api.entity.Realm realm31 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.realm("hi!");
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome33 = defaultRealmPullResultHandler26.deprovision(syncDelta29, realm31, false);
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction35 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule36 = org.apache.syncope.common.lib.types.MatchingRule.IGNORE;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule37 = org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler43 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction35, matchingRule36, unmatchingRule37, true, false, false, false, "hi!");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction45 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule46 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule47 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler53 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction45, matchingRule46, unmatchingRule47, false, false, true, true, "");
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType54 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta56 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType54, "unmatchingrule_assign");
        org.apache.syncope.core.persistence.api.entity.Realm realm58 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.realm("hi!");
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome60 = defaultRealmPullResultHandler53.deprovision(syncDelta56, realm58, false);
        org.apache.syncope.common.lib.to.OrgUnit orgUnit61 = null;
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome62 = defaultRealmPullResultHandler43.provision(syncDelta56, orgUnit61);
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType63 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta65 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType63, "unmatchingrule_assign");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction67 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule68 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule69 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler75 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction67, matchingRule68, unmatchingRule69, false, false, true, true, "");
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType76 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta78 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType76, "unmatchingrule_assign");
        org.apache.syncope.core.persistence.api.entity.Realm realm80 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.realm("hi!");
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome82 = defaultRealmPullResultHandler75.deprovision(syncDelta78, realm80, false);
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome84 = defaultRealmPullResultHandler43.update(syncDelta65, realm80, false);
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome86 = defaultRealmPullResultHandler9.deprovision(syncDelta29, realm80, false);
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType87 = org.identityconnectors.framework.common.objects.SyncDeltaType.UPDATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta89 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType87, "unmatchingrule_assign");
        org.apache.syncope.common.lib.to.OrgUnit orgUnit90 = null;
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome91 = defaultRealmPullResultHandler9.doHandle(syncDelta89, orgUnit90);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction1 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction1.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule2 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule2.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertTrue("'" + unmatchingRule3 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule3.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler9);
        org.junit.Assert.assertTrue("'" + syncDeltaType10 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType10.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta12);
        org.junit.Assert.assertNotNull(realm14);
        org.junit.Assert.assertTrue("'" + outcome16 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome16.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + conflictResolutionAction18 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction18.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule19 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule19.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertTrue("'" + unmatchingRule20 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule20.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler26);
        org.junit.Assert.assertTrue("'" + syncDeltaType27 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType27.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta29);
        org.junit.Assert.assertNotNull(realm31);
        org.junit.Assert.assertTrue("'" + outcome33 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome33.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + conflictResolutionAction35 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction35.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule36 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.IGNORE + "'", matchingRule36.equals(org.apache.syncope.common.lib.types.MatchingRule.IGNORE));
        org.junit.Assert.assertTrue("'" + unmatchingRule37 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE + "'", unmatchingRule37.equals(org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler43);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction45 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction45.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule46 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule46.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertTrue("'" + unmatchingRule47 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule47.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler53);
        org.junit.Assert.assertTrue("'" + syncDeltaType54 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType54.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta56);
        org.junit.Assert.assertNotNull(realm58);
        org.junit.Assert.assertTrue("'" + outcome60 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome60.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + outcome62 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome62.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + syncDeltaType63 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType63.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta65);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction67 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction67.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule68 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule68.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertTrue("'" + unmatchingRule69 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule69.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler75);
        org.junit.Assert.assertTrue("'" + syncDeltaType76 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType76.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta78);
        org.junit.Assert.assertNotNull(realm80);
        org.junit.Assert.assertTrue("'" + outcome82 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome82.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + outcome84 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome84.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + outcome86 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome86.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + syncDeltaType87 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.UPDATE + "'", syncDeltaType87.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.UPDATE));
        org.junit.Assert.assertNotNull(syncDelta89);
        org.junit.Assert.assertTrue("'" + outcome91 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome91.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
    }

    @Test
    public void test13() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test13");
        org.apache.syncope.common.lib.types.MatchingRule matchingRule0 = org.apache.syncope.common.lib.types.MatchingRule.DEPROVISION;
        java.lang.String str1 = org.apache.syncope.common.lib.types.MatchingRule.toOp(matchingRule0);
        java.lang.String str2 = org.apache.syncope.common.lib.types.MatchingRule.toOp(matchingRule0);
        java.lang.String str3 = org.apache.syncope.common.lib.types.MatchingRule.toOp(matchingRule0);
        org.junit.Assert.assertTrue("'" + matchingRule0 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.DEPROVISION + "'", matchingRule0.equals(org.apache.syncope.common.lib.types.MatchingRule.DEPROVISION));
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "matchingrule_deprovision" + "'", str1, "matchingrule_deprovision");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "matchingrule_deprovision" + "'", str2, "matchingrule_deprovision");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "matchingrule_deprovision" + "'", str3, "matchingrule_deprovision");
    }

    @Test
    public void test14() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test14");
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType0 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta2 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType0, "unmatchingrule_assign");
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta4 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType0, "unmatchingrule_provision");
        // The following exception was thrown during execution in test generation
        try {
            org.identityconnectors.framework.common.objects.SyncDelta syncDelta6 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType0, "");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Uid value must not be blank!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + syncDeltaType0 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType0.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta2);
        org.junit.Assert.assertNotNull(syncDelta4);
    }

    @Test
    public void test15() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test15");
        org.apache.syncope.core.persistence.api.entity.Realm realm1 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.realm("matchingrule_link");
        org.junit.Assert.assertNotNull(realm1);
    }

    @Test
    public void test16() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test16");
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule0 = org.apache.syncope.common.lib.types.UnmatchingRule.UNLINK;
        java.lang.String str1 = org.apache.syncope.common.lib.types.UnmatchingRule.toOp(unmatchingRule0);
        org.junit.Assert.assertTrue("'" + unmatchingRule0 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.UNLINK + "'", unmatchingRule0.equals(org.apache.syncope.common.lib.types.UnmatchingRule.UNLINK));
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "unmatchingrule_unlink" + "'", str1, "unmatchingrule_unlink");
    }

    @Test
    public void test17() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test17");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction1 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule2 = org.apache.syncope.common.lib.types.MatchingRule.IGNORE;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule3 = org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler9 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction1, matchingRule2, unmatchingRule3, true, false, false, false, "hi!");
        java.lang.String str10 = org.apache.syncope.common.lib.types.MatchingRule.toOp(matchingRule2);
        java.lang.String str11 = org.apache.syncope.common.lib.types.MatchingRule.toOp(matchingRule2);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction1 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction1.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule2 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.IGNORE + "'", matchingRule2.equals(org.apache.syncope.common.lib.types.MatchingRule.IGNORE));
        org.junit.Assert.assertTrue("'" + unmatchingRule3 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE + "'", unmatchingRule3.equals(org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "matchingrule_ignore" + "'", str10, "matchingrule_ignore");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "matchingrule_ignore" + "'", str11, "matchingrule_ignore");
    }

    @Test
    public void test18() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test18");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction1 = org.apache.syncope.common.lib.types.ConflictResolutionAction.FIRSTMATCH;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule2 = org.apache.syncope.common.lib.types.MatchingRule.IGNORE;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule3 = null;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler9 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler((int) (byte) 1, conflictResolutionAction1, matchingRule2, unmatchingRule3, false, false, true, false, "unmatchingrule_assign");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction11 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule12 = org.apache.syncope.common.lib.types.MatchingRule.IGNORE;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule13 = org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler19 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction11, matchingRule12, unmatchingRule13, true, false, false, false, "hi!");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction21 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule22 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule23 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler29 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction21, matchingRule22, unmatchingRule23, false, false, true, true, "");
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType30 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta32 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType30, "unmatchingrule_assign");
        org.apache.syncope.core.persistence.api.entity.Realm realm34 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.realm("hi!");
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome36 = defaultRealmPullResultHandler29.deprovision(syncDelta32, realm34, false);
        org.apache.syncope.common.lib.to.OrgUnit orgUnit37 = null;
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome38 = defaultRealmPullResultHandler19.provision(syncDelta32, orgUnit37);
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType39 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta41 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType39, "unmatchingrule_assign");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction43 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule44 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule45 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler51 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction43, matchingRule44, unmatchingRule45, false, false, true, true, "");
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType52 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta54 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType52, "unmatchingrule_assign");
        org.apache.syncope.core.persistence.api.entity.Realm realm56 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.realm("hi!");
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome58 = defaultRealmPullResultHandler51.deprovision(syncDelta54, realm56, false);
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome60 = defaultRealmPullResultHandler19.update(syncDelta41, realm56, false);
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType61 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta63 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType61, "unmatchingrule_assign");
        org.apache.syncope.core.persistence.api.entity.Realm realm65 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.realm("");
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome67 = defaultRealmPullResultHandler19.deprovision(syncDelta63, realm65, true);
        org.apache.syncope.common.lib.to.OrgUnit orgUnit68 = null;
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome69 = defaultRealmPullResultHandler9.provision(syncDelta63, orgUnit68);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction1 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.FIRSTMATCH + "'", conflictResolutionAction1.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.FIRSTMATCH));
        org.junit.Assert.assertTrue("'" + matchingRule2 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.IGNORE + "'", matchingRule2.equals(org.apache.syncope.common.lib.types.MatchingRule.IGNORE));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler9);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction11 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction11.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule12 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.IGNORE + "'", matchingRule12.equals(org.apache.syncope.common.lib.types.MatchingRule.IGNORE));
        org.junit.Assert.assertTrue("'" + unmatchingRule13 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE + "'", unmatchingRule13.equals(org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler19);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction21 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction21.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule22 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule22.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertTrue("'" + unmatchingRule23 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule23.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler29);
        org.junit.Assert.assertTrue("'" + syncDeltaType30 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType30.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta32);
        org.junit.Assert.assertNotNull(realm34);
        org.junit.Assert.assertTrue("'" + outcome36 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome36.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + outcome38 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome38.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + syncDeltaType39 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType39.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta41);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction43 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction43.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule44 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule44.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertTrue("'" + unmatchingRule45 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule45.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler51);
        org.junit.Assert.assertTrue("'" + syncDeltaType52 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType52.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta54);
        org.junit.Assert.assertNotNull(realm56);
        org.junit.Assert.assertTrue("'" + outcome58 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome58.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + outcome60 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome60.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + syncDeltaType61 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType61.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta63);
        org.junit.Assert.assertNotNull(realm65);
        org.junit.Assert.assertTrue("'" + outcome67 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome67.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + outcome69 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome69.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
    }

    @Test
    public void test19() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test19");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction1 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule2 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule3 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler9 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction1, matchingRule2, unmatchingRule3, false, false, true, true, "");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction11 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule12 = org.apache.syncope.common.lib.types.MatchingRule.IGNORE;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule13 = org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler19 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction11, matchingRule12, unmatchingRule13, true, false, false, false, "hi!");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction21 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule22 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule23 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler29 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction21, matchingRule22, unmatchingRule23, false, false, true, true, "");
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType30 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta32 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType30, "unmatchingrule_assign");
        org.apache.syncope.core.persistence.api.entity.Realm realm34 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.realm("hi!");
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome36 = defaultRealmPullResultHandler29.deprovision(syncDelta32, realm34, false);
        org.apache.syncope.common.lib.to.OrgUnit orgUnit37 = null;
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome38 = defaultRealmPullResultHandler19.provision(syncDelta32, orgUnit37);
        org.apache.syncope.common.lib.to.OrgUnit orgUnit39 = null;
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome40 = defaultRealmPullResultHandler9.provision(syncDelta32, orgUnit39);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta41 = null;
        org.apache.syncope.common.lib.to.OrgUnit orgUnit42 = null;
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome43 = defaultRealmPullResultHandler9.provision(syncDelta41, orgUnit42);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction1 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction1.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule2 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule2.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertTrue("'" + unmatchingRule3 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule3.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler9);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction11 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction11.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule12 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.IGNORE + "'", matchingRule12.equals(org.apache.syncope.common.lib.types.MatchingRule.IGNORE));
        org.junit.Assert.assertTrue("'" + unmatchingRule13 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE + "'", unmatchingRule13.equals(org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler19);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction21 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction21.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule22 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule22.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertTrue("'" + unmatchingRule23 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule23.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler29);
        org.junit.Assert.assertTrue("'" + syncDeltaType30 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType30.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta32);
        org.junit.Assert.assertNotNull(realm34);
        org.junit.Assert.assertTrue("'" + outcome36 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome36.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + outcome38 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome38.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + outcome40 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome40.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + outcome43 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome43.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
    }

    @Test
    public void test20() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test20");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction1 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule2 = org.apache.syncope.common.lib.types.MatchingRule.IGNORE;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule3 = org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler9 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction1, matchingRule2, unmatchingRule3, true, false, false, false, "hi!");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction11 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule12 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule13 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler19 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction11, matchingRule12, unmatchingRule13, false, false, true, true, "");
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType20 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta22 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType20, "unmatchingrule_assign");
        org.apache.syncope.core.persistence.api.entity.Realm realm24 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.realm("hi!");
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome26 = defaultRealmPullResultHandler19.deprovision(syncDelta22, realm24, false);
        org.apache.syncope.common.lib.to.OrgUnit orgUnit27 = null;
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome28 = defaultRealmPullResultHandler9.provision(syncDelta22, orgUnit27);
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType29 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta31 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType29, "unmatchingrule_assign");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction33 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule34 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule35 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler41 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction33, matchingRule34, unmatchingRule35, false, false, true, true, "");
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType42 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta44 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType42, "unmatchingrule_assign");
        org.apache.syncope.core.persistence.api.entity.Realm realm46 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.realm("hi!");
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome48 = defaultRealmPullResultHandler41.deprovision(syncDelta44, realm46, false);
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome50 = defaultRealmPullResultHandler9.update(syncDelta31, realm46, false);
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction52 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule53 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule54 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler60 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction52, matchingRule53, unmatchingRule54, false, false, true, true, "");
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType61 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta63 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType61, "hi!");
        org.apache.syncope.core.persistence.api.entity.Realm realm65 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.realm("hi!");
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome67 = defaultRealmPullResultHandler60.deprovision(syncDelta63, realm65, false);
        org.apache.syncope.core.persistence.api.entity.Realm realm69 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.realm("");
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome71 = defaultRealmPullResultHandler9.update(syncDelta63, realm69, true);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction1 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction1.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule2 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.IGNORE + "'", matchingRule2.equals(org.apache.syncope.common.lib.types.MatchingRule.IGNORE));
        org.junit.Assert.assertTrue("'" + unmatchingRule3 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE + "'", unmatchingRule3.equals(org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler9);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction11 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction11.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule12 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule12.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertTrue("'" + unmatchingRule13 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule13.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler19);
        org.junit.Assert.assertTrue("'" + syncDeltaType20 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType20.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta22);
        org.junit.Assert.assertNotNull(realm24);
        org.junit.Assert.assertTrue("'" + outcome26 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome26.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + outcome28 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome28.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + syncDeltaType29 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType29.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta31);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction33 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction33.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule34 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule34.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertTrue("'" + unmatchingRule35 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule35.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler41);
        org.junit.Assert.assertTrue("'" + syncDeltaType42 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType42.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta44);
        org.junit.Assert.assertNotNull(realm46);
        org.junit.Assert.assertTrue("'" + outcome48 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome48.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + outcome50 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome50.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + conflictResolutionAction52 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction52.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule53 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule53.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertTrue("'" + unmatchingRule54 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule54.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler60);
        org.junit.Assert.assertTrue("'" + syncDeltaType61 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType61.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta63);
        org.junit.Assert.assertNotNull(realm65);
        org.junit.Assert.assertTrue("'" + outcome67 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome67.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertNotNull(realm69);
        org.junit.Assert.assertTrue("'" + outcome71 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome71.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
    }

    @Test
    public void test21() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test21");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction1 = org.apache.syncope.common.lib.types.ConflictResolutionAction.FIRSTMATCH;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule2 = org.apache.syncope.common.lib.types.MatchingRule.IGNORE;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule3 = null;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler9 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler((int) (byte) 1, conflictResolutionAction1, matchingRule2, unmatchingRule3, false, false, true, false, "unmatchingrule_assign");
        java.lang.String str10 = org.apache.syncope.common.lib.types.MatchingRule.toOp(matchingRule2);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction1 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.FIRSTMATCH + "'", conflictResolutionAction1.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.FIRSTMATCH));
        org.junit.Assert.assertTrue("'" + matchingRule2 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.IGNORE + "'", matchingRule2.equals(org.apache.syncope.common.lib.types.MatchingRule.IGNORE));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "matchingrule_ignore" + "'", str10, "matchingrule_ignore");
    }

    @Test
    public void test22() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test22");
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule0 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str1 = org.apache.syncope.common.lib.types.UnmatchingRule.toOp(unmatchingRule0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.common.lib.types.UnmatchingRule.name()\" because \"rule\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test23() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test23");
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType0 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta2 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType0, "unmatchingrule_assign");
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta4 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType0, "unmatchingrule_provision");
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta6 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType0, "unmatchingrule_assign");
        org.junit.Assert.assertTrue("'" + syncDeltaType0 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType0.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta2);
        org.junit.Assert.assertNotNull(syncDelta4);
        org.junit.Assert.assertNotNull(syncDelta6);
    }

    @Test
    public void test24() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test24");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction1 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule2 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        java.lang.String str3 = org.apache.syncope.common.lib.types.MatchingRule.toOp(matchingRule2);
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule4 = org.apache.syncope.common.lib.types.UnmatchingRule.PROVISION;
        java.lang.String str5 = org.apache.syncope.common.lib.types.UnmatchingRule.toOp(unmatchingRule4);
        java.lang.String str6 = org.apache.syncope.common.lib.types.UnmatchingRule.toOp(unmatchingRule4);
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler12 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction1, matchingRule2, unmatchingRule4, false, false, true, false, "unmatchingrule_ignore");
        java.lang.String str13 = org.apache.syncope.common.lib.types.MatchingRule.toOp(matchingRule2);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction1 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction1.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule2 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule2.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "matchingrule_unassign" + "'", str3, "matchingrule_unassign");
        org.junit.Assert.assertTrue("'" + unmatchingRule4 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.PROVISION + "'", unmatchingRule4.equals(org.apache.syncope.common.lib.types.UnmatchingRule.PROVISION));
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "unmatchingrule_provision" + "'", str5, "unmatchingrule_provision");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "unmatchingrule_provision" + "'", str6, "unmatchingrule_provision");
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler12);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "matchingrule_unassign" + "'", str13, "matchingrule_unassign");
    }

    @Test
    public void test25() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test25");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction2 = org.apache.syncope.common.lib.types.ConflictResolutionAction.FIRSTMATCH;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule3 = org.apache.syncope.common.lib.types.MatchingRule.IGNORE;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule4 = null;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler10 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler((int) (byte) 1, conflictResolutionAction2, matchingRule3, unmatchingRule4, false, false, true, false, "unmatchingrule_assign");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction12 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule13 = org.apache.syncope.common.lib.types.MatchingRule.IGNORE;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule14 = org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler20 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction12, matchingRule13, unmatchingRule14, true, false, false, false, "hi!");
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule21 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler27 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler((int) 'a', conflictResolutionAction2, matchingRule13, unmatchingRule21, false, false, true, true, "hi!");
        java.lang.String str28 = org.apache.syncope.common.lib.types.UnmatchingRule.toOp(unmatchingRule21);
        java.lang.String str29 = org.apache.syncope.common.lib.types.UnmatchingRule.toOp(unmatchingRule21);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction2 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.FIRSTMATCH + "'", conflictResolutionAction2.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.FIRSTMATCH));
        org.junit.Assert.assertTrue("'" + matchingRule3 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.IGNORE + "'", matchingRule3.equals(org.apache.syncope.common.lib.types.MatchingRule.IGNORE));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler10);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction12 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction12.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule13 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.IGNORE + "'", matchingRule13.equals(org.apache.syncope.common.lib.types.MatchingRule.IGNORE));
        org.junit.Assert.assertTrue("'" + unmatchingRule14 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE + "'", unmatchingRule14.equals(org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler20);
        org.junit.Assert.assertTrue("'" + unmatchingRule21 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule21.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler27);
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "unmatchingrule_assign" + "'", str28, "unmatchingrule_assign");
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "unmatchingrule_assign" + "'", str29, "unmatchingrule_assign");
    }

    @Test
    public void test26() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test26");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction1 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule2 = org.apache.syncope.common.lib.types.MatchingRule.IGNORE;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule3 = org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler9 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction1, matchingRule2, unmatchingRule3, true, false, false, false, "hi!");
        java.lang.String str10 = org.apache.syncope.common.lib.types.UnmatchingRule.toOp(unmatchingRule3);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction1 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction1.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule2 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.IGNORE + "'", matchingRule2.equals(org.apache.syncope.common.lib.types.MatchingRule.IGNORE));
        org.junit.Assert.assertTrue("'" + unmatchingRule3 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE + "'", unmatchingRule3.equals(org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "unmatchingrule_ignore" + "'", str10, "unmatchingrule_ignore");
    }

    @Test
    public void test27() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test27");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction1 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule2 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        java.lang.String str3 = org.apache.syncope.common.lib.types.MatchingRule.toOp(matchingRule2);
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule4 = org.apache.syncope.common.lib.types.UnmatchingRule.PROVISION;
        java.lang.String str5 = org.apache.syncope.common.lib.types.UnmatchingRule.toOp(unmatchingRule4);
        java.lang.String str6 = org.apache.syncope.common.lib.types.UnmatchingRule.toOp(unmatchingRule4);
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler12 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction1, matchingRule2, unmatchingRule4, false, false, true, false, "unmatchingrule_ignore");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction14 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule15 = org.apache.syncope.common.lib.types.MatchingRule.IGNORE;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule16 = org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler22 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction14, matchingRule15, unmatchingRule16, true, false, false, false, "hi!");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction24 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule25 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule26 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler32 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction24, matchingRule25, unmatchingRule26, false, false, true, true, "");
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType33 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta35 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType33, "unmatchingrule_assign");
        org.apache.syncope.core.persistence.api.entity.Realm realm37 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.realm("hi!");
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome39 = defaultRealmPullResultHandler32.deprovision(syncDelta35, realm37, false);
        org.apache.syncope.common.lib.to.OrgUnit orgUnit40 = null;
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome41 = defaultRealmPullResultHandler22.provision(syncDelta35, orgUnit40);
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType42 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta44 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType42, "unmatchingrule_assign");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction46 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule47 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule48 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler54 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction46, matchingRule47, unmatchingRule48, false, false, true, true, "");
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType55 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta57 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType55, "unmatchingrule_assign");
        org.apache.syncope.core.persistence.api.entity.Realm realm59 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.realm("hi!");
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome61 = defaultRealmPullResultHandler54.deprovision(syncDelta57, realm59, false);
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome63 = defaultRealmPullResultHandler22.update(syncDelta44, realm59, false);
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType64 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta66 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType64, "unmatchingrule_assign");
        org.apache.syncope.core.persistence.api.entity.Realm realm68 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.realm("");
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome70 = defaultRealmPullResultHandler22.deprovision(syncDelta66, realm68, true);
        org.apache.syncope.core.persistence.api.entity.Realm realm72 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.realm("unmatchingrule_provision");
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome74 = defaultRealmPullResultHandler12.update(syncDelta66, realm72, false);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction1 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction1.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule2 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule2.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "matchingrule_unassign" + "'", str3, "matchingrule_unassign");
        org.junit.Assert.assertTrue("'" + unmatchingRule4 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.PROVISION + "'", unmatchingRule4.equals(org.apache.syncope.common.lib.types.UnmatchingRule.PROVISION));
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "unmatchingrule_provision" + "'", str5, "unmatchingrule_provision");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "unmatchingrule_provision" + "'", str6, "unmatchingrule_provision");
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler12);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction14 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction14.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule15 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.IGNORE + "'", matchingRule15.equals(org.apache.syncope.common.lib.types.MatchingRule.IGNORE));
        org.junit.Assert.assertTrue("'" + unmatchingRule16 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE + "'", unmatchingRule16.equals(org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler22);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction24 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction24.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule25 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule25.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertTrue("'" + unmatchingRule26 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule26.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler32);
        org.junit.Assert.assertTrue("'" + syncDeltaType33 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType33.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta35);
        org.junit.Assert.assertNotNull(realm37);
        org.junit.Assert.assertTrue("'" + outcome39 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome39.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + outcome41 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome41.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + syncDeltaType42 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType42.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta44);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction46 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction46.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule47 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule47.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertTrue("'" + unmatchingRule48 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule48.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler54);
        org.junit.Assert.assertTrue("'" + syncDeltaType55 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType55.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta57);
        org.junit.Assert.assertNotNull(realm59);
        org.junit.Assert.assertTrue("'" + outcome61 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome61.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + outcome63 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome63.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + syncDeltaType64 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType64.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta66);
        org.junit.Assert.assertNotNull(realm68);
        org.junit.Assert.assertTrue("'" + outcome70 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome70.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertNotNull(realm72);
        org.junit.Assert.assertTrue("'" + outcome74 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome74.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
    }

    @Test
    public void test28() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test28");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction2 = org.apache.syncope.common.lib.types.ConflictResolutionAction.FIRSTMATCH;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule3 = org.apache.syncope.common.lib.types.MatchingRule.IGNORE;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule4 = null;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler10 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler((int) (byte) 1, conflictResolutionAction2, matchingRule3, unmatchingRule4, false, false, true, false, "unmatchingrule_assign");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction12 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule13 = org.apache.syncope.common.lib.types.MatchingRule.IGNORE;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule14 = org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler20 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction12, matchingRule13, unmatchingRule14, true, false, false, false, "hi!");
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule21 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler27 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler((int) 'a', conflictResolutionAction2, matchingRule13, unmatchingRule21, false, false, true, true, "hi!");
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta28 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm30 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.realm("unmatchingrule_assign");
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome32 = defaultRealmPullResultHandler27.update(syncDelta28, realm30, false);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction2 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.FIRSTMATCH + "'", conflictResolutionAction2.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.FIRSTMATCH));
        org.junit.Assert.assertTrue("'" + matchingRule3 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.IGNORE + "'", matchingRule3.equals(org.apache.syncope.common.lib.types.MatchingRule.IGNORE));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler10);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction12 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction12.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule13 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.IGNORE + "'", matchingRule13.equals(org.apache.syncope.common.lib.types.MatchingRule.IGNORE));
        org.junit.Assert.assertTrue("'" + unmatchingRule14 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE + "'", unmatchingRule14.equals(org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler20);
        org.junit.Assert.assertTrue("'" + unmatchingRule21 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule21.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler27);
        org.junit.Assert.assertNotNull(realm30);
        org.junit.Assert.assertTrue("'" + outcome32 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome32.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
    }

    @Test
    public void test29() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test29");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction1 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule2 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule3 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler9 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction1, matchingRule2, unmatchingRule3, false, false, true, true, "");
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType10 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta12 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType10, "hi!");
        org.apache.syncope.core.persistence.api.entity.Realm realm14 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.realm("hi!");
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome16 = defaultRealmPullResultHandler9.deprovision(syncDelta12, realm14, false);
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction18 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule19 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule20 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler26 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction18, matchingRule19, unmatchingRule20, false, false, true, true, "");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction28 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule29 = org.apache.syncope.common.lib.types.MatchingRule.IGNORE;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule30 = org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler36 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction28, matchingRule29, unmatchingRule30, true, false, false, false, "hi!");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction38 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule39 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule40 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler46 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction38, matchingRule39, unmatchingRule40, false, false, true, true, "");
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType47 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta49 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType47, "unmatchingrule_assign");
        org.apache.syncope.core.persistence.api.entity.Realm realm51 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.realm("hi!");
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome53 = defaultRealmPullResultHandler46.deprovision(syncDelta49, realm51, false);
        org.apache.syncope.common.lib.to.OrgUnit orgUnit54 = null;
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome55 = defaultRealmPullResultHandler36.provision(syncDelta49, orgUnit54);
        org.apache.syncope.common.lib.to.OrgUnit orgUnit56 = null;
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome57 = defaultRealmPullResultHandler26.doHandle(syncDelta49, orgUnit56);
        org.apache.syncope.core.persistence.api.entity.Realm realm59 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.realm("unmatchingrule_provision");
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome61 = defaultRealmPullResultHandler9.update(syncDelta49, realm59, false);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction1 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction1.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule2 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule2.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertTrue("'" + unmatchingRule3 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule3.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler9);
        org.junit.Assert.assertTrue("'" + syncDeltaType10 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType10.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta12);
        org.junit.Assert.assertNotNull(realm14);
        org.junit.Assert.assertTrue("'" + outcome16 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome16.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + conflictResolutionAction18 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction18.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule19 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule19.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertTrue("'" + unmatchingRule20 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule20.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler26);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction28 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction28.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule29 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.IGNORE + "'", matchingRule29.equals(org.apache.syncope.common.lib.types.MatchingRule.IGNORE));
        org.junit.Assert.assertTrue("'" + unmatchingRule30 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE + "'", unmatchingRule30.equals(org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler36);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction38 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction38.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule39 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule39.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertTrue("'" + unmatchingRule40 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule40.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler46);
        org.junit.Assert.assertTrue("'" + syncDeltaType47 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType47.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta49);
        org.junit.Assert.assertNotNull(realm51);
        org.junit.Assert.assertTrue("'" + outcome53 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome53.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + outcome55 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome55.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + outcome57 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome57.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertNotNull(realm59);
        org.junit.Assert.assertTrue("'" + outcome61 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome61.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
    }

    @Test
    public void test30() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test30");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction1 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule2 = org.apache.syncope.common.lib.types.MatchingRule.IGNORE;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule3 = org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler9 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction1, matchingRule2, unmatchingRule3, true, false, false, false, "hi!");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction11 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule12 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule13 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler19 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction11, matchingRule12, unmatchingRule13, false, false, true, true, "");
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType20 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta22 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType20, "unmatchingrule_assign");
        org.apache.syncope.core.persistence.api.entity.Realm realm24 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.realm("hi!");
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome26 = defaultRealmPullResultHandler19.deprovision(syncDelta22, realm24, false);
        org.apache.syncope.common.lib.to.OrgUnit orgUnit27 = null;
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome28 = defaultRealmPullResultHandler9.provision(syncDelta22, orgUnit27);
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType29 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta31 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType29, "unmatchingrule_assign");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction33 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule34 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule35 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler41 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction33, matchingRule34, unmatchingRule35, false, false, true, true, "");
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType42 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta44 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType42, "unmatchingrule_assign");
        org.apache.syncope.core.persistence.api.entity.Realm realm46 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.realm("hi!");
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome48 = defaultRealmPullResultHandler41.deprovision(syncDelta44, realm46, false);
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome50 = defaultRealmPullResultHandler9.update(syncDelta31, realm46, false);
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType51 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta53 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType51, "unmatchingrule_assign");
        org.apache.syncope.core.persistence.api.entity.Realm realm55 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.realm("");
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome57 = defaultRealmPullResultHandler9.deprovision(syncDelta53, realm55, true);
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType58 = org.identityconnectors.framework.common.objects.SyncDeltaType.UPDATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta60 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType58, "hi!");
        org.apache.syncope.common.lib.to.OrgUnit orgUnit61 = null;
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome62 = defaultRealmPullResultHandler9.doHandle(syncDelta60, orgUnit61);
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType63 = org.identityconnectors.framework.common.objects.SyncDeltaType.UPDATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta65 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType63, "unmatchingrule_assign");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction67 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule68 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule69 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler75 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction67, matchingRule68, unmatchingRule69, false, false, true, true, "");
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType76 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta78 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType76, "hi!");
        org.apache.syncope.core.persistence.api.entity.Realm realm80 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.realm("hi!");
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome82 = defaultRealmPullResultHandler75.deprovision(syncDelta78, realm80, false);
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome84 = defaultRealmPullResultHandler9.update(syncDelta65, realm80, true);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction1 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction1.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule2 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.IGNORE + "'", matchingRule2.equals(org.apache.syncope.common.lib.types.MatchingRule.IGNORE));
        org.junit.Assert.assertTrue("'" + unmatchingRule3 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE + "'", unmatchingRule3.equals(org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler9);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction11 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction11.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule12 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule12.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertTrue("'" + unmatchingRule13 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule13.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler19);
        org.junit.Assert.assertTrue("'" + syncDeltaType20 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType20.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta22);
        org.junit.Assert.assertNotNull(realm24);
        org.junit.Assert.assertTrue("'" + outcome26 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome26.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + outcome28 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome28.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + syncDeltaType29 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType29.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta31);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction33 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction33.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule34 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule34.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertTrue("'" + unmatchingRule35 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule35.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler41);
        org.junit.Assert.assertTrue("'" + syncDeltaType42 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType42.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta44);
        org.junit.Assert.assertNotNull(realm46);
        org.junit.Assert.assertTrue("'" + outcome48 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome48.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + outcome50 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome50.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + syncDeltaType51 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType51.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta53);
        org.junit.Assert.assertNotNull(realm55);
        org.junit.Assert.assertTrue("'" + outcome57 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome57.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + syncDeltaType58 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.UPDATE + "'", syncDeltaType58.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.UPDATE));
        org.junit.Assert.assertNotNull(syncDelta60);
        org.junit.Assert.assertTrue("'" + outcome62 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome62.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + syncDeltaType63 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.UPDATE + "'", syncDeltaType63.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.UPDATE));
        org.junit.Assert.assertNotNull(syncDelta65);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction67 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction67.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule68 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule68.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertTrue("'" + unmatchingRule69 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule69.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler75);
        org.junit.Assert.assertTrue("'" + syncDeltaType76 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType76.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta78);
        org.junit.Assert.assertNotNull(realm80);
        org.junit.Assert.assertTrue("'" + outcome82 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome82.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + outcome84 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome84.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
    }

    @Test
    public void test31() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test31");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction1 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule2 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        java.lang.String str3 = org.apache.syncope.common.lib.types.MatchingRule.toOp(matchingRule2);
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule4 = org.apache.syncope.common.lib.types.UnmatchingRule.PROVISION;
        java.lang.String str5 = org.apache.syncope.common.lib.types.UnmatchingRule.toOp(unmatchingRule4);
        java.lang.String str6 = org.apache.syncope.common.lib.types.UnmatchingRule.toOp(unmatchingRule4);
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler12 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction1, matchingRule2, unmatchingRule4, false, false, true, false, "unmatchingrule_ignore");
        java.lang.String str13 = org.apache.syncope.common.lib.types.UnmatchingRule.toOp(unmatchingRule4);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction1 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction1.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule2 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule2.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "matchingrule_unassign" + "'", str3, "matchingrule_unassign");
        org.junit.Assert.assertTrue("'" + unmatchingRule4 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.PROVISION + "'", unmatchingRule4.equals(org.apache.syncope.common.lib.types.UnmatchingRule.PROVISION));
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "unmatchingrule_provision" + "'", str5, "unmatchingrule_provision");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "unmatchingrule_provision" + "'", str6, "unmatchingrule_provision");
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler12);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "unmatchingrule_provision" + "'", str13, "unmatchingrule_provision");
    }

    @Test
    public void test32() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test32");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction1 = org.apache.syncope.common.lib.types.ConflictResolutionAction.ALL;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule2 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule3 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler9 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler((int) (byte) -1, conflictResolutionAction1, matchingRule2, unmatchingRule3, false, false, true, false, "hi!");
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType10 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE_OR_UPDATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta12 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType10, "hi!");
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta14 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType10, "matchingrule_unassign");
        org.apache.syncope.common.lib.to.OrgUnit orgUnit15 = null;
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome16 = defaultRealmPullResultHandler9.doHandle(syncDelta14, orgUnit15);
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction18 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule19 = org.apache.syncope.common.lib.types.MatchingRule.IGNORE;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule20 = org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler26 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction18, matchingRule19, unmatchingRule20, true, false, false, false, "hi!");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction28 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule29 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule30 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler36 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction28, matchingRule29, unmatchingRule30, false, false, true, true, "");
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType37 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta39 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType37, "unmatchingrule_assign");
        org.apache.syncope.core.persistence.api.entity.Realm realm41 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.realm("hi!");
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome43 = defaultRealmPullResultHandler36.deprovision(syncDelta39, realm41, false);
        org.apache.syncope.common.lib.to.OrgUnit orgUnit44 = null;
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome45 = defaultRealmPullResultHandler26.provision(syncDelta39, orgUnit44);
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType46 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta48 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType46, "unmatchingrule_assign");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction50 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule51 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule52 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler58 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction50, matchingRule51, unmatchingRule52, false, false, true, true, "");
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType59 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta61 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType59, "unmatchingrule_assign");
        org.apache.syncope.core.persistence.api.entity.Realm realm63 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.realm("hi!");
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome65 = defaultRealmPullResultHandler58.deprovision(syncDelta61, realm63, false);
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome67 = defaultRealmPullResultHandler26.update(syncDelta48, realm63, false);
        org.apache.syncope.common.lib.to.OrgUnit orgUnit68 = null;
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome69 = defaultRealmPullResultHandler9.doHandle(syncDelta48, orgUnit68);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction1 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.ALL + "'", conflictResolutionAction1.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.ALL));
        org.junit.Assert.assertTrue("'" + matchingRule2 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule2.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertTrue("'" + unmatchingRule3 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule3.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler9);
        org.junit.Assert.assertTrue("'" + syncDeltaType10 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE_OR_UPDATE + "'", syncDeltaType10.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE_OR_UPDATE));
        org.junit.Assert.assertNotNull(syncDelta12);
        org.junit.Assert.assertNotNull(syncDelta14);
        org.junit.Assert.assertTrue("'" + outcome16 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome16.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + conflictResolutionAction18 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction18.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule19 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.IGNORE + "'", matchingRule19.equals(org.apache.syncope.common.lib.types.MatchingRule.IGNORE));
        org.junit.Assert.assertTrue("'" + unmatchingRule20 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE + "'", unmatchingRule20.equals(org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler26);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction28 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction28.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule29 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule29.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertTrue("'" + unmatchingRule30 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule30.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler36);
        org.junit.Assert.assertTrue("'" + syncDeltaType37 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType37.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta39);
        org.junit.Assert.assertNotNull(realm41);
        org.junit.Assert.assertTrue("'" + outcome43 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome43.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + outcome45 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome45.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + syncDeltaType46 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType46.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta48);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction50 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction50.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule51 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule51.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertTrue("'" + unmatchingRule52 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule52.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler58);
        org.junit.Assert.assertTrue("'" + syncDeltaType59 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType59.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta61);
        org.junit.Assert.assertNotNull(realm63);
        org.junit.Assert.assertTrue("'" + outcome65 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome65.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + outcome67 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome67.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + outcome69 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome69.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
    }

    @Test
    public void test33() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test33");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction1 = org.apache.syncope.common.lib.types.ConflictResolutionAction.FIRSTMATCH;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule2 = org.apache.syncope.common.lib.types.MatchingRule.IGNORE;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule3 = null;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler9 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler((int) (byte) 1, conflictResolutionAction1, matchingRule2, unmatchingRule3, false, false, true, false, "unmatchingrule_assign");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction11 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule12 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule13 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler19 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction11, matchingRule12, unmatchingRule13, false, false, true, true, "");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction21 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule22 = org.apache.syncope.common.lib.types.MatchingRule.IGNORE;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule23 = org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler29 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction21, matchingRule22, unmatchingRule23, true, false, false, false, "hi!");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction31 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule32 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule33 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler39 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction31, matchingRule32, unmatchingRule33, false, false, true, true, "");
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType40 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta42 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType40, "unmatchingrule_assign");
        org.apache.syncope.core.persistence.api.entity.Realm realm44 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.realm("hi!");
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome46 = defaultRealmPullResultHandler39.deprovision(syncDelta42, realm44, false);
        org.apache.syncope.common.lib.to.OrgUnit orgUnit47 = null;
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome48 = defaultRealmPullResultHandler29.provision(syncDelta42, orgUnit47);
        org.apache.syncope.common.lib.to.OrgUnit orgUnit49 = null;
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome50 = defaultRealmPullResultHandler19.provision(syncDelta42, orgUnit49);
        org.apache.syncope.common.lib.to.OrgUnit orgUnit51 = null;
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome52 = defaultRealmPullResultHandler9.provision(syncDelta42, orgUnit51);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta53 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm55 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.realm("matchingrule_deprovision");
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome57 = defaultRealmPullResultHandler9.update(syncDelta53, realm55, false);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction1 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.FIRSTMATCH + "'", conflictResolutionAction1.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.FIRSTMATCH));
        org.junit.Assert.assertTrue("'" + matchingRule2 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.IGNORE + "'", matchingRule2.equals(org.apache.syncope.common.lib.types.MatchingRule.IGNORE));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler9);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction11 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction11.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule12 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule12.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertTrue("'" + unmatchingRule13 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule13.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler19);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction21 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction21.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule22 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.IGNORE + "'", matchingRule22.equals(org.apache.syncope.common.lib.types.MatchingRule.IGNORE));
        org.junit.Assert.assertTrue("'" + unmatchingRule23 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE + "'", unmatchingRule23.equals(org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler29);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction31 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction31.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule32 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule32.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertTrue("'" + unmatchingRule33 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule33.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler39);
        org.junit.Assert.assertTrue("'" + syncDeltaType40 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType40.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta42);
        org.junit.Assert.assertNotNull(realm44);
        org.junit.Assert.assertTrue("'" + outcome46 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome46.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + outcome48 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome48.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + outcome50 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome50.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + outcome52 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome52.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertNotNull(realm55);
        org.junit.Assert.assertTrue("'" + outcome57 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome57.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
    }

    @Test
    public void test34() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test34");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction1 = org.apache.syncope.common.lib.types.ConflictResolutionAction.FIRSTMATCH;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule2 = org.apache.syncope.common.lib.types.MatchingRule.IGNORE;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule3 = null;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler9 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler((int) (byte) 1, conflictResolutionAction1, matchingRule2, unmatchingRule3, false, false, true, false, "unmatchingrule_assign");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction11 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule12 = org.apache.syncope.common.lib.types.MatchingRule.IGNORE;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule13 = org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler19 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction11, matchingRule12, unmatchingRule13, true, false, false, false, "hi!");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction21 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule22 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule23 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler29 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction21, matchingRule22, unmatchingRule23, false, false, true, true, "");
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType30 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta32 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType30, "unmatchingrule_assign");
        org.apache.syncope.core.persistence.api.entity.Realm realm34 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.realm("hi!");
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome36 = defaultRealmPullResultHandler29.deprovision(syncDelta32, realm34, false);
        org.apache.syncope.common.lib.to.OrgUnit orgUnit37 = null;
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome38 = defaultRealmPullResultHandler19.provision(syncDelta32, orgUnit37);
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType39 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta41 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType39, "unmatchingrule_assign");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction43 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule44 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule45 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler51 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction43, matchingRule44, unmatchingRule45, false, false, true, true, "");
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType52 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta54 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType52, "unmatchingrule_assign");
        org.apache.syncope.core.persistence.api.entity.Realm realm56 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.realm("hi!");
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome58 = defaultRealmPullResultHandler51.deprovision(syncDelta54, realm56, false);
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome60 = defaultRealmPullResultHandler19.update(syncDelta41, realm56, false);
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction62 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule63 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule64 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler70 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction62, matchingRule63, unmatchingRule64, false, false, true, true, "");
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType71 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta73 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType71, "unmatchingrule_assign");
        org.apache.syncope.core.persistence.api.entity.Realm realm75 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.realm("hi!");
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome77 = defaultRealmPullResultHandler70.deprovision(syncDelta73, realm75, false);
        org.apache.syncope.common.lib.to.OrgUnit orgUnit78 = null;
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome79 = defaultRealmPullResultHandler19.provision(syncDelta73, orgUnit78);
        org.apache.syncope.common.lib.to.OrgUnit orgUnit80 = null;
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome81 = defaultRealmPullResultHandler9.provision(syncDelta73, orgUnit80);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction1 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.FIRSTMATCH + "'", conflictResolutionAction1.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.FIRSTMATCH));
        org.junit.Assert.assertTrue("'" + matchingRule2 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.IGNORE + "'", matchingRule2.equals(org.apache.syncope.common.lib.types.MatchingRule.IGNORE));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler9);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction11 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction11.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule12 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.IGNORE + "'", matchingRule12.equals(org.apache.syncope.common.lib.types.MatchingRule.IGNORE));
        org.junit.Assert.assertTrue("'" + unmatchingRule13 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE + "'", unmatchingRule13.equals(org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler19);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction21 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction21.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule22 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule22.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertTrue("'" + unmatchingRule23 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule23.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler29);
        org.junit.Assert.assertTrue("'" + syncDeltaType30 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType30.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta32);
        org.junit.Assert.assertNotNull(realm34);
        org.junit.Assert.assertTrue("'" + outcome36 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome36.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + outcome38 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome38.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + syncDeltaType39 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType39.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta41);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction43 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction43.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule44 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule44.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertTrue("'" + unmatchingRule45 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule45.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler51);
        org.junit.Assert.assertTrue("'" + syncDeltaType52 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType52.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta54);
        org.junit.Assert.assertNotNull(realm56);
        org.junit.Assert.assertTrue("'" + outcome58 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome58.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + outcome60 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome60.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + conflictResolutionAction62 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction62.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule63 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule63.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertTrue("'" + unmatchingRule64 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule64.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler70);
        org.junit.Assert.assertTrue("'" + syncDeltaType71 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType71.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta73);
        org.junit.Assert.assertNotNull(realm75);
        org.junit.Assert.assertTrue("'" + outcome77 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome77.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + outcome79 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome79.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + outcome81 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome81.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
    }

    @Test
    public void test35() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test35");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction1 = org.apache.syncope.common.lib.types.ConflictResolutionAction.FIRSTMATCH;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule2 = org.apache.syncope.common.lib.types.MatchingRule.IGNORE;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule3 = null;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler9 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler((int) (byte) 1, conflictResolutionAction1, matchingRule2, unmatchingRule3, false, false, true, false, "unmatchingrule_assign");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction11 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule12 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule13 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler19 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction11, matchingRule12, unmatchingRule13, false, false, true, true, "");
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType20 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta22 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType20, "unmatchingrule_assign");
        org.apache.syncope.core.persistence.api.entity.Realm realm24 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.realm("hi!");
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome26 = defaultRealmPullResultHandler19.deprovision(syncDelta22, realm24, false);
        org.apache.syncope.common.lib.to.OrgUnit orgUnit27 = null;
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome28 = defaultRealmPullResultHandler9.provision(syncDelta22, orgUnit27);
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType29 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta31 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType29, "unmatchingrule_assign");
        org.apache.syncope.common.lib.to.OrgUnit orgUnit32 = null;
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome33 = defaultRealmPullResultHandler9.provision(syncDelta31, orgUnit32);
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction35 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule36 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule37 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler43 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction35, matchingRule36, unmatchingRule37, false, false, true, true, "");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction45 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule46 = org.apache.syncope.common.lib.types.MatchingRule.IGNORE;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule47 = org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler53 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction45, matchingRule46, unmatchingRule47, true, false, false, false, "hi!");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction55 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule56 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule57 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler63 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction55, matchingRule56, unmatchingRule57, false, false, true, true, "");
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType64 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta66 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType64, "unmatchingrule_assign");
        org.apache.syncope.core.persistence.api.entity.Realm realm68 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.realm("hi!");
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome70 = defaultRealmPullResultHandler63.deprovision(syncDelta66, realm68, false);
        org.apache.syncope.common.lib.to.OrgUnit orgUnit71 = null;
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome72 = defaultRealmPullResultHandler53.provision(syncDelta66, orgUnit71);
        org.apache.syncope.common.lib.to.OrgUnit orgUnit73 = null;
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome74 = defaultRealmPullResultHandler43.doHandle(syncDelta66, orgUnit73);
        org.apache.syncope.core.persistence.api.entity.Realm realm76 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.realm("unmatchingrule_provision");
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome78 = defaultRealmPullResultHandler9.deprovision(syncDelta66, realm76, false);
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction80 = org.apache.syncope.common.lib.types.ConflictResolutionAction.ALL;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule81 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule82 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler88 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler((int) (byte) -1, conflictResolutionAction80, matchingRule81, unmatchingRule82, false, false, true, false, "hi!");
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType89 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE_OR_UPDATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta91 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType89, "hi!");
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta93 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType89, "matchingrule_unassign");
        org.apache.syncope.common.lib.to.OrgUnit orgUnit94 = null;
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome95 = defaultRealmPullResultHandler88.doHandle(syncDelta93, orgUnit94);
        org.apache.syncope.common.lib.to.OrgUnit orgUnit96 = null;
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome97 = defaultRealmPullResultHandler9.doHandle(syncDelta93, orgUnit96);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction1 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.FIRSTMATCH + "'", conflictResolutionAction1.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.FIRSTMATCH));
        org.junit.Assert.assertTrue("'" + matchingRule2 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.IGNORE + "'", matchingRule2.equals(org.apache.syncope.common.lib.types.MatchingRule.IGNORE));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler9);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction11 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction11.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule12 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule12.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertTrue("'" + unmatchingRule13 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule13.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler19);
        org.junit.Assert.assertTrue("'" + syncDeltaType20 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType20.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta22);
        org.junit.Assert.assertNotNull(realm24);
        org.junit.Assert.assertTrue("'" + outcome26 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome26.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + outcome28 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome28.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + syncDeltaType29 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType29.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta31);
        org.junit.Assert.assertTrue("'" + outcome33 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome33.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + conflictResolutionAction35 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction35.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule36 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule36.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertTrue("'" + unmatchingRule37 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule37.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler43);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction45 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction45.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule46 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.IGNORE + "'", matchingRule46.equals(org.apache.syncope.common.lib.types.MatchingRule.IGNORE));
        org.junit.Assert.assertTrue("'" + unmatchingRule47 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE + "'", unmatchingRule47.equals(org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler53);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction55 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction55.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule56 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule56.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertTrue("'" + unmatchingRule57 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule57.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler63);
        org.junit.Assert.assertTrue("'" + syncDeltaType64 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType64.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta66);
        org.junit.Assert.assertNotNull(realm68);
        org.junit.Assert.assertTrue("'" + outcome70 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome70.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + outcome72 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome72.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + outcome74 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome74.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertNotNull(realm76);
        org.junit.Assert.assertTrue("'" + outcome78 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome78.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + conflictResolutionAction80 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.ALL + "'", conflictResolutionAction80.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.ALL));
        org.junit.Assert.assertTrue("'" + matchingRule81 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule81.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertTrue("'" + unmatchingRule82 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule82.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler88);
        org.junit.Assert.assertTrue("'" + syncDeltaType89 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE_OR_UPDATE + "'", syncDeltaType89.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE_OR_UPDATE));
        org.junit.Assert.assertNotNull(syncDelta91);
        org.junit.Assert.assertNotNull(syncDelta93);
        org.junit.Assert.assertTrue("'" + outcome95 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome95.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + outcome97 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome97.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
    }

    @Test
    public void test36() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test36");
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType0 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta2 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType0, "unmatchingrule_ignore");
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta4 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType0, "matchingrule_unassign");
        // The following exception was thrown during execution in test generation
        try {
            org.identityconnectors.framework.common.objects.SyncDelta syncDelta6 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType0, "");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Uid value must not be blank!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + syncDeltaType0 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType0.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta2);
        org.junit.Assert.assertNotNull(syncDelta4);
    }

    @Test
    public void test37() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test37");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction2 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule3 = org.apache.syncope.common.lib.types.MatchingRule.IGNORE;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule4 = org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler10 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction2, matchingRule3, unmatchingRule4, true, false, false, false, "hi!");
        org.apache.syncope.common.lib.types.MatchingRule matchingRule11 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction15 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule16 = org.apache.syncope.common.lib.types.MatchingRule.IGNORE;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule17 = org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler23 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction15, matchingRule16, unmatchingRule17, true, false, false, false, "hi!");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction25 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule26 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule27 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler33 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction25, matchingRule26, unmatchingRule27, false, false, true, true, "");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction35 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule36 = org.apache.syncope.common.lib.types.MatchingRule.IGNORE;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule37 = org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler43 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction35, matchingRule36, unmatchingRule37, true, false, false, false, "hi!");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler49 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler((int) (short) 10, conflictResolutionAction15, matchingRule26, unmatchingRule37, true, true, true, false, "unmatchingrule_assign");
        org.apache.syncope.common.lib.types.MatchingRule matchingRule50 = org.apache.syncope.common.lib.types.MatchingRule.DEPROVISION;
        java.lang.String str51 = org.apache.syncope.common.lib.types.MatchingRule.toOp(matchingRule50);
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule52 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler58 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(1, conflictResolutionAction15, matchingRule50, unmatchingRule52, false, false, true, false, "unmatchingrule_unlink");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler64 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler((int) (short) -1, conflictResolutionAction2, matchingRule11, unmatchingRule52, true, true, false, false, "");
        org.junit.Assert.assertTrue("'" + conflictResolutionAction2 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction2.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule3 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.IGNORE + "'", matchingRule3.equals(org.apache.syncope.common.lib.types.MatchingRule.IGNORE));
        org.junit.Assert.assertTrue("'" + unmatchingRule4 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE + "'", unmatchingRule4.equals(org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler10);
        org.junit.Assert.assertTrue("'" + matchingRule11 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule11.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertTrue("'" + conflictResolutionAction15 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction15.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule16 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.IGNORE + "'", matchingRule16.equals(org.apache.syncope.common.lib.types.MatchingRule.IGNORE));
        org.junit.Assert.assertTrue("'" + unmatchingRule17 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE + "'", unmatchingRule17.equals(org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler23);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction25 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction25.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule26 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule26.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertTrue("'" + unmatchingRule27 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule27.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler33);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction35 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction35.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule36 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.IGNORE + "'", matchingRule36.equals(org.apache.syncope.common.lib.types.MatchingRule.IGNORE));
        org.junit.Assert.assertTrue("'" + unmatchingRule37 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE + "'", unmatchingRule37.equals(org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler43);
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler49);
        org.junit.Assert.assertTrue("'" + matchingRule50 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.DEPROVISION + "'", matchingRule50.equals(org.apache.syncope.common.lib.types.MatchingRule.DEPROVISION));
        org.junit.Assert.assertEquals("'" + str51 + "' != '" + "matchingrule_deprovision" + "'", str51, "matchingrule_deprovision");
        org.junit.Assert.assertTrue("'" + unmatchingRule52 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule52.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler58);
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler64);
    }

    @Test
    public void test38() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test38");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction1 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction4 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule5 = org.apache.syncope.common.lib.types.MatchingRule.IGNORE;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule6 = org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler12 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction4, matchingRule5, unmatchingRule6, true, false, false, false, "hi!");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction14 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule15 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule16 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler22 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction14, matchingRule15, unmatchingRule16, false, false, true, true, "");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction24 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule25 = org.apache.syncope.common.lib.types.MatchingRule.IGNORE;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule26 = org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler32 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction24, matchingRule25, unmatchingRule26, true, false, false, false, "hi!");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler38 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler((int) (short) 10, conflictResolutionAction4, matchingRule15, unmatchingRule26, true, true, true, false, "unmatchingrule_assign");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction40 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule41 = org.apache.syncope.common.lib.types.MatchingRule.IGNORE;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule42 = org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler48 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction40, matchingRule41, unmatchingRule42, true, false, false, false, "hi!");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler54 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler((int) (byte) 10, conflictResolutionAction1, matchingRule15, unmatchingRule42, false, true, true, true, "matchingrule_deprovision");
        java.lang.String str55 = org.apache.syncope.common.lib.types.MatchingRule.toOp(matchingRule15);
        java.lang.String str56 = org.apache.syncope.common.lib.types.MatchingRule.toOp(matchingRule15);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction1 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction1.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + conflictResolutionAction4 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction4.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule5 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.IGNORE + "'", matchingRule5.equals(org.apache.syncope.common.lib.types.MatchingRule.IGNORE));
        org.junit.Assert.assertTrue("'" + unmatchingRule6 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE + "'", unmatchingRule6.equals(org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler12);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction14 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction14.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule15 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule15.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertTrue("'" + unmatchingRule16 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule16.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler22);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction24 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction24.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule25 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.IGNORE + "'", matchingRule25.equals(org.apache.syncope.common.lib.types.MatchingRule.IGNORE));
        org.junit.Assert.assertTrue("'" + unmatchingRule26 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE + "'", unmatchingRule26.equals(org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler32);
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler38);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction40 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction40.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule41 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.IGNORE + "'", matchingRule41.equals(org.apache.syncope.common.lib.types.MatchingRule.IGNORE));
        org.junit.Assert.assertTrue("'" + unmatchingRule42 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE + "'", unmatchingRule42.equals(org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler48);
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler54);
        org.junit.Assert.assertEquals("'" + str55 + "' != '" + "matchingrule_unassign" + "'", str55, "matchingrule_unassign");
        org.junit.Assert.assertEquals("'" + str56 + "' != '" + "matchingrule_unassign" + "'", str56, "matchingrule_unassign");
    }

    @Test
    public void test39() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test39");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction2 = org.apache.syncope.common.lib.types.ConflictResolutionAction.FIRSTMATCH;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule3 = org.apache.syncope.common.lib.types.MatchingRule.IGNORE;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule4 = null;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler10 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler((int) (byte) 1, conflictResolutionAction2, matchingRule3, unmatchingRule4, false, false, true, false, "unmatchingrule_assign");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction12 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule13 = org.apache.syncope.common.lib.types.MatchingRule.IGNORE;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule14 = org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler20 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction12, matchingRule13, unmatchingRule14, true, false, false, false, "hi!");
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule21 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler27 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler((int) 'a', conflictResolutionAction2, matchingRule13, unmatchingRule21, false, false, true, true, "hi!");
        java.lang.String str28 = org.apache.syncope.common.lib.types.MatchingRule.toOp(matchingRule13);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction2 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.FIRSTMATCH + "'", conflictResolutionAction2.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.FIRSTMATCH));
        org.junit.Assert.assertTrue("'" + matchingRule3 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.IGNORE + "'", matchingRule3.equals(org.apache.syncope.common.lib.types.MatchingRule.IGNORE));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler10);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction12 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction12.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule13 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.IGNORE + "'", matchingRule13.equals(org.apache.syncope.common.lib.types.MatchingRule.IGNORE));
        org.junit.Assert.assertTrue("'" + unmatchingRule14 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE + "'", unmatchingRule14.equals(org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler20);
        org.junit.Assert.assertTrue("'" + unmatchingRule21 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule21.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler27);
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "matchingrule_ignore" + "'", str28, "matchingrule_ignore");
    }

    @Test
    public void test40() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test40");
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType0 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE_OR_UPDATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta2 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType0, "hi!");
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta4 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType0, "matchingrule_unassign");
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta6 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType0, "matchingrule_ignore");
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta8 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType0, "unmatchingrule_ignore");
        org.junit.Assert.assertTrue("'" + syncDeltaType0 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE_OR_UPDATE + "'", syncDeltaType0.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE_OR_UPDATE));
        org.junit.Assert.assertNotNull(syncDelta2);
        org.junit.Assert.assertNotNull(syncDelta4);
        org.junit.Assert.assertNotNull(syncDelta6);
        org.junit.Assert.assertNotNull(syncDelta8);
    }

    @Test
    public void test41() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test41");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction3 = org.apache.syncope.common.lib.types.ConflictResolutionAction.ALL;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule4 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule5 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler11 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler((int) (byte) -1, conflictResolutionAction3, matchingRule4, unmatchingRule5, false, false, true, false, "hi!");
        org.apache.syncope.common.lib.types.MatchingRule matchingRule12 = org.apache.syncope.common.lib.types.MatchingRule.LINK;
        java.lang.String str13 = org.apache.syncope.common.lib.types.MatchingRule.toOp(matchingRule12);
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule14 = org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE;
        java.lang.String str15 = org.apache.syncope.common.lib.types.UnmatchingRule.toOp(unmatchingRule14);
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler21 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction3, matchingRule12, unmatchingRule14, true, false, true, true, "matchingrule_unassign");
        org.apache.syncope.common.lib.types.MatchingRule matchingRule22 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction26 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule27 = org.apache.syncope.common.lib.types.MatchingRule.IGNORE;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule28 = org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler34 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction26, matchingRule27, unmatchingRule28, true, false, false, false, "hi!");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction36 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule37 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule38 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler44 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction36, matchingRule37, unmatchingRule38, false, false, true, true, "");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction46 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule47 = org.apache.syncope.common.lib.types.MatchingRule.IGNORE;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule48 = org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler54 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction46, matchingRule47, unmatchingRule48, true, false, false, false, "hi!");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler60 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler((int) (short) 10, conflictResolutionAction26, matchingRule37, unmatchingRule48, true, true, true, false, "unmatchingrule_assign");
        org.apache.syncope.common.lib.types.MatchingRule matchingRule61 = org.apache.syncope.common.lib.types.MatchingRule.DEPROVISION;
        java.lang.String str62 = org.apache.syncope.common.lib.types.MatchingRule.toOp(matchingRule61);
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule63 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler69 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(1, conflictResolutionAction26, matchingRule61, unmatchingRule63, false, false, true, false, "unmatchingrule_unlink");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler75 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler((int) ' ', conflictResolutionAction3, matchingRule22, unmatchingRule63, true, true, false, false, "matchingrule_link");
        org.junit.Assert.assertTrue("'" + conflictResolutionAction3 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.ALL + "'", conflictResolutionAction3.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.ALL));
        org.junit.Assert.assertTrue("'" + matchingRule4 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule4.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertTrue("'" + unmatchingRule5 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule5.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler11);
        org.junit.Assert.assertTrue("'" + matchingRule12 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.LINK + "'", matchingRule12.equals(org.apache.syncope.common.lib.types.MatchingRule.LINK));
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "matchingrule_link" + "'", str13, "matchingrule_link");
        org.junit.Assert.assertTrue("'" + unmatchingRule14 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE + "'", unmatchingRule14.equals(org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE));
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "unmatchingrule_ignore" + "'", str15, "unmatchingrule_ignore");
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler21);
        org.junit.Assert.assertTrue("'" + matchingRule22 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule22.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertTrue("'" + conflictResolutionAction26 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction26.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule27 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.IGNORE + "'", matchingRule27.equals(org.apache.syncope.common.lib.types.MatchingRule.IGNORE));
        org.junit.Assert.assertTrue("'" + unmatchingRule28 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE + "'", unmatchingRule28.equals(org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler34);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction36 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction36.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule37 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule37.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertTrue("'" + unmatchingRule38 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule38.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler44);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction46 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction46.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule47 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.IGNORE + "'", matchingRule47.equals(org.apache.syncope.common.lib.types.MatchingRule.IGNORE));
        org.junit.Assert.assertTrue("'" + unmatchingRule48 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE + "'", unmatchingRule48.equals(org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler54);
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler60);
        org.junit.Assert.assertTrue("'" + matchingRule61 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.DEPROVISION + "'", matchingRule61.equals(org.apache.syncope.common.lib.types.MatchingRule.DEPROVISION));
        org.junit.Assert.assertEquals("'" + str62 + "' != '" + "matchingrule_deprovision" + "'", str62, "matchingrule_deprovision");
        org.junit.Assert.assertTrue("'" + unmatchingRule63 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule63.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler69);
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler75);
    }

    @Test
    public void test42() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test42");
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType0 = org.identityconnectors.framework.common.objects.SyncDeltaType.DELETE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta2 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType0, "hi!");
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta4 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType0, "unmatchingrule_assign");
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta6 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType0, "matchingrule_ignore");
        org.junit.Assert.assertTrue("'" + syncDeltaType0 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.DELETE + "'", syncDeltaType0.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.DELETE));
        org.junit.Assert.assertNotNull(syncDelta2);
        org.junit.Assert.assertNotNull(syncDelta4);
        org.junit.Assert.assertNotNull(syncDelta6);
    }

    @Test
    public void test43() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test43");
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule0 = org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE;
        java.lang.String str1 = org.apache.syncope.common.lib.types.UnmatchingRule.toOp(unmatchingRule0);
        java.lang.String str2 = org.apache.syncope.common.lib.types.UnmatchingRule.toOp(unmatchingRule0);
        java.lang.String str3 = org.apache.syncope.common.lib.types.UnmatchingRule.toOp(unmatchingRule0);
        java.lang.String str4 = org.apache.syncope.common.lib.types.UnmatchingRule.toOp(unmatchingRule0);
        org.junit.Assert.assertTrue("'" + unmatchingRule0 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE + "'", unmatchingRule0.equals(org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE));
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "unmatchingrule_ignore" + "'", str1, "unmatchingrule_ignore");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "unmatchingrule_ignore" + "'", str2, "unmatchingrule_ignore");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "unmatchingrule_ignore" + "'", str3, "unmatchingrule_ignore");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "unmatchingrule_ignore" + "'", str4, "unmatchingrule_ignore");
    }

    @Test
    public void test44() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test44");
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType0 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE_OR_UPDATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta2 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType0, "hi!");
        // The following exception was thrown during execution in test generation
        try {
            org.identityconnectors.framework.common.objects.SyncDelta syncDelta4 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType0, "");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Uid value must not be blank!");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + syncDeltaType0 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE_OR_UPDATE + "'", syncDeltaType0.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE_OR_UPDATE));
        org.junit.Assert.assertNotNull(syncDelta2);
    }

    @Test
    public void test45() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test45");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction2 = org.apache.syncope.common.lib.types.ConflictResolutionAction.ALL;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule3 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule4 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler10 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler((int) (byte) -1, conflictResolutionAction2, matchingRule3, unmatchingRule4, false, false, true, false, "hi!");
        org.apache.syncope.common.lib.types.MatchingRule matchingRule11 = org.apache.syncope.common.lib.types.MatchingRule.LINK;
        java.lang.String str12 = org.apache.syncope.common.lib.types.MatchingRule.toOp(matchingRule11);
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule13 = org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE;
        java.lang.String str14 = org.apache.syncope.common.lib.types.UnmatchingRule.toOp(unmatchingRule13);
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler20 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction2, matchingRule11, unmatchingRule13, true, false, true, true, "matchingrule_unassign");
        java.lang.String str21 = org.apache.syncope.common.lib.types.MatchingRule.toOp(matchingRule11);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction2 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.ALL + "'", conflictResolutionAction2.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.ALL));
        org.junit.Assert.assertTrue("'" + matchingRule3 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule3.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertTrue("'" + unmatchingRule4 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule4.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler10);
        org.junit.Assert.assertTrue("'" + matchingRule11 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.LINK + "'", matchingRule11.equals(org.apache.syncope.common.lib.types.MatchingRule.LINK));
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "matchingrule_link" + "'", str12, "matchingrule_link");
        org.junit.Assert.assertTrue("'" + unmatchingRule13 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE + "'", unmatchingRule13.equals(org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE));
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "unmatchingrule_ignore" + "'", str14, "unmatchingrule_ignore");
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler20);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "matchingrule_link" + "'", str21, "matchingrule_link");
    }

    @Test
    public void test46() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test46");
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.identityconnectors.framework.common.objects.SyncDelta syncDelta2 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType0, "unmatchingrule_unlink");
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Parameter 'deltaType' must not be null.");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test47() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test47");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction1 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule2 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule3 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler9 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction1, matchingRule2, unmatchingRule3, false, false, true, true, "");
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType10 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta12 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType10, "unmatchingrule_assign");
        org.apache.syncope.core.persistence.api.entity.Realm realm14 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.realm("hi!");
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome16 = defaultRealmPullResultHandler9.deprovision(syncDelta12, realm14, false);
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction18 = org.apache.syncope.common.lib.types.ConflictResolutionAction.FIRSTMATCH;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule19 = org.apache.syncope.common.lib.types.MatchingRule.IGNORE;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule20 = null;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler26 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler((int) (byte) 1, conflictResolutionAction18, matchingRule19, unmatchingRule20, false, false, true, false, "unmatchingrule_assign");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction28 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule29 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule30 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler36 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction28, matchingRule29, unmatchingRule30, false, false, true, true, "");
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType37 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta39 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType37, "unmatchingrule_assign");
        org.apache.syncope.core.persistence.api.entity.Realm realm41 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.realm("hi!");
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome43 = defaultRealmPullResultHandler36.deprovision(syncDelta39, realm41, false);
        org.apache.syncope.common.lib.to.OrgUnit orgUnit44 = null;
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome45 = defaultRealmPullResultHandler26.provision(syncDelta39, orgUnit44);
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType46 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta48 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType46, "unmatchingrule_assign");
        org.apache.syncope.common.lib.to.OrgUnit orgUnit49 = null;
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome50 = defaultRealmPullResultHandler26.provision(syncDelta48, orgUnit49);
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction52 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule53 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule54 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler60 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction52, matchingRule53, unmatchingRule54, false, false, true, true, "");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction62 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule63 = org.apache.syncope.common.lib.types.MatchingRule.IGNORE;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule64 = org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler70 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction62, matchingRule63, unmatchingRule64, true, false, false, false, "hi!");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction72 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule73 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule74 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler80 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction72, matchingRule73, unmatchingRule74, false, false, true, true, "");
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType81 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta83 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType81, "unmatchingrule_assign");
        org.apache.syncope.core.persistence.api.entity.Realm realm85 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.realm("hi!");
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome87 = defaultRealmPullResultHandler80.deprovision(syncDelta83, realm85, false);
        org.apache.syncope.common.lib.to.OrgUnit orgUnit88 = null;
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome89 = defaultRealmPullResultHandler70.provision(syncDelta83, orgUnit88);
        org.apache.syncope.common.lib.to.OrgUnit orgUnit90 = null;
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome91 = defaultRealmPullResultHandler60.doHandle(syncDelta83, orgUnit90);
        org.apache.syncope.core.persistence.api.entity.Realm realm93 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.realm("unmatchingrule_provision");
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome95 = defaultRealmPullResultHandler26.deprovision(syncDelta83, realm93, false);
        org.apache.syncope.common.lib.to.OrgUnit orgUnit96 = null;
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome97 = defaultRealmPullResultHandler9.doHandle(syncDelta83, orgUnit96);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction1 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction1.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule2 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule2.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertTrue("'" + unmatchingRule3 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule3.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler9);
        org.junit.Assert.assertTrue("'" + syncDeltaType10 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType10.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta12);
        org.junit.Assert.assertNotNull(realm14);
        org.junit.Assert.assertTrue("'" + outcome16 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome16.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + conflictResolutionAction18 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.FIRSTMATCH + "'", conflictResolutionAction18.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.FIRSTMATCH));
        org.junit.Assert.assertTrue("'" + matchingRule19 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.IGNORE + "'", matchingRule19.equals(org.apache.syncope.common.lib.types.MatchingRule.IGNORE));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler26);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction28 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction28.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule29 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule29.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertTrue("'" + unmatchingRule30 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule30.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler36);
        org.junit.Assert.assertTrue("'" + syncDeltaType37 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType37.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta39);
        org.junit.Assert.assertNotNull(realm41);
        org.junit.Assert.assertTrue("'" + outcome43 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome43.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + outcome45 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome45.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + syncDeltaType46 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType46.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta48);
        org.junit.Assert.assertTrue("'" + outcome50 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome50.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + conflictResolutionAction52 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction52.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule53 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule53.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertTrue("'" + unmatchingRule54 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule54.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler60);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction62 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction62.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule63 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.IGNORE + "'", matchingRule63.equals(org.apache.syncope.common.lib.types.MatchingRule.IGNORE));
        org.junit.Assert.assertTrue("'" + unmatchingRule64 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE + "'", unmatchingRule64.equals(org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler70);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction72 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction72.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule73 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule73.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertTrue("'" + unmatchingRule74 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule74.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler80);
        org.junit.Assert.assertTrue("'" + syncDeltaType81 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType81.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta83);
        org.junit.Assert.assertNotNull(realm85);
        org.junit.Assert.assertTrue("'" + outcome87 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome87.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + outcome89 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome89.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + outcome91 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome91.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertNotNull(realm93);
        org.junit.Assert.assertTrue("'" + outcome95 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome95.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + outcome97 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome97.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
    }

    @Test
    public void test48() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test48");
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType0 = org.identityconnectors.framework.common.objects.SyncDeltaType.DELETE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta2 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType0, "hi!");
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta4 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType0, "unmatchingrule_assign");
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta6 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType0, "matchingrule_unassign");
        org.junit.Assert.assertTrue("'" + syncDeltaType0 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.DELETE + "'", syncDeltaType0.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.DELETE));
        org.junit.Assert.assertNotNull(syncDelta2);
        org.junit.Assert.assertNotNull(syncDelta4);
        org.junit.Assert.assertNotNull(syncDelta6);
    }

    @Test
    public void test49() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test49");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction3 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule4 = org.apache.syncope.common.lib.types.MatchingRule.IGNORE;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule5 = org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler11 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction3, matchingRule4, unmatchingRule5, true, false, false, false, "hi!");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction13 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule14 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule15 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler21 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction13, matchingRule14, unmatchingRule15, false, false, true, true, "");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction23 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule24 = org.apache.syncope.common.lib.types.MatchingRule.IGNORE;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule25 = org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler31 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction23, matchingRule24, unmatchingRule25, true, false, false, false, "hi!");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler37 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler((int) (short) 10, conflictResolutionAction3, matchingRule14, unmatchingRule25, true, true, true, false, "unmatchingrule_assign");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction40 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule41 = org.apache.syncope.common.lib.types.MatchingRule.IGNORE;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule42 = org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler48 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction40, matchingRule41, unmatchingRule42, true, false, false, false, "hi!");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction50 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule51 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule52 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler58 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction50, matchingRule51, unmatchingRule52, false, false, true, true, "");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction60 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule61 = org.apache.syncope.common.lib.types.MatchingRule.IGNORE;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule62 = org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler68 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction60, matchingRule61, unmatchingRule62, true, false, false, false, "hi!");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler74 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler((int) (short) 10, conflictResolutionAction40, matchingRule51, unmatchingRule62, true, true, true, false, "unmatchingrule_assign");
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule75 = org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler81 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(100, conflictResolutionAction3, matchingRule51, unmatchingRule75, true, true, true, false, "");
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta82 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm84 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.realm("unmatchingrule_provision");
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome86 = defaultRealmPullResultHandler81.update(syncDelta82, realm84, true);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction3 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction3.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule4 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.IGNORE + "'", matchingRule4.equals(org.apache.syncope.common.lib.types.MatchingRule.IGNORE));
        org.junit.Assert.assertTrue("'" + unmatchingRule5 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE + "'", unmatchingRule5.equals(org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler11);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction13 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction13.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule14 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule14.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertTrue("'" + unmatchingRule15 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule15.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler21);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction23 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction23.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule24 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.IGNORE + "'", matchingRule24.equals(org.apache.syncope.common.lib.types.MatchingRule.IGNORE));
        org.junit.Assert.assertTrue("'" + unmatchingRule25 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE + "'", unmatchingRule25.equals(org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler31);
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler37);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction40 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction40.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule41 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.IGNORE + "'", matchingRule41.equals(org.apache.syncope.common.lib.types.MatchingRule.IGNORE));
        org.junit.Assert.assertTrue("'" + unmatchingRule42 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE + "'", unmatchingRule42.equals(org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler48);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction50 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction50.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule51 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule51.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertTrue("'" + unmatchingRule52 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule52.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler58);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction60 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction60.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule61 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.IGNORE + "'", matchingRule61.equals(org.apache.syncope.common.lib.types.MatchingRule.IGNORE));
        org.junit.Assert.assertTrue("'" + unmatchingRule62 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE + "'", unmatchingRule62.equals(org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler68);
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler74);
        org.junit.Assert.assertTrue("'" + unmatchingRule75 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE + "'", unmatchingRule75.equals(org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler81);
        org.junit.Assert.assertNotNull(realm84);
        org.junit.Assert.assertTrue("'" + outcome86 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome86.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
    }

    @Test
    public void test50() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test50");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction1 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule2 = org.apache.syncope.common.lib.types.MatchingRule.IGNORE;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule3 = org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler9 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction1, matchingRule2, unmatchingRule3, true, false, false, false, "hi!");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction11 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule12 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule13 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler19 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction11, matchingRule12, unmatchingRule13, false, false, true, true, "");
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType20 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta22 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType20, "unmatchingrule_assign");
        org.apache.syncope.core.persistence.api.entity.Realm realm24 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.realm("hi!");
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome26 = defaultRealmPullResultHandler19.deprovision(syncDelta22, realm24, false);
        org.apache.syncope.common.lib.to.OrgUnit orgUnit27 = null;
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome28 = defaultRealmPullResultHandler9.provision(syncDelta22, orgUnit27);
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType29 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta31 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType29, "unmatchingrule_assign");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction33 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule34 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule35 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler41 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction33, matchingRule34, unmatchingRule35, false, false, true, true, "");
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType42 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta44 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType42, "unmatchingrule_assign");
        org.apache.syncope.core.persistence.api.entity.Realm realm46 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.realm("hi!");
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome48 = defaultRealmPullResultHandler41.deprovision(syncDelta44, realm46, false);
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome50 = defaultRealmPullResultHandler9.update(syncDelta31, realm46, false);
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType51 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta53 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType51, "unmatchingrule_ignore");
        org.apache.syncope.common.lib.to.OrgUnit orgUnit54 = null;
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome55 = defaultRealmPullResultHandler9.provision(syncDelta53, orgUnit54);
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction57 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule58 = org.apache.syncope.common.lib.types.MatchingRule.IGNORE;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule59 = org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler65 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction57, matchingRule58, unmatchingRule59, true, false, false, false, "hi!");
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType66 = org.identityconnectors.framework.common.objects.SyncDeltaType.UPDATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta68 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType66, "hi!");
        org.apache.syncope.common.lib.to.OrgUnit orgUnit69 = null;
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome70 = defaultRealmPullResultHandler65.provision(syncDelta68, orgUnit69);
        org.apache.syncope.core.persistence.api.entity.Realm realm71 = null;
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome73 = defaultRealmPullResultHandler9.update(syncDelta68, realm71, false);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction1 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction1.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule2 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.IGNORE + "'", matchingRule2.equals(org.apache.syncope.common.lib.types.MatchingRule.IGNORE));
        org.junit.Assert.assertTrue("'" + unmatchingRule3 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE + "'", unmatchingRule3.equals(org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler9);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction11 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction11.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule12 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule12.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertTrue("'" + unmatchingRule13 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule13.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler19);
        org.junit.Assert.assertTrue("'" + syncDeltaType20 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType20.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta22);
        org.junit.Assert.assertNotNull(realm24);
        org.junit.Assert.assertTrue("'" + outcome26 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome26.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + outcome28 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome28.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + syncDeltaType29 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType29.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta31);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction33 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction33.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule34 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule34.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertTrue("'" + unmatchingRule35 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule35.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler41);
        org.junit.Assert.assertTrue("'" + syncDeltaType42 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType42.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta44);
        org.junit.Assert.assertNotNull(realm46);
        org.junit.Assert.assertTrue("'" + outcome48 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome48.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + outcome50 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome50.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + syncDeltaType51 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType51.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta53);
        org.junit.Assert.assertTrue("'" + outcome55 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome55.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + conflictResolutionAction57 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction57.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule58 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.IGNORE + "'", matchingRule58.equals(org.apache.syncope.common.lib.types.MatchingRule.IGNORE));
        org.junit.Assert.assertTrue("'" + unmatchingRule59 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE + "'", unmatchingRule59.equals(org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler65);
        org.junit.Assert.assertTrue("'" + syncDeltaType66 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.UPDATE + "'", syncDeltaType66.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.UPDATE));
        org.junit.Assert.assertNotNull(syncDelta68);
        org.junit.Assert.assertTrue("'" + outcome70 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome70.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + outcome73 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome73.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
    }

    @Test
    public void test51() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test51");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction1 = org.apache.syncope.common.lib.types.ConflictResolutionAction.FIRSTMATCH;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule2 = org.apache.syncope.common.lib.types.MatchingRule.IGNORE;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule3 = null;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler9 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler((int) (byte) 1, conflictResolutionAction1, matchingRule2, unmatchingRule3, false, false, true, false, "unmatchingrule_assign");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction11 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule12 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule13 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler19 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction11, matchingRule12, unmatchingRule13, false, false, true, true, "");
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType20 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta22 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType20, "unmatchingrule_assign");
        org.apache.syncope.core.persistence.api.entity.Realm realm24 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.realm("hi!");
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome26 = defaultRealmPullResultHandler19.deprovision(syncDelta22, realm24, false);
        org.apache.syncope.common.lib.to.OrgUnit orgUnit27 = null;
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome28 = defaultRealmPullResultHandler9.provision(syncDelta22, orgUnit27);
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction30 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule31 = org.apache.syncope.common.lib.types.MatchingRule.IGNORE;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule32 = org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler38 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction30, matchingRule31, unmatchingRule32, true, false, false, false, "hi!");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction40 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule41 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule42 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler48 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction40, matchingRule41, unmatchingRule42, false, false, true, true, "");
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType49 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta51 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType49, "unmatchingrule_assign");
        org.apache.syncope.core.persistence.api.entity.Realm realm53 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.realm("hi!");
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome55 = defaultRealmPullResultHandler48.deprovision(syncDelta51, realm53, false);
        org.apache.syncope.common.lib.to.OrgUnit orgUnit56 = null;
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome57 = defaultRealmPullResultHandler38.provision(syncDelta51, orgUnit56);
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType58 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta60 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType58, "unmatchingrule_assign");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction62 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule63 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule64 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler70 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction62, matchingRule63, unmatchingRule64, false, false, true, true, "");
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType71 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta73 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType71, "unmatchingrule_assign");
        org.apache.syncope.core.persistence.api.entity.Realm realm75 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.realm("hi!");
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome77 = defaultRealmPullResultHandler70.deprovision(syncDelta73, realm75, false);
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome79 = defaultRealmPullResultHandler38.update(syncDelta60, realm75, false);
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType80 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta82 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType80, "unmatchingrule_assign");
        org.apache.syncope.core.persistence.api.entity.Realm realm84 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.realm("");
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome86 = defaultRealmPullResultHandler38.deprovision(syncDelta82, realm84, true);
        org.apache.syncope.core.persistence.api.entity.Realm realm88 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.realm("unmatchingrule_provision");
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome90 = defaultRealmPullResultHandler9.update(syncDelta82, realm88, true);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction1 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.FIRSTMATCH + "'", conflictResolutionAction1.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.FIRSTMATCH));
        org.junit.Assert.assertTrue("'" + matchingRule2 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.IGNORE + "'", matchingRule2.equals(org.apache.syncope.common.lib.types.MatchingRule.IGNORE));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler9);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction11 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction11.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule12 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule12.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertTrue("'" + unmatchingRule13 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule13.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler19);
        org.junit.Assert.assertTrue("'" + syncDeltaType20 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType20.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta22);
        org.junit.Assert.assertNotNull(realm24);
        org.junit.Assert.assertTrue("'" + outcome26 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome26.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + outcome28 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome28.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + conflictResolutionAction30 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction30.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule31 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.IGNORE + "'", matchingRule31.equals(org.apache.syncope.common.lib.types.MatchingRule.IGNORE));
        org.junit.Assert.assertTrue("'" + unmatchingRule32 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE + "'", unmatchingRule32.equals(org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler38);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction40 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction40.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule41 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule41.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertTrue("'" + unmatchingRule42 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule42.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler48);
        org.junit.Assert.assertTrue("'" + syncDeltaType49 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType49.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta51);
        org.junit.Assert.assertNotNull(realm53);
        org.junit.Assert.assertTrue("'" + outcome55 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome55.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + outcome57 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome57.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + syncDeltaType58 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType58.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta60);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction62 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction62.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule63 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule63.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertTrue("'" + unmatchingRule64 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule64.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler70);
        org.junit.Assert.assertTrue("'" + syncDeltaType71 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType71.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta73);
        org.junit.Assert.assertNotNull(realm75);
        org.junit.Assert.assertTrue("'" + outcome77 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome77.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + outcome79 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome79.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + syncDeltaType80 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType80.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta82);
        org.junit.Assert.assertNotNull(realm84);
        org.junit.Assert.assertTrue("'" + outcome86 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome86.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertNotNull(realm88);
        org.junit.Assert.assertTrue("'" + outcome90 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome90.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
    }

    @Test
    public void test52() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test52");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction1 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule2 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule3 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler9 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction1, matchingRule2, unmatchingRule3, false, false, true, true, "");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction11 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule12 = org.apache.syncope.common.lib.types.MatchingRule.IGNORE;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule13 = org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler19 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction11, matchingRule12, unmatchingRule13, true, false, false, false, "hi!");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction21 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule22 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule23 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler29 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction21, matchingRule22, unmatchingRule23, false, false, true, true, "");
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType30 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta32 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType30, "unmatchingrule_assign");
        org.apache.syncope.core.persistence.api.entity.Realm realm34 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.realm("hi!");
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome36 = defaultRealmPullResultHandler29.deprovision(syncDelta32, realm34, false);
        org.apache.syncope.common.lib.to.OrgUnit orgUnit37 = null;
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome38 = defaultRealmPullResultHandler19.provision(syncDelta32, orgUnit37);
        org.apache.syncope.common.lib.to.OrgUnit orgUnit39 = null;
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome40 = defaultRealmPullResultHandler9.provision(syncDelta32, orgUnit39);
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType41 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE_OR_UPDATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta43 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType41, "hi!");
        org.apache.syncope.common.lib.to.OrgUnit orgUnit44 = null;
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome45 = defaultRealmPullResultHandler9.provision(syncDelta43, orgUnit44);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction1 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction1.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule2 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule2.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertTrue("'" + unmatchingRule3 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule3.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler9);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction11 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction11.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule12 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.IGNORE + "'", matchingRule12.equals(org.apache.syncope.common.lib.types.MatchingRule.IGNORE));
        org.junit.Assert.assertTrue("'" + unmatchingRule13 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE + "'", unmatchingRule13.equals(org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler19);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction21 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction21.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule22 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule22.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertTrue("'" + unmatchingRule23 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule23.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler29);
        org.junit.Assert.assertTrue("'" + syncDeltaType30 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType30.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta32);
        org.junit.Assert.assertNotNull(realm34);
        org.junit.Assert.assertTrue("'" + outcome36 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome36.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + outcome38 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome38.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + outcome40 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome40.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + syncDeltaType41 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE_OR_UPDATE + "'", syncDeltaType41.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE_OR_UPDATE));
        org.junit.Assert.assertNotNull(syncDelta43);
        org.junit.Assert.assertTrue("'" + outcome45 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome45.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
    }

    @Test
    public void test53() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test53");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction1 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule2 = org.apache.syncope.common.lib.types.MatchingRule.IGNORE;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule3 = org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler9 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction1, matchingRule2, unmatchingRule3, true, false, false, false, "hi!");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction11 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule12 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule13 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler19 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction11, matchingRule12, unmatchingRule13, false, false, true, true, "");
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType20 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta22 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType20, "unmatchingrule_assign");
        org.apache.syncope.core.persistence.api.entity.Realm realm24 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.realm("hi!");
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome26 = defaultRealmPullResultHandler19.deprovision(syncDelta22, realm24, false);
        org.apache.syncope.common.lib.to.OrgUnit orgUnit27 = null;
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome28 = defaultRealmPullResultHandler9.provision(syncDelta22, orgUnit27);
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType29 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta31 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType29, "unmatchingrule_assign");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction33 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule34 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule35 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler41 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction33, matchingRule34, unmatchingRule35, false, false, true, true, "");
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType42 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta44 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType42, "unmatchingrule_assign");
        org.apache.syncope.core.persistence.api.entity.Realm realm46 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.realm("hi!");
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome48 = defaultRealmPullResultHandler41.deprovision(syncDelta44, realm46, false);
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome50 = defaultRealmPullResultHandler9.update(syncDelta31, realm46, false);
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType51 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta53 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType51, "unmatchingrule_assign");
        org.apache.syncope.core.persistence.api.entity.Realm realm55 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.realm("");
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome57 = defaultRealmPullResultHandler9.deprovision(syncDelta53, realm55, true);
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType58 = org.identityconnectors.framework.common.objects.SyncDeltaType.UPDATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta60 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType58, "hi!");
        org.apache.syncope.common.lib.to.OrgUnit orgUnit61 = null;
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome62 = defaultRealmPullResultHandler9.doHandle(syncDelta60, orgUnit61);
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType63 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta65 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType63, "hi!");
        org.apache.syncope.core.persistence.api.entity.Realm realm67 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.realm("");
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome69 = defaultRealmPullResultHandler9.deprovision(syncDelta65, realm67, false);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta70 = null;
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction72 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule73 = org.apache.syncope.common.lib.types.MatchingRule.IGNORE;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule74 = org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler80 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction72, matchingRule73, unmatchingRule74, true, false, false, false, "hi!");
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType81 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta83 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType81, "unmatchingrule_assign");
        org.apache.syncope.core.persistence.api.entity.Realm realm85 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.realm("hi!");
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome87 = defaultRealmPullResultHandler80.update(syncDelta83, realm85, true);
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome89 = defaultRealmPullResultHandler9.update(syncDelta70, realm85, true);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction1 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction1.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule2 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.IGNORE + "'", matchingRule2.equals(org.apache.syncope.common.lib.types.MatchingRule.IGNORE));
        org.junit.Assert.assertTrue("'" + unmatchingRule3 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE + "'", unmatchingRule3.equals(org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler9);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction11 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction11.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule12 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule12.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertTrue("'" + unmatchingRule13 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule13.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler19);
        org.junit.Assert.assertTrue("'" + syncDeltaType20 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType20.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta22);
        org.junit.Assert.assertNotNull(realm24);
        org.junit.Assert.assertTrue("'" + outcome26 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome26.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + outcome28 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome28.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + syncDeltaType29 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType29.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta31);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction33 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction33.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule34 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule34.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertTrue("'" + unmatchingRule35 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule35.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler41);
        org.junit.Assert.assertTrue("'" + syncDeltaType42 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType42.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta44);
        org.junit.Assert.assertNotNull(realm46);
        org.junit.Assert.assertTrue("'" + outcome48 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome48.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + outcome50 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome50.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + syncDeltaType51 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType51.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta53);
        org.junit.Assert.assertNotNull(realm55);
        org.junit.Assert.assertTrue("'" + outcome57 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome57.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + syncDeltaType58 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.UPDATE + "'", syncDeltaType58.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.UPDATE));
        org.junit.Assert.assertNotNull(syncDelta60);
        org.junit.Assert.assertTrue("'" + outcome62 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome62.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + syncDeltaType63 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType63.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta65);
        org.junit.Assert.assertNotNull(realm67);
        org.junit.Assert.assertTrue("'" + outcome69 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome69.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + conflictResolutionAction72 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction72.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule73 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.IGNORE + "'", matchingRule73.equals(org.apache.syncope.common.lib.types.MatchingRule.IGNORE));
        org.junit.Assert.assertTrue("'" + unmatchingRule74 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE + "'", unmatchingRule74.equals(org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler80);
        org.junit.Assert.assertTrue("'" + syncDeltaType81 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType81.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta83);
        org.junit.Assert.assertNotNull(realm85);
        org.junit.Assert.assertTrue("'" + outcome87 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome87.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + outcome89 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome89.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
    }

    @Test
    public void test54() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test54");
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType0 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta2 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType0, "unmatchingrule_assign");
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta4 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType0, "unmatchingrule_ignore");
        org.junit.Assert.assertTrue("'" + syncDeltaType0 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType0.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta2);
        org.junit.Assert.assertNotNull(syncDelta4);
    }

    @Test
    public void test55() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test55");
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType0 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE_OR_UPDATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta2 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType0, "unmatchingrule_provision");
        org.junit.Assert.assertTrue("'" + syncDeltaType0 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE_OR_UPDATE + "'", syncDeltaType0.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE_OR_UPDATE));
        org.junit.Assert.assertNotNull(syncDelta2);
    }

    @Test
    public void test56() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test56");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction1 = org.apache.syncope.common.lib.types.ConflictResolutionAction.ALL;
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction3 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule4 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        java.lang.String str5 = org.apache.syncope.common.lib.types.MatchingRule.toOp(matchingRule4);
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule6 = org.apache.syncope.common.lib.types.UnmatchingRule.PROVISION;
        java.lang.String str7 = org.apache.syncope.common.lib.types.UnmatchingRule.toOp(unmatchingRule6);
        java.lang.String str8 = org.apache.syncope.common.lib.types.UnmatchingRule.toOp(unmatchingRule6);
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler14 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction3, matchingRule4, unmatchingRule6, false, false, true, false, "unmatchingrule_ignore");
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule15 = org.apache.syncope.common.lib.types.UnmatchingRule.PROVISION;
        java.lang.String str16 = org.apache.syncope.common.lib.types.UnmatchingRule.toOp(unmatchingRule15);
        java.lang.String str17 = org.apache.syncope.common.lib.types.UnmatchingRule.toOp(unmatchingRule15);
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler23 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler((int) (byte) 0, conflictResolutionAction1, matchingRule4, unmatchingRule15, false, true, false, true, "unmatchingrule_ignore");
        java.lang.String str24 = org.apache.syncope.common.lib.types.MatchingRule.toOp(matchingRule4);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction1 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.ALL + "'", conflictResolutionAction1.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.ALL));
        org.junit.Assert.assertTrue("'" + conflictResolutionAction3 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction3.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule4 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule4.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "matchingrule_unassign" + "'", str5, "matchingrule_unassign");
        org.junit.Assert.assertTrue("'" + unmatchingRule6 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.PROVISION + "'", unmatchingRule6.equals(org.apache.syncope.common.lib.types.UnmatchingRule.PROVISION));
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "unmatchingrule_provision" + "'", str7, "unmatchingrule_provision");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "unmatchingrule_provision" + "'", str8, "unmatchingrule_provision");
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler14);
        org.junit.Assert.assertTrue("'" + unmatchingRule15 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.PROVISION + "'", unmatchingRule15.equals(org.apache.syncope.common.lib.types.UnmatchingRule.PROVISION));
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "unmatchingrule_provision" + "'", str16, "unmatchingrule_provision");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "unmatchingrule_provision" + "'", str17, "unmatchingrule_provision");
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler23);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "matchingrule_unassign" + "'", str24, "matchingrule_unassign");
    }

    @Test
    public void test57() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test57");
        org.apache.syncope.common.lib.types.MatchingRule matchingRule0 = org.apache.syncope.common.lib.types.MatchingRule.UPDATE;
        java.lang.String str1 = org.apache.syncope.common.lib.types.MatchingRule.toOp(matchingRule0);
        java.lang.String str2 = org.apache.syncope.common.lib.types.MatchingRule.toOp(matchingRule0);
        org.junit.Assert.assertTrue("'" + matchingRule0 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UPDATE + "'", matchingRule0.equals(org.apache.syncope.common.lib.types.MatchingRule.UPDATE));
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "matchingrule_update" + "'", str1, "matchingrule_update");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "matchingrule_update" + "'", str2, "matchingrule_update");
    }

    @Test
    public void test58() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test58");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction2 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule3 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule4 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler10 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction2, matchingRule3, unmatchingRule4, false, false, true, true, "");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction12 = org.apache.syncope.common.lib.types.ConflictResolutionAction.LASTMATCH;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule13 = org.apache.syncope.common.lib.types.MatchingRule.UPDATE;
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction15 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule16 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule17 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler23 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction15, matchingRule16, unmatchingRule17, false, false, true, true, "");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler29 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(100, conflictResolutionAction12, matchingRule13, unmatchingRule17, true, false, true, false, "matchingrule_link");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction31 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction33 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule34 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        java.lang.String str35 = org.apache.syncope.common.lib.types.MatchingRule.toOp(matchingRule34);
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule36 = org.apache.syncope.common.lib.types.UnmatchingRule.PROVISION;
        java.lang.String str37 = org.apache.syncope.common.lib.types.UnmatchingRule.toOp(unmatchingRule36);
        java.lang.String str38 = org.apache.syncope.common.lib.types.UnmatchingRule.toOp(unmatchingRule36);
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler44 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction33, matchingRule34, unmatchingRule36, false, false, true, false, "unmatchingrule_ignore");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction46 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule47 = org.apache.syncope.common.lib.types.MatchingRule.IGNORE;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule48 = org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler54 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction46, matchingRule47, unmatchingRule48, true, false, false, false, "hi!");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler60 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler((int) (byte) -1, conflictResolutionAction31, matchingRule34, unmatchingRule48, false, false, true, true, "unmatchingrule_ignore");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler66 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(10, conflictResolutionAction2, matchingRule13, unmatchingRule48, false, true, false, true, "hi!");
        java.lang.String str67 = org.apache.syncope.common.lib.types.MatchingRule.toOp(matchingRule13);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction2 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction2.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule3 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule3.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertTrue("'" + unmatchingRule4 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule4.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler10);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction12 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.LASTMATCH + "'", conflictResolutionAction12.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.LASTMATCH));
        org.junit.Assert.assertTrue("'" + matchingRule13 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UPDATE + "'", matchingRule13.equals(org.apache.syncope.common.lib.types.MatchingRule.UPDATE));
        org.junit.Assert.assertTrue("'" + conflictResolutionAction15 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction15.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule16 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule16.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertTrue("'" + unmatchingRule17 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule17.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler23);
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler29);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction31 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction31.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + conflictResolutionAction33 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction33.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule34 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule34.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertEquals("'" + str35 + "' != '" + "matchingrule_unassign" + "'", str35, "matchingrule_unassign");
        org.junit.Assert.assertTrue("'" + unmatchingRule36 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.PROVISION + "'", unmatchingRule36.equals(org.apache.syncope.common.lib.types.UnmatchingRule.PROVISION));
        org.junit.Assert.assertEquals("'" + str37 + "' != '" + "unmatchingrule_provision" + "'", str37, "unmatchingrule_provision");
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "unmatchingrule_provision" + "'", str38, "unmatchingrule_provision");
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler44);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction46 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction46.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule47 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.IGNORE + "'", matchingRule47.equals(org.apache.syncope.common.lib.types.MatchingRule.IGNORE));
        org.junit.Assert.assertTrue("'" + unmatchingRule48 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE + "'", unmatchingRule48.equals(org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler54);
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler60);
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler66);
        org.junit.Assert.assertEquals("'" + str67 + "' != '" + "matchingrule_update" + "'", str67, "matchingrule_update");
    }

    @Test
    public void test59() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test59");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction2 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule3 = org.apache.syncope.common.lib.types.MatchingRule.IGNORE;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule4 = org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler10 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction2, matchingRule3, unmatchingRule4, true, false, false, false, "hi!");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction12 = org.apache.syncope.common.lib.types.ConflictResolutionAction.ALL;
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction14 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule15 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        java.lang.String str16 = org.apache.syncope.common.lib.types.MatchingRule.toOp(matchingRule15);
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule17 = org.apache.syncope.common.lib.types.UnmatchingRule.PROVISION;
        java.lang.String str18 = org.apache.syncope.common.lib.types.UnmatchingRule.toOp(unmatchingRule17);
        java.lang.String str19 = org.apache.syncope.common.lib.types.UnmatchingRule.toOp(unmatchingRule17);
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler25 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction14, matchingRule15, unmatchingRule17, false, false, true, false, "unmatchingrule_ignore");
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule26 = org.apache.syncope.common.lib.types.UnmatchingRule.PROVISION;
        java.lang.String str27 = org.apache.syncope.common.lib.types.UnmatchingRule.toOp(unmatchingRule26);
        java.lang.String str28 = org.apache.syncope.common.lib.types.UnmatchingRule.toOp(unmatchingRule26);
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler34 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler((int) (byte) 0, conflictResolutionAction12, matchingRule15, unmatchingRule26, false, true, false, true, "unmatchingrule_ignore");
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule35 = null;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler41 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler((-1), conflictResolutionAction2, matchingRule15, unmatchingRule35, true, true, false, false, "matchingrule_link");
        org.junit.Assert.assertTrue("'" + conflictResolutionAction2 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction2.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule3 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.IGNORE + "'", matchingRule3.equals(org.apache.syncope.common.lib.types.MatchingRule.IGNORE));
        org.junit.Assert.assertTrue("'" + unmatchingRule4 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE + "'", unmatchingRule4.equals(org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler10);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction12 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.ALL + "'", conflictResolutionAction12.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.ALL));
        org.junit.Assert.assertTrue("'" + conflictResolutionAction14 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction14.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule15 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule15.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "matchingrule_unassign" + "'", str16, "matchingrule_unassign");
        org.junit.Assert.assertTrue("'" + unmatchingRule17 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.PROVISION + "'", unmatchingRule17.equals(org.apache.syncope.common.lib.types.UnmatchingRule.PROVISION));
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "unmatchingrule_provision" + "'", str18, "unmatchingrule_provision");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "unmatchingrule_provision" + "'", str19, "unmatchingrule_provision");
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler25);
        org.junit.Assert.assertTrue("'" + unmatchingRule26 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.PROVISION + "'", unmatchingRule26.equals(org.apache.syncope.common.lib.types.UnmatchingRule.PROVISION));
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "unmatchingrule_provision" + "'", str27, "unmatchingrule_provision");
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "unmatchingrule_provision" + "'", str28, "unmatchingrule_provision");
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler34);
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler41);
    }

    @Test
    public void test60() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test60");
        org.apache.syncope.core.persistence.api.entity.Realm realm1 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.realm("unmatchingrule_unlink");
        org.junit.Assert.assertNotNull(realm1);
    }

    @Test
    public void test61() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test61");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction4 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule5 = org.apache.syncope.common.lib.types.MatchingRule.IGNORE;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule6 = org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler12 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction4, matchingRule5, unmatchingRule6, true, false, false, false, "hi!");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction14 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule15 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule16 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler22 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction14, matchingRule15, unmatchingRule16, false, false, true, true, "");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction24 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule25 = org.apache.syncope.common.lib.types.MatchingRule.IGNORE;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule26 = org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler32 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction24, matchingRule25, unmatchingRule26, true, false, false, false, "hi!");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler38 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler((int) (short) 10, conflictResolutionAction4, matchingRule15, unmatchingRule26, true, true, true, false, "unmatchingrule_assign");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction41 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule42 = org.apache.syncope.common.lib.types.MatchingRule.IGNORE;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule43 = org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler49 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction41, matchingRule42, unmatchingRule43, true, false, false, false, "hi!");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction51 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule52 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule53 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler59 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction51, matchingRule52, unmatchingRule53, false, false, true, true, "");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction61 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule62 = org.apache.syncope.common.lib.types.MatchingRule.IGNORE;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule63 = org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler69 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction61, matchingRule62, unmatchingRule63, true, false, false, false, "hi!");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler75 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler((int) (short) 10, conflictResolutionAction41, matchingRule52, unmatchingRule63, true, true, true, false, "unmatchingrule_assign");
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule76 = org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler82 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(100, conflictResolutionAction4, matchingRule52, unmatchingRule76, true, true, true, false, "");
        org.apache.syncope.common.lib.types.MatchingRule matchingRule83 = org.apache.syncope.common.lib.types.MatchingRule.DEPROVISION;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule84 = org.apache.syncope.common.lib.types.UnmatchingRule.PROVISION;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler90 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(1, conflictResolutionAction4, matchingRule83, unmatchingRule84, true, false, false, false, "matchingrule_update");
        org.junit.Assert.assertTrue("'" + conflictResolutionAction4 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction4.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule5 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.IGNORE + "'", matchingRule5.equals(org.apache.syncope.common.lib.types.MatchingRule.IGNORE));
        org.junit.Assert.assertTrue("'" + unmatchingRule6 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE + "'", unmatchingRule6.equals(org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler12);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction14 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction14.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule15 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule15.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertTrue("'" + unmatchingRule16 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule16.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler22);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction24 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction24.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule25 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.IGNORE + "'", matchingRule25.equals(org.apache.syncope.common.lib.types.MatchingRule.IGNORE));
        org.junit.Assert.assertTrue("'" + unmatchingRule26 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE + "'", unmatchingRule26.equals(org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler32);
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler38);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction41 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction41.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule42 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.IGNORE + "'", matchingRule42.equals(org.apache.syncope.common.lib.types.MatchingRule.IGNORE));
        org.junit.Assert.assertTrue("'" + unmatchingRule43 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE + "'", unmatchingRule43.equals(org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler49);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction51 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction51.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule52 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule52.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertTrue("'" + unmatchingRule53 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule53.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler59);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction61 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction61.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule62 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.IGNORE + "'", matchingRule62.equals(org.apache.syncope.common.lib.types.MatchingRule.IGNORE));
        org.junit.Assert.assertTrue("'" + unmatchingRule63 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE + "'", unmatchingRule63.equals(org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler69);
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler75);
        org.junit.Assert.assertTrue("'" + unmatchingRule76 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE + "'", unmatchingRule76.equals(org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler82);
        org.junit.Assert.assertTrue("'" + matchingRule83 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.DEPROVISION + "'", matchingRule83.equals(org.apache.syncope.common.lib.types.MatchingRule.DEPROVISION));
        org.junit.Assert.assertTrue("'" + unmatchingRule84 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.PROVISION + "'", unmatchingRule84.equals(org.apache.syncope.common.lib.types.UnmatchingRule.PROVISION));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler90);
    }

    @Test
    public void test62() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test62");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction1 = org.apache.syncope.common.lib.types.ConflictResolutionAction.FIRSTMATCH;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule2 = org.apache.syncope.common.lib.types.MatchingRule.IGNORE;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule3 = null;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler9 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler((int) (byte) 1, conflictResolutionAction1, matchingRule2, unmatchingRule3, false, false, true, false, "unmatchingrule_assign");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction11 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule12 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule13 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler19 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction11, matchingRule12, unmatchingRule13, false, false, true, true, "");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction21 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule22 = org.apache.syncope.common.lib.types.MatchingRule.IGNORE;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule23 = org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler29 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction21, matchingRule22, unmatchingRule23, true, false, false, false, "hi!");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction31 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule32 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule33 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler39 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction31, matchingRule32, unmatchingRule33, false, false, true, true, "");
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType40 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta42 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType40, "unmatchingrule_assign");
        org.apache.syncope.core.persistence.api.entity.Realm realm44 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.realm("hi!");
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome46 = defaultRealmPullResultHandler39.deprovision(syncDelta42, realm44, false);
        org.apache.syncope.common.lib.to.OrgUnit orgUnit47 = null;
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome48 = defaultRealmPullResultHandler29.provision(syncDelta42, orgUnit47);
        org.apache.syncope.common.lib.to.OrgUnit orgUnit49 = null;
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome50 = defaultRealmPullResultHandler19.provision(syncDelta42, orgUnit49);
        org.apache.syncope.common.lib.to.OrgUnit orgUnit51 = null;
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome52 = defaultRealmPullResultHandler9.provision(syncDelta42, orgUnit51);
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction54 = org.apache.syncope.common.lib.types.ConflictResolutionAction.FIRSTMATCH;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule55 = org.apache.syncope.common.lib.types.MatchingRule.IGNORE;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule56 = null;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler62 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler((int) (byte) 1, conflictResolutionAction54, matchingRule55, unmatchingRule56, false, false, true, false, "unmatchingrule_assign");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction64 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule65 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule66 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler72 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction64, matchingRule65, unmatchingRule66, false, false, true, true, "");
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType73 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta75 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType73, "unmatchingrule_assign");
        org.apache.syncope.core.persistence.api.entity.Realm realm77 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.realm("hi!");
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome79 = defaultRealmPullResultHandler72.deprovision(syncDelta75, realm77, false);
        org.apache.syncope.common.lib.to.OrgUnit orgUnit80 = null;
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome81 = defaultRealmPullResultHandler62.provision(syncDelta75, orgUnit80);
        org.apache.syncope.core.persistence.api.entity.Realm realm83 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.realm("matchingrule_ignore");
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome85 = defaultRealmPullResultHandler9.update(syncDelta75, realm83, true);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta86 = null;
        org.apache.syncope.common.lib.to.OrgUnit orgUnit87 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome88 = defaultRealmPullResultHandler9.doHandle(syncDelta86, orgUnit87);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.identityconnectors.framework.common.objects.SyncDelta.getDeltaType()\" because \"delta\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + conflictResolutionAction1 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.FIRSTMATCH + "'", conflictResolutionAction1.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.FIRSTMATCH));
        org.junit.Assert.assertTrue("'" + matchingRule2 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.IGNORE + "'", matchingRule2.equals(org.apache.syncope.common.lib.types.MatchingRule.IGNORE));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler9);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction11 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction11.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule12 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule12.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertTrue("'" + unmatchingRule13 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule13.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler19);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction21 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction21.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule22 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.IGNORE + "'", matchingRule22.equals(org.apache.syncope.common.lib.types.MatchingRule.IGNORE));
        org.junit.Assert.assertTrue("'" + unmatchingRule23 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE + "'", unmatchingRule23.equals(org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler29);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction31 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction31.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule32 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule32.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertTrue("'" + unmatchingRule33 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule33.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler39);
        org.junit.Assert.assertTrue("'" + syncDeltaType40 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType40.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta42);
        org.junit.Assert.assertNotNull(realm44);
        org.junit.Assert.assertTrue("'" + outcome46 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome46.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + outcome48 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome48.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + outcome50 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome50.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + outcome52 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome52.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + conflictResolutionAction54 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.FIRSTMATCH + "'", conflictResolutionAction54.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.FIRSTMATCH));
        org.junit.Assert.assertTrue("'" + matchingRule55 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.IGNORE + "'", matchingRule55.equals(org.apache.syncope.common.lib.types.MatchingRule.IGNORE));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler62);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction64 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction64.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule65 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule65.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertTrue("'" + unmatchingRule66 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule66.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler72);
        org.junit.Assert.assertTrue("'" + syncDeltaType73 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType73.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta75);
        org.junit.Assert.assertNotNull(realm77);
        org.junit.Assert.assertTrue("'" + outcome79 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome79.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + outcome81 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome81.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertNotNull(realm83);
        org.junit.Assert.assertTrue("'" + outcome85 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome85.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
    }

    @Test
    public void test63() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test63");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction2 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule3 = org.apache.syncope.common.lib.types.MatchingRule.IGNORE;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule4 = org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler10 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction2, matchingRule3, unmatchingRule4, true, false, false, false, "hi!");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction12 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule13 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule14 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler20 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction12, matchingRule13, unmatchingRule14, false, false, true, true, "");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction22 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule23 = org.apache.syncope.common.lib.types.MatchingRule.IGNORE;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule24 = org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler30 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction22, matchingRule23, unmatchingRule24, true, false, false, false, "hi!");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler36 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler((int) (short) 10, conflictResolutionAction2, matchingRule13, unmatchingRule24, true, true, true, false, "unmatchingrule_assign");
        java.lang.String str37 = org.apache.syncope.common.lib.types.UnmatchingRule.toOp(unmatchingRule24);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction2 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction2.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule3 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.IGNORE + "'", matchingRule3.equals(org.apache.syncope.common.lib.types.MatchingRule.IGNORE));
        org.junit.Assert.assertTrue("'" + unmatchingRule4 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE + "'", unmatchingRule4.equals(org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler10);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction12 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction12.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule13 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule13.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertTrue("'" + unmatchingRule14 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule14.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler20);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction22 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction22.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule23 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.IGNORE + "'", matchingRule23.equals(org.apache.syncope.common.lib.types.MatchingRule.IGNORE));
        org.junit.Assert.assertTrue("'" + unmatchingRule24 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE + "'", unmatchingRule24.equals(org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler30);
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler36);
        org.junit.Assert.assertEquals("'" + str37 + "' != '" + "unmatchingrule_ignore" + "'", str37, "unmatchingrule_ignore");
    }

    @Test
    public void test64() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test64");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction1 = org.apache.syncope.common.lib.types.ConflictResolutionAction.FIRSTMATCH;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule2 = org.apache.syncope.common.lib.types.MatchingRule.IGNORE;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule3 = null;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler9 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler((int) (byte) 1, conflictResolutionAction1, matchingRule2, unmatchingRule3, false, false, true, false, "unmatchingrule_assign");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction12 = org.apache.syncope.common.lib.types.ConflictResolutionAction.FIRSTMATCH;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule13 = org.apache.syncope.common.lib.types.MatchingRule.IGNORE;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule14 = null;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler20 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler((int) (byte) 1, conflictResolutionAction12, matchingRule13, unmatchingRule14, false, false, true, false, "unmatchingrule_assign");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction22 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule23 = org.apache.syncope.common.lib.types.MatchingRule.IGNORE;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule24 = org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler30 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction22, matchingRule23, unmatchingRule24, true, false, false, false, "hi!");
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule31 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler37 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler((int) 'a', conflictResolutionAction12, matchingRule23, unmatchingRule31, false, false, true, true, "hi!");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction39 = org.apache.syncope.common.lib.types.ConflictResolutionAction.FIRSTMATCH;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule40 = org.apache.syncope.common.lib.types.MatchingRule.IGNORE;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule41 = null;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler47 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler((int) (byte) 1, conflictResolutionAction39, matchingRule40, unmatchingRule41, false, false, true, false, "unmatchingrule_assign");
        org.apache.syncope.common.lib.types.ConflictResolutionAction conflictResolutionAction49 = org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE;
        org.apache.syncope.common.lib.types.MatchingRule matchingRule50 = org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN;
        org.apache.syncope.common.lib.types.UnmatchingRule unmatchingRule51 = org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN;
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler57 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.handler(0, conflictResolutionAction49, matchingRule50, unmatchingRule51, false, false, true, true, "");
        org.identityconnectors.framework.common.objects.SyncDeltaType syncDeltaType58 = org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE;
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta60 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.delta(syncDeltaType58, "unmatchingrule_assign");
        org.apache.syncope.core.persistence.api.entity.Realm realm62 = org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandlerRandoopHelper.realm("hi!");
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome64 = defaultRealmPullResultHandler57.deprovision(syncDelta60, realm62, false);
        org.apache.syncope.common.lib.to.OrgUnit orgUnit65 = null;
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome66 = defaultRealmPullResultHandler47.provision(syncDelta60, orgUnit65);
        org.apache.syncope.common.lib.to.OrgUnit orgUnit67 = null;
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome68 = defaultRealmPullResultHandler37.doHandle(syncDelta60, orgUnit67);
        org.apache.syncope.common.lib.to.OrgUnit orgUnit69 = null;
        org.apache.syncope.common.lib.types.OpEvent.Outcome outcome70 = defaultRealmPullResultHandler9.provision(syncDelta60, orgUnit69);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction1 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.FIRSTMATCH + "'", conflictResolutionAction1.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.FIRSTMATCH));
        org.junit.Assert.assertTrue("'" + matchingRule2 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.IGNORE + "'", matchingRule2.equals(org.apache.syncope.common.lib.types.MatchingRule.IGNORE));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler9);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction12 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.FIRSTMATCH + "'", conflictResolutionAction12.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.FIRSTMATCH));
        org.junit.Assert.assertTrue("'" + matchingRule13 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.IGNORE + "'", matchingRule13.equals(org.apache.syncope.common.lib.types.MatchingRule.IGNORE));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler20);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction22 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction22.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule23 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.IGNORE + "'", matchingRule23.equals(org.apache.syncope.common.lib.types.MatchingRule.IGNORE));
        org.junit.Assert.assertTrue("'" + unmatchingRule24 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE + "'", unmatchingRule24.equals(org.apache.syncope.common.lib.types.UnmatchingRule.IGNORE));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler30);
        org.junit.Assert.assertTrue("'" + unmatchingRule31 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule31.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler37);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction39 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.FIRSTMATCH + "'", conflictResolutionAction39.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.FIRSTMATCH));
        org.junit.Assert.assertTrue("'" + matchingRule40 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.IGNORE + "'", matchingRule40.equals(org.apache.syncope.common.lib.types.MatchingRule.IGNORE));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler47);
        org.junit.Assert.assertTrue("'" + conflictResolutionAction49 + "' != '" + org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE + "'", conflictResolutionAction49.equals(org.apache.syncope.common.lib.types.ConflictResolutionAction.IGNORE));
        org.junit.Assert.assertTrue("'" + matchingRule50 + "' != '" + org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN + "'", matchingRule50.equals(org.apache.syncope.common.lib.types.MatchingRule.UNASSIGN));
        org.junit.Assert.assertTrue("'" + unmatchingRule51 + "' != '" + org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN + "'", unmatchingRule51.equals(org.apache.syncope.common.lib.types.UnmatchingRule.ASSIGN));
        org.junit.Assert.assertNotNull(defaultRealmPullResultHandler57);
        org.junit.Assert.assertTrue("'" + syncDeltaType58 + "' != '" + org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE + "'", syncDeltaType58.equals(org.identityconnectors.framework.common.objects.SyncDeltaType.CREATE));
        org.junit.Assert.assertNotNull(syncDelta60);
        org.junit.Assert.assertNotNull(realm62);
        org.junit.Assert.assertTrue("'" + outcome64 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome64.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + outcome66 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome66.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + outcome68 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome68.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
        org.junit.Assert.assertTrue("'" + outcome70 + "' != '" + org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS + "'", outcome70.equals(org.apache.syncope.common.lib.types.OpEvent.Outcome.SUCCESS));
    }
}

