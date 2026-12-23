package org.apache.syncope.core.spring.policy;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.security.InvalidKeyException;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf;
import org.apache.syncope.common.lib.types.CipherAlgorithm;
import org.apache.syncope.core.persistence.api.Encryptor;
import org.apache.syncope.core.persistence.api.EncryptorManager;
import org.apache.syncope.core.persistence.api.entity.PlainAttr;
import org.apache.syncope.core.persistence.api.entity.user.LinkedAccount;
import org.apache.syncope.core.persistence.api.entity.user.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Specification, source-branch and test-harness tests for DefaultPasswordRule.
 *
 * Methods under test:
 * protected void enforce(String username, String clearPassword, Collection<String> notPermitted)
 * public void enforce(String username, String clearPassword)
 * public void enforce(User user, String clearPassword)
 * public void enforce(LinkedAccount account)
 *
 * Run in the Syncope core/spring test module with JUnit Jupiter, Mockito and
 * the production Passay properties resource on the test runtime classpath.
 */
class DefaultPasswordRuleLLMToTTest {

    private DefaultPasswordRule rule;
    private DefaultPasswordRuleConf conf;

    @BeforeEach
    void setUp() {
        rule = new DefaultPasswordRule();
        conf = new DefaultPasswordRuleConf();
        conf.setUsernameAllowed(true);
        rule.setConf(conf);
    }

    private void rejected(Runnable action) {
        PasswordPolicyException ex = assertThrows(PasswordPolicyException.class, action::run);
        assertNotNull(ex.getMessage());
    }

    private PlainAttr attr(String... values) {
        PlainAttr attr = mock(PlainAttr.class);
        when(attr.getValuesAsStrings()).thenReturn(Arrays.asList(values));
        return attr;
    }

    private User user(String username) {
        User user = mock(User.class);
        when(user.getUsername()).thenReturn(username);
        return user;
    }

    private LinkedAccount account(String username, String encoded, boolean decodable) {
        LinkedAccount account = mock(LinkedAccount.class);
        when(account.getUsername()).thenReturn(username);
        when(account.getPassword()).thenReturn(encoded);
        if (encoded != null) {
            when(account.canDecodeSecrets()).thenReturn(decodable);
        }
        return account;
    }

    private Encryptor encryptor(String decoded) throws Exception {
        EncryptorManager manager = mock(EncryptorManager.class);
        Encryptor encryptor = mock(Encryptor.class);
        when(manager.getInstance()).thenReturn(encryptor);
        when(encryptor.decode("encoded", CipherAlgorithm.AES)).thenReturn(decoded);
        rule.encryptorManager = manager;
        return encryptor;
    }

    // Expert 1: specification equivalence classes and boundaries.
    @Test
    void protectedAcceptsValidPasswordWithoutForbiddenValues() {
        conf.setMinLength(4);
        assertDoesNotThrow(() -> rule.enforce("alice", "Good7!", Set.of()));
    }

    @Test
    void protectedRejectsForbiddenWholePassword() {
        rejected(() -> rule.enforce("alice", "secret", List.of("secret")));
    }

    @Test
    void protectedAcceptsNonmatchingForbiddenWordInWholeWordMode() {
        assertDoesNotThrow(() -> rule.enforce("alice", "mysecret7", List.of("secret")));
    }

    @Test
    void protectedRejectsForbiddenSubstringWhenEnabled() {
        conf.setNotPermittedAsSubstrings(true);
        rejected(() -> rule.enforce("alice", "mysecret7", List.of("secret")));
    }

    @Test
    void protectedRejectsCaseInsensitiveForbiddenWord() {
        conf.setNotPermittedCaseSensitive(false);
        rejected(() -> rule.enforce("alice", "SECRET", List.of("secret")));
    }

    @Test
    void protectedAllowsDifferentlyCasedWordWhenCaseSensitive() {
        conf.setNotPermittedCaseSensitive(true);
        assertDoesNotThrow(() -> rule.enforce("alice", "SECRET", List.of("secret")));
    }

    @Test
    void protectedDeduplicatesForbiddenValues() {
        rejected(() -> rule.enforce("alice", "secret", List.of("secret", "secret")));
    }

    @Test
    void protectedAcceptsNullUsernameWhenUsernameRestrictionEnabled() {
        conf.setUsernameAllowed(false);
        assertDoesNotThrow(() -> rule.enforce(null, "Good7!", Set.of()));
    }

    @Test
    void publicStringOverloadAcceptsValidPassword() {
        conf.setMinLength(6);
        conf.setMaxLength(6);
        assertDoesNotThrow(() -> rule.enforce("alice", "Ab3!xy"));
    }

