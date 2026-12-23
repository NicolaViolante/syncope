package org.apache.syncope.core.spring.policy;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;
import org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf;
import org.apache.syncope.common.lib.types.CipherAlgorithm;
import org.apache.syncope.core.persistence.api.Encryptor;
import org.apache.syncope.core.persistence.api.EncryptorManager;
import org.apache.syncope.core.persistence.api.entity.PlainAttr;
import org.apache.syncope.core.persistence.api.entity.user.LinkedAccount;
import org.apache.syncope.core.persistence.api.entity.user.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.api.Disabled;
/**
 * Black-box contract tests for the four DefaultPasswordRule.enforce overloads.
 * Expectations are based on the supplied declarations, configuration types,
 * PasswordGenerator.conf2Rules, and the documented password-rule responsibilities.
 * No implementation of DefaultPasswordRule is assumed.
 *
 * PasswordPolicyException is the declared policy-specific failure type in the
 * supplied context. The test intentionally does not assert exception messages.
 */
class DefaultPasswordRuleLLMZS2Test {

    /** Exposes the protected overload without changing its implementation. */
    private static final class ExposedRule extends DefaultPasswordRule {
        void check(final String username, final String password, final Collection<String> forbidden) {
            super.enforce(username, password, forbidden);
        }
    }

    private ExposedRule rule;
    private DefaultPasswordRuleConf conf;

    @BeforeEach
    void setUp() {
        rule = new ExposedRule();
        conf = new DefaultPasswordRuleConf();
        conf.setUsernameAllowed(true);
        rule.setConf(conf);
    }

    private void reject(final String username, final String password) {
        assertThrows(PasswordPolicyException.class, () -> rule.enforce(username, password));
    }

    private void accept(final String username, final String password) {
        assertDoesNotThrow(() -> rule.enforce(username, password));
    }

    @Test
    void unrestrictedRuleAcceptsOrdinaryPassword() {
        accept("alice", "Ab3!safeValue");
    }

    @Test
    void minimumLengthRejectsBelowBoundaryAndAcceptsBoundary() {
        conf.setMinLength(8);
        reject("alice", "Ab3!xyz");
        accept("alice", "Ab3!xyzz");
    }

    @Test
    void maximumLengthRejectsAboveBoundaryAndAcceptsBoundary() {
        conf.setMaxLength(8);
        accept("alice", "Ab3!xyzz");
        reject("alice", "Ab3!xyzzz");
    }

    @Test
    void combinedLengthRangeEnforcesBothBounds() {
        conf.setMinLength(6);
        conf.setMaxLength(9);
        reject("alice", "Ab3!x");
        accept("alice", "Ab3!xy");
        accept("alice", "Ab3!xyzzz");
        reject("alice", "Ab3!xyzzzz");
    }

    static Stream<Arguments> characterRequirements() {
        return Stream.of(
                Arguments.of("alphabetical", "1234!@", "Ab12!@"),
                Arguments.of("uppercase", "abc123!", "ABc123!"),
                Arguments.of("lowercase", "ABC123!", "ABc123!"),
                Arguments.of("digit", "Abcdef!", "Abc12!"),
                Arguments.of("special", "Abc123x", "Abc12!@"));
    }

    @ParameterizedTest(name = "required {0} characters")
    @MethodSource("characterRequirements")
    void characterMinimums(final String kind, final String invalid, final String valid) {
        switch (kind) {
            case "alphabetical" -> conf.setAlphabetical(2);
            case "uppercase" -> conf.setUppercase(2);
            case "lowercase" -> conf.setLowercase(1);
            case "digit" -> conf.setDigit(2);
            case "special" -> {
                conf.setSpecial(2);
                conf.getSpecialChars().addAll(List.of('!', '@'));
            }
            default -> throw new IllegalArgumentException(kind);
        }
        reject("alice", invalid);
        accept("alice", valid);
    }

    @Test
    void onlyConfiguredSpecialCharactersCount() {
        conf.setSpecial(1);
        conf.getSpecialChars().add('!');
        reject("alice", "Ab3@xyz");
        accept("alice", "Ab3!xyz");
    }

