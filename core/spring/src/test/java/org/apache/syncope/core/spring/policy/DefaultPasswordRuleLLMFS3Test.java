package org.apache.syncope.core.spring.policy;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.security.InvalidKeyException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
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

/** Black-box, one-factor-at-a-time tests for the four enforce overloads. */
class DefaultPasswordRuleLLMFS3Test {

    private static final String USERNAME = "gverdi";
    private static final String ACCOUNT_USERNAME = "giuseppe.verdi";
    private static final String PASSWORD = "Ab3!c456";
    private static final String ENCODED = "aes:Ab3!c456";

    private DefaultPasswordRule rule;
    private DefaultPasswordRuleConf conf;
    private EncryptorManager encryptorManager;
    private Encryptor encryptor;

    @BeforeEach
    void setUp() {
        rule = new DefaultPasswordRule();
        conf = new DefaultPasswordRuleConf();
        conf.setMinLength(8);
        conf.setMaxLength(12);
        conf.setAlphabetical(1);
        conf.setUppercase(1);
        conf.setLowercase(1);
        conf.setDigit(1);
        conf.setSpecial(1);
        conf.getSpecialChars().add('!');
        conf.setUsernameAllowed(false);
        conf.getSchemasNotPermitted().add("surname");
        encryptorManager = mock(EncryptorManager.class);
        encryptor = mock(Encryptor.class);
        rule.encryptorManager = encryptorManager;
        when(encryptorManager.getInstance()).thenReturn(encryptor);
    }

    private User verdi(final String username) {
        User user = mock(User.class);
        when(user.getUsername()).thenReturn(username);
        PlainAttr surname = attribute("Verdi");
        when(user.getPlainAttr("surname")).thenReturn(Optional.of(surname));
        return user;
    }

    private LinkedAccount linkedAccount(final String username, final String encoded,
                                        final CipherAlgorithm algorithm) {
        LinkedAccount account = mock(LinkedAccount.class);
        when(account.getUsername()).thenReturn(username);
        when(account.getPassword()).thenReturn(encoded);
        when(account.canDecodeSecrets()).thenReturn(true);
        when(account.getCipherAlgorithm()).thenReturn(algorithm);
        PlainAttr surname = attribute("Verdi");
        when(account.getPlainAttr("surname")).thenReturn(Optional.of(surname));
        return account;
    }

    private PlainAttr attribute(final String... values) {
        PlainAttr attr = mock(PlainAttr.class);
        when(attr.getValuesAsStrings()).thenReturn(Arrays.asList(values));
        return attr;
    }

    private void decoded(final String encoded, final CipherAlgorithm algorithm, final String clear)
            throws Exception {
        when(encryptor.decode(encoded, algorithm)).thenReturn(clear);
    }

    // BA: protected enforce(String, String, Collection<String>)

    @Test
    @DisplayName("BA1 base: username valido, password di 8 caratteri, notPermitted vuota, configurazione base")
    void ba01Base() {
        rule.setConf(conf);
        assertDoesNotThrow(() -> rule.enforce(USERNAME, PASSWORD, new ArrayList<>()));
    }

