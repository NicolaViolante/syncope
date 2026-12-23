        /*
         * JUnit 5 tests for DefaultPasswordRule.
         * Requires JUnit Jupiter, Mockito (including static mocking), Passay, and
         * the production /passay.properties resource on the test runtime classpath.
         * The two marker lines are requested delimiters: remove them before compiling.
         */
        package org.apache.syncope.core.spring.policy;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.RETURNS_DEEP_STUBS;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.mockStatic;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf;
import org.apache.syncope.core.persistence.api.EncryptorManager;
import org.apache.syncope.core.persistence.api.entity.PlainAttr;
import org.apache.syncope.core.persistence.api.entity.user.LinkedAccount;
import org.apache.syncope.core.persistence.api.entity.user.User;
import org.apache.syncope.core.spring.security.PasswordGenerator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.passay.rule.LengthRule;
import org.passay.rule.Rule;

class DefaultPasswordRuleLLMZS1Test {

    /** Records calls to the protected overload without changing its public callers. */
    private static final class RecordingRule extends DefaultPasswordRule {
        private String username;
        private String password;
        private List<String> forbidden;
        private int calls;

        @Override
        protected void enforce(final String username, final String clearPassword,
                               final Collection<String> notPermitted) {
            this.username = username;
            this.password = clearPassword;
            this.forbidden = List.copyOf(notPermitted);
            calls++;
        }
    }

    private RecordingRule rule;
    private DefaultPasswordRuleConf conf;

    @BeforeEach
    void setUp() {
        rule = new RecordingRule();
        conf = mock(DefaultPasswordRuleConf.class);
        when(conf.getSchemasNotPermitted()).thenReturn(List.of());
        rule.setConf(conf);
    }

    private static PlainAttr attribute(final String... values) {
        PlainAttr attr = mock(PlainAttr.class);
        when(attr.getValuesAsStrings()).thenReturn(List.of(values));
        return attr;
    }

    private static void schemas(final DefaultPasswordRuleConf conf, final String... names) {
        when(conf.getSchemasNotPermitted()).thenReturn(List.of(names));
    }

    @Nested
    class ProtectedEnforce {
        private DefaultPasswordRule actual;

        @BeforeEach
        void createActualRule() {
            actual = new DefaultPasswordRule();
            actual.setConf(conf);
        }

        /** Isolates the dictionary handling while exercising real Passay validation. */
        private void withLengthRule(final Runnable test) {
            try (MockedStatic<PasswordGenerator> generator = mockStatic(PasswordGenerator.class)) {
                generator.when(() -> PasswordGenerator.conf2Rules(conf))
                        .thenAnswer(invocation -> new ArrayList<Rule>(List.of(new LengthRule(8, 64))));
                test.run();
            }
        }

        @Test
        void acceptsValidPasswordWithNoForbiddenWords() {
            withLengthRule(() -> assertDoesNotThrow(
                    () -> actual.enforce("alice", "StrongPassword42!", List.of())));
        }

        @Test
        void acceptsNullUsername() {
            withLengthRule(() -> assertDoesNotThrow(
                    () -> actual.enforce(null, "StrongPassword42!", Set.of())));
        }

        @Test
        void rejectsPasswordViolatingConfiguredRule() {
            withLengthRule(() -> {
                PasswordPolicyException error = assertThrows(PasswordPolicyException.class,
                        () -> actual.enforce("alice", "short", Set.of()));
                assertFalse(error.getMessage().isBlank());
            });
        }

        @Test
        void rejectsExactForbiddenWord() {
            withLengthRule(() -> assertThrows(PasswordPolicyException.class,
                    () -> actual.enforce("alice", "forbiddenword", List.of("forbiddenword"))));
        }

        @Test
        void acceptsPasswordNotInForbiddenDictionary() {
            withLengthRule(() -> assertDoesNotThrow(
                    () -> actual.enforce("alice", "DifferentPassword42!", List.of("forbiddenword"))));
        }

