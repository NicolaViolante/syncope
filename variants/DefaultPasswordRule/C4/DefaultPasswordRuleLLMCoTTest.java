###Test START##
        /*
         * Apache Syncope DefaultPasswordRule, JUnit 5 behavioral tests.
         * Source of expected behavior: Apache Syncope 4.1 Reference Guide, sections
         * 3.8 and 3.8.2, and the supplied public configuration/type contracts.
         *
         * STEP 1 - INPUT INVENTORY (method by method)
         * A. enforce(String,String,Collection): username (identity text or null),
         *    clearPassword (candidate text), notPermitted (collection of forbidden
         *    attribute values); conf: minLength, maxLength, alphabetical, uppercase,
         *    lowercase, digit, special, specialChars, illegalChars, repeatSame,
         *    usernameAllowed, wordsNotPermitted, notPermittedCaseSensitive,
         *    notPermittedAsSubstrings, notPermittedBackwards. Passay validator and
         *    message resolver supply the validation outcome / error text.
         * B. enforce(String,String): username, clearPassword, same conf; no additional
         *    attribute-value collection.
         * C. enforce(User,String): user.getUsername(), user.getPlainAttr(schema),
         *    PlainAttr.getValuesAsStrings() for each configured schemasNotPermitted;
         *    clearPassword; same conf and validator.
         * D. enforce(LinkedAccount): account.getPassword(), canDecodeSecrets(),
         *    getCipherAlgorithm(), getUsername(), getPlainAttr(schema), attribute
         *    values; encryptorManager.getInstance().decode(...) outcome; same conf.
         *
         * STEP 2 - EQUIVALENCE CLASSES (V=accepted / I=rejected; N=no validation)
         * Candidate: meets all enabled constraints (V); too short/long, deficient
         * character categories, illegal characters, excessive repeats, contains
         * forbidden username/word/attribute (I); null in public overloads (N).
         * Username: different from password (V), equal or contained when disallowed
         * (I), same when allowed (V), null (no username comparison).
         * Forbidden collection: empty/nonmatching (V), matching (I), duplicate
         * values (same result), case variants controlled by sensitivity, reverse
         * variants controlled by backwards flag, embedded variants controlled by
         * substring flag. Attribute schemas: none, absent, empty (V); matching
         * single or multi-valued attribute (I); nonmatching (V).
         * Numeric thresholds: disabled (0), positive satisfied (V), positive
         * violated (I). Character lists: absent, present but unused (V), used
         * forbidden character (I); specialChars defines qualifying special symbols.
         * Linked account: decodable and valid (V), decodable and invalid (I),
         * absent/undecodable secret or decoding failure (N).
         *
         * STEP 3 - BOUNDARIES
         * Length: min-1/min/min+1, max-1/max/max+1, empty string, zero limit.
         * Category minima: required-1/required/required+1, zero requirement.
         * Repeats: just below / at / above configured consecutive repeat limit.
         * Forbidden text: exact match, embedded, reversed, case-changed, absent;
         * empty versus one versus multiple / duplicate forbidden values.
         * Linked secret: null, present but cannot decode, successful decode,
         * exception from decode; null versus present attribute values.
         *
         * STEP 4 - BASE CASE AND ONE-FACTOR VARIATIONS
         * Baseline: username="alice", password="Abc9!xyz", minLength=4,
         * maxLength=12, alphabetical=1, uppercase=1, lowercase=1, digit=1,
         * special=1 with '!', no forbidden characters/words/attributes,
         * repeatSame=0, usernameAllowed=false, empty forbidden collection.
         * Every test creates fresh rule/config and changes only the named dimension
         * (or the necessary test-specific fixture to isolate that dimension).
         *
         * STEP 5 - EXPECTED RESULTS BEFORE CODE
         * Valid candidate -> no exception. Invalid policy candidate ->
         * PasswordPolicyException. Null password in public overloads -> no exception.
         * Linked account without usable cleartext -> no exception / no enforcement.
         * Each test below states its expected result before executing its action.
         *
         * STEP 6 - IMPLEMENTATION FOLLOWS.
         */
        package org.apache.syncope.core.spring.policy;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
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

