package org.apache.syncope.core.spring.policy;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class DefaultPasswordRuleRNDTest {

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
    public void standardTest02() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test02");
        org.apache.syncope.core.spring.policy.DefaultPasswordRule defaultPasswordRule0 = new org.apache.syncope.core.spring.policy.DefaultPasswordRule();
        org.apache.syncope.core.persistence.api.entity.user.User user1 = null;
        // The following exception was thrown during execution in test generation
        try {
            defaultPasswordRule0.enforce(user1, "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf.getSchemasNotPermitted()\" because \"this.conf\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void standardTest03() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test03");
        org.apache.syncope.core.spring.policy.DefaultPasswordRule defaultPasswordRule0 = new org.apache.syncope.core.spring.policy.DefaultPasswordRule();
        org.apache.syncope.core.persistence.api.entity.user.LinkedAccount linkedAccount1 = null;
        // The following exception was thrown during execution in test generation
        try {
            defaultPasswordRule0.enforce(linkedAccount1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.persistence.api.entity.user.LinkedAccount.getPassword()\" because \"account\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void standardTest04() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test04");
        org.apache.syncope.core.spring.policy.DefaultPasswordRule defaultPasswordRule0 = new org.apache.syncope.core.spring.policy.DefaultPasswordRule();
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf1 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRule0.setConf((org.apache.syncope.common.lib.policy.PasswordRuleConf) defaultPasswordRuleConf1);
        org.apache.syncope.core.persistence.api.entity.user.LinkedAccount linkedAccount3 = null;
        // The following exception was thrown during execution in test generation
        try {
            defaultPasswordRule0.enforce(linkedAccount3);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.persistence.api.entity.user.LinkedAccount.getPassword()\" because \"account\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void standardTest07() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test07");
        org.apache.syncope.core.spring.policy.DefaultPasswordRule defaultPasswordRule0 = new org.apache.syncope.core.spring.policy.DefaultPasswordRule();
        java.util.Collection<java.lang.String> strCollection3 = null;
        // The following exception was thrown during execution in test generation
        try {
            defaultPasswordRule0.enforce("org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf", "", strCollection3);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf.getMinLength()\" because \"conf\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void standardTest08() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test08");
        org.apache.syncope.core.spring.policy.DefaultPasswordRule defaultPasswordRule0 = new org.apache.syncope.core.spring.policy.DefaultPasswordRule();
        org.apache.syncope.core.persistence.api.entity.user.User user1 = null;
        // The following exception was thrown during execution in test generation
        try {
            defaultPasswordRule0.enforce(user1, "org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf");
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf.getSchemasNotPermitted()\" because \"this.conf\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void standardTest14() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test14");
        org.apache.syncope.core.spring.policy.DefaultPasswordRule defaultPasswordRule0 = new org.apache.syncope.core.spring.policy.DefaultPasswordRule();
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf1 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRule0.setConf((org.apache.syncope.common.lib.policy.PasswordRuleConf) defaultPasswordRuleConf1);
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf5 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        int int6 = defaultPasswordRuleConf5.getRepeatSame();
        defaultPasswordRuleConf5.setMaxLength((int) ' ');
        java.util.List<java.lang.String> strList9 = defaultPasswordRuleConf5.getWordsNotPermitted();
        defaultPasswordRule0.enforce("", "", (java.util.Collection<java.lang.String>) strList9);
        defaultPasswordRule0.enforce("hi!", "");
        defaultPasswordRule0.enforce("org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf", "");
        org.apache.syncope.core.persistence.api.entity.user.LinkedAccount linkedAccount17 = null;
        // The following exception was thrown during execution in test generation
        try {
            defaultPasswordRule0.enforce(linkedAccount17);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.persistence.api.entity.user.LinkedAccount.getPassword()\" because \"account\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(strList9);
    }

    @Test
    public void standardTest27() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test27");
        org.apache.syncope.core.spring.policy.DefaultPasswordRule defaultPasswordRule0 = new org.apache.syncope.core.spring.policy.DefaultPasswordRule();
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf1 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRule0.setConf((org.apache.syncope.common.lib.policy.PasswordRuleConf) defaultPasswordRuleConf1);
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf5 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        int int6 = defaultPasswordRuleConf5.getRepeatSame();
        defaultPasswordRuleConf5.setMaxLength((int) ' ');
        java.util.List<java.lang.String> strList9 = defaultPasswordRuleConf5.getWordsNotPermitted();
        defaultPasswordRule0.enforce("", "", (java.util.Collection<java.lang.String>) strList9);
        defaultPasswordRule0.enforce("hi!", "");
        java.lang.String[] strArray18 = new java.lang.String[] { "hi!", "" };
        java.util.ArrayList<java.lang.String> strList19 = new java.util.ArrayList<java.lang.String>();
        boolean boolean20 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList19, strArray18);
        // The following exception was thrown during execution in test generation
        try {
            defaultPasswordRule0.enforce("", "hi!", (java.util.Collection<java.lang.String>) strList19);
            org.junit.Assert.fail("Expected exception of type org.apache.syncope.core.spring.policy.PasswordPolicyException; message: Password contains the dictionary word 'hi!'.");
        } catch (org.apache.syncope.core.spring.policy.PasswordPolicyException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(strList9);
        org.junit.Assert.assertNotNull(strArray18);
        org.junit.Assert.assertArrayEquals(strArray18, new java.lang.String[] { "hi!", "" });
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
    }

    @Test
    public void standardTest29() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test29");
        org.apache.syncope.core.spring.policy.DefaultPasswordRule defaultPasswordRule0 = new org.apache.syncope.core.spring.policy.DefaultPasswordRule();
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf1 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRule0.setConf((org.apache.syncope.common.lib.policy.PasswordRuleConf) defaultPasswordRuleConf1);
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf5 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        int int6 = defaultPasswordRuleConf5.getRepeatSame();
        defaultPasswordRuleConf5.setMaxLength((int) ' ');
        java.util.List<java.lang.String> strList9 = defaultPasswordRuleConf5.getWordsNotPermitted();
        defaultPasswordRule0.enforce("", "", (java.util.Collection<java.lang.String>) strList9);
        defaultPasswordRule0.enforce("hi!", "");
        defaultPasswordRule0.enforce("hi!", "");
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(strList9);
    }

    @Test
    public void standardTest31() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test31");
        org.apache.syncope.core.spring.policy.DefaultPasswordRule defaultPasswordRule0 = new org.apache.syncope.core.spring.policy.DefaultPasswordRule();
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf1 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRule0.setConf((org.apache.syncope.common.lib.policy.PasswordRuleConf) defaultPasswordRuleConf1);
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf5 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        int int6 = defaultPasswordRuleConf5.getRepeatSame();
        defaultPasswordRuleConf5.setMaxLength((int) ' ');
        java.util.List<java.lang.String> strList9 = defaultPasswordRuleConf5.getWordsNotPermitted();
        defaultPasswordRule0.enforce("", "", (java.util.Collection<java.lang.String>) strList9);
        defaultPasswordRule0.enforce("hi!", "");
        defaultPasswordRule0.enforce("org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf", "");
        java.lang.String[] strArray20 = new java.lang.String[] { "" };
        java.util.ArrayList<java.lang.String> strList21 = new java.util.ArrayList<java.lang.String>();
        boolean boolean22 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList21, strArray20);
        defaultPasswordRule0.enforce("hi!", "org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf", (java.util.Collection<java.lang.String>) strList21);
        org.apache.syncope.core.spring.policy.DefaultPasswordRule defaultPasswordRule26 = new org.apache.syncope.core.spring.policy.DefaultPasswordRule();
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf27 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRule26.setConf((org.apache.syncope.common.lib.policy.PasswordRuleConf) defaultPasswordRuleConf27);
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf31 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        int int32 = defaultPasswordRuleConf31.getRepeatSame();
        defaultPasswordRuleConf31.setMaxLength((int) ' ');
        java.util.List<java.lang.String> strList35 = defaultPasswordRuleConf31.getWordsNotPermitted();
        defaultPasswordRule26.enforce("", "", (java.util.Collection<java.lang.String>) strList35);
        defaultPasswordRule26.enforce("hi!", "");
        defaultPasswordRule26.enforce("org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf", "");
        java.lang.String[] strArray46 = new java.lang.String[] { "" };
        java.util.ArrayList<java.lang.String> strList47 = new java.util.ArrayList<java.lang.String>();
        boolean boolean48 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList47, strArray46);
        defaultPasswordRule26.enforce("hi!", "org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf", (java.util.Collection<java.lang.String>) strList47);
        // The following exception was thrown during execution in test generation
        try {
            defaultPasswordRule0.enforce("", "", (java.util.Collection<java.lang.String>) strList47);
            org.junit.Assert.fail("Expected exception of type org.apache.syncope.core.spring.policy.PasswordPolicyException; message: Password contains the dictionary word ''.");
        } catch (org.apache.syncope.core.spring.policy.PasswordPolicyException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(strList9);
        org.junit.Assert.assertNotNull(strArray20);
        org.junit.Assert.assertArrayEquals(strArray20, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertTrue("'" + int32 + "' != '" + 0 + "'", int32 == 0);
        org.junit.Assert.assertNotNull(strList35);
        org.junit.Assert.assertNotNull(strArray46);
        org.junit.Assert.assertArrayEquals(strArray46, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + true + "'", boolean48 == true);
    }

    @Test
    public void standardTest35() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test35");
        org.apache.syncope.core.spring.policy.DefaultPasswordRule defaultPasswordRule0 = new org.apache.syncope.core.spring.policy.DefaultPasswordRule();
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf1 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRule0.setConf((org.apache.syncope.common.lib.policy.PasswordRuleConf) defaultPasswordRuleConf1);
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf5 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        int int6 = defaultPasswordRuleConf5.getRepeatSame();
        defaultPasswordRuleConf5.setMaxLength((int) ' ');
        java.util.List<java.lang.String> strList9 = defaultPasswordRuleConf5.getWordsNotPermitted();
        defaultPasswordRule0.enforce("", "", (java.util.Collection<java.lang.String>) strList9);
        defaultPasswordRule0.enforce("hi!", "");
        defaultPasswordRule0.enforce("org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf", "");
        java.lang.String[] strArray20 = new java.lang.String[] { "" };
        java.util.ArrayList<java.lang.String> strList21 = new java.util.ArrayList<java.lang.String>();
        boolean boolean22 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList21, strArray20);
        defaultPasswordRule0.enforce("hi!", "org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf", (java.util.Collection<java.lang.String>) strList21);
        org.apache.syncope.core.persistence.api.entity.user.User user24 = null;
        // The following exception was thrown during execution in test generation
        try {
            defaultPasswordRule0.enforce(user24, "");
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.persistence.api.entity.user.User.getUsername()\" because \"user\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(strList9);
        org.junit.Assert.assertNotNull(strArray20);
        org.junit.Assert.assertArrayEquals(strArray20, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
    }

    @Test
    public void standardTest41() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test41");
        org.apache.syncope.core.spring.policy.DefaultPasswordRule defaultPasswordRule0 = new org.apache.syncope.core.spring.policy.DefaultPasswordRule();
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf1 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRule0.setConf((org.apache.syncope.common.lib.policy.PasswordRuleConf) defaultPasswordRuleConf1);
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf5 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        int int6 = defaultPasswordRuleConf5.getRepeatSame();
        defaultPasswordRuleConf5.setMaxLength((int) ' ');
        java.util.List<java.lang.String> strList9 = defaultPasswordRuleConf5.getWordsNotPermitted();
        defaultPasswordRule0.enforce("", "", (java.util.Collection<java.lang.String>) strList9);
        defaultPasswordRule0.enforce("hi!", "");
        defaultPasswordRule0.enforce("org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf", "");
        org.apache.syncope.core.spring.policy.DefaultPasswordRule defaultPasswordRule19 = new org.apache.syncope.core.spring.policy.DefaultPasswordRule();
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf20 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRule19.setConf((org.apache.syncope.common.lib.policy.PasswordRuleConf) defaultPasswordRuleConf20);
        java.util.List<java.lang.String> strList22 = defaultPasswordRuleConf20.getWordsNotPermitted();
        defaultPasswordRule0.enforce("", "", (java.util.Collection<java.lang.String>) strList22);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(strList9);
        org.junit.Assert.assertNotNull(strList22);
    }

    @Test
    public void standardTest44() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test44");
        org.apache.syncope.core.spring.policy.DefaultPasswordRule defaultPasswordRule0 = new org.apache.syncope.core.spring.policy.DefaultPasswordRule();
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf1 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRule0.setConf((org.apache.syncope.common.lib.policy.PasswordRuleConf) defaultPasswordRuleConf1);
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf5 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        int int6 = defaultPasswordRuleConf5.getRepeatSame();
        defaultPasswordRuleConf5.setMaxLength((int) ' ');
        java.util.List<java.lang.String> strList9 = defaultPasswordRuleConf5.getWordsNotPermitted();
        defaultPasswordRule0.enforce("", "", (java.util.Collection<java.lang.String>) strList9);
        defaultPasswordRule0.enforce("hi!", "");
        org.apache.syncope.core.persistence.api.entity.user.LinkedAccount linkedAccount14 = null;
        // The following exception was thrown during execution in test generation
        try {
            defaultPasswordRule0.enforce(linkedAccount14);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.persistence.api.entity.user.LinkedAccount.getPassword()\" because \"account\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(strList9);
    }

    @Test
    public void standardTest55() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test55");
        org.apache.syncope.core.spring.policy.DefaultPasswordRule defaultPasswordRule0 = new org.apache.syncope.core.spring.policy.DefaultPasswordRule();
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf1 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRule0.setConf((org.apache.syncope.common.lib.policy.PasswordRuleConf) defaultPasswordRuleConf1);
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf5 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        int int6 = defaultPasswordRuleConf5.getRepeatSame();
        defaultPasswordRuleConf5.setMaxLength((int) ' ');
        java.util.List<java.lang.String> strList9 = defaultPasswordRuleConf5.getWordsNotPermitted();
        defaultPasswordRule0.enforce("", "", (java.util.Collection<java.lang.String>) strList9);
        defaultPasswordRule0.enforce("hi!", "");
        defaultPasswordRule0.enforce("org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf", "");
        java.lang.String[] strArray20 = new java.lang.String[] { "" };
        java.util.ArrayList<java.lang.String> strList21 = new java.util.ArrayList<java.lang.String>();
        boolean boolean22 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList21, strArray20);
        defaultPasswordRule0.enforce("hi!", "org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf", (java.util.Collection<java.lang.String>) strList21);
        defaultPasswordRule0.enforce("", "org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf27 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRuleConf27.setNotPermittedCaseSensitive(false);
        defaultPasswordRule0.setConf((org.apache.syncope.common.lib.policy.PasswordRuleConf) defaultPasswordRuleConf27);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(strList9);
        org.junit.Assert.assertNotNull(strArray20);
        org.junit.Assert.assertArrayEquals(strArray20, new java.lang.String[] { "" });
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
    }

    @Test
    public void standardTest59() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test59");
        org.apache.syncope.core.spring.policy.DefaultPasswordRule defaultPasswordRule0 = new org.apache.syncope.core.spring.policy.DefaultPasswordRule();
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf1 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRule0.setConf((org.apache.syncope.common.lib.policy.PasswordRuleConf) defaultPasswordRuleConf1);
        java.lang.String[] strArray8 = new java.lang.String[] { "", "hi!", "hi!" };
        java.util.ArrayList<java.lang.String> strList9 = new java.util.ArrayList<java.lang.String>();
        boolean boolean10 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList9, strArray8);
        defaultPasswordRule0.enforce("hi!", "org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf", (java.util.Collection<java.lang.String>) strList9);
        org.junit.Assert.assertNotNull(strArray8);
        org.junit.Assert.assertArrayEquals(strArray8, new java.lang.String[] { "", "hi!", "hi!" });
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void helperTest21() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test21");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf1 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        int int2 = defaultPasswordRuleConf1.getMaxLength();
        org.apache.syncope.core.spring.policy.DefaultPasswordRule defaultPasswordRule3 = org.apache.syncope.core.spring.policy.DefaultPasswordRuleRandoopHelper.rule(true, defaultPasswordRuleConf1);
        org.apache.syncope.core.persistence.api.entity.user.User user4 = null;
        // The following exception was thrown during execution in test generation
        try {
            defaultPasswordRule3.enforce(user4, "");
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.persistence.api.entity.user.User.getUsername()\" because \"user\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertNotNull(defaultPasswordRule3);
    }

    @Test
    public void helperTest27() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test27");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf1 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        int int2 = defaultPasswordRuleConf1.getMaxLength();
        org.apache.syncope.core.spring.policy.DefaultPasswordRule defaultPasswordRule3 = org.apache.syncope.core.spring.policy.DefaultPasswordRuleRandoopHelper.rule(true, defaultPasswordRuleConf1);
        defaultPasswordRule3.enforce("", "S-MD5");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf9 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRuleConf9.setSpecial((-1));
        java.lang.String str12 = defaultPasswordRuleConf9.getName();
        java.util.List<java.lang.String> strList13 = defaultPasswordRuleConf9.getWordsNotPermitted();
        defaultPasswordRule3.enforce("hi!", "org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf", (java.util.Collection<java.lang.String>) strList13);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertNotNull(defaultPasswordRule3);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf" + "'", str12, "org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf");
        org.junit.Assert.assertNotNull(strList13);
    }

    @Test
    public void helperTest28() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test28");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf1 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        org.apache.syncope.core.spring.policy.DefaultPasswordRule defaultPasswordRule2 = org.apache.syncope.core.spring.policy.DefaultPasswordRuleRandoopHelper.rule(false, defaultPasswordRuleConf1);
        org.apache.syncope.common.lib.types.CipherAlgorithm cipherAlgorithm5 = org.apache.syncope.common.lib.types.CipherAlgorithm.SHA256;
        org.apache.syncope.core.persistence.api.entity.user.LinkedAccount linkedAccount7 = org.apache.syncope.core.spring.policy.DefaultPasswordRuleRandoopHelper.linkedAccount("hi!", "", cipherAlgorithm5, "");
        defaultPasswordRule2.enforce(linkedAccount7);
        org.junit.Assert.assertNotNull(defaultPasswordRule2);
        org.junit.Assert.assertTrue("'" + cipherAlgorithm5 + "' != '" + org.apache.syncope.common.lib.types.CipherAlgorithm.SHA256 + "'", cipherAlgorithm5.equals(org.apache.syncope.common.lib.types.CipherAlgorithm.SHA256));
        org.junit.Assert.assertNotNull(linkedAccount7);
    }

    @Test
    public void helperTest32() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test32");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf1 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        int int2 = defaultPasswordRuleConf1.getMaxLength();
        org.apache.syncope.core.spring.policy.DefaultPasswordRule defaultPasswordRule3 = org.apache.syncope.core.spring.policy.DefaultPasswordRuleRandoopHelper.rule(true, defaultPasswordRuleConf1);
        org.apache.syncope.core.persistence.api.entity.user.User user4 = null;
        // The following exception was thrown during execution in test generation
        try {
            defaultPasswordRule3.enforce(user4, "S-MD5");
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"org.apache.syncope.core.persistence.api.entity.user.User.getUsername()\" because \"user\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertNotNull(defaultPasswordRule3);
    }

    @Test
    public void helperTest40() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test40");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf1 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        int int2 = defaultPasswordRuleConf1.getSpecial();
        org.apache.syncope.core.spring.policy.DefaultPasswordRule defaultPasswordRule3 = org.apache.syncope.core.spring.policy.DefaultPasswordRuleRandoopHelper.rule(false, defaultPasswordRuleConf1);
        java.lang.String[] strArray11 = new java.lang.String[] { "", "S-MD5", "hi!", "S-MD5", "hi!" };
        java.util.ArrayList<java.lang.String> strList12 = new java.util.ArrayList<java.lang.String>();
        boolean boolean13 = java.util.Collections.addAll((java.util.Collection<java.lang.String>) strList12, strArray11);
        defaultPasswordRule3.enforce("S-MD5", "org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf", (java.util.Collection<java.lang.String>) strList12);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertNotNull(defaultPasswordRule3);
        org.junit.Assert.assertNotNull(strArray11);
        org.junit.Assert.assertArrayEquals(strArray11, new java.lang.String[] { "", "S-MD5", "hi!", "S-MD5", "hi!" });
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
    }

    @Test
    public void helperTest46() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test46");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf1 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        int int2 = defaultPasswordRuleConf1.getSpecial();
        org.apache.syncope.core.spring.policy.DefaultPasswordRule defaultPasswordRule3 = org.apache.syncope.core.spring.policy.DefaultPasswordRuleRandoopHelper.rule(false, defaultPasswordRuleConf1);
        org.apache.syncope.core.persistence.api.entity.user.User user6 = org.apache.syncope.core.spring.policy.DefaultPasswordRuleRandoopHelper.user("hi!", "hi!");
        // The following exception was thrown during execution in test generation
        try {
            defaultPasswordRule3.enforce(user6, "hi!");
            org.junit.Assert.fail("Expected exception of type org.apache.syncope.core.spring.policy.PasswordPolicyException; message: Password contains the user id 'hi!'.");
        } catch (org.apache.syncope.core.spring.policy.PasswordPolicyException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertNotNull(defaultPasswordRule3);
        org.junit.Assert.assertNotNull(user6);
    }

    @Test
    public void helperTest50() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test50");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf1 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        int int2 = defaultPasswordRuleConf1.getMaxLength();
        org.apache.syncope.core.spring.policy.DefaultPasswordRule defaultPasswordRule3 = org.apache.syncope.core.spring.policy.DefaultPasswordRuleRandoopHelper.rule(true, defaultPasswordRuleConf1);
        defaultPasswordRule3.enforce("", "S-MD5");
        org.apache.syncope.common.lib.types.CipherAlgorithm cipherAlgorithm9 = org.apache.syncope.common.lib.types.CipherAlgorithm.SHA256;
        org.apache.syncope.core.persistence.api.entity.user.LinkedAccount linkedAccount11 = org.apache.syncope.core.spring.policy.DefaultPasswordRuleRandoopHelper.linkedAccount("hi!", "", cipherAlgorithm9, "");
        defaultPasswordRule3.enforce(linkedAccount11);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertNotNull(defaultPasswordRule3);
        org.junit.Assert.assertTrue("'" + cipherAlgorithm9 + "' != '" + org.apache.syncope.common.lib.types.CipherAlgorithm.SHA256 + "'", cipherAlgorithm9.equals(org.apache.syncope.common.lib.types.CipherAlgorithm.SHA256));
        org.junit.Assert.assertNotNull(linkedAccount11);
    }

    @Test
    public void helperTest54() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test54");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf1 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        int int2 = defaultPasswordRuleConf1.getSpecial();
        org.apache.syncope.core.spring.policy.DefaultPasswordRule defaultPasswordRule3 = org.apache.syncope.core.spring.policy.DefaultPasswordRuleRandoopHelper.rule(false, defaultPasswordRuleConf1);
        org.apache.syncope.common.lib.types.CipherAlgorithm cipherAlgorithm6 = null;
        org.apache.syncope.core.persistence.api.entity.user.LinkedAccount linkedAccount8 = org.apache.syncope.core.spring.policy.DefaultPasswordRuleRandoopHelper.linkedAccount("S-MD5", "", cipherAlgorithm6, "");
        defaultPasswordRule3.enforce(linkedAccount8);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertNotNull(defaultPasswordRule3);
        org.junit.Assert.assertNotNull(linkedAccount8);
    }

    @Test
    public void helperTest63() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test63");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf1 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        org.apache.syncope.core.spring.policy.DefaultPasswordRule defaultPasswordRule2 = org.apache.syncope.core.spring.policy.DefaultPasswordRuleRandoopHelper.rule(false, defaultPasswordRuleConf1);
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf5 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRuleConf5.setLowercase((int) (short) -1);
        defaultPasswordRuleConf5.setLowercase(0);
        java.util.List<java.lang.String> strList10 = defaultPasswordRuleConf5.getSchemasNotPermitted();
        defaultPasswordRule2.enforce("SHA-1", "org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf", (java.util.Collection<java.lang.String>) strList10);
        org.junit.Assert.assertNotNull(defaultPasswordRule2);
        org.junit.Assert.assertNotNull(strList10);
    }

    @Test
    public void helperTest67() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test67");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf1 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        int int2 = defaultPasswordRuleConf1.getMaxLength();
        org.apache.syncope.core.spring.policy.DefaultPasswordRule defaultPasswordRule3 = org.apache.syncope.core.spring.policy.DefaultPasswordRuleRandoopHelper.rule(true, defaultPasswordRuleConf1);
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf4 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        java.util.List<java.lang.String> strList5 = defaultPasswordRuleConf4.getWordsNotPermitted();
        defaultPasswordRule3.setConf((org.apache.syncope.common.lib.policy.PasswordRuleConf) defaultPasswordRuleConf4);
        org.apache.syncope.common.lib.types.CipherAlgorithm cipherAlgorithm9 = org.apache.syncope.common.lib.types.CipherAlgorithm.SHA256;
        org.apache.syncope.core.persistence.api.entity.user.LinkedAccount linkedAccount11 = org.apache.syncope.core.spring.policy.DefaultPasswordRuleRandoopHelper.linkedAccount("hi!", "", cipherAlgorithm9, "");
        defaultPasswordRule3.enforce(linkedAccount11);
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf15 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        java.util.List<java.lang.String> strList16 = defaultPasswordRuleConf15.getWordsNotPermitted();
        boolean boolean17 = defaultPasswordRuleConf15.isNotPermittedCaseSensitive();
        defaultPasswordRuleConf15.setUppercase(0);
        boolean boolean20 = defaultPasswordRuleConf15.isNotPermittedBackwards();
        java.util.List<java.lang.String> strList21 = defaultPasswordRuleConf15.getSchemasNotPermitted();
        defaultPasswordRule3.enforce("S-MD5", "SHA-1", (java.util.Collection<java.lang.String>) strList21);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertNotNull(defaultPasswordRule3);
        org.junit.Assert.assertNotNull(strList5);
        org.junit.Assert.assertTrue("'" + cipherAlgorithm9 + "' != '" + org.apache.syncope.common.lib.types.CipherAlgorithm.SHA256 + "'", cipherAlgorithm9.equals(org.apache.syncope.common.lib.types.CipherAlgorithm.SHA256));
        org.junit.Assert.assertNotNull(linkedAccount11);
        org.junit.Assert.assertNotNull(strList16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertNotNull(strList21);
    }

    @Test
    public void helperTest71() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test71");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf1 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        int int2 = defaultPasswordRuleConf1.getSpecial();
        org.apache.syncope.core.spring.policy.DefaultPasswordRule defaultPasswordRule3 = org.apache.syncope.core.spring.policy.DefaultPasswordRuleRandoopHelper.rule(false, defaultPasswordRuleConf1);
        defaultPasswordRule3.enforce("S-MD5", "SHA-1");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertNotNull(defaultPasswordRule3);
    }
}