        @Test
        void removesDuplicateForbiddenWordsBeforeBuildingDictionary() {
            withLengthRule(() -> assertThrows(PasswordPolicyException.class,
                    () -> actual.enforce("alice", "forbiddenword",
                            List.of("forbiddenword", "forbiddenword"))));
        }

        @Test
        void rejectsCaseVariantWhenCaseInsensitive() {
            when(conf.isNotPermittedCaseSensitive()).thenReturn(false);
            withLengthRule(() -> assertThrows(PasswordPolicyException.class,
                    () -> actual.enforce("alice", "FORBIDDENWORD", List.of("forbiddenword"))));
        }

        @Test
        void permitsCaseVariantWhenCaseSensitive() {
            when(conf.isNotPermittedCaseSensitive()).thenReturn(true);
            withLengthRule(() -> assertDoesNotThrow(
                    () -> actual.enforce("alice", "FORBIDDENWORD", List.of("forbiddenword"))));
        }

        @Test
        void rejectsForbiddenSubstringWhenEnabled() {
            when(conf.isNotPermittedAsSubstrings()).thenReturn(true);
            withLengthRule(() -> assertThrows(PasswordPolicyException.class,
                    () -> actual.enforce("alice", "prefixforbiddenwordsuffix", List.of("forbiddenword"))));
        }

        @Test
        void allowsContainingWordWhenSubstringMatchingDisabled() {
            when(conf.isNotPermittedAsSubstrings()).thenReturn(false);
            withLengthRule(() -> assertDoesNotThrow(
                    () -> actual.enforce("alice", "prefixforbiddenwordsuffix", List.of("forbiddenword"))));
        }

        @Test
        void rejectsReversedForbiddenWordWhenBackwardsEnabled() {
            when(conf.isNotPermittedBackwards()).thenReturn(true);
            withLengthRule(() -> assertThrows(PasswordPolicyException.class,
                    () -> actual.enforce("alice", "drowneddibrof", List.of("forbiddenword"))));
        }
    }

    @Nested
    class UsernameAndPasswordEnforce {
        @Test
        void ignoresNullPassword() {
            rule.enforce("alice", (String) null);
            assertEquals(0, rule.calls);
        }

        @Test
        void forwardsPasswordAndUsernameWithEmptyForbiddenWords() {
            rule.enforce("alice", "ValidPassword42!");
            assertEquals(1, rule.calls);
            assertEquals("alice", rule.username);
            assertEquals("ValidPassword42!", rule.password);
            assertTrue(rule.forbidden.isEmpty());
        }

        @Test
        void forwardsNullUsernameAndEmptyPassword() {
            rule.enforce((String) null, "");
            assertEquals(1, rule.calls);
            assertNull(rule.username);
            assertEquals("", rule.password);
        }
    }

    @Nested
    class UserEnforce {
        @Test
        void ignoresNullPasswordWithoutReadingUser() {
            User user = mock(User.class);
            rule.enforce(user, null);
            assertEquals(0, rule.calls);
            verify(user, never()).getUsername();
        }

        @Test
        void forwardsUsernameAndPasswordWhenNoSchemasConfigured() {
            User user = mock(User.class);
            when(user.getUsername()).thenReturn("alice");
            rule.enforce(user, "ValidPassword42!");
            assertEquals(1, rule.calls);
            assertEquals("alice", rule.username);
            assertEquals("ValidPassword42!", rule.password);
            assertTrue(rule.forbidden.isEmpty());
        }

        @Test
        void collectsValuesFromMultipleSchemasAndSkipsMissingAttributes() {
            schemas(conf, "first", "missing", "empty", "second");
            User user = mock(User.class);
            when(user.getUsername()).thenReturn("alice");
            PlainAttr firstAttr = attribute("alpha", "beta");
            PlainAttr emptyAttr = attribute();
            PlainAttr secondAttr = attribute("gamma");
            when(user.getPlainAttr("first")).thenReturn(Optional.of(firstAttr));
            when(user.getPlainAttr("missing")).thenReturn(Optional.empty());
            when(user.getPlainAttr("empty")).thenReturn(Optional.of(emptyAttr));
            when(user.getPlainAttr("second")).thenReturn(Optional.of(secondAttr));
            rule.enforce(user, "ValidPassword42!");
            assertEquals(1, rule.calls);
            assertEquals(List.of("alpha", "beta", "gamma"), rule.forbidden);
        }