    @Test
    @DisplayName("BA2: password di 7 caratteri, sotto la lunghezza minima")
    void ba02TooShort() {
        rule.setConf(conf);
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce(USERNAME, "Ab3!c45", List.of()));
    }

    @Test
    @DisplayName("BA3: password di 12 caratteri, al limite massimo")
    void ba03MaxBoundary() {
        rule.setConf(conf);
        assertDoesNotThrow(() -> rule.enforce(USERNAME, "Ab3!c4567890", List.of()));
    }

    @Test
    @DisplayName("BA4: password di 13 caratteri, oltre il massimo")
    void ba04TooLong() {
        rule.setConf(conf);
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce(USERNAME, "Ab3!c45678901", List.of()));
    }

    @Test
    @DisplayName("BA5: password priva di maiuscole")
    void ba05NoUppercase() {
        rule.setConf(conf);
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce(USERNAME, "ab3!c456", List.of()));
    }

    @Test
    @DisplayName("BA6: password priva di minuscole")
    void ba06NoLowercase() {
        rule.setConf(conf);
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce(USERNAME, "AB3!C456", List.of()));
    }

    @Test
    @DisplayName("BA7: password priva di cifre")
    void ba07NoDigit() {
        rule.setConf(conf);
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce(USERNAME, "Abc!defg", List.of()));
    }

    @Test
    @DisplayName("BA8: password priva del carattere speciale richiesto")
    void ba08NoSpecial() {
        rule.setConf(conf);
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce(USERNAME, "Ab3xc456", List.of()));
    }

    @Test
    @DisplayName("BA9: username uguale alla password, vietato")
    void ba09UsernameEqualsPassword() {
        conf.setMinLength(0);
        conf.setUppercase(0);
        conf.setDigit(0);
        conf.setSpecial(0);
        rule.setConf(conf);
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce(USERNAME, USERNAME, List.of()));
    }

    @Test
    @DisplayName("BA10: username uguale alla password, esplicitamente consentito")
    void ba10UsernameAllowed() {
        conf.setMinLength(0);
        conf.setUppercase(0);
        conf.setDigit(0);
        conf.setSpecial(0);
        conf.setUsernameAllowed(true);
        rule.setConf(conf);
        assertDoesNotThrow(() -> rule.enforce(USERNAME, USERNAME, List.of()));
    }

    @Test
    @DisplayName("BA11: username nullo, password valida")
    void ba11NullUsername() {
        rule.setConf(conf);
        assertDoesNotThrow(() -> rule.enforce((String) null, PASSWORD, List.of()));
    }

    @Test
    @DisplayName("BA12: parola vietata uguale alla password")
    void ba12ForbiddenWholeWord() {
        rule.setConf(conf);
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce(USERNAME, PASSWORD, List.of(PASSWORD)));
    }

    @Test
    @DisplayName("BA13: parola vietata diversa dalla password")
    void ba13UnrelatedForbiddenWord() {
        rule.setConf(conf);
        assertDoesNotThrow(() -> rule.enforce(USERNAME, PASSWORD, List.of("Unrelated9!")));
    }

    @Test
    @DisplayName("BA14: parola vietata come sottostringa, modalità sottostringhe attiva")
    void ba14ForbiddenSubstring() {
        conf.setNotPermittedAsSubstrings(true);
        rule.setConf(conf);
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce(USERNAME, PASSWORD, List.of("c456")));
    }

    @Test
    @DisplayName("BA15: parola vietata come sottostringa, modalità parola intera")
    void ba15SubstringAllowedInWholeWordMode() {
        rule.setConf(conf);
        assertDoesNotThrow(() -> rule.enforce(USERNAME, PASSWORD, List.of("c456")));
    }

    @Test
    @DisplayName("BA16: confronto non sensibile alle maiuscole per parole vietate")
    void ba16CaseInsensitiveForbidden() {
        rule.setConf(conf);
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce(USERNAME, PASSWORD, List.of("aB3!C456")));
    }

    @Test
    @DisplayName("BA17: confronto sensibile alle maiuscole per parole vietate")
    void ba17CaseSensitiveForbidden() {
        conf.setNotPermittedCaseSensitive(true);
        rule.setConf(conf);
        assertDoesNotThrow(() -> rule.enforce(USERNAME, PASSWORD, List.of("aB3!C456")));
    }

    @Test
    @DisplayName("BA18: parola vietata scritta al contrario, controllo inverso attivo")
    void ba18ForbiddenBackwards() {
        conf.setNotPermittedBackwards(true);
        rule.setConf(conf);
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce(USERNAME, PASSWORD, List.of("654c!3bA")));
    }

    @Test
    @DisplayName("BA19: parola vietata al contrario, controllo inverso disattivo")
    void ba19BackwardsAllowed() {
        rule.setConf(conf);
        assertDoesNotThrow(() -> rule.enforce(USERNAME, PASSWORD, List.of("654c!3bA")));
    }

    @Test
    @DisplayName("BA20: parole vietate duplicate")
    void ba20DuplicateForbiddenWords() {
        rule.setConf(conf);
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce(USERNAME, PASSWORD, List.of(PASSWORD, PASSWORD)));
    }

    @Test
    @DisplayName("BA21: carattere dichiarato illegale nella password")
    void ba21IllegalCharacter() {
        conf.getIllegalChars().add('!');
        rule.setConf(conf);
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce(USERNAME, PASSWORD, List.of()));
    }

    @Test
    @DisplayName("BA22: numero minimo di cifre aumentato a cinque")
    void ba22DigitCount() {
        conf.setDigit(5);
        rule.setConf(conf);
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce(USERNAME, PASSWORD, List.of()));
    }

    @Test
    @DisplayName("BA23: numero minimo di caratteri alfabetici aumentato")
    void ba23AlphabeticalCount() {
        conf.setAlphabetical(5);
        rule.setConf(conf);
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce(USERNAME, PASSWORD, List.of()));
    }

    @Test
    @DisplayName("BA24: ripetizione consecutiva oltre il limite")
    void ba24RepeatedCharacters() {
        conf.setRepeatSame(2);
        rule.setConf(conf);
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce(USERNAME, "Ab3!cc56", List.of()));
    }

    @Test
    @DisplayName("BA25: parola vietata dalla configurazione")
    void ba25ConfiguredForbiddenWord() {
        conf.getWordsNotPermitted().add(PASSWORD);
        rule.setConf(conf);
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce(USERNAME, PASSWORD, List.of()));
    }

    // BB: public enforce(String, String)

    @Test
    @DisplayName("BB1 base: username valido, password valida di 8 caratteri, configurazione base")
    void bb01Base() {
        rule.setConf(conf);
        assertDoesNotThrow(() -> rule.enforce(USERNAME, PASSWORD));
    }

    @Test
    @DisplayName("BB2: password nulla, nessuna validazione")
    void bb02NullPassword() {
        rule.setConf(conf);
        assertDoesNotThrow(() -> rule.enforce(USERNAME, null));
    }

    @Test
    @DisplayName("BB3: password vuota")
    void bb03EmptyPassword() {
        rule.setConf(conf);
        assertThrows(PasswordPolicyException.class, () -> rule.enforce(USERNAME, ""));
    }

    @Test
    @DisplayName("BB4: password troppo corta")
    void bb04TooShort() {
        rule.setConf(conf);
        assertThrows(PasswordPolicyException.class, () -> rule.enforce(USERNAME, "Ab3!c45"));
    }

    @Test
    @DisplayName("BB5: username nullo")
    void bb05NullUsername() {
        rule.setConf(conf);
        assertDoesNotThrow(() -> rule.enforce((String) null, PASSWORD));
    }

    @Test
    @DisplayName("BB6: parola vietata configurata")
    void bb06ConfiguredForbiddenWord() {
        conf.getWordsNotPermitted().add(PASSWORD);
        rule.setConf(conf);
        assertThrows(PasswordPolicyException.class, () -> rule.enforce(USERNAME, PASSWORD));
    }

    // BC: public enforce(User, String)

    @Test
    @DisplayName("BC1 base: utente verdi (gverdi, surname Verdi), password valida, schemasNotPermitted [surname]")
    void bc01Base() {
        User user = verdi(USERNAME);
        rule.setConf(conf);
        assertDoesNotThrow(() -> rule.enforce(user, PASSWORD));
    }

    @Test
    @DisplayName("BC2: password nulla, ritorno anticipato")
    void bc02NullPassword() {
        rule.setConf(conf);
        assertDoesNotThrow(() -> rule.enforce((User) null, null));
    }

    @Test
    @DisplayName("BC3: password troppo corta")
    void bc03TooShort() {
        User user = verdi(USERNAME);
        rule.setConf(conf);
        assertThrows(PasswordPolicyException.class, () -> rule.enforce(user, "Ab3!c45"));
    }

    @Test
    @DisplayName("BC4: password identica al valore surname vietato")
    void bc04ForbiddenSurname() {
        User user = verdi(USERNAME);
        conf.setMinLength(0);
        conf.setUppercase(0);
        conf.setDigit(0);
        conf.setSpecial(0);
        rule.setConf(conf);
        assertThrows(PasswordPolicyException.class, () -> rule.enforce(user, "Verdi"));
    }

    @Test
    @DisplayName("BC5: surname presente come sottostringa con controllo attivo")
    void bc05SurnameSubstring() {
        User user = verdi(USERNAME);
        conf.setNotPermittedAsSubstrings(true);
        rule.setConf(conf);
        assertThrows(PasswordPolicyException.class, () -> rule.enforce(user, "Ab3!Verdi"));
    }

    @Test
    @DisplayName("BC6: attributo surname assente")
    void bc06MissingSurname() {
        User user = verdi(USERNAME);
        when(user.getPlainAttr("surname")).thenReturn(Optional.empty());
        rule.setConf(conf);
        assertDoesNotThrow(() -> rule.enforce(user, PASSWORD));
    }

    @Test
    @DisplayName("BC7: attributo surname con lista di valori vuota")
    void bc07EmptySurnameValues() {
        User user = verdi(USERNAME);
        PlainAttr replacementSurname = attribute();
        when(user.getPlainAttr("surname")).thenReturn(Optional.of(replacementSurname));
        rule.setConf(conf);
        assertDoesNotThrow(() -> rule.enforce(user, PASSWORD));
    }

    @Test
    @DisplayName("BC8: nessuno schema vietato configurato")
    void bc08NoForbiddenSchemas() {
        User user = verdi(USERNAME);
        conf.getSchemasNotPermitted().clear();
        rule.setConf(conf);
        assertDoesNotThrow(() -> rule.enforce(user, PASSWORD));
    }

    @Test
    @DisplayName("BC9: valore vietato in un attributo multivalore")
    void bc09MultipleAttributeValues() {
        User user = verdi(USERNAME);
        PlainAttr replacementSurname = attribute("Rossi", PASSWORD);
        when(user.getPlainAttr("surname")).thenReturn(Optional.of(replacementSurname));
        rule.setConf(conf);
        assertThrows(PasswordPolicyException.class, () -> rule.enforce(user, PASSWORD));
    }

    // BD: public enforce(LinkedAccount)

    @Test
    @DisplayName("BD1 base: account con username giuseppe.verdi e password AES che in chiaro rispetta la regola")
    void bd01Base() throws Exception {
        LinkedAccount account = linkedAccount(ACCOUNT_USERNAME, ENCODED, CipherAlgorithm.AES);
        decoded(ENCODED, CipherAlgorithm.AES, PASSWORD);
        rule.setConf(conf);
        assertDoesNotThrow(() -> rule.enforce(account));
        verify(encryptor).decode(ENCODED, CipherAlgorithm.AES);
    }

    @Test
    @DisplayName("BD2: password cifrata assente, nessuna decodifica")
    void bd02NullEncodedPassword() throws Exception {
        LinkedAccount account = linkedAccount(ACCOUNT_USERNAME, null, CipherAlgorithm.AES);
        rule.setConf(conf);
        assertDoesNotThrow(() -> rule.enforce(account));
        verify(encryptor, never()).decode(org.mockito.ArgumentMatchers.anyString(),
                org.mockito.ArgumentMatchers.any());
    }

    @Test
    @DisplayName("BD3: account non autorizzato a decodificare segreti")
    void bd03CannotDecode() throws Exception {
        LinkedAccount account = linkedAccount(ACCOUNT_USERNAME, ENCODED, CipherAlgorithm.AES);
        when(account.canDecodeSecrets()).thenReturn(false);
        rule.setConf(conf);
        assertDoesNotThrow(() -> rule.enforce(account));
        verify(encryptor, never()).decode(org.mockito.ArgumentMatchers.anyString(),
                org.mockito.ArgumentMatchers.any());
    }

    @Test
    @DisplayName("BD4: decodifica restituisce null")
    void bd04DecodedNull() throws Exception {
        LinkedAccount account = linkedAccount(ACCOUNT_USERNAME, ENCODED, CipherAlgorithm.AES);
        decoded(ENCODED, CipherAlgorithm.AES, null);
        rule.setConf(conf);
        assertDoesNotThrow(() -> rule.enforce(account));
    }

    @Test
    @DisplayName("BD5: eccezione durante la decodifica, gestita senza propagazione")
    void bd05DecodeFailure() throws Exception {
        LinkedAccount account = linkedAccount(ACCOUNT_USERNAME, ENCODED, CipherAlgorithm.AES);
        when(encryptor.decode(ENCODED, CipherAlgorithm.AES)).thenThrow(new InvalidKeyException("bad key"));
        rule.setConf(conf);
        assertDoesNotThrow(() -> rule.enforce(account));
    }

    @Test
    @DisplayName("BD6: password decodificata troppo corta")
    void bd06DecodedTooShort() throws Exception {
        LinkedAccount account = linkedAccount(ACCOUNT_USERNAME, ENCODED, CipherAlgorithm.AES);
        decoded(ENCODED, CipherAlgorithm.AES, "Ab3!c45");
        rule.setConf(conf);
        assertThrows(PasswordPolicyException.class, () -> rule.enforce(account));
    }

    @Test
    @DisplayName("BD7: password decodificata uguale all'attributo surname vietato")
    void bd07ForbiddenSurname() throws Exception {
        LinkedAccount account = linkedAccount(ACCOUNT_USERNAME, ENCODED, CipherAlgorithm.AES);
        decoded(ENCODED, CipherAlgorithm.AES, PASSWORD);
        PlainAttr replacementSurname = attribute(PASSWORD);
        when(account.getPlainAttr("surname")).thenReturn(Optional.of(replacementSurname));
        rule.setConf(conf);
        assertThrows(PasswordPolicyException.class, () -> rule.enforce(account));
    }

    @Test
    @DisplayName("BD8: attributo surname assente")
    void bd08MissingSurname() throws Exception {
        LinkedAccount account = linkedAccount(ACCOUNT_USERNAME, ENCODED, CipherAlgorithm.AES);
        decoded(ENCODED, CipherAlgorithm.AES, PASSWORD);
        when(account.getPlainAttr("surname")).thenReturn(Optional.empty());
        rule.setConf(conf);
        assertDoesNotThrow(() -> rule.enforce(account));
    }

    @Test
    @DisplayName("BD9: valore surname vietato presente come sottostringa")
    void bd09ForbiddenSubstring() throws Exception {
        LinkedAccount account = linkedAccount(ACCOUNT_USERNAME, ENCODED, CipherAlgorithm.AES);
        decoded(ENCODED, CipherAlgorithm.AES, "Ab3!Verdi");
        conf.setNotPermittedAsSubstrings(true);
        rule.setConf(conf);
        assertThrows(PasswordPolicyException.class, () -> rule.enforce(account));
    }

    @Test
    @DisplayName("BD10: attributo surname senza valori")
    void bd10EmptySurname() throws Exception {
        LinkedAccount account = linkedAccount(ACCOUNT_USERNAME, ENCODED, CipherAlgorithm.AES);
        decoded(ENCODED, CipherAlgorithm.AES, PASSWORD);
        PlainAttr replacementSurname = attribute();
        when(account.getPlainAttr("surname")).thenReturn(Optional.of(replacementSurname));
        rule.setConf(conf);
        assertDoesNotThrow(() -> rule.enforce(account));
    }
}