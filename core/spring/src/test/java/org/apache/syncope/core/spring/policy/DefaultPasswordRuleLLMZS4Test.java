package org.apache.syncope.core.spring.policy;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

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

/** Tests the four password-enforcement entry points using real Passay validation. */
class DefaultPasswordRuleLLMZS4Test {

    private static final String VALID_PASSWORD = "GoodPass7!";

    private DefaultPasswordRule rule;
    private DefaultPasswordRuleConf conf;

    @BeforeEach
    void setUp() {
        rule = new DefaultPasswordRule();
        conf = new DefaultPasswordRuleConf();
        rule.setConf(conf);
    }

    @Test
    void acceptsValidPasswordWithNoAdditionalRestrictions() {
        assertDoesNotThrow(() -> rule.enforce("alice", VALID_PASSWORD, Set.of()));
    }

    @Test
    void acceptsNullUsernameWhenPasswordIsValid() {
        assertDoesNotThrow(() -> rule.enforce(null, VALID_PASSWORD, Set.of()));
    }

    @Test
    void rejectsPasswordEqualToUsernameByDefault() {
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce("SamePassword7!", "SamePassword7!", Set.of()));
    }

    @Test
    void permitsPasswordEqualToUsernameWhenConfigured() {
        conf.setUsernameAllowed(true);
        assertDoesNotThrow(() -> rule.enforce("SamePassword7!", "SamePassword7!", Set.of()));
    }

    @Test
    void enforcesMinimumLengthAtBoundary() {
        conf.setMinLength(8);
        assertDoesNotThrow(() -> rule.enforce("alice", "Abcde12!", Set.of()));
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce("alice", "Abcd12!", Set.of()));
    }

    @Test
    void enforcesMaximumLengthAtBoundary() {
        conf.setMaxLength(8);
        assertDoesNotThrow(() -> rule.enforce("alice", "Abcde12!", Set.of()));
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce("alice", "Abcdef12!", Set.of()));
    }

    @Test
    void enforcesMinimumAlphabeticalCharacters() {
        conf.setAlphabetical(3);
        assertDoesNotThrow(() -> rule.enforce("alice", "Abc12!", Set.of()));
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce("alice", "Ab12!", Set.of()));
    }

    @Test
    void enforcesMinimumUppercaseCharacters() {
        conf.setUppercase(2);
        assertDoesNotThrow(() -> rule.enforce("alice", "ABc12!", Set.of()));
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce("alice", "Abc12!", Set.of()));
    }

    @Test
    void enforcesMinimumLowercaseCharacters() {
        conf.setLowercase(2);
        assertDoesNotThrow(() -> rule.enforce("alice", "Abc12!", Set.of()));
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce("alice", "ABc12!", Set.of()));
    }

    @Test
    void enforcesMinimumDigits() {
        conf.setDigit(2);
        assertDoesNotThrow(() -> rule.enforce("alice", "Abc12!", Set.of()));
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce("alice", "Abc1!", Set.of()));
    }

    @Test
    void enforcesConfiguredSpecialCharacters() {
        conf.setSpecial(2);
        conf.getSpecialChars().addAll(List.of('!', '@'));
        assertDoesNotThrow(() -> rule.enforce("alice", "Abc1!@", Set.of()));
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce("alice", "Abc1!#", Set.of()));
    }

    @Test
    void rejectsIllegalCharacters() {
        conf.getIllegalChars().add('#');
        assertDoesNotThrow(() -> rule.enforce("alice", "Abc1!", Set.of()));
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce("alice", "Abc#1!", Set.of()));
    }

    @Test
    void rejectsExcessiveRepeatedCharacters() {
        conf.setRepeatSame(2);
        assertDoesNotThrow(() -> rule.enforce("alice", "Abc1!", Set.of()));
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce("alice", "Abbb1!", Set.of()));
    }

    @Test
    void rejectsConfiguredForbiddenWord() {
        conf.getWordsNotPermitted().add("Forbidden7!");
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce("alice", "Forbidden7!", Set.of()));
        assertDoesNotThrow(() -> rule.enforce("alice", VALID_PASSWORD, Set.of()));
    }

    @Test
    void rejectsAdditionalForbiddenWordAndIgnoresDuplicates() {
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce("alice", "Secret7!", List.of("Secret7!", "Secret7!")));
        assertDoesNotThrow(() -> rule.enforce("alice", VALID_PASSWORD, List.of("Secret7!")));
    }

    @Test
    void additionalForbiddenWordsRespectCaseSensitivity() {
        conf.setNotPermittedCaseSensitive(true);
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce("alice", "Secret7!", List.of("Secret7!")));
        assertDoesNotThrow(() -> rule.enforce("alice", "secret7!", List.of("Secret7!")));
    }

    @Test
    void additionalForbiddenWordsAreCaseInsensitiveByDefault() {
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce("alice", "secret7!", List.of("Secret7!")));
    }

    @Test
    void rejectsForbiddenSubstringWhenConfigured() {
        conf.setNotPermittedAsSubstrings(true);
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce("alice", "xxSecret7!yy", List.of("Secret7!")));
    }

    @Test
    void rejectsReversedForbiddenWordWhenConfigured() {
        conf.setNotPermittedBackwards(true);
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce("alice", "!7terceS", List.of("Secret7!")));
    }

    @Test
    void publicStringOverloadSkipsNullPassword() {
        assertDoesNotThrow(() -> rule.enforce("alice", (String) null));
    }

    @Test
    void publicStringOverloadEnforcesConfiguredRules() {
        conf.setMinLength(10);
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce("alice", "Short7!"));
        assertDoesNotThrow(() -> rule.enforce("alice", "LongEnough7!"));
    }

    @Test
    void userOverloadSkipsNullPasswordWithoutReadingUser() {
        User user = mock(User.class);
        assertDoesNotThrow(() -> rule.enforce(user, null));
        verify(user, never()).getUsername();
    }

    @Test
    void userOverloadUsesUsernameAndPlainAttributeValues() {
        conf.getSchemasNotPermitted().add("email");
        User user = mock(User.class);
        when(user.getUsername()).thenReturn("alice");
        PlainAttr attr = attribute("Secret7!");
        when(user.getPlainAttr("email")).thenReturn(Optional.of(attr));
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce(user, "Secret7!"));
        assertDoesNotThrow(() -> rule.enforce(user, VALID_PASSWORD));
    }

    @Test
    void userOverloadIgnoresMissingAndEmptyAttributes() {
        conf.getSchemasNotPermitted().addAll(List.of("missing", "empty"));
        User user = mock(User.class);
        when(user.getUsername()).thenReturn("alice");
        when(user.getPlainAttr("missing")).thenReturn(Optional.empty());
        PlainAttr attr = attribute();
        when(user.getPlainAttr("empty")).thenReturn(Optional.of(attr));
        assertDoesNotThrow(() -> rule.enforce(user, VALID_PASSWORD));
    }

    @Test
    void userOverloadChecksEveryValueOfMultivaluedAttribute() {
        conf.getSchemasNotPermitted().add("aliases");
        User user = mock(User.class);
        when(user.getUsername()).thenReturn("alice");
        PlainAttr attr = attribute("Other7!", "Secret7!");
        when(user.getPlainAttr("aliases")).thenReturn(Optional.of(attr));
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce(user, "Secret7!"));
    }

    @Test
    void userOverloadEnforcesUsernameRestriction() {
        User user = mock(User.class);
        when(user.getUsername()).thenReturn("SamePassword7!");
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce(user, "SamePassword7!"));
    }

    @Test
    void linkedAccountSkipsMissingPassword() {
        LinkedAccount account = mock(LinkedAccount.class);
        EncryptorManager manager = mock(EncryptorManager.class);
        rule.encryptorManager = manager;
        assertDoesNotThrow(() -> rule.enforce(account));
        verify(account, never()).canDecodeSecrets();
        verify(manager, never()).getInstance();
    }

    @Test
    void linkedAccountSkipsNonDecodablePassword() {
        LinkedAccount account = mock(LinkedAccount.class);
        EncryptorManager manager = mock(EncryptorManager.class);
        rule.encryptorManager = manager;
        when(account.getPassword()).thenReturn("encoded");
        when(account.canDecodeSecrets()).thenReturn(false);
        assertDoesNotThrow(() -> rule.enforce(account));
        verify(manager, never()).getInstance();
    }

    @Test
    void linkedAccountSkipsPasswordWhenDecodingFails() throws Exception {
        LinkedAccount account = mock(LinkedAccount.class);
        EncryptorManager manager = mock(EncryptorManager.class);
        Encryptor encryptor = mock(Encryptor.class);
        rule.encryptorManager = manager;
        when(account.getPassword()).thenReturn("encoded");
        when(account.canDecodeSecrets()).thenReturn(true);
        when(account.getCipherAlgorithm()).thenReturn(CipherAlgorithm.AES);
        when(manager.getInstance()).thenReturn(encryptor);
        when(encryptor.decode("encoded", CipherAlgorithm.AES))
                .thenThrow(new java.security.InvalidKeyException("bad key"));
        assertDoesNotThrow(() -> rule.enforce(account));
        verify(account, never()).getUsername();
    }

    @Test
    void linkedAccountSkipsPasswordWhenDecoderReturnsNull() throws Exception {
        LinkedAccount account = mock(LinkedAccount.class);
        EncryptorManager manager = mock(EncryptorManager.class);
        Encryptor encryptor = mock(Encryptor.class);
        rule.encryptorManager = manager;
        when(account.getPassword()).thenReturn("encoded");
        when(account.canDecodeSecrets()).thenReturn(true);
        when(account.getCipherAlgorithm()).thenReturn(CipherAlgorithm.AES);
        when(manager.getInstance()).thenReturn(encryptor);
        assertDoesNotThrow(() -> rule.enforce(account));
        verify(account, never()).getUsername();
    }

    @Test
    void linkedAccountValidatesDecodedPassword() throws Exception {
        conf.setMinLength(12);
        LinkedAccount account = decodedAccount("Short7!");
        assertThrows(PasswordPolicyException.class, () -> rule.enforce(account));
    }

    @Test
    void linkedAccountAcceptsValidDecodedPassword() throws Exception {
        LinkedAccount account = decodedAccount(VALID_PASSWORD);
        assertDoesNotThrow(() -> rule.enforce(account));
    }

    @Test
    void linkedAccountEnforcesAttributeRestrictions() throws Exception {
        conf.getSchemasNotPermitted().add("nickname");
        LinkedAccount account = decodedAccount("Secret7!");
        PlainAttr attr = attribute("Secret7!");
        when(account.getPlainAttr("nickname")).thenReturn(Optional.of(attr));
        assertThrows(PasswordPolicyException.class, () -> rule.enforce(account));
    }

    @Test
    void linkedAccountIgnoresMissingAndEmptyAttributes() throws Exception {
        conf.getSchemasNotPermitted().addAll(List.of("missing", "empty"));
        LinkedAccount account = decodedAccount(VALID_PASSWORD);
        when(account.getPlainAttr("missing")).thenReturn(Optional.empty());
        PlainAttr attr = attribute();
        when(account.getPlainAttr("empty")).thenReturn(Optional.of(attr));
        assertDoesNotThrow(() -> rule.enforce(account));
    }

    @Test
    void configurationCanBeRetrieved() {
        assertSame(conf, rule.getConf());
    }

    private static PlainAttr attribute(final String... values) {
        PlainAttr attr = mock(PlainAttr.class);
        when(attr.getValuesAsStrings()).thenReturn(List.of(values));
        return attr;
    }

    private LinkedAccount decodedAccount(final String clearPassword) throws Exception {
        LinkedAccount account = mock(LinkedAccount.class);
        EncryptorManager manager = mock(EncryptorManager.class);
        Encryptor encryptor = mock(Encryptor.class);
        rule.encryptorManager = manager;
        when(account.getUsername()).thenReturn("alice");
        when(account.getPassword()).thenReturn("encoded");
        when(account.canDecodeSecrets()).thenReturn(true);
        when(account.getCipherAlgorithm()).thenReturn(CipherAlgorithm.AES);
        when(manager.getInstance()).thenReturn(encryptor);
        when(encryptor.decode("encoded", CipherAlgorithm.AES)).thenReturn(clearPassword);
        return account;
    }
}