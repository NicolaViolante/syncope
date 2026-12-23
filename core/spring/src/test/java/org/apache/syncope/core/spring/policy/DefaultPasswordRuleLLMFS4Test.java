package org.apache.syncope.core.spring.policy;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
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
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Branch-oriented tests for all four password enforcement overloads. */
class DefaultPasswordRuleLLMFS4Test {

    private static final String USERNAME = "mrossi";
    private static final String SAFE = "Ab3!Unrelated";

    private DefaultPasswordRule rule;
    private DefaultPasswordRuleConf conf;
    private EncryptorManager encryptorManager;
    private Encryptor encryptor;

    @BeforeEach
    void setUp() {
        rule = new DefaultPasswordRule();
        conf = new DefaultPasswordRuleConf();
        conf.setUsernameAllowed(true);
        rule.setConf(conf);
        encryptorManager = mock(EncryptorManager.class);
        encryptor = mock(Encryptor.class);
        rule.encryptorManager = encryptorManager;
    }

    private PlainAttr attribute(final String... values) {
        PlainAttr attr = mock(PlainAttr.class);
        when(attr.getValuesAsStrings()).thenReturn(List.of(values));
        return attr;
    }

    private User user() {
        User user = mock(User.class);
        when(user.getUsername()).thenReturn(USERNAME);
        return user;
    }

    private LinkedAccount account(final String password, final boolean decodable) {
        LinkedAccount account = mock(LinkedAccount.class);
        when(account.getPassword()).thenReturn(password);
        if (password != null) {
            when(account.canDecodeSecrets()).thenReturn(decodable);
        }
        return account;
    }

    private void decodedAs(final String encrypted, final CipherAlgorithm algorithm, final String clear)
            throws Exception {
        when(encryptorManager.getInstance()).thenReturn(encryptor);
        when(encryptor.decode(encrypted, algorithm)).thenReturn(clear);
    }

    @Test
    @DisplayName("CBC01 nessuna parola vietata: password valida e username nullo")
    void protectedEmptyForbiddenAndNullUsername() {
        assertDoesNotThrow(() -> rule.enforce(null, SAFE, Set.of()));
    }

