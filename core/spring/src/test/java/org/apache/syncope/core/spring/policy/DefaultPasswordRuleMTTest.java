package org.apache.syncope.core.spring.policy;

import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

class DefaultPasswordRuleMTTest {

    private static final String USERNAME = "gverdi";

    private static final List<String> MIXED_CASE_WORDS = List.of("Zeta", "alpha");

    private DefaultPasswordRule rule;

    private DefaultPasswordRuleConf conf;

    @BeforeEach
    void setUp() {
        rule = new DefaultPasswordRule();

        conf = new DefaultPasswordRuleConf();
        conf.setMaxLength(16);
        conf.setMinLength(8);
        conf.setAlphabetical(3);
        conf.setUppercase(1);
        conf.setLowercase(1);
        conf.setDigit(1);
        conf.setSpecial(1);
        conf.getSpecialChars().add('!');
        conf.getIllegalChars().add('0');
        conf.setRepeatSame(2);
        conf.setUsernameAllowed(false);
        conf.getWordsNotPermitted().add("admin");
        conf.getSchemasNotPermitted().add("surname");
        conf.setNotPermittedCaseSensitive(false);
        conf.setNotPermittedAsSubstrings(true);
        conf.setNotPermittedBackwards(false);
    }

    @Nested
    @DisplayName("enforce(String, String, Collection): test sui mutanti sopravvissuti ai test BB e CF")
    class Core {

        @Test
        @DisplayName("MBA1 notPermittedCaseSensitive false, notPermitted [Zeta, alpha], password con ALPHA")
        void mba1CaseInsensitiveWordInOtherCase() {
            rule.setConf(conf);

            assertThrows(PasswordPolicyException.class, () -> rule.enforce(USERNAME, "xALPHA1!", MIXED_CASE_WORDS));
        }
    }
}