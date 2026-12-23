package org.apache.syncope.core.spring.policy;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.security.InvalidKeyException;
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
import org.junit.jupiter.api.Test;

/**
 * Unit tests for all four DefaultPasswordRule.enforce overloads.
 * Place in core/spring/src/test/java/org/apache/syncope/core/spring/policy/.
 * Requires JUnit Jupiter, Mockito and the normal Syncope test runtime classpath,
 * including passay.properties used by DefaultPasswordRule's constructor.
 */
class DefaultPasswordRuleLLMZS3Test {

    private DefaultPasswordRule rule;
    private DefaultPasswordRuleConf conf;

    @BeforeEach
    void setUp() {
        rule = new DefaultPasswordRule();
        conf = new DefaultPasswordRuleConf();
        rule.setConf(conf);
    }

    private void accepted(final String password) {
        assertDoesNotThrow(() -> rule.enforce("alice", password, Set.of()));
    }

    private void rejected(final String password) {
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce("alice", password, Set.of()));
    }

    @Test
    void protectedEnforceAcceptsPasswordWithNoConstraintsOrForbiddenValues() {
        accepted("Anything123!");
    }

    @Test
    void protectedEnforceAcceptsNullUsername() {
        assertDoesNotThrow(() -> rule.enforce(null, "Valid123!", Set.of()));
    }

    @Test
    void protectedEnforceEnforcesMinimumLengthAtBoundary() {
        conf.setMinLength(8);
        accepted("12345678");
        rejected("1234567");
    }

    @Test
    void protectedEnforceEnforcesMaximumLengthAtBoundary() {
        conf.setMaxLength(8);
        accepted("12345678");
        rejected("123456789");
    }

    @Test
    void protectedEnforceEnforcesAlphabeticCount() {
        conf.setAlphabetical(3);
        accepted("abc12");
        rejected("ab123");
    }

    @Test
    void protectedEnforceEnforcesUppercaseCount() {
        conf.setUppercase(2);
        accepted("ABc123");
        rejected("Abc123");
    }

    @Test
    void protectedEnforceEnforcesLowercaseCount() {
        conf.setLowercase(2);
        accepted("abC123");
        rejected("aBC123");
    }

    @Test
    void protectedEnforceEnforcesDigitCount() {
        conf.setDigit(2);
        accepted("abc12");
        rejected("abc1");
    }

    @Test
    void protectedEnforceEnforcesConfiguredSpecialCharacters() {
        conf.setSpecial(2);
        conf.getSpecialChars().addAll(List.of('!', '@'));
        accepted("abc!@123");
        rejected("abc!#123");
    }

    @Test
    void protectedEnforceRejectsIllegalCharacters() {
        conf.getIllegalChars().addAll(List.of(' ', '#'));
        accepted("abc!123");
        rejected("abc#123");
        rejected("abc 123");
    }

    @Test
    void protectedEnforceRejectsExcessiveRepeatedCharacters() {
        conf.setRepeatSame(2);
        accepted("ab12cd");
        rejected("aaa12cd");
    }

    @Test
    void protectedEnforceRejectsUsernameWhenDisallowed() {
        conf.setUsernameAllowed(false);
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce("alice", "alice", Set.of()));
        assertDoesNotThrow(() -> rule.enforce("alice", "unrelated123", Set.of()));
    }

    @Test
    void protectedEnforceAllowsUsernameWhenConfigured() {
        conf.setUsernameAllowed(true);
        assertDoesNotThrow(() -> rule.enforce("alice", "alice", Set.of()));
    }

    @Test
    void protectedEnforceRejectsConfiguredForbiddenWord() {
        conf.getWordsNotPermitted().add("secret");
        rejected("secret");
        accepted("different");
    }

    @Test
    void protectedEnforceRejectsAdditionalForbiddenValue() {
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce("alice", "orchid", List.of("orchid")));
        assertDoesNotThrow(() -> rule.enforce("alice", "different", List.of("orchid")));
    }

    @Test
    void protectedEnforceRespectsCaseInsensitiveForbiddenValues() {
        conf.setNotPermittedCaseSensitive(false);
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce("alice", "ORCHID", List.of("orchid")));
    }

    @Test
    void protectedEnforceRespectsCaseSensitiveForbiddenValues() {
        conf.setNotPermittedCaseSensitive(true);
        assertDoesNotThrow(() -> rule.enforce("alice", "ORCHID", List.of("orchid")));
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce("alice", "orchid", List.of("orchid")));
    }

    @Test
    void protectedEnforceRejectsForbiddenSubstringWhenEnabled() {
        conf.setNotPermittedAsSubstrings(true);
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce("alice", "xxorchidyy", List.of("orchid")));
    }

    @Test
    void protectedEnforceDoesNotRejectSubstringWhenDisabled() {
        conf.setNotPermittedAsSubstrings(false);
        assertDoesNotThrow(() -> rule.enforce("alice", "xxorchidyy", List.of("orchid")));
    }

    @Test
    void protectedEnforceRejectsReversedForbiddenWordWhenEnabled() {
        conf.setNotPermittedBackwards(true);
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce("alice", "dihcro", List.of("orchid")));
    }

    @Test
    void protectedEnforceHandlesDuplicateForbiddenValues() {
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce("alice", "orchid", List.of("orchid", "orchid")));
    }

    @Test
    void protectedEnforceReportsPolicyViolationMessage() {
        conf.setMinLength(10);
        PasswordPolicyException ex = assertThrows(PasswordPolicyException.class,
                () -> rule.enforce("alice", "short", Set.of()));
        assertNotNull(ex.getMessage());
        assertFalse(ex.getMessage().isBlank());
    }

    @Test
    void protectedEnforceAppliesMultipleConstraintsTogether() {
        conf.setMinLength(8);
        conf.setUppercase(1);
        conf.setLowercase(1);
        conf.setDigit(1);
        conf.setSpecial(1);
        conf.getSpecialChars().add('!');
        accepted("GoodPass1!");
        rejected("goodpass1!");
        rejected("GoodPass!");
        rejected("GoodPass1");
    }

    @Test
    void publicStringEnforceSkipsNullPassword() {
        conf.setMinLength(20);
        assertDoesNotThrow(() -> rule.enforce("alice", (String) null));
    }

    @Test
    void publicStringEnforceValidatesNonNullPassword() {
        conf.setMinLength(8);
        assertDoesNotThrow(() -> rule.enforce("alice", "abcdefgh"));
        assertThrows(PasswordPolicyException.class, () -> rule.enforce("alice", "short"));
    }

    @Test
    void publicStringEnforceRejectsForbiddenUsername() {
        conf.setUsernameAllowed(false);
        assertThrows(PasswordPolicyException.class, () -> rule.enforce("alice", "alice"));
    }

    @Test
    void userEnforceSkipsNullPasswordWithoutReadingUser() {
        assertDoesNotThrow(() -> rule.enforce((User) null, null));
    }

    @Test
    void userEnforceRejectsUsername() {
        conf.setUsernameAllowed(false);
        User user = mock(User.class);
        when(user.getUsername()).thenReturn("alice");
        assertThrows(PasswordPolicyException.class, () -> rule.enforce(user, "alice"));
    }

    @Test
    void userEnforceRejectsValueFromConfiguredSchema() {
        conf.getSchemasNotPermitted().add("city");
        User user = mock(User.class);
        when(user.getUsername()).thenReturn("alice");
        PlainAttr plainAttr1 = attr("Rome", "Paris");
        when(user.getPlainAttr("city")).thenReturn(Optional.of(plainAttr1));
        assertThrows(PasswordPolicyException.class, () -> rule.enforce(user, "Paris"));
        assertDoesNotThrow(() -> rule.enforce(user, "Berlin"));
    }

    @Test
    void userEnforceIgnoresAbsentAndEmptyAttributes() {
        conf.getSchemasNotPermitted().addAll(List.of("absent", "empty"));
        User user = mock(User.class);
        when(user.getUsername()).thenReturn("alice");
        when(user.getPlainAttr("absent")).thenReturn(Optional.empty());
        PlainAttr plainAttr2 = attr();
        when(user.getPlainAttr("empty")).thenReturn(Optional.of(plainAttr2));
        assertDoesNotThrow(() -> rule.enforce(user, "Valid123!"));
    }

    @Test
    void userEnforceCollectsValuesAcrossMultipleSchemas() {
        conf.getSchemasNotPermitted().addAll(List.of("city", "department"));
        User user = mock(User.class);
        when(user.getUsername()).thenReturn("alice");
        PlainAttr plainAttr3 = attr("Rome");
        when(user.getPlainAttr("city")).thenReturn(Optional.of(plainAttr3));
        PlainAttr plainAttr4 = attr("Finance");
        when(user.getPlainAttr("department")).thenReturn(Optional.of(plainAttr4));
        assertThrows(PasswordPolicyException.class, () -> rule.enforce(user, "Finance"));
        assertThrows(PasswordPolicyException.class, () -> rule.enforce(user, "Rome"));
    }

    @Test
    void userEnforceDoesNotInspectUnconfiguredAttributes() {
        User user = mock(User.class);
        when(user.getUsername()).thenReturn("alice");
        assertDoesNotThrow(() -> rule.enforce(user, "Valid123!"));
        verify(user, never()).getPlainAttr("city");
    }

    @Test
    void linkedAccountSkipsMissingStoredPassword() {
        LinkedAccount account = mock(LinkedAccount.class);
        assertDoesNotThrow(() -> rule.enforce(account));
        verify(account, never()).canDecodeSecrets();
    }

    @Test
    void linkedAccountSkipsNonDecodablePassword() {
        LinkedAccount account = mock(LinkedAccount.class);
        when(account.getPassword()).thenReturn("encoded");
        when(account.canDecodeSecrets()).thenReturn(false);
        assertDoesNotThrow(() -> rule.enforce(account));
        verify(account, never()).getUsername();
    }

    @Test
    void linkedAccountDecodesAndValidatesPassword() throws Exception {
        conf.setMinLength(8);
        LinkedAccount account = mock(LinkedAccount.class);
        EncryptorManager manager = mock(EncryptorManager.class);
        Encryptor encryptor = mock(Encryptor.class);
        rule.encryptorManager = manager;
        when(manager.getInstance()).thenReturn(encryptor);
        when(account.getPassword()).thenReturn("ciphertext");
        when(account.canDecodeSecrets()).thenReturn(true);
        when(account.getCipherAlgorithm()).thenReturn(CipherAlgorithm.AES);
        when(account.getUsername()).thenReturn("alice");
        when(encryptor.decode("ciphertext", CipherAlgorithm.AES)).thenReturn("short");
        assertThrows(PasswordPolicyException.class, () -> rule.enforce(account));
        verify(encryptor).decode("ciphertext", CipherAlgorithm.AES);
    }

    @Test
    void linkedAccountAcceptsValidDecodedPassword() throws Exception {
        conf.setMinLength(8);
        LinkedAccount account = decodableAccount("Valid123!");
        assertDoesNotThrow(() -> rule.enforce(account));
    }

    @Test
    void linkedAccountRejectsConfiguredAttributeValue() throws Exception {
        conf.getSchemasNotPermitted().add("city");
        LinkedAccount account = decodableAccount("Rome");
        PlainAttr plainAttr5 = attr("Rome");
        when(account.getPlainAttr("city")).thenReturn(Optional.of(plainAttr5));
        assertThrows(PasswordPolicyException.class, () -> rule.enforce(account));
    }

    @Test
    void linkedAccountIgnoresAbsentAndEmptyAttributes() throws Exception {
        conf.getSchemasNotPermitted().addAll(List.of("missing", "empty"));
        LinkedAccount account = decodableAccount("Valid123!");
        when(account.getPlainAttr("missing")).thenReturn(Optional.empty());
        PlainAttr plainAttr6 = attr();
        when(account.getPlainAttr("empty")).thenReturn(Optional.of(plainAttr6));
        assertDoesNotThrow(() -> rule.enforce(account));
    }

    @Test
    void linkedAccountRejectsUsernameInDecodedPassword() throws Exception {
        conf.setUsernameAllowed(false);
        LinkedAccount account = decodableAccount("alice");
        assertThrows(PasswordPolicyException.class, () -> rule.enforce(account));
    }

    @Test
    void linkedAccountSkipsDecodeException() throws Exception {
        LinkedAccount account = mock(LinkedAccount.class);
        EncryptorManager manager = mock(EncryptorManager.class);
        Encryptor encryptor = mock(Encryptor.class);
        rule.encryptorManager = manager;
        when(manager.getInstance()).thenReturn(encryptor);
        when(account.getPassword()).thenReturn("bad-ciphertext");
        when(account.canDecodeSecrets()).thenReturn(true);
        when(account.getCipherAlgorithm()).thenReturn(CipherAlgorithm.AES);
        when(encryptor.decode("bad-ciphertext", CipherAlgorithm.AES))
                .thenThrow(new InvalidKeyException("invalid key"));
        assertDoesNotThrow(() -> rule.enforce(account));
        verify(account, never()).getUsername();
    }

    @Test
    void linkedAccountSkipsNullDecodedPassword() throws Exception {
        LinkedAccount account = decodableAccount(null);
        assertDoesNotThrow(() -> rule.enforce(account));
        verify(account, never()).getUsername();
    }

    private static PlainAttr attr(final String... values) {
        PlainAttr attr = mock(PlainAttr.class);
        when(attr.getValuesAsStrings()).thenReturn(List.of(values));
        return attr;
    }

    private LinkedAccount decodableAccount(final String decoded) throws Exception {
        LinkedAccount account = mock(LinkedAccount.class);
        EncryptorManager manager = mock(EncryptorManager.class);
        Encryptor encryptor = mock(Encryptor.class);
        rule.encryptorManager = manager;
        when(manager.getInstance()).thenReturn(encryptor);
        when(account.getPassword()).thenReturn("ciphertext");
        when(account.canDecodeSecrets()).thenReturn(true);
        when(account.getCipherAlgorithm()).thenReturn(CipherAlgorithm.AES);
        when(account.getUsername()).thenReturn("alice");
        when(encryptor.decode("ciphertext", CipherAlgorithm.AES)).thenReturn(decoded);
        return account;
    }
}