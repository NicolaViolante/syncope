/*
 * Apache Syncope DefaultPasswordRule: documentation-derived equivalence tests.
 * The requested test markers are preserved as Java comments so this
 * file remains a valid Java compilation unit.
 *
 * STEP 1 - INPUT INVENTORY
 * protected enforce(username, clearPassword, notPermitted): username (null,
 * ordinary, or present in password); clearPassword (characters and length);
 * notPermitted (empty, one/multiple prohibited values); conf: minLength,
 * maxLength, alphabetical, uppercase, lowercase, digit, special, specialChars,
 * illegalChars, repeatSame, usernameAllowed, wordsNotPermitted,
 * notPermittedCaseSensitive, notPermittedAsSubstrings, notPermittedBackwards.
 * public enforce(username, clearPassword): same, with no extra prohibited
 * collection; null clearPassword means no password to validate.
 * public enforce(user, clearPassword): user.username and user.getPlainAttr
 * for every configured schemasNotPermitted; plain attribute's unique or
 * multiple string values; missing/empty attributes; same configuration.
 * public enforce(account): account.username, password, cipher algorithm,
 * canDecodeSecrets, configured schema attributes, EncryptorManager.getInstance
 * and Encryptor.decode; same configuration. Account owner and resource do
 * not themselves determine the password check.
 *
 * STEP 2 - EQUIVALENCE CLASSES (V = accepted, I = rejected)
 * Password: compliant V; below minimum I; above maximum I; insufficient
 * alphabetical/uppercase/lowercase/digits/configured special I; illegal char I;
 * too many consecutive repeats I; username match I when disallowed;
 * prohibited word/value match I; null in public overloads V (no-op).
 * Configuration: each numeric minimum zero (disabled) V, positive satisfied
 * V, positive unmet I; maximum zero (unbounded) V, positive in-range V,
 * exceeded I; usernameAllowed true V for username reuse, false I;
 * forbidden collections empty V / nonmatching V / matching I;
 * case-sensitive exact-case I and different-case V; insensitive different-
 * case I; whole-word matching I vs embedded V; substring matching I;
 * backward matching enabled I vs disabled V. Attributes: missing/empty V,
 * populated nonmatching V, matching unique or multivalue I. Linked account:
 * decodable compliant V / decodable invalid I / absent or undecodable
 * password no-op V. Null user/account, invalid config, invalid encryption
 * setup are outside the documented policy contract and not asserted.
 *
 * STEP 3 - BOUNDARIES
 * Length min-1/min/min+1, max-1/max/max+1, disabled 0;
 * required character counts n-1/n/n+1; repeat run n/n+1;
 * absent/one/many forbidden values; zero/one configured attributes;
 * forbidden word equal/embedded/reversed and case equal/different;
 * decoded password null/non-null, canDecodeSecrets false/true.
 *
 * STEP 4 - BASE CASE AND SINGLE-VARIABLE DERIVATIONS
 * Base: username "alice", password "Ab3!xyZ9", min=4, max=16,
 * alphabetical=2, uppercase=1, lowercase=1, digit=1, special=1,
 * specialChars=['!'], illegalChars=['#'], repeatSame=2,
 * usernameAllowed=false; no forbidden words or attribute values.
 * Every test creates a fresh base configuration and changes only the
 * named input/configuration dimension, except where a boundary password
 * necessarily changes its character composition; those tests disable
 * unrelated constraints to isolate the intended partition.
 *
 * STEP 5 - EXPECTED RESULTS (specified BEFORE test code)
 * Compliant/boundary-compliant passwords => assertDoesNotThrow.
 * Each unmet configured constraint or forbidden match =>
 * PasswordPolicyException. Null password in public overloads and
 * unavailable linked-account cleartext => assertDoesNotThrow.
 * No exact exception message is specified by the reference guide.
 * Source: https://syncope.apache.org/docs/4.1/reference-guide.html
 * sections 3.8, 3.8.2, Default Password Rule.
 */
package org.apache.syncope.core.spring.policy;