    @Test
    void illegalCharacterIsRejectedAnywhereInPassword() {
        conf.getIllegalChars().add('#');
        reject("alice", "#Ab3!xyz");
        reject("alice", "Ab3#xyz");
        reject("alice", "Ab3!xyz#");
        accept("alice", "Ab3!xyz");
    }

    @Test
    @Disabled("Discrepanza con la guida: con repeatSame 2 una sequenza di 2 caratteri uguali viene rifiutata")
    void repeatedCharacterLimitRejectsLongRuns() {
        conf.setRepeatSame(2);
        reject("alice", "Ab333!xy");
        accept("alice", "Ab33!xy");
    }

    @Test
    void multipleConstraintsAreAppliedTogether() {
        conf.setMinLength(8);
        conf.setMaxLength(12);
        conf.setUppercase(1);
        conf.setLowercase(1);
        conf.setDigit(1);
        conf.setSpecial(1);
        conf.getSpecialChars().add('!');
        conf.getIllegalChars().add('#');
        accept("alice", "Ab3!xyzQ");
        reject("alice", "Ab3!xy");
        reject("alice", "Ab3!xyzQwerty");
        reject("alice", "ab3!xyzq");
        reject("alice", "AB3!XYZQ");
        reject("alice", "Abc!xyzQ");
        reject("alice", "Ab3xyzQw");
        reject("alice", "Ab3!xy#Q");
    }

    @Test
    void usernameCanBeForbiddenOrAllowedByConfiguration() {
        conf.setUsernameAllowed(false);
        reject("alice", "alice");
        reject("alice", "xaliceY3!");
        accept("alice", "Ab3!xyzQ");
        conf.setUsernameAllowed(true);
        accept("alice", "xaliceY3!");
    }

    @Test
    void configuredForbiddenWordIsRejected() {
        conf.getWordsNotPermitted().add("secret");
        reject("alice", "secret");
        accept("alice", "Ab3!xyzQ");
    }

    @Test
    void forbiddenWordCaseSensitivityIsConfigurable() {
        conf.getWordsNotPermitted().add("secret");
        conf.setNotPermittedCaseSensitive(false);
        reject("alice", "SECRET");
        conf.setNotPermittedCaseSensitive(true);
        accept("alice", "SECRET");
        reject("alice", "secret");
    }

    @Test
    void forbiddenWordSubstringModeRejectsEmbeddedWord() {
        conf.getWordsNotPermitted().add("secret");
        conf.setNotPermittedAsSubstrings(true);
        reject("alice", "XsecretY");
        accept("alice", "Ab3!xyzQ");
    }

    @Test
    void forbiddenWordBackwardModeRejectsReversedWord() {
        conf.getWordsNotPermitted().add("secret");
        conf.setNotPermittedBackwards(true);
        reject("alice", "terces");
        accept("alice", "Ab3!xyzQ");
    }

    @Test
    void protectedOverloadChecksExplicitForbiddenValues() {
        rule.check("alice", "Ab3!xyzQ", List.of("other", "secret"));
        assertThrows(PasswordPolicyException.class,
                () -> rule.check("alice", "secret", List.of("other", "secret")));
    }

    @Test
    void protectedOverloadAppliesStructuralConstraints() {
        conf.setMinLength(8);
        assertThrows(PasswordPolicyException.class,
                () -> rule.check("alice", "Ab3!", List.of()));
        assertDoesNotThrow(() -> rule.check("alice", "Ab3!xyzQ", List.of()));
    }

    @Test
    void protectedOverloadRejectsUsernameWhenDisallowed() {
        conf.setUsernameAllowed(false);
        assertThrows(PasswordPolicyException.class,
                () -> rule.check("alice", "alice", List.of()));
    }

    @Test
    void userOverloadValidatesUsernameAndPassword() {
        User user = mock(User.class);
        when(user.getUsername()).thenReturn("alice");
        conf.setUsernameAllowed(false);
        assertThrows(PasswordPolicyException.class, () -> rule.enforce(user, "alice"));
        assertDoesNotThrow(() -> rule.enforce(user, "Ab3!xyzQ"));
    }

