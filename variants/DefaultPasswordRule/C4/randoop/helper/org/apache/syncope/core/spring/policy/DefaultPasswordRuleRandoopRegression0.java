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
        org.apache.syncope.common.lib.types.CipherAlgorithm cipherAlgorithm0 = org.apache.syncope.common.lib.types.CipherAlgorithm.SMD5;
        boolean boolean1 = cipherAlgorithm0.isSalted();
        org.junit.Assert.assertTrue("'" + cipherAlgorithm0 + "' != '" + org.apache.syncope.common.lib.types.CipherAlgorithm.SMD5 + "'", cipherAlgorithm0.equals(org.apache.syncope.common.lib.types.CipherAlgorithm.SMD5));
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test02() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test02");
        org.apache.syncope.common.lib.types.CipherAlgorithm cipherAlgorithm0 = org.apache.syncope.common.lib.types.CipherAlgorithm.MLKEM;
        org.junit.Assert.assertTrue("'" + cipherAlgorithm0 + "' != '" + org.apache.syncope.common.lib.types.CipherAlgorithm.MLKEM + "'", cipherAlgorithm0.equals(org.apache.syncope.common.lib.types.CipherAlgorithm.MLKEM));
    }

    @Test
    public void test03() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test03");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf0 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        java.util.List<java.lang.String> strList1 = defaultPasswordRuleConf0.getWordsNotPermitted();
        java.lang.Class<?> wildcardClass2 = defaultPasswordRuleConf0.getClass();
        org.junit.Assert.assertNotNull(strList1);
        org.junit.Assert.assertNotNull(wildcardClass2);
    }

    @Test
    public void test04() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test04");
        org.apache.syncope.common.lib.types.CipherAlgorithm cipherAlgorithm0 = org.apache.syncope.common.lib.types.CipherAlgorithm.SSHA256;
        org.junit.Assert.assertTrue("'" + cipherAlgorithm0 + "' != '" + org.apache.syncope.common.lib.types.CipherAlgorithm.SSHA256 + "'", cipherAlgorithm0.equals(org.apache.syncope.common.lib.types.CipherAlgorithm.SSHA256));
    }

    @Test
    public void test05() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test05");
        org.apache.syncope.common.lib.types.CipherAlgorithm cipherAlgorithm0 = org.apache.syncope.common.lib.types.CipherAlgorithm.SHA1;
        org.junit.Assert.assertTrue("'" + cipherAlgorithm0 + "' != '" + org.apache.syncope.common.lib.types.CipherAlgorithm.SHA1 + "'", cipherAlgorithm0.equals(org.apache.syncope.common.lib.types.CipherAlgorithm.SHA1));
    }

    @Test
    public void test06() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test06");
        org.apache.syncope.common.lib.types.CipherAlgorithm cipherAlgorithm0 = org.apache.syncope.common.lib.types.CipherAlgorithm.SSHA1;
        org.junit.Assert.assertTrue("'" + cipherAlgorithm0 + "' != '" + org.apache.syncope.common.lib.types.CipherAlgorithm.SSHA1 + "'", cipherAlgorithm0.equals(org.apache.syncope.common.lib.types.CipherAlgorithm.SSHA1));
    }

    @Test
    public void test07() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test07");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf0 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        java.util.List<java.lang.String> strList1 = defaultPasswordRuleConf0.getWordsNotPermitted();
        boolean boolean2 = defaultPasswordRuleConf0.isNotPermittedCaseSensitive();
        defaultPasswordRuleConf0.setUppercase(0);
        defaultPasswordRuleConf0.setDigit((int) (short) 0);
        org.junit.Assert.assertNotNull(strList1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test08() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test08");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf0 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        int int1 = defaultPasswordRuleConf0.getMaxLength();
        defaultPasswordRuleConf0.setRepeatSame(0);
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
    }

    @Test
    public void test09() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test09");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf0 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        int int1 = defaultPasswordRuleConf0.getMaxLength();
        defaultPasswordRuleConf0.setUppercase((int) (short) 10);
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
    }

    @Test
    public void test10() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test10");
        org.apache.syncope.common.lib.types.CipherAlgorithm cipherAlgorithm0 = org.apache.syncope.common.lib.types.CipherAlgorithm.SMD5;
        java.lang.String str1 = cipherAlgorithm0.getAlgorithm();
        boolean boolean2 = cipherAlgorithm0.isInvertible();
        org.junit.Assert.assertTrue("'" + cipherAlgorithm0 + "' != '" + org.apache.syncope.common.lib.types.CipherAlgorithm.SMD5 + "'", cipherAlgorithm0.equals(org.apache.syncope.common.lib.types.CipherAlgorithm.SMD5));
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "S-MD5" + "'", str1, "S-MD5");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test11() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test11");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf0 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        java.util.List<java.lang.String> strList1 = defaultPasswordRuleConf0.getWordsNotPermitted();
        boolean boolean2 = defaultPasswordRuleConf0.isNotPermittedCaseSensitive();
        defaultPasswordRuleConf0.setUppercase(0);
        boolean boolean5 = defaultPasswordRuleConf0.isNotPermittedBackwards();
        int int6 = defaultPasswordRuleConf0.getDigit();
        org.junit.Assert.assertNotNull(strList1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test12() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test12");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf0 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRuleConf0.setSpecial((-1));
        defaultPasswordRuleConf0.setMaxLength(100);
        int int5 = defaultPasswordRuleConf0.getUppercase();
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test13() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test13");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf0 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        java.util.List<java.lang.String> strList1 = defaultPasswordRuleConf0.getWordsNotPermitted();
        java.lang.Class<?> wildcardClass2 = strList1.getClass();
        org.junit.Assert.assertNotNull(strList1);
        org.junit.Assert.assertNotNull(wildcardClass2);
    }

    @Test
    public void test14() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test14");
        org.apache.syncope.common.lib.types.CipherAlgorithm cipherAlgorithm0 = org.apache.syncope.common.lib.types.CipherAlgorithm.BCRYPT;
        org.junit.Assert.assertTrue("'" + cipherAlgorithm0 + "' != '" + org.apache.syncope.common.lib.types.CipherAlgorithm.BCRYPT + "'", cipherAlgorithm0.equals(org.apache.syncope.common.lib.types.CipherAlgorithm.BCRYPT));
    }

    @Test
    public void test15() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test15");
        org.apache.syncope.common.lib.types.CipherAlgorithm cipherAlgorithm0 = org.apache.syncope.common.lib.types.CipherAlgorithm.AES;
        org.junit.Assert.assertTrue("'" + cipherAlgorithm0 + "' != '" + org.apache.syncope.common.lib.types.CipherAlgorithm.AES + "'", cipherAlgorithm0.equals(org.apache.syncope.common.lib.types.CipherAlgorithm.AES));
    }

    @Test
    public void test16() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test16");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf0 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        int int1 = defaultPasswordRuleConf0.getMaxLength();
        int int2 = defaultPasswordRuleConf0.getDigit();
        defaultPasswordRuleConf0.setUppercase((int) '#');
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test17() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test17");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf0 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRuleConf0.setSpecial((-1));
        boolean boolean3 = defaultPasswordRuleConf0.isNotPermittedBackwards();
        int int4 = defaultPasswordRuleConf0.getRepeatSame();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
    }

    @Test
    public void test18() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test18");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf0 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRuleConf0.setSpecial((-1));
        defaultPasswordRuleConf0.setAlphabetical((int) (byte) 100);
    }

    @Test
    public void test19() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test19");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf0 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        java.util.List<java.lang.String> strList1 = defaultPasswordRuleConf0.getWordsNotPermitted();
        boolean boolean2 = defaultPasswordRuleConf0.isNotPermittedCaseSensitive();
        defaultPasswordRuleConf0.setLowercase((int) (byte) 1);
        defaultPasswordRuleConf0.setNotPermittedCaseSensitive(true);
        org.junit.Assert.assertNotNull(strList1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test20() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test20");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf0 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        boolean boolean1 = defaultPasswordRuleConf0.isNotPermittedBackwards();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test21() throws Throwable {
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
    public void test22() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test22");
        org.apache.syncope.common.lib.types.CipherAlgorithm cipherAlgorithm0 = org.apache.syncope.common.lib.types.CipherAlgorithm.SMD5;
        boolean boolean1 = cipherAlgorithm0.isInvertible();
        org.junit.Assert.assertTrue("'" + cipherAlgorithm0 + "' != '" + org.apache.syncope.common.lib.types.CipherAlgorithm.SMD5 + "'", cipherAlgorithm0.equals(org.apache.syncope.common.lib.types.CipherAlgorithm.SMD5));
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test23() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test23");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf0 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        int int1 = defaultPasswordRuleConf0.getMaxLength();
        boolean boolean2 = defaultPasswordRuleConf0.isNotPermittedCaseSensitive();
        defaultPasswordRuleConf0.setSpecial((int) '#');
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test24() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test24");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf0 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRuleConf0.setSpecial((-1));
        defaultPasswordRuleConf0.setMinLength((int) (short) 100);
        defaultPasswordRuleConf0.setAlphabetical((int) (byte) 10);
        int int7 = defaultPasswordRuleConf0.getAlphabetical();
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 10 + "'", int7 == 10);
    }

    @Test
    public void test25() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test25");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf0 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        java.util.List<java.lang.String> strList1 = defaultPasswordRuleConf0.getWordsNotPermitted();
        defaultPasswordRuleConf0.setNotPermittedCaseSensitive(true);
        org.junit.Assert.assertNotNull(strList1);
    }

    @Test
    public void test26() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test26");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf0 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRuleConf0.setSpecial((-1));
        java.lang.String str3 = defaultPasswordRuleConf0.getName();
        java.lang.String str4 = defaultPasswordRuleConf0.getName();
        defaultPasswordRuleConf0.setDigit((int) (short) 1);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf" + "'", str3, "org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf" + "'", str4, "org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf");
    }

    @Test
    public void test27() throws Throwable {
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
    public void test28() throws Throwable {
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
    public void test29() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test29");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf1 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        int int2 = defaultPasswordRuleConf1.getMaxLength();
        org.apache.syncope.core.spring.policy.DefaultPasswordRule defaultPasswordRule3 = org.apache.syncope.core.spring.policy.DefaultPasswordRuleRandoopHelper.rule(true, defaultPasswordRuleConf1);
        int int4 = defaultPasswordRuleConf1.getSpecial();
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertNotNull(defaultPasswordRule3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
    }

    @Test
    public void test30() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test30");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf0 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        java.util.List<java.lang.String> strList1 = defaultPasswordRuleConf0.getWordsNotPermitted();
        boolean boolean2 = defaultPasswordRuleConf0.isNotPermittedCaseSensitive();
        defaultPasswordRuleConf0.setUppercase(0);
        boolean boolean5 = defaultPasswordRuleConf0.isNotPermittedBackwards();
        defaultPasswordRuleConf0.setNotPermittedBackwards(false);
        boolean boolean8 = defaultPasswordRuleConf0.isUsernameAllowed();
        defaultPasswordRuleConf0.setMinLength(100);
        org.junit.Assert.assertNotNull(strList1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test31() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test31");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf0 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        int int1 = defaultPasswordRuleConf0.getMaxLength();
        int int2 = defaultPasswordRuleConf0.getDigit();
        defaultPasswordRuleConf0.setMaxLength((int) '#');
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test32() throws Throwable {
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
    public void test33() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test33");
        org.apache.syncope.common.lib.types.CipherAlgorithm cipherAlgorithm0 = org.apache.syncope.common.lib.types.CipherAlgorithm.SSHA512;
        boolean boolean1 = cipherAlgorithm0.isSalted();
        org.junit.Assert.assertTrue("'" + cipherAlgorithm0 + "' != '" + org.apache.syncope.common.lib.types.CipherAlgorithm.SSHA512 + "'", cipherAlgorithm0.equals(org.apache.syncope.common.lib.types.CipherAlgorithm.SSHA512));
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test34() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test34");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf0 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        java.util.List<java.lang.String> strList1 = defaultPasswordRuleConf0.getWordsNotPermitted();
        boolean boolean2 = defaultPasswordRuleConf0.isNotPermittedCaseSensitive();
        defaultPasswordRuleConf0.setUppercase((int) (byte) -1);
        defaultPasswordRuleConf0.setNotPermittedAsSubstrings(true);
        defaultPasswordRuleConf0.setRepeatSame((int) (short) 0);
        int int9 = defaultPasswordRuleConf0.getMinLength();
        org.junit.Assert.assertNotNull(strList1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test35() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test35");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf0 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRuleConf0.setSpecial((-1));
        java.lang.String str3 = defaultPasswordRuleConf0.getName();
        int int4 = defaultPasswordRuleConf0.getLowercase();
        defaultPasswordRuleConf0.setAlphabetical((int) '#');
        java.util.List<java.lang.Character> charList7 = defaultPasswordRuleConf0.getIllegalChars();
        int int8 = defaultPasswordRuleConf0.getRepeatSame();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf" + "'", str3, "org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(charList7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test36() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test36");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf0 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        java.util.List<java.lang.String> strList1 = defaultPasswordRuleConf0.getWordsNotPermitted();
        boolean boolean2 = defaultPasswordRuleConf0.isNotPermittedCaseSensitive();
        defaultPasswordRuleConf0.setUppercase(0);
        boolean boolean5 = defaultPasswordRuleConf0.isNotPermittedCaseSensitive();
        defaultPasswordRuleConf0.setName("hi!");
        defaultPasswordRuleConf0.setRepeatSame((int) '#');
        org.junit.Assert.assertNotNull(strList1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test37() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test37");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf1 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        int int2 = defaultPasswordRuleConf1.getMaxLength();
        org.apache.syncope.core.spring.policy.DefaultPasswordRule defaultPasswordRule3 = org.apache.syncope.core.spring.policy.DefaultPasswordRuleRandoopHelper.rule(true, defaultPasswordRuleConf1);
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf4 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        java.util.List<java.lang.String> strList5 = defaultPasswordRuleConf4.getWordsNotPermitted();
        defaultPasswordRule3.setConf((org.apache.syncope.common.lib.policy.PasswordRuleConf) defaultPasswordRuleConf4);
        int int7 = defaultPasswordRuleConf4.getAlphabetical();
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertNotNull(defaultPasswordRule3);
        org.junit.Assert.assertNotNull(strList5);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test38() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test38");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf0 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRuleConf0.setSpecial((-1));
        defaultPasswordRuleConf0.setMinLength((int) (short) 100);
        int int5 = defaultPasswordRuleConf0.getLowercase();
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test39() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test39");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf0 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        int int1 = defaultPasswordRuleConf0.getMaxLength();
        int int2 = defaultPasswordRuleConf0.getDigit();
        defaultPasswordRuleConf0.setLowercase((int) '4');
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test40() throws Throwable {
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
    public void test41() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test41");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf0 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        int int1 = defaultPasswordRuleConf0.getMaxLength();
        int int2 = defaultPasswordRuleConf0.getDigit();
        boolean boolean3 = defaultPasswordRuleConf0.isNotPermittedAsSubstrings();
        defaultPasswordRuleConf0.setDigit((int) (short) 100);
        int int6 = defaultPasswordRuleConf0.getAlphabetical();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test42() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test42");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf0 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        int int1 = defaultPasswordRuleConf0.getMaxLength();
        boolean boolean2 = defaultPasswordRuleConf0.isNotPermittedCaseSensitive();
        int int3 = defaultPasswordRuleConf0.getAlphabetical();
        defaultPasswordRuleConf0.setMaxLength((int) (short) 100);
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test43() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test43");
        org.apache.syncope.common.lib.types.CipherAlgorithm cipherAlgorithm0 = org.apache.syncope.common.lib.types.CipherAlgorithm.SSHA;
        boolean boolean1 = cipherAlgorithm0.isSalted();
        java.lang.String str2 = cipherAlgorithm0.getAlgorithm();
        org.junit.Assert.assertTrue("'" + cipherAlgorithm0 + "' != '" + org.apache.syncope.common.lib.types.CipherAlgorithm.SSHA + "'", cipherAlgorithm0.equals(org.apache.syncope.common.lib.types.CipherAlgorithm.SSHA));
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "S-SHA-1" + "'", str2, "S-SHA-1");
    }

    @Test
    public void test44() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test44");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf1 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        int int2 = defaultPasswordRuleConf1.getMaxLength();
        org.apache.syncope.core.spring.policy.DefaultPasswordRule defaultPasswordRule3 = org.apache.syncope.core.spring.policy.DefaultPasswordRuleRandoopHelper.rule(true, defaultPasswordRuleConf1);
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf5 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        int int6 = defaultPasswordRuleConf5.getMaxLength();
        org.apache.syncope.core.spring.policy.DefaultPasswordRule defaultPasswordRule7 = org.apache.syncope.core.spring.policy.DefaultPasswordRuleRandoopHelper.rule(true, defaultPasswordRuleConf5);
        int int8 = defaultPasswordRuleConf5.getUppercase();
        defaultPasswordRule3.setConf((org.apache.syncope.common.lib.policy.PasswordRuleConf) defaultPasswordRuleConf5);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertNotNull(defaultPasswordRule3);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(defaultPasswordRule7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test45() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test45");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf0 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRuleConf0.setSpecial((-1));
        boolean boolean3 = defaultPasswordRuleConf0.isNotPermittedBackwards();
        java.util.List<java.lang.Character> charList4 = defaultPasswordRuleConf0.getSpecialChars();
        int int5 = defaultPasswordRuleConf0.getUppercase();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(charList4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test46() throws Throwable {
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
    public void test47() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test47");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf1 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        org.apache.syncope.core.spring.policy.DefaultPasswordRule defaultPasswordRule2 = org.apache.syncope.core.spring.policy.DefaultPasswordRuleRandoopHelper.rule(false, defaultPasswordRuleConf1);
        int int3 = defaultPasswordRuleConf1.getLowercase();
        boolean boolean4 = defaultPasswordRuleConf1.isNotPermittedBackwards();
        org.junit.Assert.assertNotNull(defaultPasswordRule2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test48() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test48");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf0 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRuleConf0.setSpecial((-1));
        java.lang.String str3 = defaultPasswordRuleConf0.getName();
        int int4 = defaultPasswordRuleConf0.getLowercase();
        defaultPasswordRuleConf0.setUsernameAllowed(true);
        java.lang.String str7 = defaultPasswordRuleConf0.getName();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf" + "'", str3, "org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf" + "'", str7, "org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf");
    }

    @Test
    public void test49() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test49");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf0 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRuleConf0.setSpecial((-1));
        boolean boolean3 = defaultPasswordRuleConf0.isNotPermittedBackwards();
        defaultPasswordRuleConf0.setUppercase((int) (byte) 10);
        defaultPasswordRuleConf0.setMaxLength(1);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test50() throws Throwable {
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
    public void test51() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test51");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf0 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        java.util.List<java.lang.String> strList1 = defaultPasswordRuleConf0.getWordsNotPermitted();
        boolean boolean2 = defaultPasswordRuleConf0.isNotPermittedCaseSensitive();
        defaultPasswordRuleConf0.setLowercase((int) (byte) 1);
        defaultPasswordRuleConf0.setRepeatSame((-1));
        org.junit.Assert.assertNotNull(strList1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test52() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test52");
        org.apache.syncope.common.lib.types.CipherAlgorithm cipherAlgorithm0 = org.apache.syncope.common.lib.types.CipherAlgorithm.SHA512;
        boolean boolean1 = cipherAlgorithm0.isInvertible();
        boolean boolean2 = cipherAlgorithm0.isSalted();
        org.junit.Assert.assertTrue("'" + cipherAlgorithm0 + "' != '" + org.apache.syncope.common.lib.types.CipherAlgorithm.SHA512 + "'", cipherAlgorithm0.equals(org.apache.syncope.common.lib.types.CipherAlgorithm.SHA512));
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test53() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test53");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf0 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRuleConf0.setLowercase((int) (short) -1);
        defaultPasswordRuleConf0.setLowercase(0);
        java.util.List<java.lang.String> strList5 = defaultPasswordRuleConf0.getSchemasNotPermitted();
        int int6 = defaultPasswordRuleConf0.getDigit();
        defaultPasswordRuleConf0.setRepeatSame(10);
        defaultPasswordRuleConf0.setUsernameAllowed(true);
        org.junit.Assert.assertNotNull(strList5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test54() throws Throwable {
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
    public void test55() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test55");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf0 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRuleConf0.setLowercase((int) (short) -1);
        defaultPasswordRuleConf0.setLowercase(0);
        java.util.List<java.lang.String> strList5 = defaultPasswordRuleConf0.getSchemasNotPermitted();
        java.util.List<java.lang.String> strList6 = defaultPasswordRuleConf0.getWordsNotPermitted();
        defaultPasswordRuleConf0.setNotPermittedAsSubstrings(true);
        org.junit.Assert.assertNotNull(strList5);
        org.junit.Assert.assertNotNull(strList6);
    }

    @Test
    public void test56() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test56");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf0 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        java.util.List<java.lang.String> strList1 = defaultPasswordRuleConf0.getWordsNotPermitted();
        boolean boolean2 = defaultPasswordRuleConf0.isNotPermittedCaseSensitive();
        defaultPasswordRuleConf0.setUppercase(0);
        boolean boolean5 = defaultPasswordRuleConf0.isNotPermittedCaseSensitive();
        int int6 = defaultPasswordRuleConf0.getSpecial();
        org.junit.Assert.assertNotNull(strList1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test57() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test57");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf0 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        int int1 = defaultPasswordRuleConf0.getMaxLength();
        boolean boolean2 = defaultPasswordRuleConf0.isNotPermittedCaseSensitive();
        boolean boolean3 = defaultPasswordRuleConf0.isUsernameAllowed();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test58() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test58");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf1 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        int int2 = defaultPasswordRuleConf1.getMaxLength();
        org.apache.syncope.core.spring.policy.DefaultPasswordRule defaultPasswordRule3 = org.apache.syncope.core.spring.policy.DefaultPasswordRuleRandoopHelper.rule(true, defaultPasswordRuleConf1);
        int int4 = defaultPasswordRuleConf1.getMinLength();
        defaultPasswordRuleConf1.setNotPermittedCaseSensitive(false);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertNotNull(defaultPasswordRule3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
    }

    @Test
    public void test59() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test59");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf0 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        int int1 = defaultPasswordRuleConf0.getSpecial();
        defaultPasswordRuleConf0.setAlphabetical((int) '4');
        defaultPasswordRuleConf0.setUppercase((int) (byte) 100);
        defaultPasswordRuleConf0.setNotPermittedCaseSensitive(true);
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
    }

    @Test
    public void test60() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test60");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf0 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRuleConf0.setLowercase((int) (short) -1);
        defaultPasswordRuleConf0.setLowercase(0);
        java.util.List<java.lang.String> strList5 = defaultPasswordRuleConf0.getSchemasNotPermitted();
        int int6 = defaultPasswordRuleConf0.getDigit();
        int int7 = defaultPasswordRuleConf0.getMaxLength();
        boolean boolean8 = defaultPasswordRuleConf0.isNotPermittedBackwards();
        org.junit.Assert.assertNotNull(strList5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test61() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test61");
        org.apache.syncope.common.lib.types.CipherAlgorithm cipherAlgorithm0 = org.apache.syncope.common.lib.types.CipherAlgorithm.SHA;
        java.lang.String str1 = cipherAlgorithm0.getAlgorithm();
        boolean boolean2 = cipherAlgorithm0.isSalted();
        org.junit.Assert.assertTrue("'" + cipherAlgorithm0 + "' != '" + org.apache.syncope.common.lib.types.CipherAlgorithm.SHA + "'", cipherAlgorithm0.equals(org.apache.syncope.common.lib.types.CipherAlgorithm.SHA));
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "SHA-1" + "'", str1, "SHA-1");
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test62() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test62");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf0 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRuleConf0.setLowercase((int) (short) -1);
        defaultPasswordRuleConf0.setLowercase(0);
        boolean boolean5 = defaultPasswordRuleConf0.isNotPermittedCaseSensitive();
        int int6 = defaultPasswordRuleConf0.getDigit();
        defaultPasswordRuleConf0.setDigit(1);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test63() throws Throwable {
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
    public void test64() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test64");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf0 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRuleConf0.setSpecial((-1));
        defaultPasswordRuleConf0.setMinLength((int) (short) 100);
        defaultPasswordRuleConf0.setAlphabetical((int) (byte) 10);
        boolean boolean7 = defaultPasswordRuleConf0.isNotPermittedCaseSensitive();
        int int8 = defaultPasswordRuleConf0.getLowercase();
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test65() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test65");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf0 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        java.util.List<java.lang.Character> charList1 = defaultPasswordRuleConf0.getSpecialChars();
        java.util.List<java.lang.Character> charList2 = defaultPasswordRuleConf0.getSpecialChars();
        org.junit.Assert.assertNotNull(charList1);
        org.junit.Assert.assertNotNull(charList2);
    }

    @Test
    public void test66() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test66");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf0 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        java.util.List<java.lang.String> strList1 = defaultPasswordRuleConf0.getWordsNotPermitted();
        boolean boolean2 = defaultPasswordRuleConf0.isNotPermittedCaseSensitive();
        defaultPasswordRuleConf0.setUppercase(0);
        boolean boolean5 = defaultPasswordRuleConf0.isNotPermittedCaseSensitive();
        defaultPasswordRuleConf0.setSpecial(1);
        org.junit.Assert.assertNotNull(strList1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test67() throws Throwable {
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
    public void test68() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test68");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf0 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        java.util.List<java.lang.String> strList1 = defaultPasswordRuleConf0.getWordsNotPermitted();
        boolean boolean2 = defaultPasswordRuleConf0.isNotPermittedCaseSensitive();
        defaultPasswordRuleConf0.setNotPermittedAsSubstrings(true);
        org.junit.Assert.assertNotNull(strList1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test69() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test69");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf0 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        java.util.List<java.lang.String> strList1 = defaultPasswordRuleConf0.getWordsNotPermitted();
        boolean boolean2 = defaultPasswordRuleConf0.isNotPermittedCaseSensitive();
        int int3 = defaultPasswordRuleConf0.getAlphabetical();
        org.junit.Assert.assertNotNull(strList1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test70() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test70");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf0 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        defaultPasswordRuleConf0.setLowercase((int) (short) -1);
        defaultPasswordRuleConf0.setLowercase(0);
        java.util.List<java.lang.String> strList5 = defaultPasswordRuleConf0.getSchemasNotPermitted();
        int int6 = defaultPasswordRuleConf0.getDigit();
        defaultPasswordRuleConf0.setRepeatSame(10);
        defaultPasswordRuleConf0.setName("");
        java.util.List<java.lang.Character> charList11 = defaultPasswordRuleConf0.getIllegalChars();
        org.junit.Assert.assertNotNull(strList5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(charList11);
    }

    @Test
    public void test71() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test71");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf1 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        int int2 = defaultPasswordRuleConf1.getSpecial();
        org.apache.syncope.core.spring.policy.DefaultPasswordRule defaultPasswordRule3 = org.apache.syncope.core.spring.policy.DefaultPasswordRuleRandoopHelper.rule(false, defaultPasswordRuleConf1);
        defaultPasswordRule3.enforce("S-MD5", "SHA-1");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertNotNull(defaultPasswordRule3);
    }

    @Test
    public void test72() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test72");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf0 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        java.util.List<java.lang.String> strList1 = defaultPasswordRuleConf0.getWordsNotPermitted();
        boolean boolean2 = defaultPasswordRuleConf0.isNotPermittedCaseSensitive();
        defaultPasswordRuleConf0.setUppercase((int) (byte) -1);
        defaultPasswordRuleConf0.setNotPermittedAsSubstrings(true);
        defaultPasswordRuleConf0.setLowercase((int) (byte) 0);
        int int9 = defaultPasswordRuleConf0.getLowercase();
        boolean boolean10 = defaultPasswordRuleConf0.isUsernameAllowed();
        boolean boolean11 = defaultPasswordRuleConf0.isNotPermittedCaseSensitive();
        org.junit.Assert.assertNotNull(strList1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test73() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test73");
        org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf defaultPasswordRuleConf1 = new org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf();
        java.util.List<java.lang.String> strList2 = defaultPasswordRuleConf1.getWordsNotPermitted();
        boolean boolean3 = defaultPasswordRuleConf1.isNotPermittedCaseSensitive();
        defaultPasswordRuleConf1.setLowercase((int) (byte) 1);
        defaultPasswordRuleConf1.setSpecial(100);
        org.apache.syncope.core.spring.policy.DefaultPasswordRule defaultPasswordRule8 = org.apache.syncope.core.spring.policy.DefaultPasswordRuleRandoopHelper.rule(false, defaultPasswordRuleConf1);
        java.util.List<java.lang.Character> charList9 = defaultPasswordRuleConf1.getIllegalChars();
        org.junit.Assert.assertNotNull(strList2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(defaultPasswordRule8);
        org.junit.Assert.assertNotNull(charList9);
    }

    @Test
    public void test74() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopRegression0.test74");
        org.apache.syncope.common.lib.types.CipherAlgorithm cipherAlgorithm0 = org.apache.syncope.common.lib.types.CipherAlgorithm.SHA512;
        boolean boolean1 = cipherAlgorithm0.isSalted();
        org.junit.Assert.assertTrue("'" + cipherAlgorithm0 + "' != '" + org.apache.syncope.common.lib.types.CipherAlgorithm.SHA512 + "'", cipherAlgorithm0.equals(org.apache.syncope.common.lib.types.CipherAlgorithm.SHA512));
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }
}

