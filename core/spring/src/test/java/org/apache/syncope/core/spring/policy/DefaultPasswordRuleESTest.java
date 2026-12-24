package org.apache.syncope.core.spring.policy;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.time.ZoneId;
import java.util.Locale;
import java.util.Set;
import java.util.TreeSet;
import org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf;
import org.apache.syncope.core.persistence.api.entity.user.LinkedAccount;
import org.apache.syncope.core.persistence.api.entity.user.User;
import org.junit.jupiter.api.Test;

class DefaultPasswordRuleESTest {

    @Test
    void test00() {
        DefaultPasswordRule rule = new DefaultPasswordRule();
        rule.setConf(new DefaultPasswordRuleConf());
        assertDoesNotThrow(() -> rule.enforce("", "b`wk\u0003~>|"));
    }

    @Test
    void test01() {
        DefaultPasswordRule rule = new DefaultPasswordRule();
        assertThrows(NullPointerException.class, () -> rule.enforce("", "b`wk\u0003~>|"));
    }

    @Test
    void test11() {
        DefaultPasswordRule rule = new DefaultPasswordRule();
        rule.setConf(new DefaultPasswordRuleConf());
        User user = mock(User.class);
        when(user.getUsername()).thenReturn("Used word(s) not permitted");
        assertThrows(RuntimeException.class, () -> rule.enforce(user, "Used word(s) not permitted"));
    }

    @Test
    void test12() {
        DefaultPasswordRule rule = new DefaultPasswordRule();
        assertThrows(NullPointerException.class, () -> rule.enforce((User) null, ""));
    }

    @Test
    void test13() {
        DefaultPasswordRule rule = new DefaultPasswordRule();
        assertThrows(NullPointerException.class, () -> rule.enforce((LinkedAccount) null));
    }

    @Test
    void test14() {
        DefaultPasswordRule rule = new DefaultPasswordRule();
        DefaultPasswordRuleConf conf = new DefaultPasswordRuleConf();
        conf.setNotPermittedAsSubstrings(true);
        rule.setConf(conf);
        Set<String> words = ZoneId.getAvailableZoneIds();
        assertDoesNotThrow(() -> rule.enforce("org.apache.cxf.jaxrs.utils.ParameterizedCollectionType",
                "org.apache.syncope.core.spring.policy.DefaultPasswordRule$1", words));
    }

    @Test
    void test15() {
        DefaultPasswordRule rule = new DefaultPasswordRule();
        DefaultPasswordRuleConf conf = new DefaultPasswordRuleConf();
        conf.setNotPermittedAsSubstrings(true);
        rule.setConf(conf);
        Set<String> words = Locale.getISOCountries(Locale.IsoCountryCode.PART1_ALPHA2);
        assertThrows(RuntimeException.class, () -> rule.enforce("/passay.properties", "O@fENA", words));
    }

    @Test
    void test16() {
        DefaultPasswordRule rule = new DefaultPasswordRule();
        assertThrows(NullPointerException.class, () -> rule.enforce(null, null, new TreeSet<>()));
    }

    @Test
    void test17() {
        DefaultPasswordRule rule = new DefaultPasswordRule();
        rule.setConf(new DefaultPasswordRuleConf());
        assertThrows(RuntimeException.class, () -> rule.enforce("ZcZg?", "ZcZg?"));
    }

    @Test
    void test19() {
        DefaultPasswordRule rule = new DefaultPasswordRule();
        rule.setConf(new DefaultPasswordRuleConf());
        Set<String> words = Locale.JAPAN.getUnicodeLocaleKeys();
        rule.enforce("Jjz", "Used word(s) not permitted", words);
        assertEquals(0, words.size());
    }

    @Test
    void test20() {
        DefaultPasswordRule rule = new DefaultPasswordRule();
        assertThrows(NullPointerException.class,
                () -> rule.enforce(null, "org.apache.syncope.common.lib.types.ConnectorCapability", null));
    }

    @Test
    void test24() {
        DefaultPasswordRuleConf conf = new DefaultPasswordRuleConf();
        LinkedAccount account = mock(LinkedAccount.class);
        DefaultPasswordRule rule = new DefaultPasswordRule();
        rule.setConf(conf);
        assertDoesNotThrow(() -> rule.enforce(account));
    }

    @Test
    void test25() {
        DefaultPasswordRule rule = new DefaultPasswordRule();
        assertDoesNotThrow(() -> rule.enforce((User) null, (String) null));
    }

    @Test
    void test26() {
        DefaultPasswordRule rule = new DefaultPasswordRule();
        assertDoesNotThrow(() -> rule.enforce((String) null, (String) null));
    }

    @Test
    void test35() {
        DefaultPasswordRuleConf conf = new DefaultPasswordRuleConf();
        conf.setSpecial(1725);
        DefaultPasswordRule rule = new DefaultPasswordRule();
        rule.setConf(conf);
        Set<String> words = ZoneId.getAvailableZoneIds();
        assertThrows(RuntimeException.class, () -> rule.enforce("", "", words));
    }
}