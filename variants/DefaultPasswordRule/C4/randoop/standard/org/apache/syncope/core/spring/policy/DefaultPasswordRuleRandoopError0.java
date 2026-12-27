package org.apache.syncope.core.spring.policy;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class DefaultPasswordRuleRandoopError0 {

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
    public void test1() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopError0.test1");
        org.apache.syncope.core.spring.policy.DefaultPasswordRule defaultPasswordRule0 = new org.apache.syncope.core.spring.policy.DefaultPasswordRule();
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        defaultPasswordRule0.enforce("", "");
    }

    @Test
    public void test2() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopError0.test2");
        org.apache.syncope.core.spring.policy.DefaultPasswordRule defaultPasswordRule0 = new org.apache.syncope.core.spring.policy.DefaultPasswordRule();
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        defaultPasswordRule0.enforce("", "org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf");
    }

    @Test
    public void test3() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "DefaultPasswordRuleRandoopError0.test3");
        org.apache.syncope.core.spring.policy.DefaultPasswordRule defaultPasswordRule0 = new org.apache.syncope.core.spring.policy.DefaultPasswordRule();
        // during test generation this statement threw an exception of type java.lang.NullPointerException in error
        defaultPasswordRule0.enforce("hi!", "hi!");
    }
}

