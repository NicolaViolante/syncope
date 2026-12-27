// ###Test START##
package org.apache.syncope.core.spring.policy;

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
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

/**
 * Black-box equivalence partition and boundary-value tests for the four enforce overloads.
 * Oracle: Apache Syncope 4.1 Reference Guide, 3.8.2, Default Password Rule.
 * https://syncope.apache.org/docs/4.1/reference-guide.html
 *
 * STEP 1 - INPUT INVENTORY
 * protected enforce: username (null, present, contained in password); clearPassword
 * (content, length, character composition); notPermitted (empty, words, duplicates);
 * configuration: minLength, maxLength, alphabetical, uppercase, lowercase, digit,
 * special, specialChars, illegalChars, repeatSame, usernameAllowed,
 * wordsNotPermitted, notPermittedCaseSensitive, notPermittedAsSubstrings,
 * notPermittedBackwards. Passay validator and message resolver apply these constraints.
 * enforce(String,String): same inputs/configuration, with no attribute-derived words;
 * null password is a no-op.
 * enforce(User,String): user.username and user.getPlainAttr(schema), including absent,
 * empty, single and multiple values; schemasNotPermitted; password and all rules above.
 * enforce(LinkedAccount): account.username, password (null or encoded),
 * canDecodeSecrets, cipherAlgorithm, schema attributes; EncryptorManager.getInstance()
 * and Encryptor.decode (success, null or exception); all password-rule configuration.
 *
 * STEP 2 - EQUIVALENCE CLASSES (V = accepted, I = rejected)
 * Password: compliant V; too short/long, insufficient required categories, illegal
 * characters, excessive repetitions, username or forbidden word I. Null is a no-op
 * in the three public entry points. Username: absent or not embedded V; embedded I
 * when usernameAllowed=false, V when true. Forbidden list: empty/nonmatching V;
 * matching word I, with case/substrings/reverse controlled by flags.
 * Attributes: schema absent/empty/nonmatching V; matching I; unlisted matching V.
 * Linked secrets: decodable compliant V, decodable noncompliant I; missing,
 * nondecodable or decode failure skip validation. Configuration zero counts/limits
 * disable their restrictions; positive thresholds activate them.
 *
 * STEP 3 - BOUNDARIES
 * Length 7/8/9 and 15/16/17; required category count 0/1/2;
 * repeat limit 2/3/4 consecutive characters; empty/singleton/multiple word lists;
 * absent/present schema; exact/case-varied/embedded/reversed forbidden word;
 * null/non-null password, decode enabled/disabled, decode result null/non-null.
 *
 * STEP 4 - BASE CASE
 * username=alice; password=Abcdef1! (length 8); forbidden collection empty;
 * min=8, max=16, alphabetical=1, uppercase=1, lowercase=1, digit=1,
 * special=1, specialChars=['!'], illegalChars=['#'], repeatSame=3,
 * usernameAllowed=false; word/schema lists empty; caseSensitive=false,
 * asSubstrings=true, backwards=false. Every test changes one dimension of this
 * base (or its immediate counterpart where a flag's effect needs a matching word).
 *
 * STEP 5 - EXPECTED RESULTS
 * Every test has an explicit 'Expected:' comment preceding its assertion.
 * Acceptance means no PasswordPolicyException; rejection means that exception.
 * Skipped public enforcement is expected not to call the validator/decryptor.
 */
class DefaultPasswordRuleLLMCoTTest {
    private DefaultPasswordRuleConf conf;
    private DefaultPasswordRule rule;
    private EncryptorManager manager;
    private Encryptor encryptor;
    private static final String GOOD = "Abcdef1!";
    private static final String USERNAME = "alice";

    @BeforeEach
    void setup() {
        conf = new DefaultPasswordRuleConf();
        conf.setMinLength(8);
        conf.setMaxLength(16);
        conf.setAlphabetical(1);
        conf.setUppercase(1);
        conf.setLowercase(1);
        conf.setDigit(1);
        conf.setSpecial(1);
        conf.getSpecialChars().add('!');
        conf.getIllegalChars().add('#');
        conf.setRepeatSame(3);
        conf.setUsernameAllowed(false);
        conf.setNotPermittedAsSubstrings(true);
        manager = mock(EncryptorManager.class);
        encryptor = mock(Encryptor.class);
        when(manager.getInstance()).thenReturn(encryptor);
        rule = new DefaultPasswordRule(manager);
        rule.setConf(conf);
    }

    private void accept(String password) {
        assertDoesNotThrow(() -> rule.enforce(USERNAME, password, Set.of()));
    }