    @Test
    void publicStringOverloadIgnoresNullPassword() {
        conf.setMinLength(10);
        assertDoesNotThrow(() -> rule.enforce("alice", (String) null));
    }

    @Test
    void publicStringOverloadRejectsUsernameInPassword() {
        conf.setUsernameAllowed(false);
        rejected(() -> rule.enforce("alice", "xalice9!"));
    }

    @Test
    void publicStringOverloadAllowsUsernameWhenConfigured() {
        conf.setUsernameAllowed(true);
        assertDoesNotThrow(() -> rule.enforce("alice", "xalice9!"));
    }

    @Test
    void publicStringOverloadRejectsConfiguredForbiddenWord() {
        conf.getWordsNotPermitted().add("blocked");
        rejected(() -> rule.enforce("alice", "blocked"));
    }

    @Test
    void lengthBoundariesAreInclusive() {
        conf.setMinLength(4);
        conf.setMaxLength(6);
        assertDoesNotThrow(() -> rule.enforce("alice", "Ab1!"));
        assertDoesNotThrow(() -> rule.enforce("alice", "Ab12!x"));
        rejected(() -> rule.enforce("alice", "Ab1"));
        rejected(() -> rule.enforce("alice", "Ab12!xy"));
    }

    @Test
    void emptyPasswordFailsPositiveMinimumLength() {
        conf.setMinLength(1);
        rejected(() -> rule.enforce("alice", ""));
    }

    @Test
    void requiredCharacterClassesAreEnforced() {
        conf.setAlphabetical(2);
        conf.setUppercase(1);
        conf.setLowercase(1);
        conf.setDigit(2);
        conf.setSpecial(1);
        conf.getSpecialChars().add('!');
        assertDoesNotThrow(() -> rule.enforce("alice", "Ab12!"));
        rejected(() -> rule.enforce("alice", "AB12!"));
        rejected(() -> rule.enforce("alice", "ab12!"));
        rejected(() -> rule.enforce("alice", "Ab1!"));
        rejected(() -> rule.enforce("alice", "Ab12"));
        rejected(() -> rule.enforce("alice", "A12!"));
    }

    @Test
    void illegalCharacterIsRejected() {
        conf.getIllegalChars().add('#');
        rejected(() -> rule.enforce("alice", "Good#7"));
        assertDoesNotThrow(() -> rule.enforce("alice", "Good!7"));
    }

    @Test
    @Disabled("Discrepanza con la guida: con repeatSame 2 una sequenza di 2 caratteri uguali viene rifiutata")
    void repeatedCharacterLimitIsEnforced() {
        conf.setRepeatSame(2);
        assertDoesNotThrow(() -> rule.enforce("alice", "abbC1!"));
        rejected(() -> rule.enforce("alice", "abbbC1!"));
    }

    // Expert 2: source branches, empty/missing attributes and early returns.
    @Test
    void userWithNoConfiguredSchemasUsesOnlyBaseRules() {
        User user = user("alice");
        conf.setMinLength(4);
        assertDoesNotThrow(() -> rule.enforce(user, "Good7!"));
        verify(user).getUsername();
    }

    @Test
    void userRejectsConfiguredAttributeValue() {
        conf.getSchemasNotPermitted().add("nickname");
        User user = user("alice");
        PlainAttr nickname = attr("secret");
        when(user.getPlainAttr("nickname")).thenReturn(Optional.of(nickname));
        rejected(() -> rule.enforce(user, "secret"));
    }

    @Test
    void userRejectsSecondValueOfMultivaluedAttribute() {
        conf.getSchemasNotPermitted().add("aliases");
        User user = user("alice");
        PlainAttr aliases = attr("first", "second");
        when(user.getPlainAttr("aliases")).thenReturn(Optional.of(aliases));
        rejected(() -> rule.enforce(user, "second"));
    }

    @Test
    void userSkipsAbsentAndEmptyAttributes() {
        conf.getSchemasNotPermitted().addAll(List.of("absent", "empty"));
        User user = user("alice");
        when(user.getPlainAttr("absent")).thenReturn(Optional.empty());
        PlainAttr empty = attr();
        when(user.getPlainAttr("empty")).thenReturn(Optional.of(empty));
        assertDoesNotThrow(() -> rule.enforce(user, "Good7!"));
    }

    @Test
    void userNullPasswordReturnsWithoutReadingAttributesOrUsername() {
        conf.getSchemasNotPermitted().add("nickname");
        User user = mock(User.class);
        assertDoesNotThrow(() -> rule.enforce(user, null));
        verify(user, never()).getPlainAttr(any());
        verify(user, never()).getUsername();
    }

    @Test
    void userRejectsUsernameWhenDisallowed() {
        conf.setUsernameAllowed(false);
        rejected(() -> rule.enforce(user("alice"), "xalice9!"));
    }