    @Test
    @DisplayName("CBC02 nessuna parola vietata: violazione di lunghezza")
    void protectedEmptyForbiddenButInvalidLength() {
        conf.setMinLength(12);
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce(USERNAME, "Short1!", Set.of()));
    }

    @Test
    @DisplayName("CBC03 parola vietata esatta con dizionario non a sottostringhe")
    void protectedExactForbiddenWord() {
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce(USERNAME, "Verdi", List.of("Verdi")));
    }

    @Test
    @DisplayName("CBC04 parola vietata non coincide con password più lunga")
    void protectedWholeWordDoesNotRejectContainingPassword() {
        assertDoesNotThrow(() -> rule.enforce(USERNAME, "Ab3!Verdi", List.of("Verdi")));
    }

    @Test
    @DisplayName("CBC05 dizionario a sottostringhe rifiuta parola interna")
    void protectedSubstringForbidden() {
        conf.setNotPermittedAsSubstrings(true);
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce(USERNAME, "Ab3!Verdi", List.of("Verdi")));
    }

    @Test
    @DisplayName("CBC06 dizionario a sottostringhe accetta parola assente")
    void protectedSubstringAbsent() {
        conf.setNotPermittedAsSubstrings(true);
        assertDoesNotThrow(() -> rule.enforce(USERNAME, SAFE, List.of("Verdi")));
    }

    @Test
    @DisplayName("CBC07 confronto senza distinzione maiuscole e minuscole")
    void protectedCaseInsensitiveForbidden() {
        conf.setNotPermittedCaseSensitive(false);
        conf.setNotPermittedAsSubstrings(true);
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce(USERNAME, "Ab3!vErDi", List.of("VERDI")));
    }

    @Test
    @DisplayName("CBC08 confronto con distinzione maiuscole e minuscole")
    void protectedCaseSensitiveAllowed() {
        conf.setNotPermittedCaseSensitive(true);
        conf.setNotPermittedAsSubstrings(true);
        assertDoesNotThrow(() -> rule.enforce(USERNAME, "Ab3!verdi", List.of("VERDI")));
    }

    @Test
    @DisplayName("CBC09 confronto con distinzione maiuscole e minuscole rifiuta corrispondenza")
    void protectedCaseSensitiveForbidden() {
        conf.setNotPermittedCaseSensitive(true);
        conf.setNotPermittedAsSubstrings(true);
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce(USERNAME, "Ab3!VERDI", List.of("VERDI")));
    }

    @Test
    @DisplayName("CBC10 parole vietate ripetute vengono eliminate prima del dizionario")
    void protectedDuplicateForbiddenWords() {
        conf.setNotPermittedAsSubstrings(true);
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce(USERNAME, "Ab3!Verdi", List.of("Verdi", "Verdi", "Rossi")));
    }

    @Test
    @DisplayName("CBC11 dizionario inverso rifiuta parola al contrario")
    void protectedBackwardsForbidden() {
        conf.setNotPermittedBackwards(true);
        conf.setNotPermittedAsSubstrings(true);
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce(USERNAME, "Ab3!idreV", List.of("Verdi")));
    }

    @Test
    @DisplayName("CBC12 senza dizionario inverso parola al contrario consentita")
    void protectedBackwardsNotEnabled() {
        conf.setNotPermittedBackwards(false);
        conf.setNotPermittedAsSubstrings(true);
        assertDoesNotThrow(() -> rule.enforce(USERNAME, "Ab3!idreV", List.of("Verdi")));
    }

    @Test
    @DisplayName("CBS01 password nulla non viene validata")
    void usernameNullPasswordReturns() {
        conf.setMinLength(100);
        assertDoesNotThrow(() -> rule.enforce(USERNAME, (String) null));
    }

    @Test
    @DisplayName("CBS02 password presente passa al validatore")
    void usernameNonNullPasswordValidated() {
        conf.setMinLength(100);
        assertThrows(PasswordPolicyException.class, () -> rule.enforce(USERNAME, SAFE));
    }

    @Test
    @DisplayName("CBS03 password valida con username nullo")
    void usernameNullNameNonNullPassword() {
        assertDoesNotThrow(() -> rule.enforce((String) null, SAFE));
    }

    @Test
    @DisplayName("CBU01 password utente nulla non accede agli attributi")
    void userNullPasswordReturnsEarly() {
        User user = mock(User.class);
        assertDoesNotThrow(() -> rule.enforce(user, null));
        verify(user, never()).getUsername();
        verify(user, never()).getPlainAttr(any());
    }

    @Test
    @DisplayName("CBU02 nessuno schema vietato: password valida")
    void userNoConfiguredSchemas() {
        assertDoesNotThrow(() -> rule.enforce(user(), SAFE));
    }

    @Test
    @DisplayName("CBU03 schema vietato non presente nell'utente")
    void userMissingAttribute() {
        conf.getSchemasNotPermitted().add("surname");
        User user = user();
        when(user.getPlainAttr("surname")).thenReturn(Optional.empty());
        conf.setNotPermittedAsSubstrings(true);
        assertDoesNotThrow(() -> rule.enforce(user, "Ab3!Verdi"));
    }

    @Test
    @DisplayName("CBU04 schema presente con lista valori vuota")
    void userEmptyAttributeValues() {
        conf.getSchemasNotPermitted().add("surname");
        User user = user();
        PlainAttr attr = attribute();
        when(user.getPlainAttr("surname")).thenReturn(Optional.of(attr));
        assertDoesNotThrow(() -> rule.enforce(user, SAFE));
    }

    @Test
    @DisplayName("CBU05 schema presente con valore vietato")
    void userAttributeValueRejected() {
        conf.getSchemasNotPermitted().add("surname");
        conf.setNotPermittedAsSubstrings(true);
        User user = user();
        PlainAttr attr = attribute("Verdi");
        when(user.getPlainAttr("surname")).thenReturn(Optional.of(attr));
        assertThrows(PasswordPolicyException.class, () -> rule.enforce(user, "Ab3!Verdi"));
    }

    @Test
    @DisplayName("CBU06 valori da più schemi: filtra mancanti e vuoti, unisce gli altri")
    void userMultipleSchemasFlattenValues() {
        conf.getSchemasNotPermitted().addAll(List.of("missing", "empty", "givenName", "surname"));
        conf.setNotPermittedAsSubstrings(true);
        User user = user();
        when(user.getPlainAttr("missing")).thenReturn(Optional.empty());
        PlainAttr emptyAttr = attribute();
        when(user.getPlainAttr("empty")).thenReturn(Optional.of(emptyAttr));
        PlainAttr namesAttr = attribute("Mario", "Luigi");
        when(user.getPlainAttr("givenName")).thenReturn(Optional.of(namesAttr));
        PlainAttr surnameAttr = attribute("Verdi");
        when(user.getPlainAttr("surname")).thenReturn(Optional.of(surnameAttr));
        assertThrows(PasswordPolicyException.class, () -> rule.enforce(user, "Ab3!Luigi"));
    }

    @Test
    @DisplayName("CBD01 account senza password non tenta decifratura")
    void accountNoPassword() {
        LinkedAccount account = account(null, true);
        assertDoesNotThrow(() -> rule.enforce(account));
        verify(account, never()).canDecodeSecrets();
        verify(encryptorManager, never()).getInstance();
    }

    @Test
    @DisplayName("CBD02 password non decifrabile per algoritmo non invertibile")
    void accountCannotDecode() {
        LinkedAccount account = account("hash", false);
        assertDoesNotThrow(() -> rule.enforce(account));
        verify(encryptorManager, never()).getInstance();
    }

    @Test
    @DisplayName("CBD03 errore durante decifratura viene ignorato")
    void accountDecodeThrows() throws Exception {
        LinkedAccount account = account("aes:corrotta", true);
        when(account.getCipherAlgorithm()).thenReturn(CipherAlgorithm.AES);
        when(encryptorManager.getInstance()).thenReturn(encryptor);
        when(encryptor.decode(eq("aes:corrotta"), eq(CipherAlgorithm.AES)))
                .thenThrow(new IllegalArgumentException("valore cifrato non valido"));
        assertDoesNotThrow(() -> rule.enforce(account));
    }

    @Test
    @DisplayName("CBD04 decifratura restituisce null: non valida password")
    void accountDecodeReturnsNull() throws Exception {
        LinkedAccount account = account("encrypted", true);
        when(account.getCipherAlgorithm()).thenReturn(CipherAlgorithm.AES);
        decodedAs("encrypted", CipherAlgorithm.AES, null);
        assertDoesNotThrow(() -> rule.enforce(account));
        verify(account, never()).getUsername();
    }

    @Test
    @DisplayName("CBD05 password decifrata valida, senza schemi vietati")
    void accountDecodedValidNoSchemas() throws Exception {
        LinkedAccount account = account("encrypted", true);
        when(account.getCipherAlgorithm()).thenReturn(CipherAlgorithm.AES);
        when(account.getUsername()).thenReturn(USERNAME);
        decodedAs("encrypted", CipherAlgorithm.AES, SAFE);
        assertDoesNotThrow(() -> rule.enforce(account));
    }

    @Test
    @DisplayName("CBD06 password decifrata non rispetta i requisiti")
    void accountDecodedInvalidPassword() throws Exception {
        conf.setMinLength(100);
        LinkedAccount account = account("encrypted", true);
        when(account.getCipherAlgorithm()).thenReturn(CipherAlgorithm.AES);
        when(account.getUsername()).thenReturn(USERNAME);
        decodedAs("encrypted", CipherAlgorithm.AES, SAFE);
        assertThrows(PasswordPolicyException.class, () -> rule.enforce(account));
    }

    @Test
    @DisplayName("CBD07 schema account assente: nessun valore vietato")
    void accountMissingAttribute() throws Exception {
        conf.getSchemasNotPermitted().add("surname");
        conf.setNotPermittedAsSubstrings(true);
        LinkedAccount account = account("encrypted", true);
        when(account.getCipherAlgorithm()).thenReturn(CipherAlgorithm.AES);
        when(account.getUsername()).thenReturn(USERNAME);
        when(account.getPlainAttr("surname")).thenReturn(Optional.empty());
        decodedAs("encrypted", CipherAlgorithm.AES, "Ab3!Verdi");
        assertDoesNotThrow(() -> rule.enforce(account));
    }

    @Test
    @DisplayName("CBD08 schema account presente ma senza valori")
    void accountEmptyAttribute() throws Exception {
        conf.getSchemasNotPermitted().add("surname");
        LinkedAccount account = account("encrypted", true);
        when(account.getCipherAlgorithm()).thenReturn(CipherAlgorithm.AES);
        when(account.getUsername()).thenReturn(USERNAME);
        PlainAttr attr = attribute();
        when(account.getPlainAttr("surname")).thenReturn(Optional.of(attr));
        decodedAs("encrypted", CipherAlgorithm.AES, SAFE);
        assertDoesNotThrow(() -> rule.enforce(account));
    }

    @Test
    @DisplayName("CBD09 password decifrata contiene valore vietato dell'account")
    void accountAttributeRejected() throws Exception {
        conf.getSchemasNotPermitted().add("surname");
        conf.setNotPermittedAsSubstrings(true);
        LinkedAccount account = account("encrypted", true);
        when(account.getCipherAlgorithm()).thenReturn(CipherAlgorithm.AES);
        when(account.getUsername()).thenReturn(USERNAME);
        PlainAttr attr = attribute("Verdi");
        when(account.getPlainAttr("surname")).thenReturn(Optional.of(attr));
        decodedAs("encrypted", CipherAlgorithm.AES, "Ab3!Verdi");
        assertThrows(PasswordPolicyException.class, () -> rule.enforce(account));
    }

    @Test
    @DisplayName("CBD10 valori da più schemi dell'account vengono combinati")
    void accountMultipleSchemas() throws Exception {
        conf.getSchemasNotPermitted().addAll(List.of("missing", "empty", "givenName", "surname"));
        conf.setNotPermittedAsSubstrings(true);
        LinkedAccount account = account("encrypted", true);
        when(account.getCipherAlgorithm()).thenReturn(CipherAlgorithm.AES);
        when(account.getUsername()).thenReturn(USERNAME);
        when(account.getPlainAttr("missing")).thenReturn(Optional.empty());
        PlainAttr emptyAttr = attribute();
        when(account.getPlainAttr("empty")).thenReturn(Optional.of(emptyAttr));
        PlainAttr namesAttr = attribute("Mario", "Luigi");
        when(account.getPlainAttr("givenName")).thenReturn(Optional.of(namesAttr));
        PlainAttr surnameAttr = attribute("Verdi");
        when(account.getPlainAttr("surname")).thenReturn(Optional.of(surnameAttr));
        decodedAs("encrypted", CipherAlgorithm.AES, "Ab3!Luigi");
        assertThrows(PasswordPolicyException.class, () -> rule.enforce(account));
    }
}