class DefaultPasswordRuleLLMCoTTest {

    private static final String BASE = "Abc9!xyz";
    private DefaultPasswordRule rule;
    private DefaultPasswordRuleConf conf;
    private EncryptorManager manager;
    private Encryptor encryptor;

    @BeforeEach
    void setUp() {
        manager = mock(EncryptorManager.class);
        encryptor = mock(Encryptor.class);
        when(manager.getInstance()).thenReturn(encryptor);
        rule = new DefaultPasswordRule(manager);
        conf = new DefaultPasswordRuleConf();
        conf.setMinLength(4);
        conf.setMaxLength(12);
        conf.setAlphabetical(1);
        conf.setUppercase(1);
        conf.setLowercase(1);
        conf.setDigit(1);
        conf.setSpecial(1);
        conf.getSpecialChars().add('!');
        conf.setUsernameAllowed(false);
        rule.setConf(conf);
    }

    private void accepted(String password) {
        assertDoesNotThrow(() -> rule.enforce("alice", password, List.of()));
    }

    private void rejected(String password) {
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce("alice", password, List.of()));
    }

    private static PlainAttr attribute(String... values) {
        PlainAttr attr = mock(PlainAttr.class);
        when(attr.getValuesAsStrings()).thenReturn(List.of(values));
        return attr;
    }

    private static User user(String username, String schema, PlainAttr attr) {
        User user = mock(User.class);
        when(user.getUsername()).thenReturn(username);
        if (schema != null) {
            when(user.getPlainAttr(schema)).thenReturn(Optional.ofNullable(attr));
        }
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

    // Expected: the all-valid baseline is accepted by every applicable overload.
    @Test
    void baselineProtectedAndPublicOverloadsAccept() {
        accepted(BASE);
        assertDoesNotThrow(() -> rule.enforce("alice", BASE));
        assertDoesNotThrow(() -> rule.enforce(user("alice", null, null), BASE));
    }

    // Expected: a null candidate is ignored by the two public password overloads.
    @Test
    void nullPublicPasswordsAreIgnored() {
        assertDoesNotThrow(() -> rule.enforce("alice", null));
        assertDoesNotThrow(() -> rule.enforce(user("alice", null, null), null));
    }

    // Expected: empty and below-minimum candidates fail; exactly minimum passes.
    @Test
    void minimumLengthBoundary() {
        rejected("");
        rejected("A9!");
        accepted("Aa9!");
        accepted("Aa9!x");
    }

    // Expected: exactly maximum passes; maximum+1 fails.
    @Test
    void maximumLengthBoundary() {
        accepted("Aa9!xxxxxxxx"); // 12
        rejected("Aa9!xxxxxxxxx"); // 13
    }

    // Expected: disabling both length bounds permits a shorter valid candidate.
    @Test
    void zeroLengthLimitsDisableLengthRestriction() {
        conf.setMinLength(0);
        conf.setMaxLength(0);
        accepted("Aa9!");
    }

    // Expected: insufficient / exactly sufficient alphabetic characters.
    @Test
    void alphabeticMinimumBoundary() {
        conf.setAlphabetical(3);
        rejected("Ab9!9999");
        accepted(BASE);
    }

    // Expected: zero uppercase characters fails; one or more passes.
    @Test
    void uppercaseMinimumBoundary() {
        rejected("abc9!xyz");
        accepted(BASE);
        accepted("ABc9!xyz");
    }

    // Expected: zero lowercase characters fails; one or more passes.
    @Test
    void lowercaseMinimumBoundary() {
        rejected("ABC9!XYZ");
        accepted(BASE);
        accepted("Abc9!xyZ");
    }

    // Expected: zero digits fails; one or more passes.
    @Test
    void digitMinimumBoundary() {
        rejected("Abcd!xyz");
        accepted(BASE);
        accepted("Abc99!xy");
    }

    // Expected: only configured special characters count; exactly one qualifies.
    @Test
    void specialCharacterMinimumBoundary() {
        rejected("Abc9?xyz");
        accepted(BASE);
        conf.getSpecialChars().add('?');
        accepted("Abc9?xyz");
    }

    // Expected: a required count of two rejects one and accepts two digits.
    @Test
    void raisedDigitRequirementBoundary() {
        conf.setDigit(2);
        rejected(BASE);
        accepted("Abc99!xy");
    }

    // Expected: a listed illegal character is rejected, adjacent legal text passes.
    @Test
    void illegalCharacterIsRejected() {
        conf.getIllegalChars().add('#');
        accepted(BASE);
        rejected("Abc9!xy#");
    }

    // Expected: runs within the configured repeat limit pass; longer runs fail.
    @Test
    void repeatedCharacterBoundary() {
        conf.setRepeatSame(3);
        accepted("Abc9!xxy");
        rejected("Abc9!xxxy");
    }

    // Expected: username in password is rejected when forbidden; permitted when enabled.
    @Test
    void usernameContainmentAndPermission() {
        rejected("Xalice9!A");
        conf.setUsernameAllowed(true);
        accepted("Xalice9!A");
    }

    // Expected: without a username there is no username-specific rejection.
    @Test
    void absentUsernameDoesNotBlockCandidate() {
        assertDoesNotThrow(() -> rule.enforce((String) null, "Xalice9!A", List.of()));
    }

    // Expected: configured forbidden words reject matching candidates.
    @Test
    void configuredForbiddenWord() {
        conf.getWordsNotPermitted().add("Abc9!xyz");
        rejected(BASE);
        accepted("Def9!xyz");
    }

    // Expected: empty forbidden values accept; exact forbidden match rejects.
    @Test
    void protectedForbiddenCollection() {
        accepted(BASE);
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce("alice", BASE, Set.of(BASE)));
    }

    // Expected: duplicate forbidden values have the same rejection semantics.
    @Test
    void duplicateForbiddenValues() {
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce("alice", BASE, List.of(BASE, BASE)));
    }

    // Expected: case-insensitive matching rejects a case variant; sensitive matching permits it.
    @Test
    void forbiddenValueCaseSensitivity() {
        conf.setNotPermittedCaseSensitive(false);
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce("alice", BASE, List.of("aBC9!XYZ")));
        conf.setNotPermittedCaseSensitive(true);
        assertDoesNotThrow(() -> rule.enforce("alice", BASE, List.of("aBC9!XYZ")));
    }

    // Expected: embedded forbidden text is rejected only in substring mode.
    @Test
    void forbiddenSubstringMode() {
        conf.setNotPermittedAsSubstrings(true);
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce("alice", BASE, List.of("c9!x")));
        conf.setNotPermittedAsSubstrings(false);
        assertDoesNotThrow(() -> rule.enforce("alice", BASE, List.of("c9!x")));
    }

    // Expected: enabling backward checks also rejects reversed forbidden text.
    @Test
    void forbiddenBackwardsMode() {
        conf.setNotPermittedBackwards(true);
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce("alice", BASE, List.of("zyx!9cbA")));
    }

    // Expected: a missing or empty configured attribute imposes no restriction.
    @Test
    void userMissingAndEmptyAttributeAccepted() {
        conf.getSchemasNotPermitted().add("city");
        assertDoesNotThrow(() -> rule.enforce(user("alice", "city", null), BASE));
        assertDoesNotThrow(() -> rule.enforce(user("alice", "city", attribute()), BASE));
    }

    // Expected: a configured matching user attribute rejects the candidate.
    @Test
    void userForbiddenAttributeRejected() {
        conf.getSchemasNotPermitted().add("city");
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce(user("alice", "city", attribute(BASE)), BASE));
    }

    // Expected: any one of multiple attribute values can cause rejection.
    @Test
    void userMultipleAttributeValues() {
        conf.getSchemasNotPermitted().add("city");
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce(user("alice", "city", attribute("Elsewhere", BASE)), BASE));
    }

    // Expected: an unlisted attribute is not a password restriction.
    @Test
    void userUnconfiguredAttributeIsIgnored() {
        assertDoesNotThrow(() -> rule.enforce(user("alice", "city", attribute(BASE)), BASE));
    }

    // Expected: user username is forbidden under the same rule as the string overload.
    @Test
    void userUsernameIsEnforced() {
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce(user("alice", null, null), "Xalice9!A"));
    }

    // Expected: linked account with a decodable, valid password is accepted.
    @Test
    void linkedAccountValidDecodedPassword() throws Exception {
        LinkedAccount account = account("alice", "encoded", true);
        when(encryptor.decode("encoded", account.getCipherAlgorithm())).thenReturn(BASE);
        assertDoesNotThrow(() -> rule.enforce(account));
        verify(encryptor).decode("encoded", account.getCipherAlgorithm());
    }

    // Expected: decoded password violating the username rule is rejected.
    @Test
    void linkedAccountUsernameViolation() throws Exception {
        LinkedAccount account = account("alice", "encoded", true);
        when(encryptor.decode("encoded", account.getCipherAlgorithm())).thenReturn("Xalice9!A");
        assertThrows(PasswordPolicyException.class, () -> rule.enforce(account));
    }

    // Expected: a matching linked-account attribute rejects the decoded password.
    @Test
    void linkedAccountForbiddenAttribute() throws Exception {
        conf.getSchemasNotPermitted().add("city");
        LinkedAccount account = account("alice", "encoded", true);
        PlainAttr forbiddenAttr = attribute(BASE);
        when(account.getPlainAttr("city")).thenReturn(Optional.of(forbiddenAttr));
        when(encryptor.decode("encoded", account.getCipherAlgorithm())).thenReturn(BASE);
        assertThrows(PasswordPolicyException.class, () -> rule.enforce(account));
    }

    // Expected: absent linked-account attribute imposes no restriction.
    @Test
    void linkedAccountMissingAttribute() throws Exception {
        conf.getSchemasNotPermitted().add("city");
        LinkedAccount account = account("alice", "encoded", true);
        when(account.getPlainAttr("city")).thenReturn(Optional.empty());
        when(encryptor.decode("encoded", account.getCipherAlgorithm())).thenReturn(BASE);
        assertDoesNotThrow(() -> rule.enforce(account));
    }

    // Expected: null stored password skips decoding and validation.
    @Test
    void linkedAccountNullPasswordIsIgnored() {
        LinkedAccount account = account("alice", null, true);
        assertDoesNotThrow(() -> rule.enforce(account));
        verify(manager, never()).getInstance();
    }

    // Expected: non-decodable stored password skips decoding and validation.
    @Test
    void linkedAccountNonDecodablePasswordIsIgnored() {
        LinkedAccount account = account("alice", "encoded", false);
        assertDoesNotThrow(() -> rule.enforce(account));
        verify(manager, never()).getInstance();
    }

    // Expected: failed decoding cannot produce a clear password to validate.
    @Test
    void linkedAccountDecodeFailureIsIgnored() throws Exception {
        LinkedAccount account = account("alice", "encoded", true);
        when(encryptor.decode("encoded", account.getCipherAlgorithm()))
                .thenThrow(new IllegalStateException("decode failed"));
        assertDoesNotThrow(() -> rule.enforce(account));
    }

    // Expected: the cipher algorithm selected by the account is used to decode.
    @Test
    void linkedAccountUsesConfiguredCipherAlgorithm() throws Exception {
        LinkedAccount account = account("alice", "encoded", true);
        when(account.getCipherAlgorithm()).thenReturn(CipherAlgorithm.AES);
        when(encryptor.decode("encoded", CipherAlgorithm.AES)).thenReturn(BASE);
        assertDoesNotThrow(() -> rule.enforce(account));
        verify(encryptor).decode("encoded", CipherAlgorithm.AES);
    }
}
/* STEP 7 - COMPILATION: the marker lines are delivery delimiters, not Java.
 * Remove the first and last marker lines to compile as a Java source file.
 * Requires JUnit Jupiter, Mockito, Passay, Spring, and Syncope modules.
 */
###Test END##