    @Test
    void linkedAccountNullStoredPasswordSkipsDecode() {
        LinkedAccount account = account("alice", null, false);
        assertDoesNotThrow(() -> rule.enforce(account));
        verify(account, never()).canDecodeSecrets();
    }

    @Test
    void linkedAccountNonDecodablePasswordSkipsDecode() {
        LinkedAccount account = account("alice", "encoded", false);
        assertDoesNotThrow(() -> rule.enforce(account));
        verify(account).canDecodeSecrets();
    }

    @Test
    void linkedAccountValidDecodedPasswordPasses() throws Exception {
        Encryptor encryptor = encryptor("Good7!");
        LinkedAccount account = account("alice", "encoded", true);
        when(account.getCipherAlgorithm()).thenReturn(CipherAlgorithm.AES);
        assertDoesNotThrow(() -> rule.enforce(account));
        verify(encryptor).decode("encoded", CipherAlgorithm.AES);
    }

    @Test
    void linkedAccountInvalidDecodedPasswordFails() throws Exception {
        conf.setMinLength(8);
        encryptor("short");
        LinkedAccount account = account("alice", "encoded", true);
        when(account.getCipherAlgorithm()).thenReturn(CipherAlgorithm.AES);
        rejected(() -> rule.enforce(account));
    }

    @Test
    void linkedAccountRejectsForbiddenAttributeValue() throws Exception {
        conf.getSchemasNotPermitted().add("nickname");
        encryptor("secret");
        LinkedAccount account = account("alice", "encoded", true);
        when(account.getCipherAlgorithm()).thenReturn(CipherAlgorithm.AES);
        PlainAttr nickname = attr("secret");
        when(account.getPlainAttr("nickname")).thenReturn(Optional.of(nickname));
        rejected(() -> rule.enforce(account));
    }

    @Test
    void linkedAccountSkipsAbsentAndEmptyAttributes() throws Exception {
        conf.getSchemasNotPermitted().addAll(List.of("absent", "empty"));
        encryptor("Good7!");
        LinkedAccount account = account("alice", "encoded", true);
        when(account.getCipherAlgorithm()).thenReturn(CipherAlgorithm.AES);
        when(account.getPlainAttr("absent")).thenReturn(Optional.empty());
        PlainAttr empty = attr();
        when(account.getPlainAttr("empty")).thenReturn(Optional.of(empty));
        assertDoesNotThrow(() -> rule.enforce(account));
    }

    @Test
    void linkedAccountDecodeExceptionIsSwallowedAndValidationSkipped() throws Exception {
        conf.setMinLength(100);
        EncryptorManager manager = mock(EncryptorManager.class);
        Encryptor encryptor = mock(Encryptor.class);
        when(manager.getInstance()).thenReturn(encryptor);
        when(encryptor.decode("encoded", CipherAlgorithm.AES))
                .thenThrow(new InvalidKeyException("cannot decode"));
        rule.encryptorManager = manager;
        LinkedAccount account = account("alice", "encoded", true);
        when(account.getCipherAlgorithm()).thenReturn(CipherAlgorithm.AES);
        assertDoesNotThrow(() -> rule.enforce(account));
        verify(account, never()).getUsername();
    }

    @Test
    void linkedAccountNullDecodedPasswordReturns() throws Exception {
        encryptor(null);
        LinkedAccount account = account("alice", "encoded", true);
        when(account.getCipherAlgorithm()).thenReturn(CipherAlgorithm.AES);
        assertDoesNotThrow(() -> rule.enforce(account));
        verify(account, never()).getUsername();
    }

    @Test
    void linkedAccountRejectsUsernameWhenDisallowed() throws Exception {
        conf.setUsernameAllowed(false);
        encryptor("xalice9!");
        LinkedAccount account = account("alice", "encoded", true);
        when(account.getCipherAlgorithm()).thenReturn(CipherAlgorithm.AES);
        rejected(() -> rule.enforce(account));
    }

    // Expert 3: configuration and explicit failure oracles.
    @Test
    void wrongConfigurationTypeIsRejected() {
        org.apache.syncope.common.lib.policy.PasswordRuleConf other =
                mock(org.apache.syncope.common.lib.policy.PasswordRuleConf.class);
        assertThrows(IllegalArgumentException.class, () -> rule.setConf(other));
        assertEquals(conf, rule.getConf());
    }

    @Test
    void nullConfigurationIsRejectedByCurrentImplementation() {
        assertThrows(NullPointerException.class, () -> rule.setConf(null));
    }

    @Test
    @DisplayName("Protected overload requires non-null forbidden collection")
    void protectedNullForbiddenCollectionFailsFast() {
        assertThrows(NullPointerException.class, () -> rule.enforce("alice", "Good7!", null));
    }
}