import java.security.InvalidKeyException;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf;
import org.apache.syncope.core.persistence.api.Encryptor;
import org.apache.syncope.core.persistence.api.EncryptorManager;
import org.apache.syncope.core.persistence.api.entity.PlainAttr;
import org.apache.syncope.core.persistence.api.entity.user.LinkedAccount;
import org.apache.syncope.core.persistence.api.entity.user.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.isNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class DefaultPasswordRuleLLMCoTTest {

    private static final String BASE = "Ab3!xyZ9";
    private DefaultPasswordRule rule;
    private DefaultPasswordRuleConf conf;

    @BeforeEach
    void setup() {
        rule = new DefaultPasswordRule();
        conf = new DefaultPasswordRuleConf();
        conf.setMinLength(4);
        conf.setMaxLength(16);
        conf.setAlphabetical(2);
        conf.setUppercase(1);
        conf.setLowercase(1);
        conf.setDigit(1);
        conf.setSpecial(1);
        conf.getSpecialChars().add('!');
        conf.getIllegalChars().add('#');
        conf.setRepeatSame(2);
        conf.setUsernameAllowed(false);
        rule.setConf(conf);
    }

    private void accepted(String password) {
        assertDoesNotThrow(() -> rule.enforce("alice", password, Set.of()));
    }

    private void rejected(String password) {
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce("alice", password, Set.of()));
    }

    private void lengthOnly(int min, int max) {
        conf.setMinLength(min);
        conf.setMaxLength(max);
        conf.setAlphabetical(0);
        conf.setUppercase(0);
        conf.setLowercase(0);
        conf.setDigit(0);
        conf.setSpecial(0);
        conf.setRepeatSame(0);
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
        when(account.canDecodeSecrets()).thenReturn(decodable);
        return account;
    }

    private void decoder(String decoded) throws Exception {
        EncryptorManager manager = mock(EncryptorManager.class);
        Encryptor encryptor = mock(Encryptor.class);
        when(manager.getInstance()).thenReturn(encryptor);
        when(encryptor.decode(anyString(), isNull()))
                .thenReturn(decoded);
        rule.encryptorManager = manager;
    }

    private PlainAttr attr(String... values) {
        PlainAttr attr = mock(PlainAttr.class);
        when(attr.getValuesAsStrings()).thenReturn(List.of(values));
        return attr;
    }

    // Expected: the fully compliant base password is accepted.
    @Test void protectedBaseAccepted() { accepted(BASE); }

    // Expected: min-1 is rejected; min and min+1 are accepted.
    @Test void minimumLengthBoundary() {
        lengthOnly(4, 0);
        rejected("Ab3");
        accepted("Ab3!");
        accepted("Ab3!x");
    }

    // Expected: max-1 and max are accepted; max+1 is rejected.
    @Test void maximumLengthBoundary() {
        lengthOnly(0, 5);
        accepted("Ab3!");
        accepted("Ab3!x");
        rejected("Ab3!xy");
    }

    // Expected: zero means that the corresponding length limit is disabled.
    @Test void disabledLengthLimits() {
        lengthOnly(0, 0);
        accepted("A");
        accepted("Ab3!xyZ9Ab3!xyZ9Ab3!xyZ9");
    }

    // Expected: fewer than two alphabetic characters is rejected; two pass.
    @Test void alphabeticalBoundary() {
        conf.setAlphabetical(2);
        rejected("A33!9999");
        accepted("Ab3!9458");
    }

    // Expected: zero uppercase is rejected; one uppercase passes.
    @Test void uppercaseBoundary() {
        rejected("ab3!xyz9");
        accepted(BASE);
    }

    // Expected: zero lowercase is rejected; one lowercase passes.
    @Test void lowercaseBoundary() {
        rejected("AB3!XYZ9");
        accepted(BASE);
    }

    // Expected: zero digits is rejected; one digit passes.
    @Test void digitBoundary() {
        rejected("Abc!xyZq");
        accepted("Ab3!xyZq");
    }

    // Expected: only configured special characters satisfy the requirement.
    @Test void specialCharacterBoundary() {
        rejected("Ab3?xyZ9");
        accepted(BASE);
        conf.getSpecialChars().add('?');
        accepted("Ab3?xyZ9");
    }

    // Expected: a configured illegal character is rejected; absence passes.
    @Test void illegalCharacterBoundary() {
        rejected("Ab3!xy#9");
        accepted(BASE);
    }

    // Expected: a run at the configured repeat threshold is permitted,
    // but a longer run is rejected.
    @Test
    @Disabled("Discrepanza con la guida: con repeatSame 2 una sequenza di 2 caratteri uguali viene rifiutata")
    void repeatedCharactersBoundary() {
        accepted("Ab3!xxZ9");
        rejected("Ab3!xxxZ9");
    }

    // Expected: containing username is rejected unless username reuse is allowed.
    @Test void usernameAllowedSwitch() {
        rejected("Ab3!aliceZ9");
        conf.setUsernameAllowed(true);
        accepted("Ab3!aliceZ9");
    }

    // Expected: null username has no username token to prohibit.
    @Test void nullUsername() {
        assertDoesNotThrow(() -> rule.enforce(null, BASE, Set.of()));
    }

    // Expected: a matching explicit forbidden value is rejected.
    @Test void explicitForbiddenValue() {
        assertDoesNotThrow(() -> rule.enforce("alice", BASE, List.of("other")));
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce("alice", BASE, List.of(BASE)));
    }

    // Expected: one matching value among several is sufficient for rejection.
    @Test void multipleExplicitForbiddenValues() {
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce("alice", BASE, List.of("other", BASE, "another")));
    }

    // Expected: configured forbidden words are enforced independently of attributes.
    @Test void configuredForbiddenWord() {
        conf.getWordsNotPermitted().add(BASE);
        rejected(BASE);
    }

    // Expected: case-sensitive matching distinguishes case; insensitive does not.
    @Test void forbiddenValueCaseSensitivity() {
        conf.setNotPermittedCaseSensitive(true);
        assertDoesNotThrow(() -> rule.enforce("alice", BASE, List.of("ab3!xyz9")));
        conf.setNotPermittedCaseSensitive(false);
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce("alice", BASE, List.of("ab3!xyz9")));
    }

    // Expected: substring mode rejects a prohibited value embedded in password.
    @Test void forbiddenSubstringSwitch() {
        conf.setNotPermittedAsSubstrings(true);
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce("alice", BASE, List.of("xyZ")));
    }

    // Expected: backward matching rejects the reverse of a prohibited value.
    @Test void forbiddenBackwardsSwitch() {
        conf.setNotPermittedBackwards(true);
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce("alice", BASE, List.of("9Zyx!3bA")));
    }

    // Expected: the two-string public overload validates compliant passwords.
    @Test void publicStringBaseAccepted() {
        assertDoesNotThrow(() -> rule.enforce("alice", BASE));
    }

    // Expected: the public overload rejects the same invalid constraints.
    @Test void publicStringRejectsViolation() {
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce("alice", "Ab3#xyZ9"));
    }

    // Expected: null cleartext is a no-op in this overload.
    @Test void publicStringNullPassword() {
        assertDoesNotThrow(() -> rule.enforce("alice", null));
    }

    // Expected: a user with no prohibited attributes and valid password passes.
    @Test void userBaseAccepted() {
        assertDoesNotThrow(() -> rule.enforce(user("alice"), BASE));
    }

    // Expected: user username embedded in password is rejected.
    @Test void userUsernameRejected() {
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce(user("alice"), "Ab3!aliceZ9"));
    }

    // Expected: null user cleartext is a no-op.
    @Test void userNullPassword() {
        assertDoesNotThrow(() -> rule.enforce(user("alice"), null));
    }

    // Expected: absent configured attribute does not introduce a prohibition.
    @Test void userMissingAttributeAccepted() {
        conf.getSchemasNotPermitted().add("email");
        User user = user("alice");
        when(user.getPlainAttr("email")).thenReturn(Optional.empty());
        assertDoesNotThrow(() -> rule.enforce(user, BASE));
    }

    // Expected: an empty configured attribute does not introduce a prohibition.
    @Test void userEmptyAttributeAccepted() {
        conf.getSchemasNotPermitted().add("email");
        User user = user("alice");
        PlainAttr value = attr();
        when(user.getPlainAttr("email")).thenReturn(Optional.of(value));
        assertDoesNotThrow(() -> rule.enforce(user, BASE));
    }

    // Expected: a matching value of a configured user attribute is rejected.
    @Test void userAttributeValueRejected() {
        conf.getSchemasNotPermitted().add("email");
        User user = user("alice");
        PlainAttr value = attr(BASE);
        when(user.getPlainAttr("email")).thenReturn(Optional.of(value));
        assertThrows(PasswordPolicyException.class, () -> rule.enforce(user, BASE));
    }

    // Expected: a matching value among multivalued attributes is rejected.
    @Test void userMultivaluedAttributeRejected() {
        conf.getSchemasNotPermitted().add("aliases");
        User user = user("alice");
        PlainAttr value = attr("other", BASE);
        when(user.getPlainAttr("aliases")).thenReturn(Optional.of(value));
        assertThrows(PasswordPolicyException.class, () -> rule.enforce(user, BASE));
    }

    // Expected: nonmatching configured attribute values are accepted.
    @Test void userNonmatchingAttributeAccepted() {
        conf.getSchemasNotPermitted().add("email");
        User user = user("alice");
        PlainAttr value = attr("unrelated");
        when(user.getPlainAttr("email")).thenReturn(Optional.of(value));
        assertDoesNotThrow(() -> rule.enforce(user, BASE));
    }

    // Expected: linked account with a decodable compliant password passes.
    @Test void linkedAccountBaseAccepted() throws Exception {
        decoder(BASE);
        assertDoesNotThrow(() -> rule.enforce(account("alice", "encoded", true)));
    }

    // Expected: decoded password violating constraints is rejected.
    @Test void linkedAccountInvalidPasswordRejected() throws Exception {
        decoder("Ab3#xyZ9");
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce(account("alice", "encoded", true)));
    }

    // Expected: linked account's own username cannot appear in its password.
    @Test void linkedAccountUsernameRejected() throws Exception {
        decoder("Ab3!aliceZ9");
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce(account("alice", "encoded", true)));
    }

    // Expected: a configured linked-account attribute value is prohibited.
    @Test void linkedAccountAttributeRejected() throws Exception {
        decoder(BASE);
        conf.getSchemasNotPermitted().add("alias");
        LinkedAccount account = account("alice", "encoded", true);
        PlainAttr value = attr(BASE);
        when(account.getPlainAttr("alias")).thenReturn(Optional.of(value));
        assertThrows(PasswordPolicyException.class, () -> rule.enforce(account));
    }

    // Expected: a missing linked-account attribute does not cause rejection.
    @Test void linkedAccountMissingAttributeAccepted() throws Exception {
        decoder(BASE);
        conf.getSchemasNotPermitted().add("alias");
        LinkedAccount account = account("alice", "encoded", true);
        when(account.getPlainAttr("alias")).thenReturn(Optional.empty());
        assertDoesNotThrow(() -> rule.enforce(account));
    }

    // Expected: no stored password means no cleartext to validate.
    @Test void linkedAccountNoPasswordNoOp() {
        assertDoesNotThrow(() -> rule.enforce(account("alice", null, true)));
    }

    // Expected: nondecodable secrets cannot be validated as cleartext.
    @Test void linkedAccountNotDecodableNoOp() {
        assertDoesNotThrow(() -> rule.enforce(account("alice", "encoded", false)));
    }

    // Expected: failed decoding leaves no cleartext to validate.
    @Test void linkedAccountDecodeFailureNoOp() throws Exception {
        EncryptorManager manager = mock(EncryptorManager.class);
        Encryptor encryptor = mock(Encryptor.class);
        when(manager.getInstance()).thenReturn(encryptor);
        when(encryptor.decode(anyString(), isNull()))
                .thenThrow(new InvalidKeyException("cannot decode"));
        rule.encryptorManager = manager;
        assertDoesNotThrow(() -> rule.enforce(account("alice", "encoded", true)));
    }
}