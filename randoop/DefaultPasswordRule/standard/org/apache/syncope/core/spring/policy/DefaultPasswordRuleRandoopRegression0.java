package org.apache.syncope.core.spring.policy;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class DefaultPasswordRuleRandoopRegression0 {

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
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test01");
        java.lang.Object obj0 = new java.lang.Object();
        java.lang.Class<?> wildcardClass1 = obj0.getClass();
        org.junit.Assert.assertNotNull(wildcardClass1);
    }

    @Test
    public void test02() throws Throwable {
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
    public void test03() throws Throwable {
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
    public void test04() throws Throwable {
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
    public void test05() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test05");
        org.apache.syncope.core.spring.policy.DefaultPasswordRule defaultPasswordRule0 = new org.apache.syncope.core.spring.policy.DefaultPasswordRule();
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf1 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRule0.setConf((org.apache.syncope.common.lib.policy.PasswordRuleConf) defaultPasswordRuleConf1);
        boolean boolean3 = defaultPasswordRuleConf1.isNotPermittedCaseSensitive();
        defaultPasswordRuleConf1.setNotPermittedBackwards(true);
        java.lang.String str6 = defaultPasswordRuleConf1.getName();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf" + "'", str6, "org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf");
    }

    @Test
    public void test06() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test06");
        org.apache.syncope.core.spring.policy.DefaultPasswordRule defaultPasswordRule0 = new org.apache.syncope.core.spring.policy.DefaultPasswordRule();
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf1 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRule0.setConf((org.apache.syncope.common.lib.policy.PasswordRuleConf) defaultPasswordRuleConf1);
        boolean boolean3 = defaultPasswordRuleConf1.isNotPermittedCaseSensitive();
        int int4 = defaultPasswordRuleConf1.getRepeatSame();
        defaultPasswordRuleConf1.setUsernameAllowed(false);
        defaultPasswordRuleConf1.setMaxLength(100);
        boolean boolean9 = defaultPasswordRuleConf1.isNotPermittedCaseSensitive();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test07() throws Throwable {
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
    public void test08() throws Throwable {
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
    public void test09() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test09");
        org.apache.syncope.core.spring.policy.DefaultPasswordRule defaultPasswordRule0 = new org.apache.syncope.core.spring.policy.DefaultPasswordRule();
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf1 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRule0.setConf((org.apache.syncope.common.lib.policy.PasswordRuleConf) defaultPasswordRuleConf1);
        defaultPasswordRuleConf1.setNotPermittedBackwards(false);
        boolean boolean5 = defaultPasswordRuleConf1.isNotPermittedBackwards();
        defaultPasswordRuleConf1.setMinLength(100);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test10() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test10");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf0 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRuleConf0.setNotPermittedCaseSensitive(false);
        defaultPasswordRuleConf0.setUsernameAllowed(true);
        defaultPasswordRuleConf0.setNotPermittedAsSubstrings(true);
    }

    @Test
    public void test11() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test11");
        org.apache.syncope.core.spring.policy.DefaultPasswordRule defaultPasswordRule0 = new org.apache.syncope.core.spring.policy.DefaultPasswordRule();
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf1 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRule0.setConf((org.apache.syncope.common.lib.policy.PasswordRuleConf) defaultPasswordRuleConf1);
        defaultPasswordRuleConf1.setNotPermittedBackwards(false);
        java.util.List<java.lang.Character> charList5 = defaultPasswordRuleConf1.getSpecialChars();
        java.lang.Class<?> wildcardClass6 = charList5.getClass();
        org.junit.Assert.assertNotNull(charList5);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test12() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test12");
        org.apache.syncope.core.spring.policy.DefaultPasswordRule defaultPasswordRule0 = new org.apache.syncope.core.spring.policy.DefaultPasswordRule();
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf1 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRule0.setConf((org.apache.syncope.common.lib.policy.PasswordRuleConf) defaultPasswordRuleConf1);
        java.util.List<java.lang.String> strList3 = defaultPasswordRuleConf1.getWordsNotPermitted();
        defaultPasswordRuleConf1.setSpecial(100);
        int int6 = defaultPasswordRuleConf1.getLowercase();
        org.junit.Assert.assertNotNull(strList3);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test13() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test13");
        org.apache.syncope.core.spring.policy.DefaultPasswordRule defaultPasswordRule0 = new org.apache.syncope.core.spring.policy.DefaultPasswordRule();
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf1 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRule0.setConf((org.apache.syncope.common.lib.policy.PasswordRuleConf) defaultPasswordRuleConf1);
        boolean boolean3 = defaultPasswordRuleConf1.isNotPermittedCaseSensitive();
        int int4 = defaultPasswordRuleConf1.getRepeatSame();
        defaultPasswordRuleConf1.setUsernameAllowed(false);
        defaultPasswordRuleConf1.setMaxLength(100);
        java.lang.String str9 = defaultPasswordRuleConf1.getName();
        defaultPasswordRuleConf1.setRepeatSame((int) 'a');
        int int12 = defaultPasswordRuleConf1.getRepeatSame();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf" + "'", str9, "org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf");
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 97 + "'", int12 == 97);
    }

    @Test
    public void test14() throws Throwable {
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
    public void test15() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test15");
        org.apache.syncope.core.spring.policy.DefaultPasswordRule defaultPasswordRule0 = new org.apache.syncope.core.spring.policy.DefaultPasswordRule();
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf1 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRule0.setConf((org.apache.syncope.common.lib.policy.PasswordRuleConf) defaultPasswordRuleConf1);
        java.util.List<java.lang.String> strList3 = defaultPasswordRuleConf1.getWordsNotPermitted();
        defaultPasswordRuleConf1.setSpecial(100);
        int int6 = defaultPasswordRuleConf1.getSpecial();
        org.junit.Assert.assertNotNull(strList3);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 100 + "'", int6 == 100);
    }

    @Test
    public void test16() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test16");
        org.apache.syncope.core.spring.policy.DefaultPasswordRule defaultPasswordRule0 = new org.apache.syncope.core.spring.policy.DefaultPasswordRule();
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf1 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRule0.setConf((org.apache.syncope.common.lib.policy.PasswordRuleConf) defaultPasswordRuleConf1);
        boolean boolean3 = defaultPasswordRuleConf1.isNotPermittedCaseSensitive();
        int int4 = defaultPasswordRuleConf1.getRepeatSame();
        defaultPasswordRuleConf1.setUsernameAllowed(false);
        defaultPasswordRuleConf1.setMaxLength(100);
        java.lang.String str9 = defaultPasswordRuleConf1.getName();
        defaultPasswordRuleConf1.setRepeatSame((int) 'a');
        java.lang.Class<?> wildcardClass12 = defaultPasswordRuleConf1.getClass();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf" + "'", str9, "org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf");
        org.junit.Assert.assertNotNull(wildcardClass12);
    }

    @Test
    public void test17() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test17");
        org.apache.syncope.core.spring.policy.DefaultPasswordRule defaultPasswordRule0 = new org.apache.syncope.core.spring.policy.DefaultPasswordRule();
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf1 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRule0.setConf((org.apache.syncope.common.lib.policy.PasswordRuleConf) defaultPasswordRuleConf1);
        boolean boolean3 = defaultPasswordRuleConf1.isNotPermittedCaseSensitive();
        int int4 = defaultPasswordRuleConf1.getRepeatSame();
        defaultPasswordRuleConf1.setUsernameAllowed(false);
        int int7 = defaultPasswordRuleConf1.getDigit();
        boolean boolean8 = defaultPasswordRuleConf1.isUsernameAllowed();
        int int9 = defaultPasswordRuleConf1.getRepeatSame();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test18() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test18");
        org.apache.syncope.core.spring.policy.DefaultPasswordRule defaultPasswordRule0 = new org.apache.syncope.core.spring.policy.DefaultPasswordRule();
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf1 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRule0.setConf((org.apache.syncope.common.lib.policy.PasswordRuleConf) defaultPasswordRuleConf1);
        boolean boolean3 = defaultPasswordRuleConf1.isNotPermittedCaseSensitive();
        int int4 = defaultPasswordRuleConf1.getRepeatSame();
        defaultPasswordRuleConf1.setUsernameAllowed(false);
        int int7 = defaultPasswordRuleConf1.getDigit();
        java.util.List<java.lang.Character> charList8 = defaultPasswordRuleConf1.getSpecialChars();
        java.lang.Class<?> wildcardClass9 = charList8.getClass();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(charList8);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test19() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test19");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf0 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRuleConf0.setUsernameAllowed(true);
        int int3 = defaultPasswordRuleConf0.getUppercase();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test20() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test20");
        org.apache.syncope.core.spring.policy.DefaultPasswordRule defaultPasswordRule0 = new org.apache.syncope.core.spring.policy.DefaultPasswordRule();
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf1 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRule0.setConf((org.apache.syncope.common.lib.policy.PasswordRuleConf) defaultPasswordRuleConf1);
        java.util.List<java.lang.String> strList3 = defaultPasswordRuleConf1.getWordsNotPermitted();
        defaultPasswordRuleConf1.setSpecial(100);
        defaultPasswordRuleConf1.setNotPermittedAsSubstrings(false);
        org.junit.Assert.assertNotNull(strList3);
    }

    @Test
    public void test21() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test21");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf0 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        int int1 = defaultPasswordRuleConf0.getRepeatSame();
        defaultPasswordRuleConf0.setMaxLength((int) ' ');
        java.util.List<java.lang.String> strList4 = defaultPasswordRuleConf0.getWordsNotPermitted();
        defaultPasswordRuleConf0.setName("hi!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(strList4);
    }

    @Test
    public void test22() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test22");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf0 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRuleConf0.setNotPermittedCaseSensitive(false);
        java.util.List<java.lang.Character> charList3 = defaultPasswordRuleConf0.getSpecialChars();
        org.junit.Assert.assertNotNull(charList3);
    }

    @Test
    public void test23() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test23");
        org.apache.syncope.core.spring.policy.DefaultPasswordRule defaultPasswordRule0 = new org.apache.syncope.core.spring.policy.DefaultPasswordRule();
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf1 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRule0.setConf((org.apache.syncope.common.lib.policy.PasswordRuleConf) defaultPasswordRuleConf1);
        boolean boolean3 = defaultPasswordRuleConf1.isNotPermittedCaseSensitive();
        int int4 = defaultPasswordRuleConf1.getRepeatSame();
        java.lang.Class<?> wildcardClass5 = defaultPasswordRuleConf1.getClass();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test24() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test24");
        org.apache.syncope.core.spring.policy.DefaultPasswordRule defaultPasswordRule0 = new org.apache.syncope.core.spring.policy.DefaultPasswordRule();
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf1 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRule0.setConf((org.apache.syncope.common.lib.policy.PasswordRuleConf) defaultPasswordRuleConf1);
        boolean boolean3 = defaultPasswordRuleConf1.isNotPermittedCaseSensitive();
        int int4 = defaultPasswordRuleConf1.getRepeatSame();
        defaultPasswordRuleConf1.setUsernameAllowed(false);
        defaultPasswordRuleConf1.setMaxLength(100);
        java.lang.String str9 = defaultPasswordRuleConf1.getName();
        defaultPasswordRuleConf1.setAlphabetical(0);
        defaultPasswordRuleConf1.setLowercase((int) (short) 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf" + "'", str9, "org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf");
    }

    @Test
    public void test25() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test25");
        org.apache.syncope.core.spring.policy.DefaultPasswordRule defaultPasswordRule0 = new org.apache.syncope.core.spring.policy.DefaultPasswordRule();
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf1 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRule0.setConf((org.apache.syncope.common.lib.policy.PasswordRuleConf) defaultPasswordRuleConf1);
        boolean boolean3 = defaultPasswordRuleConf1.isNotPermittedCaseSensitive();
        int int4 = defaultPasswordRuleConf1.getRepeatSame();
        defaultPasswordRuleConf1.setDigit((int) (short) 0);
        int int7 = defaultPasswordRuleConf1.getAlphabetical();
        java.util.List<java.lang.String> strList8 = defaultPasswordRuleConf1.getSchemasNotPermitted();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(strList8);
    }

    @Test
    public void test26() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test26");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf0 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRuleConf0.setUppercase((int) (byte) 1);
        int int3 = defaultPasswordRuleConf0.getLowercase();
        int int4 = defaultPasswordRuleConf0.getMaxLength();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
    }

    @Test
    public void test27() throws Throwable {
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
    public void test28() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test28");
        org.apache.syncope.core.spring.policy.DefaultPasswordRule defaultPasswordRule0 = new org.apache.syncope.core.spring.policy.DefaultPasswordRule();
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf1 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRule0.setConf((org.apache.syncope.common.lib.policy.PasswordRuleConf) defaultPasswordRuleConf1);
        boolean boolean3 = defaultPasswordRuleConf1.isNotPermittedCaseSensitive();
        int int4 = defaultPasswordRuleConf1.getRepeatSame();
        defaultPasswordRuleConf1.setUsernameAllowed(false);
        int int7 = defaultPasswordRuleConf1.getDigit();
        java.util.List<java.lang.Character> charList8 = defaultPasswordRuleConf1.getSpecialChars();
        defaultPasswordRuleConf1.setName("");
        defaultPasswordRuleConf1.setNotPermittedBackwards(true);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(charList8);
    }

    @Test
    public void test29() throws Throwable {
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
    public void test30() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test30");
        org.apache.syncope.core.spring.policy.DefaultPasswordRule defaultPasswordRule0 = new org.apache.syncope.core.spring.policy.DefaultPasswordRule();
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf1 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRule0.setConf((org.apache.syncope.common.lib.policy.PasswordRuleConf) defaultPasswordRuleConf1);
        boolean boolean3 = defaultPasswordRuleConf1.isNotPermittedCaseSensitive();
        int int4 = defaultPasswordRuleConf1.getRepeatSame();
        defaultPasswordRuleConf1.setUsernameAllowed(false);
        int int7 = defaultPasswordRuleConf1.getDigit();
        java.util.List<java.lang.Character> charList8 = defaultPasswordRuleConf1.getSpecialChars();
        defaultPasswordRuleConf1.setName("");
        defaultPasswordRuleConf1.setDigit((int) (short) 0);
        int int13 = defaultPasswordRuleConf1.getLowercase();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(charList8);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
    }

    @Test
    public void test31() throws Throwable {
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
    public void test32() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test32");
        org.apache.syncope.core.spring.policy.DefaultPasswordRule defaultPasswordRule0 = new org.apache.syncope.core.spring.policy.DefaultPasswordRule();
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf1 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRule0.setConf((org.apache.syncope.common.lib.policy.PasswordRuleConf) defaultPasswordRuleConf1);
        boolean boolean3 = defaultPasswordRuleConf1.isNotPermittedCaseSensitive();
        int int4 = defaultPasswordRuleConf1.getRepeatSame();
        defaultPasswordRuleConf1.setUsernameAllowed(false);
        defaultPasswordRuleConf1.setUsernameAllowed(true);
        defaultPasswordRuleConf1.setMaxLength((int) (short) 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
    }

    @Test
    public void test33() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test33");
        org.apache.syncope.core.spring.policy.DefaultPasswordRule defaultPasswordRule0 = new org.apache.syncope.core.spring.policy.DefaultPasswordRule();
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf1 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRule0.setConf((org.apache.syncope.common.lib.policy.PasswordRuleConf) defaultPasswordRuleConf1);
        boolean boolean3 = defaultPasswordRuleConf1.isNotPermittedCaseSensitive();
        int int4 = defaultPasswordRuleConf1.getRepeatSame();
        defaultPasswordRuleConf1.setDigit((int) ' ');
        defaultPasswordRuleConf1.setRepeatSame((int) (byte) 0);
        defaultPasswordRuleConf1.setNotPermittedCaseSensitive(true);
        defaultPasswordRuleConf1.setNotPermittedAsSubstrings(false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
    }

    @Test
    public void test34() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test34");
        org.apache.syncope.core.spring.policy.DefaultPasswordRule defaultPasswordRule0 = new org.apache.syncope.core.spring.policy.DefaultPasswordRule();
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf1 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRule0.setConf((org.apache.syncope.common.lib.policy.PasswordRuleConf) defaultPasswordRuleConf1);
        java.util.List<java.lang.String> strList3 = defaultPasswordRuleConf1.getWordsNotPermitted();
        defaultPasswordRuleConf1.setSpecial(100);
        int int6 = defaultPasswordRuleConf1.getUppercase();
        java.util.List<java.lang.Character> charList7 = defaultPasswordRuleConf1.getSpecialChars();
        java.lang.Class<?> wildcardClass8 = charList7.getClass();
        org.junit.Assert.assertNotNull(strList3);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(charList7);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test35() throws Throwable {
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
    public void test36() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test36");
        org.apache.syncope.core.spring.policy.DefaultPasswordRule defaultPasswordRule0 = new org.apache.syncope.core.spring.policy.DefaultPasswordRule();
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf1 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRule0.setConf((org.apache.syncope.common.lib.policy.PasswordRuleConf) defaultPasswordRuleConf1);
        boolean boolean3 = defaultPasswordRuleConf1.isNotPermittedCaseSensitive();
        int int4 = defaultPasswordRuleConf1.getRepeatSame();
        defaultPasswordRuleConf1.setUsernameAllowed(false);
        int int7 = defaultPasswordRuleConf1.getDigit();
        java.util.List<java.lang.Character> charList8 = defaultPasswordRuleConf1.getSpecialChars();
        boolean boolean9 = defaultPasswordRuleConf1.isNotPermittedAsSubstrings();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(charList8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test37() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test37");
        org.apache.syncope.core.spring.policy.DefaultPasswordRule defaultPasswordRule0 = new org.apache.syncope.core.spring.policy.DefaultPasswordRule();
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf1 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRule0.setConf((org.apache.syncope.common.lib.policy.PasswordRuleConf) defaultPasswordRuleConf1);
        boolean boolean3 = defaultPasswordRuleConf1.isNotPermittedCaseSensitive();
        defaultPasswordRuleConf1.setNotPermittedBackwards(true);
        int int6 = defaultPasswordRuleConf1.getLowercase();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test38() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test38");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf0 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        int int1 = defaultPasswordRuleConf0.getRepeatSame();
        defaultPasswordRuleConf0.setMaxLength((int) ' ');
        defaultPasswordRuleConf0.setNotPermittedAsSubstrings(true);
        boolean boolean6 = defaultPasswordRuleConf0.isNotPermittedCaseSensitive();
        defaultPasswordRuleConf0.setUppercase((int) 'a');
        java.util.List<java.lang.Character> charList9 = defaultPasswordRuleConf0.getIllegalChars();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(charList9);
    }

    @Test
    public void test39() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test39");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf0 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRuleConf0.setUsernameAllowed(true);
        java.util.List<java.lang.Character> charList3 = defaultPasswordRuleConf0.getSpecialChars();
        java.util.List<java.lang.Character> charList4 = defaultPasswordRuleConf0.getSpecialChars();
        defaultPasswordRuleConf0.setSpecial((int) (short) 100);
        java.util.List<java.lang.String> strList7 = defaultPasswordRuleConf0.getWordsNotPermitted();
        org.junit.Assert.assertNotNull(charList3);
        org.junit.Assert.assertNotNull(charList4);
        org.junit.Assert.assertNotNull(strList7);
    }

    @Test
    public void test40() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test40");
        org.apache.syncope.core.spring.policy.DefaultPasswordRule defaultPasswordRule0 = new org.apache.syncope.core.spring.policy.DefaultPasswordRule();
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf1 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRule0.setConf((org.apache.syncope.common.lib.policy.PasswordRuleConf) defaultPasswordRuleConf1);
        java.util.List<java.lang.String> strList3 = defaultPasswordRuleConf1.getWordsNotPermitted();
        defaultPasswordRuleConf1.setSpecial(100);
        java.lang.Class<?> wildcardClass6 = defaultPasswordRuleConf1.getClass();
        org.junit.Assert.assertNotNull(strList3);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test41() throws Throwable {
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
    public void test42() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test42");
        org.apache.syncope.core.spring.policy.DefaultPasswordRule defaultPasswordRule0 = new org.apache.syncope.core.spring.policy.DefaultPasswordRule();
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf1 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRule0.setConf((org.apache.syncope.common.lib.policy.PasswordRuleConf) defaultPasswordRuleConf1);
        boolean boolean3 = defaultPasswordRuleConf1.isNotPermittedCaseSensitive();
        int int4 = defaultPasswordRuleConf1.getRepeatSame();
        defaultPasswordRuleConf1.setUsernameAllowed(false);
        defaultPasswordRuleConf1.setMaxLength(100);
        java.lang.String str9 = defaultPasswordRuleConf1.getName();
        int int10 = defaultPasswordRuleConf1.getMinLength();
        int int11 = defaultPasswordRuleConf1.getLowercase();
        java.util.List<java.lang.String> strList12 = defaultPasswordRuleConf1.getWordsNotPermitted();
        defaultPasswordRuleConf1.setMinLength((int) (short) -1);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf" + "'", str9, "org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf");
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertNotNull(strList12);
    }

    @Test
    public void test43() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test43");
        org.apache.syncope.core.spring.policy.DefaultPasswordRule defaultPasswordRule0 = new org.apache.syncope.core.spring.policy.DefaultPasswordRule();
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf1 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRule0.setConf((org.apache.syncope.common.lib.policy.PasswordRuleConf) defaultPasswordRuleConf1);
        boolean boolean3 = defaultPasswordRuleConf1.isNotPermittedCaseSensitive();
        int int4 = defaultPasswordRuleConf1.getRepeatSame();
        defaultPasswordRuleConf1.setUsernameAllowed(false);
        defaultPasswordRuleConf1.setUsernameAllowed(true);
        defaultPasswordRuleConf1.setUppercase((int) 'a');
        int int11 = defaultPasswordRuleConf1.getSpecial();
        defaultPasswordRuleConf1.setDigit(1);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
    }

    @Test
    public void test44() throws Throwable {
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
    public void test45() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test45");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf0 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRuleConf0.setUsernameAllowed(true);
        boolean boolean3 = defaultPasswordRuleConf0.isUsernameAllowed();
        int int4 = defaultPasswordRuleConf0.getRepeatSame();
        defaultPasswordRuleConf0.setLowercase(97);
        int int7 = defaultPasswordRuleConf0.getMinLength();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test46() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test46");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf0 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRuleConf0.setNotPermittedCaseSensitive(false);
        int int3 = defaultPasswordRuleConf0.getSpecial();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test47() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test47");
        org.apache.syncope.core.spring.policy.DefaultPasswordRule defaultPasswordRule0 = new org.apache.syncope.core.spring.policy.DefaultPasswordRule();
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf1 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRule0.setConf((org.apache.syncope.common.lib.policy.PasswordRuleConf) defaultPasswordRuleConf1);
        boolean boolean3 = defaultPasswordRuleConf1.isNotPermittedCaseSensitive();
        int int4 = defaultPasswordRuleConf1.getDigit();
        java.lang.String str5 = defaultPasswordRuleConf1.getName();
        java.util.List<java.lang.Character> charList6 = defaultPasswordRuleConf1.getSpecialChars();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf" + "'", str5, "org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf");
        org.junit.Assert.assertNotNull(charList6);
    }

    @Test
    public void test48() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test48");
        org.apache.syncope.core.spring.policy.DefaultPasswordRule defaultPasswordRule0 = new org.apache.syncope.core.spring.policy.DefaultPasswordRule();
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf1 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRule0.setConf((org.apache.syncope.common.lib.policy.PasswordRuleConf) defaultPasswordRuleConf1);
        boolean boolean3 = defaultPasswordRuleConf1.isNotPermittedCaseSensitive();
        int int4 = defaultPasswordRuleConf1.getRepeatSame();
        defaultPasswordRuleConf1.setDigit((int) (short) 0);
        int int7 = defaultPasswordRuleConf1.getSpecial();
        int int8 = defaultPasswordRuleConf1.getRepeatSame();
        int int9 = defaultPasswordRuleConf1.getDigit();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test49() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test49");
        org.apache.syncope.core.spring.policy.DefaultPasswordRule defaultPasswordRule0 = new org.apache.syncope.core.spring.policy.DefaultPasswordRule();
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf1 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRule0.setConf((org.apache.syncope.common.lib.policy.PasswordRuleConf) defaultPasswordRuleConf1);
        boolean boolean3 = defaultPasswordRuleConf1.isNotPermittedCaseSensitive();
        int int4 = defaultPasswordRuleConf1.getRepeatSame();
        defaultPasswordRuleConf1.setDigit((int) (short) 0);
        int int7 = defaultPasswordRuleConf1.getAlphabetical();
        defaultPasswordRuleConf1.setNotPermittedAsSubstrings(false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test50() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test50");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf0 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRuleConf0.setUsernameAllowed(true);
        boolean boolean3 = defaultPasswordRuleConf0.isUsernameAllowed();
        int int4 = defaultPasswordRuleConf0.getAlphabetical();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
    }

    @Test
    public void test51() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test51");
        org.apache.syncope.core.spring.policy.DefaultPasswordRule defaultPasswordRule0 = new org.apache.syncope.core.spring.policy.DefaultPasswordRule();
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf1 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRule0.setConf((org.apache.syncope.common.lib.policy.PasswordRuleConf) defaultPasswordRuleConf1);
        boolean boolean3 = defaultPasswordRuleConf1.isNotPermittedCaseSensitive();
        int int4 = defaultPasswordRuleConf1.getRepeatSame();
        defaultPasswordRuleConf1.setMaxLength((int) '4');
        defaultPasswordRuleConf1.setNotPermittedBackwards(true);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
    }

    @Test
    public void test52() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test52");
        org.apache.syncope.core.spring.policy.DefaultPasswordRule defaultPasswordRule0 = new org.apache.syncope.core.spring.policy.DefaultPasswordRule();
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf1 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRule0.setConf((org.apache.syncope.common.lib.policy.PasswordRuleConf) defaultPasswordRuleConf1);
        boolean boolean3 = defaultPasswordRuleConf1.isNotPermittedCaseSensitive();
        int int4 = defaultPasswordRuleConf1.getRepeatSame();
        defaultPasswordRuleConf1.setUsernameAllowed(false);
        defaultPasswordRuleConf1.setMaxLength(100);
        java.lang.String str9 = defaultPasswordRuleConf1.getName();
        defaultPasswordRuleConf1.setRepeatSame((int) 'a');
        java.util.List<java.lang.String> strList12 = defaultPasswordRuleConf1.getWordsNotPermitted();
        java.util.List<java.lang.Character> charList13 = defaultPasswordRuleConf1.getIllegalChars();
        int int14 = defaultPasswordRuleConf1.getRepeatSame();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf" + "'", str9, "org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf");
        org.junit.Assert.assertNotNull(strList12);
        org.junit.Assert.assertNotNull(charList13);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 97 + "'", int14 == 97);
    }

    @Test
    public void test53() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test53");
        org.apache.syncope.core.spring.policy.DefaultPasswordRule defaultPasswordRule0 = new org.apache.syncope.core.spring.policy.DefaultPasswordRule();
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf1 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRule0.setConf((org.apache.syncope.common.lib.policy.PasswordRuleConf) defaultPasswordRuleConf1);
        boolean boolean3 = defaultPasswordRuleConf1.isNotPermittedCaseSensitive();
        int int4 = defaultPasswordRuleConf1.getRepeatSame();
        defaultPasswordRuleConf1.setMaxLength((int) '4');
        int int7 = defaultPasswordRuleConf1.getRepeatSame();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test54() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test54");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf0 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRuleConf0.setUsernameAllowed(true);
        java.util.List<java.lang.Character> charList3 = defaultPasswordRuleConf0.getSpecialChars();
        java.util.List<java.lang.Character> charList4 = defaultPasswordRuleConf0.getSpecialChars();
        defaultPasswordRuleConf0.setSpecial((int) (short) 100);
        boolean boolean7 = defaultPasswordRuleConf0.isNotPermittedCaseSensitive();
        org.junit.Assert.assertNotNull(charList3);
        org.junit.Assert.assertNotNull(charList4);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test55() throws Throwable {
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
    public void test56() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test56");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf0 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        int int1 = defaultPasswordRuleConf0.getRepeatSame();
        defaultPasswordRuleConf0.setSpecial(100);
        int int4 = defaultPasswordRuleConf0.getMinLength();
        java.util.List<java.lang.String> strList5 = defaultPasswordRuleConf0.getWordsNotPermitted();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(strList5);
    }

    @Test
    public void test57() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test57");
        org.apache.syncope.core.spring.policy.DefaultPasswordRule defaultPasswordRule0 = new org.apache.syncope.core.spring.policy.DefaultPasswordRule();
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf1 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRule0.setConf((org.apache.syncope.common.lib.policy.PasswordRuleConf) defaultPasswordRuleConf1);
        boolean boolean3 = defaultPasswordRuleConf1.isNotPermittedCaseSensitive();
        int int4 = defaultPasswordRuleConf1.getRepeatSame();
        defaultPasswordRuleConf1.setUsernameAllowed(false);
        int int7 = defaultPasswordRuleConf1.getDigit();
        java.util.List<java.lang.Character> charList8 = defaultPasswordRuleConf1.getSpecialChars();
        defaultPasswordRuleConf1.setName("");
        boolean boolean11 = defaultPasswordRuleConf1.isNotPermittedCaseSensitive();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(charList8);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test58() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test58");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf0 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        int int1 = defaultPasswordRuleConf0.getRepeatSame();
        defaultPasswordRuleConf0.setMaxLength((int) ' ');
        java.util.List<java.lang.String> strList4 = defaultPasswordRuleConf0.getWordsNotPermitted();
        defaultPasswordRuleConf0.setNotPermittedAsSubstrings(true);
        java.util.List<java.lang.String> strList7 = defaultPasswordRuleConf0.getWordsNotPermitted();
        defaultPasswordRuleConf0.setMinLength((int) '4');
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(strList4);
        org.junit.Assert.assertNotNull(strList7);
    }

    @Test
    public void test59() throws Throwable {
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
    public void test60() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test60");
        org.apache.syncope.core.spring.policy.DefaultPasswordRule defaultPasswordRule0 = new org.apache.syncope.core.spring.policy.DefaultPasswordRule();
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf1 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRule0.setConf((org.apache.syncope.common.lib.policy.PasswordRuleConf) defaultPasswordRuleConf1);
        boolean boolean3 = defaultPasswordRuleConf1.isNotPermittedCaseSensitive();
        int int4 = defaultPasswordRuleConf1.getRepeatSame();
        defaultPasswordRuleConf1.setUsernameAllowed(false);
        int int7 = defaultPasswordRuleConf1.getDigit();
        boolean boolean8 = defaultPasswordRuleConf1.isUsernameAllowed();
        java.util.List<java.lang.String> strList9 = defaultPasswordRuleConf1.getSchemasNotPermitted();
        int int10 = defaultPasswordRuleConf1.getMinLength();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(strList9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test61() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test61");
        org.apache.syncope.core.spring.policy.DefaultPasswordRule defaultPasswordRule0 = new org.apache.syncope.core.spring.policy.DefaultPasswordRule();
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf1 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRule0.setConf((org.apache.syncope.common.lib.policy.PasswordRuleConf) defaultPasswordRuleConf1);
        boolean boolean3 = defaultPasswordRuleConf1.isNotPermittedCaseSensitive();
        int int4 = defaultPasswordRuleConf1.getRepeatSame();
        defaultPasswordRuleConf1.setDigit((int) ' ');
        java.lang.String str7 = defaultPasswordRuleConf1.getName();
        defaultPasswordRuleConf1.setAlphabetical((int) (byte) -1);
        int int10 = defaultPasswordRuleConf1.getMaxLength();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf" + "'", str7, "org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf");
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test62() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test62");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf0 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRuleConf0.setNotPermittedCaseSensitive(false);
        defaultPasswordRuleConf0.setSpecial(0);
        defaultPasswordRuleConf0.setName("org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf");
        int int7 = defaultPasswordRuleConf0.getMinLength();
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test63() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test63");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf0 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRuleConf0.setUsernameAllowed(true);
        boolean boolean3 = defaultPasswordRuleConf0.isUsernameAllowed();
        defaultPasswordRuleConf0.setNotPermittedAsSubstrings(false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
    }

    @Test
    public void test64() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test64");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf0 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRuleConf0.setUsernameAllowed(true);
        java.util.List<java.lang.Character> charList3 = defaultPasswordRuleConf0.getSpecialChars();
        defaultPasswordRuleConf0.setMinLength((int) (short) -1);
        org.junit.Assert.assertNotNull(charList3);
    }

    @Test
    public void test65() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test65");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf0 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRuleConf0.setNotPermittedCaseSensitive(false);
        defaultPasswordRuleConf0.setSpecial(0);
        defaultPasswordRuleConf0.setName("org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf");
        defaultPasswordRuleConf0.setAlphabetical((int) (byte) 1);
    }

    @Test
    public void test66() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test66");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf0 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRuleConf0.setUsernameAllowed(true);
        boolean boolean3 = defaultPasswordRuleConf0.isUsernameAllowed();
        int int4 = defaultPasswordRuleConf0.getRepeatSame();
        defaultPasswordRuleConf0.setNotPermittedCaseSensitive(true);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
    }

    @Test
    public void test67() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test67");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf0 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRuleConf0.setNotPermittedCaseSensitive(false);
        int int3 = defaultPasswordRuleConf0.getLowercase();
        java.util.List<java.lang.Character> charList4 = defaultPasswordRuleConf0.getIllegalChars();
        java.lang.Class<?> wildcardClass5 = charList4.getClass();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(charList4);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test68() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test68");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf0 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRuleConf0.setNotPermittedCaseSensitive(false);
        defaultPasswordRuleConf0.setUsernameAllowed(true);
        int int5 = defaultPasswordRuleConf0.getMinLength();
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test69() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test69");
        org.apache.syncope.core.spring.policy.DefaultPasswordRule defaultPasswordRule0 = new org.apache.syncope.core.spring.policy.DefaultPasswordRule();
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf1 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRule0.setConf((org.apache.syncope.common.lib.policy.PasswordRuleConf) defaultPasswordRuleConf1);
        boolean boolean3 = defaultPasswordRuleConf1.isNotPermittedCaseSensitive();
        int int4 = defaultPasswordRuleConf1.getRepeatSame();
        defaultPasswordRuleConf1.setUsernameAllowed(false);
        defaultPasswordRuleConf1.setMaxLength(100);
        java.lang.Class<?> wildcardClass9 = defaultPasswordRuleConf1.getClass();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test70() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test70");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf0 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRuleConf0.setNotPermittedCaseSensitive(false);
        defaultPasswordRuleConf0.setUsernameAllowed(false);
        defaultPasswordRuleConf0.setAlphabetical((int) 'a');
        boolean boolean7 = defaultPasswordRuleConf0.isNotPermittedCaseSensitive();
        boolean boolean8 = defaultPasswordRuleConf0.isNotPermittedBackwards();
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }
}