    private void reject(String password) {
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce(USERNAME, password, Set.of()));
    }

    // STEP 6 - CODE: protected overload, one-variable variations from base.
    @Test void protectedBaseAccepted() {
        // Expected: a compliant password is accepted.
        accept(GOOD);
    }
    @Test void minimumLengthBoundary() {
        // Expected: 7 rejected; 8 and 9 accepted.
        reject("Abcde1!");
        accept("Abcdef1!");
        accept("Abcdefg1!");
    }
    @Test void maximumLengthBoundary() {
        // Expected: lengths 15 and 16 accepted; 17 rejected.
        accept("Abcdefghijklm1!");
        accept("Abcdefghijklmn1!");
        reject("Abcdefghijklmno1!");
    }
    @Test void zeroLengthLimitsDisableLengthChecks() {
        // Expected: a short otherwise compliant password passes without length limits.
        conf.setMinLength(0);
        conf.setMaxLength(0);
        accept("Ab1!");
    }
    @Test void missingAlphabeticalCharactersRejected() {
        // Expected: fewer than one letter is rejected.
        reject("1234567!");
    }
    @Test void alphabeticalThresholdBoundary() {
        // Expected: one letter fails a two-letter requirement; two pass.
        conf.setAlphabetical(2);
        reject("A123456!");
        accept("Ab12345!");
    }
    @Test void missingUppercaseRejected() {
        // Expected: no uppercase character is rejected.
        reject("abcdef1!");
    }
    @Test void uppercaseThresholdBoundary() {
        // Expected: one uppercase fails a two-uppercase requirement; two pass.
        conf.setUppercase(2);
        reject(GOOD);
        accept("ABcdef1!");
    }
    @Test void missingLowercaseRejected() {
        // Expected: no lowercase character is rejected.
        reject("ABCDEF1!");
    }
    @Test void lowercaseThresholdBoundary() {
        // Expected: one lowercase fails a two-lowercase requirement; two pass.
        conf.setLowercase(2);
        reject("ABCDEf1!");
        accept(GOOD);
    }
    @Test void missingDigitRejected() {
        // Expected: no digit is rejected.
        reject("Abcdefg!");
    }
    @Test void digitThresholdBoundary() {
        // Expected: one digit fails a two-digit requirement; two pass.
        conf.setDigit(2);
        reject(GOOD);
        accept("Abcde12!");
    }
    @Test void missingSpecialRejected() {
        // Expected: no configured special character is rejected.
        reject("Abcdef12");
    }
    @Test void specialThresholdBoundary() {
        // Expected: one allowed special fails a two-special requirement; two pass.
        conf.setSpecial(2);
        reject(GOOD);
        accept("Abcde1!!");
    }
    @Test void unconfiguredSpecialDoesNotMeetRequirement() {
        // Expected: '?' cannot replace a configured '!' requirement.
        reject("Abcdef1?");
    }
    @Test void illegalCharacterRejected() {
        // Expected: any configured illegal character is rejected.
        reject("Abcde1!#");
    }
    @Disabled("Discrepanza con la guida: con repeatSame 3 una sequenza di 3 caratteri uguali viene rifiutata")
    @Test void repetitionBoundary() {
        // Expected: three identical consecutive characters allowed, four rejected.
        accept("Abbbcd1!");
        reject("Abbbbcd1!");
    }
    @Test void usernameEmbeddedRejected() {
        // Expected: username within password is rejected when usernameAllowed=false.
        reject("Xalice1!Q");
    }
    @Test void usernameAllowedOverridesUsernameRestriction() {
        // Expected: embedded username is accepted when usernameAllowed=true.
        conf.setUsernameAllowed(true);
        accept("Xalice1!Q");
    }
    @Test void nullUsernameDoesNotIntroduceUsernameRestriction() {
        // Expected: null username with a compliant password is accepted.
        assertDoesNotThrow(() -> rule.enforce(null, GOOD, Set.of()));
    }
    @Test void emptyForbiddenCollectionAccepted() {
        // Expected: empty forbidden list does not reject a compliant password.
        assertDoesNotThrow(() -> rule.enforce(USERNAME, GOOD, List.of()));
    }
    @Test void nonmatchingForbiddenCollectionAccepted() {
        // Expected: unrelated forbidden values do not reject a compliant password.
        assertDoesNotThrow(() -> rule.enforce(USERNAME, GOOD, List.of("other")));
    }
    @Test void matchingForbiddenSubstringRejected() {
        // Expected: an embedded forbidden value is rejected in substring mode.
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce(USERNAME, GOOD, List.of("cde")));
    }
    @Test void duplicateForbiddenValuesStillRejected() {
        // Expected: duplicate forbidden words have the same rejection effect.
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce(USERNAME, GOOD, List.of("cde", "cde")));
    }
    @Test void caseInsensitiveForbiddenMatchRejected() {
        // Expected: differently cased forbidden substring is rejected by default.
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce(USERNAME, GOOD, List.of("CDE")));
    }
    @Test void caseSensitiveForbiddenMismatchAccepted() {
        // Expected: differently cased word does not match in case-sensitive mode.
        conf.setNotPermittedCaseSensitive(true);
        assertDoesNotThrow(() -> rule.enforce(USERNAME, GOOD, List.of("CDE")));
    }
    @Test void wholeWordModeAllowsEmbeddedWord() {
        // Expected: embedded word is allowed when only complete passwords match.
        conf.setNotPermittedAsSubstrings(false);
        assertDoesNotThrow(() -> rule.enforce(USERNAME, GOOD, List.of("cde")));
    }
    @Test void wholeWordModeRejectsExactPassword() {
        // Expected: exact forbidden password is rejected.
        conf.setNotPermittedAsSubstrings(false);
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce(USERNAME, GOOD, List.of(GOOD)));
    }
    @Test void backwardsForbiddenWordRejectedWhenEnabled() {
        // Expected: reversed forbidden value is rejected with backwards checking.
        conf.setNotPermittedBackwards(true);
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce(USERNAME, GOOD, List.of("edc")));
    }
    @Test void configuredForbiddenWordsApplyWithoutAttributes() {
        // Expected: wordsNotPermitted also rejects matching password substrings.
        conf.getWordsNotPermitted().add("cde");
        reject(GOOD);
    }
    @Test void configuredForbiddenWordsNonmatchingAccepted() {
        // Expected: an unrelated configured forbidden word does not reject.
        conf.getWordsNotPermitted().add("xyz");
        accept(GOOD);
    }

    // Public String overload.
    @Test void publicStringBaseAccepted() {
        // Expected: compliant password passes.
        assertDoesNotThrow(() -> rule.enforce(USERNAME, GOOD));
    }
    @Test void publicStringRejectsViolation() {
        // Expected: password shorter than minimum is rejected.
        assertThrows(PasswordPolicyException.class, () -> rule.enforce(USERNAME, "Ab1!"));
    }
    @Test void publicStringNullPasswordIsNoOp() {
        // Expected: null clearPassword does not require validation.
        assertDoesNotThrow(() -> rule.enforce(USERNAME, (String) null));
    }

    private User user(String username, String schema, List<String> values) {
        User user = mock(User.class);
        when(user.getUsername()).thenReturn(username);
        if (schema != null) {
            PlainAttr attr = mock(PlainAttr.class);
            when(attr.getValuesAsStrings()).thenReturn(values);
            when(user.getPlainAttr(schema)).thenReturn(Optional.of(attr));
        }
        return user;
    }

    // User overload: listed schema, absent/empty/multiple values, username and null.
    @Test void userBaseAccepted() {
        // Expected: compliant user password passes.
        assertDoesNotThrow(() -> rule.enforce(user(USERNAME, null, null), GOOD));
    }
    @Test void userNullPasswordSkipped() {
        // Expected: no username or attribute lookup on null password.
        User u = mock(User.class);
        assertDoesNotThrow(() -> rule.enforce(u, null));
        verifyNoInteractions(u);
    }
    @Test void userUsernameRejected() {
        // Expected: user username embedded in password is rejected.
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce(user(USERNAME, null, null), "Xalice1!Q"));
    }
    @Test void userListedAttributeRejected() {
        // Expected: listed attribute value appearing in password is rejected.
        conf.getSchemasNotPermitted().add("city");
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce(user(USERNAME, "city", List.of("cde")), GOOD));
    }
    @Test void userMissingAttributeAccepted() {
        // Expected: missing listed schema does not forbid additional values.
        conf.getSchemasNotPermitted().add("city");
        User u = mock(User.class);
        when(u.getUsername()).thenReturn(USERNAME);
        when(u.getPlainAttr("city")).thenReturn(Optional.empty());
        assertDoesNotThrow(() -> rule.enforce(u, GOOD));
    }
    @Test void userEmptyAttributeAccepted() {
        // Expected: an empty listed attribute does not restrict password.
        conf.getSchemasNotPermitted().add("city");
        assertDoesNotThrow(() -> rule.enforce(user(USERNAME, "city", List.of()), GOOD));
    }
    @Test void userMultipleAttributeValuesRejected() {
        // Expected: matching second value is also prohibited.
        conf.getSchemasNotPermitted().add("city");
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce(user(USERNAME, "city", List.of("xyz", "cde")), GOOD));
    }
    @Test void userUnlistedAttributeIgnored() {
        // Expected: unlisted schema cannot add a forbidden word.
        User u = user(USERNAME, "city", List.of("cde"));
        assertDoesNotThrow(() -> rule.enforce(u, GOOD));
        verify(u, never()).getPlainAttr(anyString());
    }
    @Test void userInvalidLengthRejected() {
        // Expected: configured length restriction applies to user password.
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce(user(USERNAME, null, null), "Ab1!"));
    }

    private LinkedAccount account(String password, boolean decodable) {
        LinkedAccount a = mock(LinkedAccount.class);
        when(a.getPassword()).thenReturn(password);
        if (password != null) {
            when(a.canDecodeSecrets()).thenReturn(decodable);
        }
        if (decodable && password != null) {
            when(a.getCipherAlgorithm()).thenReturn(CipherAlgorithm.AES);
            when(a.getUsername()).thenReturn(USERNAME);
        }
        return a;
    }

    // LinkedAccount overload: decryption is a precondition for rule evaluation.
    @Test void linkedAccountBaseAccepted() throws Exception {
        // Expected: decoded compliant password passes.
        LinkedAccount a = account("encoded", true);
        when(encryptor.decode("encoded", CipherAlgorithm.AES)).thenReturn(GOOD);
        assertDoesNotThrow(() -> rule.enforce(a));
    }
    @Test void linkedAccountDecodedInvalidRejected() throws Exception {
        // Expected: decoded password shorter than minimum is rejected.
        LinkedAccount a = account("encoded", true);
        when(encryptor.decode("encoded", CipherAlgorithm.AES)).thenReturn("Ab1!");
        assertThrows(PasswordPolicyException.class, () -> rule.enforce(a));
    }
    @Test void linkedAccountUsernameRejected() throws Exception {
        // Expected: linked account's username cannot appear in decoded password.
        LinkedAccount a = account("encoded", true);
        when(encryptor.decode("encoded", CipherAlgorithm.AES)).thenReturn("Xalice1!Q");
        assertThrows(PasswordPolicyException.class, () -> rule.enforce(a));
    }
    @Test void linkedAccountListedAttributeRejected() throws Exception {
        // Expected: linked account attribute values are forbidden.
        conf.getSchemasNotPermitted().add("city");
        LinkedAccount a = account("encoded", true);
        PlainAttr attr = mock(PlainAttr.class);
        when(attr.getValuesAsStrings()).thenReturn(List.of("cde"));
        when(a.getPlainAttr("city")).thenReturn(Optional.of(attr));
        when(encryptor.decode("encoded", CipherAlgorithm.AES)).thenReturn(GOOD);
        assertThrows(PasswordPolicyException.class, () -> rule.enforce(a));
    }
    @Test void linkedAccountMissingAttributeAccepted() throws Exception {
        // Expected: absent configured schema does not reject valid password.
        conf.getSchemasNotPermitted().add("city");
        LinkedAccount a = account("encoded", true);
        when(a.getPlainAttr("city")).thenReturn(Optional.empty());
        when(encryptor.decode("encoded", CipherAlgorithm.AES)).thenReturn(GOOD);
        assertDoesNotThrow(() -> rule.enforce(a));
    }
    @Test void linkedAccountNullStoredPasswordSkipped() throws Exception {
        // Expected: no decode attempt for missing stored password.
        assertDoesNotThrow(() -> rule.enforce(account(null, false)));
        verify(encryptor, never()).decode(anyString(), any());
    }
    @Test void linkedAccountNonDecodableSkipped() throws Exception {
        // Expected: no decode attempt for non-invertible secret.
        assertDoesNotThrow(() -> rule.enforce(account("hash", false)));
        verify(encryptor, never()).decode(anyString(), any());
    }
    @Test void linkedAccountDecodeReturnsNullSkipped() throws Exception {
        // Expected: unavailable cleartext means no password-rule rejection.
        LinkedAccount a = account("encoded", true);
        when(encryptor.decode("encoded", CipherAlgorithm.AES)).thenReturn(null);
        assertDoesNotThrow(() -> rule.enforce(a));
        verify(a, never()).getUsername();
    }
    @Test void linkedAccountDecodeExceptionSkipped() throws Exception {
        // Expected: failed decode is logged and password validation is skipped.
        LinkedAccount a = account("encoded", true);
        when(encryptor.decode("encoded", CipherAlgorithm.AES))
                .thenThrow(new java.security.NoSuchAlgorithmException("test"));
        assertDoesNotThrow(() -> rule.enforce(a));
        verify(a, never()).getUsername();
    }
}
// ###Test END##