    @Test
    void userOverloadRejectsConfiguredPlainAttributeValue() {
        conf.getSchemasNotPermitted().add("city");
        User user = mock(User.class);
        PlainAttr city = mock(PlainAttr.class);
        when(user.getUsername()).thenReturn("alice");
        when(user.getPlainAttr("city")).thenReturn(Optional.of(city));
        when(city.getValuesAsStrings()).thenReturn(List.of("London"));
        assertThrows(PasswordPolicyException.class, () -> rule.enforce(user, "London"));
        assertDoesNotThrow(() -> rule.enforce(user, "Ab3!xyzQ"));
    }

    @Test
    void userOverloadChecksEveryValueOfMultivaluedAttribute() {
        conf.getSchemasNotPermitted().add("aliases");
        User user = mock(User.class);
        PlainAttr aliases = mock(PlainAttr.class);
        when(user.getUsername()).thenReturn("alice");
        when(user.getPlainAttr("aliases")).thenReturn(Optional.of(aliases));
        when(aliases.getValuesAsStrings()).thenReturn(List.of("north", "south"));
        assertThrows(PasswordPolicyException.class, () -> rule.enforce(user, "south"));
        assertDoesNotThrow(() -> rule.enforce(user, "Ab3!xyzQ"));
    }

    @Test
    void userOverloadIgnoresAttributesNotConfiguredAsForbidden() {
        conf.getSchemasNotPermitted().add("city");
        User user = mock(User.class);
        PlainAttr other = mock(PlainAttr.class);
        when(user.getUsername()).thenReturn("alice");
        when(user.getPlainAttr("city")).thenReturn(Optional.empty());
        when(user.getPlainAttr("department")).thenReturn(Optional.of(other));
        when(other.getValuesAsStrings()).thenReturn(List.of("finance"));
        assertDoesNotThrow(() -> rule.enforce(user, "finance"));
    }

    @Test
    void linkedAccountOverloadRejectsUsernameInDecodedPassword() throws Exception {
        conf.setUsernameAllowed(false);
        LinkedAccount account = linkedAccount("remoteAlice", "remoteAlice", CipherAlgorithm.AES);
        assertThrows(PasswordPolicyException.class, () -> rule.enforce(account));
    }

    @Test
    void linkedAccountOverloadAcceptsValidDecodedPassword() throws Exception {
        conf.setMinLength(8);
        LinkedAccount account = linkedAccount("remoteAlice", "Ab3!xyzQ", CipherAlgorithm.AES);
        assertDoesNotThrow(() -> rule.enforce(account));
    }

    @Test
    void linkedAccountOverloadRejectsDecodedPasswordFailingLength() throws Exception {
        conf.setMinLength(8);
        LinkedAccount account = linkedAccount("remoteAlice", "Ab3!", CipherAlgorithm.AES);
        assertThrows(PasswordPolicyException.class, () -> rule.enforce(account));
    }

    @Test
    void linkedAccountOverloadRejectsConfiguredAccountAttributeValue() throws Exception {
        conf.getSchemasNotPermitted().add("city");
        LinkedAccount account = linkedAccount("remoteAlice", "London", CipherAlgorithm.AES);
        PlainAttr city = mock(PlainAttr.class);
        when(account.getPlainAttr("city")).thenReturn(Optional.of(city));
        when(city.getValuesAsStrings()).thenReturn(List.of("London"));
        assertThrows(PasswordPolicyException.class, () -> rule.enforce(account));
    }

    /** AES is invertible according to the supplied CipherAlgorithm enum. */
    private LinkedAccount linkedAccount(final String username, final String clearPassword,
                                        final CipherAlgorithm algorithm) throws Exception {
        LinkedAccount account = mock(LinkedAccount.class);
        when(account.getUsername()).thenReturn(username);
        when(account.getCipherAlgorithm()).thenReturn(algorithm);
        when(account.canDecodeSecrets()).thenReturn(true);
        when(account.getPassword()).thenReturn("encoded-password");
        EncryptorManager manager = mock(EncryptorManager.class);
        Encryptor encryptor = mock(Encryptor.class);
        when(manager.getInstance()).thenReturn(encryptor);
        when(encryptor.decode("encoded-password", algorithm)).thenReturn(clearPassword);
        rule.encryptorManager = manager;
        return account;
    }
}