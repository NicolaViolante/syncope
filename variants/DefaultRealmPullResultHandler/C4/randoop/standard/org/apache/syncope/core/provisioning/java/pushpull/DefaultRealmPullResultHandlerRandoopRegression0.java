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
    public void test001() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test001");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta3 = null;
        org.apache.syncope.common.lib.to.OrgUnit orgUnit4 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome5 = defaultRealmPullResultHandler0.doHandle(syncDelta3, orgUnit4);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.identityconnectors.framework.common.objects.SyncDelta.getDeltaType()\" because \"delta\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test002() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test002");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta3 = null;
        org.apache.syncope.common.lib.to.OrgUnit orgUnit4 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome5 = defaultRealmPullResultHandler0.provision(syncDelta3, orgUnit4);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test003() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test003");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta1 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm2 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome4 = defaultRealmPullResultHandler0.deprovision(syncDelta1, realm2, true);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test004() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test004");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta1 = null;
        org.apache.syncope.common.lib.to.OrgUnit orgUnit2 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome3 = defaultRealmPullResultHandler0.doHandle(syncDelta1, orgUnit2);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.identityconnectors.framework.common.objects.SyncDelta.getDeltaType()\" because \"delta\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test005() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test005");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta3 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm4 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome6 = defaultRealmPullResultHandler0.update(syncDelta3, realm4, false);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test006() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test006");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta3 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm4 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome6 = defaultRealmPullResultHandler0.deprovision(syncDelta3, realm4, false);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test007() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test007");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta1 = null;
        org.apache.syncope.common.lib.to.OrgUnit orgUnit2 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome3 = defaultRealmPullResultHandler0.provision(syncDelta1, orgUnit2);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test008() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test008");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta5 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm6 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome8 = defaultRealmPullResultHandler0.update(syncDelta5, realm6, true);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test009() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test009");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta5 = null;
        org.apache.syncope.common.lib.to.OrgUnit orgUnit6 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome7 = defaultRealmPullResultHandler0.provision(syncDelta5, orgUnit6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test010() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test010");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta5 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm6 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome8 = defaultRealmPullResultHandler0.deprovision(syncDelta5, realm6, true);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test011() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test011");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta3 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm4 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome6 = defaultRealmPullResultHandler0.deprovision(syncDelta3, realm4, true);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test012() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test012");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta1 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm2 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome4 = defaultRealmPullResultHandler0.deprovision(syncDelta1, realm2, false);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test013() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test013");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta7 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm8 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome10 = defaultRealmPullResultHandler0.update(syncDelta7, realm8, false);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test014() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test014");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta5 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm6 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome8 = defaultRealmPullResultHandler0.update(syncDelta5, realm6, false);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test015() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test015");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta5 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm6 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome8 = defaultRealmPullResultHandler0.deprovision(syncDelta5, realm6, false);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test016() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test016");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta5 = null;
        org.apache.syncope.common.lib.to.OrgUnit orgUnit6 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome7 = defaultRealmPullResultHandler0.doHandle(syncDelta5, orgUnit6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.identityconnectors.framework.common.objects.SyncDelta.getDeltaType()\" because \"delta\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test017() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test017");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta9 = null;
        org.apache.syncope.common.lib.to.OrgUnit orgUnit10 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome11 = defaultRealmPullResultHandler0.provision(syncDelta9, orgUnit10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test018() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test018");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta9 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm10 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome12 = defaultRealmPullResultHandler0.deprovision(syncDelta9, realm10, true);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test019() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test019");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta9 = null;
        org.apache.syncope.common.lib.to.OrgUnit orgUnit10 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome11 = defaultRealmPullResultHandler0.doHandle(syncDelta9, orgUnit10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.identityconnectors.framework.common.objects.SyncDelta.getDeltaType()\" because \"delta\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test020() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test020");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta7 = null;
        org.apache.syncope.common.lib.to.OrgUnit orgUnit8 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome9 = defaultRealmPullResultHandler0.doHandle(syncDelta7, orgUnit8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.identityconnectors.framework.common.objects.SyncDelta.getDeltaType()\" because \"delta\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test021() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test021");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta1 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm2 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome4 = defaultRealmPullResultHandler0.update(syncDelta1, realm2, false);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test022() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test022");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta7 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm8 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome10 = defaultRealmPullResultHandler0.deprovision(syncDelta7, realm8, false);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test023() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test023");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta7 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm8 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome10 = defaultRealmPullResultHandler0.update(syncDelta7, realm8, true);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test024() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test024");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta13 = null;
        org.apache.syncope.common.lib.to.OrgUnit orgUnit14 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome15 = defaultRealmPullResultHandler0.provision(syncDelta13, orgUnit14);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test025() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test025");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta11 = null;
        org.apache.syncope.common.lib.to.OrgUnit orgUnit12 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome13 = defaultRealmPullResultHandler0.provision(syncDelta11, orgUnit12);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test026() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test026");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta11 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm12 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome14 = defaultRealmPullResultHandler0.update(syncDelta11, realm12, true);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test027() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test027");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta13 = null;
        org.apache.syncope.common.lib.to.OrgUnit orgUnit14 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome15 = defaultRealmPullResultHandler0.doHandle(syncDelta13, orgUnit14);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.identityconnectors.framework.common.objects.SyncDelta.getDeltaType()\" because \"delta\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test028() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test028");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta13 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm14 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome16 = defaultRealmPullResultHandler0.deprovision(syncDelta13, realm14, false);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test029() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test029");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta1 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm2 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome4 = defaultRealmPullResultHandler0.update(syncDelta1, realm2, true);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test030() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test030");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta9 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm10 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome12 = defaultRealmPullResultHandler0.deprovision(syncDelta9, realm10, false);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test031() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test031");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta13 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm14 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome16 = defaultRealmPullResultHandler0.deprovision(syncDelta13, realm14, true);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test032() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test032");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta11 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm12 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome14 = defaultRealmPullResultHandler0.deprovision(syncDelta11, realm12, true);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test033() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test033");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta11 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm12 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome14 = defaultRealmPullResultHandler0.deprovision(syncDelta11, realm12, false);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test034() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test034");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta13 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm14 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome16 = defaultRealmPullResultHandler0.update(syncDelta13, realm14, false);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test035() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test035");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta15 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm16 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome18 = defaultRealmPullResultHandler0.update(syncDelta15, realm16, false);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test036() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test036");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta15 = null;
        org.apache.syncope.common.lib.to.OrgUnit orgUnit16 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome17 = defaultRealmPullResultHandler0.doHandle(syncDelta15, orgUnit16);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.identityconnectors.framework.common.objects.SyncDelta.getDeltaType()\" because \"delta\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test037() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test037");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta15 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm16 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome18 = defaultRealmPullResultHandler0.update(syncDelta15, realm16, true);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test038() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test038");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta15 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm16 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome18 = defaultRealmPullResultHandler0.deprovision(syncDelta15, realm16, true);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test039() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test039");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta11 = null;
        org.apache.syncope.common.lib.to.OrgUnit orgUnit12 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome13 = defaultRealmPullResultHandler0.doHandle(syncDelta11, orgUnit12);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.identityconnectors.framework.common.objects.SyncDelta.getDeltaType()\" because \"delta\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test040() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test040");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta7 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm8 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome10 = defaultRealmPullResultHandler0.deprovision(syncDelta7, realm8, true);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test041() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test041");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta15 = null;
        org.apache.syncope.common.lib.to.OrgUnit orgUnit16 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome17 = defaultRealmPullResultHandler0.provision(syncDelta15, orgUnit16);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test042() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test042");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta7 = null;
        org.apache.syncope.common.lib.to.OrgUnit orgUnit8 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome9 = defaultRealmPullResultHandler0.provision(syncDelta7, orgUnit8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test043() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test043");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta9 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm10 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome12 = defaultRealmPullResultHandler0.update(syncDelta9, realm10, false);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test044() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test044");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta3 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm4 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome6 = defaultRealmPullResultHandler0.update(syncDelta3, realm4, true);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test045() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test045");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta17 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm18 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome20 = defaultRealmPullResultHandler0.deprovision(syncDelta17, realm18, true);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test046() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test046");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta17 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm18 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome20 = defaultRealmPullResultHandler0.deprovision(syncDelta17, realm18, false);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test047() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test047");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta15 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm16 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome18 = defaultRealmPullResultHandler0.deprovision(syncDelta15, realm16, false);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test048() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test048");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta17 = null;
        org.apache.syncope.common.lib.to.OrgUnit orgUnit18 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome19 = defaultRealmPullResultHandler0.doHandle(syncDelta17, orgUnit18);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.identityconnectors.framework.common.objects.SyncDelta.getDeltaType()\" because \"delta\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test049() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test049");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta9 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm10 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome12 = defaultRealmPullResultHandler0.update(syncDelta9, realm10, true);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test050() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test050");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta17 = null;
        org.apache.syncope.common.lib.to.OrgUnit orgUnit18 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome19 = defaultRealmPullResultHandler0.provision(syncDelta17, orgUnit18);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test051() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test051");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta17 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm18 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome20 = defaultRealmPullResultHandler0.update(syncDelta17, realm18, false);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test052() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test052");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta11 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm12 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome14 = defaultRealmPullResultHandler0.update(syncDelta11, realm12, false);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test053() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test053");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile17 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile17);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta19 = null;
        org.apache.syncope.common.lib.to.OrgUnit orgUnit20 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome21 = defaultRealmPullResultHandler0.provision(syncDelta19, orgUnit20);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test054() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test054");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile17 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile17);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta19 = null;
        org.apache.syncope.common.lib.to.OrgUnit orgUnit20 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome21 = defaultRealmPullResultHandler0.doHandle(syncDelta19, orgUnit20);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.identityconnectors.framework.common.objects.SyncDelta.getDeltaType()\" because \"delta\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test055() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test055");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile17 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile17);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile19 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile19);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta21 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm22 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome24 = defaultRealmPullResultHandler0.update(syncDelta21, realm22, true);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test056() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test056");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta13 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm14 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome16 = defaultRealmPullResultHandler0.update(syncDelta13, realm14, true);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test057() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test057");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile17 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile17);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile19 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile19);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta21 = null;
        org.apache.syncope.common.lib.to.OrgUnit orgUnit22 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome23 = defaultRealmPullResultHandler0.provision(syncDelta21, orgUnit22);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test058() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test058");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile17 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile17);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile19 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile19);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile21 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile21);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta23 = null;
        org.apache.syncope.common.lib.to.OrgUnit orgUnit24 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome25 = defaultRealmPullResultHandler0.provision(syncDelta23, orgUnit24);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test059() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test059");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta17 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm18 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome20 = defaultRealmPullResultHandler0.update(syncDelta17, realm18, true);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test060() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test060");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile17 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile17);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile19 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile19);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta21 = null;
        org.apache.syncope.common.lib.to.OrgUnit orgUnit22 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome23 = defaultRealmPullResultHandler0.doHandle(syncDelta21, orgUnit22);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.identityconnectors.framework.common.objects.SyncDelta.getDeltaType()\" because \"delta\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test061() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test061");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile17 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile17);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile19 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile19);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile21 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile21);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile23 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile23);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta25 = null;
        org.apache.syncope.common.lib.to.OrgUnit orgUnit26 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome27 = defaultRealmPullResultHandler0.doHandle(syncDelta25, orgUnit26);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.identityconnectors.framework.common.objects.SyncDelta.getDeltaType()\" because \"delta\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test062() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test062");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile17 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile17);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta19 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm20 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome22 = defaultRealmPullResultHandler0.deprovision(syncDelta19, realm20, true);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test063() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test063");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile17 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile17);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta19 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm20 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome22 = defaultRealmPullResultHandler0.update(syncDelta19, realm20, false);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test064() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test064");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile17 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile17);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile19 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile19);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile21 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile21);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta23 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm24 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome26 = defaultRealmPullResultHandler0.deprovision(syncDelta23, realm24, false);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test065() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test065");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile17 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile17);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile19 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile19);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile21 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile21);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile23 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile23);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta25 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm26 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome28 = defaultRealmPullResultHandler0.update(syncDelta25, realm26, true);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test066() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test066");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile17 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile17);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta19 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm20 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome22 = defaultRealmPullResultHandler0.deprovision(syncDelta19, realm20, false);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test067() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test067");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile17 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile17);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta19 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm20 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome22 = defaultRealmPullResultHandler0.update(syncDelta19, realm20, true);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test068() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test068");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile17 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile17);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile19 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile19);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile21 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile21);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta23 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm24 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome26 = defaultRealmPullResultHandler0.update(syncDelta23, realm24, true);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test069() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test069");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile17 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile17);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile19 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile19);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile21 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile21);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile23 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile23);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta25 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm26 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome28 = defaultRealmPullResultHandler0.deprovision(syncDelta25, realm26, true);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test070() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test070");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile17 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile17);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile19 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile19);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile21 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile21);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta23 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm24 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome26 = defaultRealmPullResultHandler0.deprovision(syncDelta23, realm24, true);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test071() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test071");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile17 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile17);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile19 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile19);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta21 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm22 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome24 = defaultRealmPullResultHandler0.deprovision(syncDelta21, realm22, true);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test072() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test072");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile17 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile17);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile19 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile19);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile21 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile21);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile23 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile23);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta25 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm26 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome28 = defaultRealmPullResultHandler0.deprovision(syncDelta25, realm26, false);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test073() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test073");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile17 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile17);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile19 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile19);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile21 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile21);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta23 = null;
        org.apache.syncope.common.lib.to.OrgUnit orgUnit24 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome25 = defaultRealmPullResultHandler0.doHandle(syncDelta23, orgUnit24);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.identityconnectors.framework.common.objects.SyncDelta.getDeltaType()\" because \"delta\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test074() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test074");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile17 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile17);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile19 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile19);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile21 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile21);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile23 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile23);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta25 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm26 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome28 = defaultRealmPullResultHandler0.update(syncDelta25, realm26, false);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test075() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test075");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile17 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile17);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile19 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile19);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile21 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile21);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile23 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile23);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile25 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile25);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta27 = null;
        org.apache.syncope.common.lib.to.OrgUnit orgUnit28 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome29 = defaultRealmPullResultHandler0.doHandle(syncDelta27, orgUnit28);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.identityconnectors.framework.common.objects.SyncDelta.getDeltaType()\" because \"delta\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test076() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test076");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile17 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile17);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile19 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile19);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile21 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile21);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile23 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile23);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile25 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile25);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta27 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm28 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome30 = defaultRealmPullResultHandler0.deprovision(syncDelta27, realm28, true);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test077() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test077");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile17 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile17);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile19 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile19);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta21 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm22 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome24 = defaultRealmPullResultHandler0.deprovision(syncDelta21, realm22, false);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test078() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test078");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile17 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile17);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile19 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile19);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile21 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile21);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile23 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile23);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile25 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile25);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta27 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm28 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome30 = defaultRealmPullResultHandler0.update(syncDelta27, realm28, false);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test079() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test079");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile17 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile17);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile19 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile19);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile21 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile21);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile23 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile23);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile25 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile25);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta27 = null;
        org.apache.syncope.common.lib.to.OrgUnit orgUnit28 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome29 = defaultRealmPullResultHandler0.provision(syncDelta27, orgUnit28);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test080() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test080");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile17 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile17);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile19 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile19);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile21 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile21);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta23 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm24 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome26 = defaultRealmPullResultHandler0.update(syncDelta23, realm24, false);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test081() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test081");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile17 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile17);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile19 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile19);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta21 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm22 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome24 = defaultRealmPullResultHandler0.update(syncDelta21, realm22, false);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test082() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test082");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile17 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile17);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile19 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile19);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile21 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile21);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile23 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile23);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile25 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile25);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta27 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm28 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome30 = defaultRealmPullResultHandler0.update(syncDelta27, realm28, true);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test083() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test083");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile17 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile17);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile19 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile19);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile21 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile21);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile23 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile23);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta25 = null;
        org.apache.syncope.common.lib.to.OrgUnit orgUnit26 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome27 = defaultRealmPullResultHandler0.provision(syncDelta25, orgUnit26);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test084() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test084");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile17 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile17);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile19 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile19);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile21 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile21);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile23 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile23);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile25 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile25);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile27 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile27);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta29 = null;
        org.apache.syncope.common.lib.to.OrgUnit orgUnit30 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome31 = defaultRealmPullResultHandler0.doHandle(syncDelta29, orgUnit30);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.identityconnectors.framework.common.objects.SyncDelta.getDeltaType()\" because \"delta\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test085() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test085");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile17 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile17);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile19 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile19);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile21 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile21);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile23 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile23);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile25 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile25);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile27 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile27);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile29 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile29);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta31 = null;
        org.apache.syncope.common.lib.to.OrgUnit orgUnit32 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome33 = defaultRealmPullResultHandler0.doHandle(syncDelta31, orgUnit32);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.identityconnectors.framework.common.objects.SyncDelta.getDeltaType()\" because \"delta\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test086() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test086");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile17 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile17);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile19 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile19);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile21 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile21);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile23 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile23);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile25 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile25);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta27 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm28 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome30 = defaultRealmPullResultHandler0.deprovision(syncDelta27, realm28, false);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test087() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test087");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile17 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile17);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile19 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile19);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile21 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile21);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile23 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile23);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile25 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile25);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile27 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile27);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile29 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile29);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta31 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm32 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome34 = defaultRealmPullResultHandler0.update(syncDelta31, realm32, true);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test088() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test088");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile17 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile17);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile19 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile19);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile21 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile21);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile23 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile23);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile25 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile25);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile27 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile27);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile29 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile29);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta31 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm32 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome34 = defaultRealmPullResultHandler0.update(syncDelta31, realm32, false);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test089() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test089");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile17 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile17);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile19 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile19);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile21 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile21);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile23 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile23);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile25 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile25);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile27 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile27);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta29 = null;
        org.apache.syncope.common.lib.to.OrgUnit orgUnit30 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome31 = defaultRealmPullResultHandler0.provision(syncDelta29, orgUnit30);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test090() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test090");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile17 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile17);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile19 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile19);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile21 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile21);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile23 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile23);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile25 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile25);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile27 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile27);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile29 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile29);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile31 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile31);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta33 = null;
        org.apache.syncope.common.lib.to.OrgUnit orgUnit34 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome35 = defaultRealmPullResultHandler0.provision(syncDelta33, orgUnit34);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test091() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test091");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile17 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile17);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile19 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile19);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile21 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile21);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile23 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile23);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile25 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile25);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile27 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile27);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile29 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile29);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta31 = null;
        org.apache.syncope.common.lib.to.OrgUnit orgUnit32 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome33 = defaultRealmPullResultHandler0.provision(syncDelta31, orgUnit32);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test092() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test092");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile17 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile17);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile19 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile19);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile21 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile21);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile23 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile23);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile25 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile25);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile27 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile27);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile29 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile29);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile31 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile31);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile33 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile33);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta35 = null;
        org.apache.syncope.common.lib.to.OrgUnit orgUnit36 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome37 = defaultRealmPullResultHandler0.provision(syncDelta35, orgUnit36);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test093() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test093");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile17 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile17);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile19 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile19);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile21 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile21);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile23 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile23);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile25 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile25);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile27 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile27);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile29 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile29);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile31 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile31);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta33 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm34 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome36 = defaultRealmPullResultHandler0.update(syncDelta33, realm34, true);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test094() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test094");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile17 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile17);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile19 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile19);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile21 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile21);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile23 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile23);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile25 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile25);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile27 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile27);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile29 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile29);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile31 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile31);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta33 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm34 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome36 = defaultRealmPullResultHandler0.update(syncDelta33, realm34, false);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test095() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test095");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile17 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile17);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile19 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile19);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile21 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile21);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile23 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile23);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile25 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile25);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile27 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile27);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile29 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile29);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile31 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile31);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile33 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile33);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta35 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm36 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome38 = defaultRealmPullResultHandler0.update(syncDelta35, realm36, false);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test096() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test096");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile17 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile17);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile19 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile19);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile21 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile21);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile23 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile23);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile25 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile25);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile27 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile27);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile29 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile29);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile31 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile31);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta33 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm34 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome36 = defaultRealmPullResultHandler0.deprovision(syncDelta33, realm34, false);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test097() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test097");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile17 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile17);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile19 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile19);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile21 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile21);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile23 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile23);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile25 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile25);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile27 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile27);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile29 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile29);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile31 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile31);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta33 = null;
        org.apache.syncope.common.lib.to.OrgUnit orgUnit34 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome35 = defaultRealmPullResultHandler0.doHandle(syncDelta33, orgUnit34);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.identityconnectors.framework.common.objects.SyncDelta.getDeltaType()\" because \"delta\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test098() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test098");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile17 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile17);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile19 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile19);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile21 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile21);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile23 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile23);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile25 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile25);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile27 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile27);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile29 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile29);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta31 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm32 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome34 = defaultRealmPullResultHandler0.deprovision(syncDelta31, realm32, true);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test099() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test099");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile17 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile17);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile19 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile19);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile21 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile21);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile23 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile23);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile25 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile25);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile27 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile27);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile29 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile29);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile31 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile31);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile33 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile33);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta35 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm36 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome38 = defaultRealmPullResultHandler0.deprovision(syncDelta35, realm36, false);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test100() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test100");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile17 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile17);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile19 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile19);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile21 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile21);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile23 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile23);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile25 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile25);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile27 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile27);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta29 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm30 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome32 = defaultRealmPullResultHandler0.deprovision(syncDelta29, realm30, true);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test101() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test101");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile17 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile17);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile19 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile19);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile21 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile21);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile23 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile23);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile25 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile25);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile27 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile27);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta29 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm30 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome32 = defaultRealmPullResultHandler0.deprovision(syncDelta29, realm30, false);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test102() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test102");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile17 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile17);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile19 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile19);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile21 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile21);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile23 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile23);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile25 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile25);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile27 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile27);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile29 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile29);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile31 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile31);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile33 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile33);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta35 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm36 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome38 = defaultRealmPullResultHandler0.deprovision(syncDelta35, realm36, true);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test103() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test103");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile17 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile17);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile19 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile19);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile21 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile21);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile23 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile23);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile25 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile25);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile27 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile27);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile29 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile29);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile31 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile31);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile33 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile33);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile35 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile35);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta37 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm38 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome40 = defaultRealmPullResultHandler0.deprovision(syncDelta37, realm38, false);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test104() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test104");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile17 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile17);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile19 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile19);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile21 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile21);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile23 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile23);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile25 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile25);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile27 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile27);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile29 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile29);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile31 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile31);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile33 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile33);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile35 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile35);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta37 = null;
        org.apache.syncope.common.lib.to.OrgUnit orgUnit38 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome39 = defaultRealmPullResultHandler0.doHandle(syncDelta37, orgUnit38);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.identityconnectors.framework.common.objects.SyncDelta.getDeltaType()\" because \"delta\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test105() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test105");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile17 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile17);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile19 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile19);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile21 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile21);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile23 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile23);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile25 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile25);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile27 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile27);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile29 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile29);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile31 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile31);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile33 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile33);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile35 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile35);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta37 = null;
        org.apache.syncope.common.lib.to.OrgUnit orgUnit38 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome39 = defaultRealmPullResultHandler0.provision(syncDelta37, orgUnit38);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test106() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test106");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile17 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile17);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile19 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile19);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile21 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile21);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile23 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile23);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile25 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile25);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile27 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile27);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile29 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile29);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile31 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile31);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile33 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile33);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile35 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile35);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta37 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm38 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome40 = defaultRealmPullResultHandler0.update(syncDelta37, realm38, false);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test107() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test107");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile17 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile17);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile19 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile19);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile21 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile21);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile23 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile23);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile25 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile25);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile27 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile27);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile29 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile29);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile31 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile31);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile33 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile33);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile35 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile35);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta37 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm38 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome40 = defaultRealmPullResultHandler0.deprovision(syncDelta37, realm38, true);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test108() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test108");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile17 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile17);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile19 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile19);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile21 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile21);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile23 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile23);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile25 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile25);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile27 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile27);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta29 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm30 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome32 = defaultRealmPullResultHandler0.update(syncDelta29, realm30, true);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test109() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test109");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile17 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile17);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile19 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile19);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile21 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile21);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile23 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile23);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile25 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile25);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile27 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile27);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile29 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile29);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile31 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile31);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile33 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile33);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile35 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile35);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile37 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile37);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile39 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile39);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta41 = null;
        org.apache.syncope.common.lib.to.OrgUnit orgUnit42 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome43 = defaultRealmPullResultHandler0.doHandle(syncDelta41, orgUnit42);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.identityconnectors.framework.common.objects.SyncDelta.getDeltaType()\" because \"delta\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test110() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test110");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile17 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile17);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile19 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile19);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile21 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile21);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile23 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile23);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile25 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile25);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile27 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile27);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile29 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile29);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile31 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile31);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile33 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile33);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile35 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile35);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile37 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile37);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile39 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile39);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta41 = null;
        org.apache.syncope.common.lib.to.OrgUnit orgUnit42 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome43 = defaultRealmPullResultHandler0.provision(syncDelta41, orgUnit42);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test111() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test111");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile17 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile17);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile19 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile19);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile21 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile21);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile23 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile23);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile25 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile25);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile27 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile27);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile29 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile29);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile31 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile31);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile33 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile33);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile35 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile35);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta37 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm38 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome40 = defaultRealmPullResultHandler0.update(syncDelta37, realm38, true);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test112() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test112");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile17 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile17);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile19 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile19);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile21 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile21);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile23 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile23);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile25 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile25);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile27 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile27);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile29 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile29);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile31 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile31);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile33 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile33);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile35 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile35);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile37 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile37);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile39 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile39);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile41 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile41);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta43 = null;
        org.apache.syncope.common.lib.to.OrgUnit orgUnit44 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome45 = defaultRealmPullResultHandler0.doHandle(syncDelta43, orgUnit44);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.identityconnectors.framework.common.objects.SyncDelta.getDeltaType()\" because \"delta\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test113() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test113");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile17 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile17);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile19 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile19);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile21 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile21);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile23 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile23);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile25 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile25);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile27 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile27);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile29 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile29);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile31 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile31);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile33 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile33);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile35 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile35);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile37 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile37);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta39 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm40 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome42 = defaultRealmPullResultHandler0.update(syncDelta39, realm40, false);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test114() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test114");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile17 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile17);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile19 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile19);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile21 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile21);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile23 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile23);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile25 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile25);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile27 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile27);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile29 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile29);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile31 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile31);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile33 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile33);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile35 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile35);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile37 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile37);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile39 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile39);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile41 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile41);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta43 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm44 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome46 = defaultRealmPullResultHandler0.deprovision(syncDelta43, realm44, true);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test115() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test115");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile17 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile17);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile19 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile19);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile21 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile21);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile23 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile23);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile25 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile25);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile27 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile27);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile29 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile29);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile31 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile31);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile33 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile33);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile35 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile35);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile37 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile37);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile39 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile39);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile41 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile41);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta43 = null;
        org.apache.syncope.common.lib.to.OrgUnit orgUnit44 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome45 = defaultRealmPullResultHandler0.provision(syncDelta43, orgUnit44);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test116() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test116");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile17 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile17);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile19 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile19);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile21 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile21);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile23 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile23);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile25 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile25);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile27 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile27);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile29 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile29);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta31 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm32 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome34 = defaultRealmPullResultHandler0.deprovision(syncDelta31, realm32, false);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test117() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test117");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile17 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile17);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile19 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile19);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile21 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile21);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile23 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile23);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile25 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile25);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile27 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile27);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile29 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile29);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile31 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile31);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile33 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile33);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile35 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile35);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile37 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile37);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile39 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile39);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile41 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile41);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta43 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm44 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome46 = defaultRealmPullResultHandler0.deprovision(syncDelta43, realm44, false);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test118() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test118");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile17 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile17);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile19 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile19);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile21 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile21);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile23 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile23);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile25 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile25);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile27 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile27);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile29 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile29);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile31 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile31);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta33 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm34 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome36 = defaultRealmPullResultHandler0.deprovision(syncDelta33, realm34, true);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test119() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test119");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile17 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile17);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile19 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile19);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile21 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile21);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile23 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile23);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile25 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile25);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile27 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile27);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile29 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile29);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile31 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile31);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile33 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile33);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile35 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile35);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile37 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile37);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta39 = null;
        org.apache.syncope.common.lib.to.OrgUnit orgUnit40 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome41 = defaultRealmPullResultHandler0.provision(syncDelta39, orgUnit40);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test120() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test120");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile17 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile17);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile19 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile19);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile21 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile21);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile23 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile23);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile25 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile25);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile27 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile27);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile29 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile29);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile31 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile31);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile33 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile33);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile35 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile35);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile37 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile37);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile39 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile39);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile41 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile41);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta43 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm44 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome46 = defaultRealmPullResultHandler0.update(syncDelta43, realm44, true);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test121() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test121");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile17 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile17);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile19 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile19);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile21 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile21);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile23 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile23);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile25 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile25);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile27 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile27);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile29 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile29);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile31 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile31);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile33 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile33);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile35 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile35);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile37 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile37);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile39 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile39);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile41 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile41);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile43 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile43);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta45 = null;
        org.apache.syncope.common.lib.to.OrgUnit orgUnit46 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome47 = defaultRealmPullResultHandler0.provision(syncDelta45, orgUnit46);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test122() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test122");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile17 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile17);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile19 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile19);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile21 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile21);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile23 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile23);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile25 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile25);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile27 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile27);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile29 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile29);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile31 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile31);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile33 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile33);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile35 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile35);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile37 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile37);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile39 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile39);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile41 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile41);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile43 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile43);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta45 = null;
        org.apache.syncope.common.lib.to.OrgUnit orgUnit46 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome47 = defaultRealmPullResultHandler0.doHandle(syncDelta45, orgUnit46);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.identityconnectors.framework.common.objects.SyncDelta.getDeltaType()\" because \"delta\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test123() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test123");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile17 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile17);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile19 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile19);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile21 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile21);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile23 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile23);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile25 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile25);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile27 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile27);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile29 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile29);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile31 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile31);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile33 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile33);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta35 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm36 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome38 = defaultRealmPullResultHandler0.update(syncDelta35, realm36, true);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test124() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultRealmPullResultHandlerRandoopRegression0.test124");
        org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler defaultRealmPullResultHandler0 = new org.apache.syncope.core.provisioning.java.pushpull.DefaultRealmPullResultHandler();
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile1 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile1);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile3 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile3);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile5 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile5);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile7 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile7);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile9 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile9);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile11 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile11);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile13 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile13);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile15 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile15);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile17 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile17);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile19 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile19);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile21 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile21);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile23 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile23);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile25 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile25);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile27 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile27);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile29 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile29);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile31 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile31);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile33 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile33);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile35 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile35);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile37 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile37);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile39 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile39);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile41 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile41);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile43 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile43);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile45 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile45);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile47 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile47);
        org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile<org.apache.syncope.core.persistence.api.entity.task.PullTask, org.apache.syncope.core.provisioning.api.pushpull.InboundActions> pullTaskProvisioningProfile49 = null;
        defaultRealmPullResultHandler0.setProfile(pullTaskProvisioningProfile49);
        org.identityconnectors.framework.common.objects.SyncDelta syncDelta51 = null;
        org.apache.syncope.core.persistence.api.entity.Realm realm52 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.syncope.common.lib.types.OpEvent.Outcome outcome54 = defaultRealmPullResultHandler0.deprovision(syncDelta51, realm52, true);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.provisioning.api.pushpull.ProvisioningProfile.getTask()\" because \"this.profile\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }
}