        @Test
        void passesEmptyPasswordToProtectedEnforce() {
            User user = mock(User.class);
            when(user.getUsername()).thenReturn("alice");
            rule.enforce(user, "");
            assertEquals(1, rule.calls);
            assertEquals("", rule.password);
        }
    }

    @Nested
    class LinkedAccountEnforce {
        private LinkedAccount account;
        private EncryptorManager manager;

        @BeforeEach
        void setupAccount() {
            account = mock(LinkedAccount.class);
            manager = mock(EncryptorManager.class, RETURNS_DEEP_STUBS);
            rule.encryptorManager = manager;
            when(account.getUsername()).thenReturn("linked-alice");
        }

        @Test
        void ignoresAbsentEncryptedPassword() {
            rule.enforce(account);
            assertEquals(0, rule.calls);
            verify(account, never()).canDecodeSecrets();
        }

        @Test
        void ignoresPasswordWhenSecretsCannotBeDecoded() {
            when(account.getPassword()).thenReturn("ciphertext");
            when(account.canDecodeSecrets()).thenReturn(false);
            rule.enforce(account);
            assertEquals(0, rule.calls);
            verify(manager, never()).getInstance();
        }

        @Test
        void ignoresNullDecodedPassword() throws Exception {
            when(account.getPassword()).thenReturn("ciphertext");
            when(account.canDecodeSecrets()).thenReturn(true);
            // An unstubbed deep-stub decode returns null.
            rule.enforce(account);
            assertEquals(0, rule.calls);
        }

        @Test
        void swallowsDecodeFailureWithoutEnforcing() throws Exception {
            when(account.getPassword()).thenReturn("ciphertext");
            when(account.canDecodeSecrets()).thenReturn(true);
            when(manager.getInstance().decode("ciphertext", account.getCipherAlgorithm()))
                    .thenThrow(new IllegalStateException("decode failed"));
            assertDoesNotThrow(() -> rule.enforce(account));
            assertEquals(0, rule.calls);
        }

        @Test
        void forwardsDecodedPasswordAndSchemaValues() throws Exception {
            schemas(conf, "first", "missing", "empty", "second");
            when(account.getPassword()).thenReturn("ciphertext");
            when(account.canDecodeSecrets()).thenReturn(true);
            when(manager.getInstance().decode("ciphertext", account.getCipherAlgorithm()))
                    .thenReturn("DecodedPassword42!");
            PlainAttr firstAttr = attribute("alpha", "beta");
            PlainAttr emptyAttr = attribute();
            PlainAttr secondAttr = attribute("gamma");
            when(account.getPlainAttr("first")).thenReturn(Optional.of(firstAttr));
            when(account.getPlainAttr("missing")).thenReturn(Optional.empty());
            when(account.getPlainAttr("empty")).thenReturn(Optional.of(emptyAttr));
            when(account.getPlainAttr("second")).thenReturn(Optional.of(secondAttr));
            rule.enforce(account);
            assertEquals(1, rule.calls);
            assertEquals("linked-alice", rule.username);
            assertEquals("DecodedPassword42!", rule.password);
            assertEquals(List.of("alpha", "beta", "gamma"), rule.forbidden);
        }

        @Test
        void forwardsDecodedEmptyPassword() throws Exception {
            when(account.getPassword()).thenReturn("ciphertext");
            when(account.canDecodeSecrets()).thenReturn(true);
            when(manager.getInstance().decode("ciphertext", account.getCipherAlgorithm()))
                    .thenReturn("");
            rule.enforce(account);
            assertEquals(1, rule.calls);
            assertEquals("", rule.password);
        }
    }
}
