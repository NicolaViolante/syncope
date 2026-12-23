package org.apache.syncope.core.spring.policy;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.security.InvalidKeyException;
import java.util.ArrayList;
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

/** Black-box tests for the four DefaultPasswordRule.enforce overloads. */
class DefaultPasswordRuleLLMFS1Test {

    private static final String USERNAME = "tester";
    private static final String VALID = "Ab3!cdef";

    private DefaultPasswordRule rule;
    private DefaultPasswordRuleConf conf;
    private EncryptorManager encryptorManager;
    private Encryptor encryptor;

    @BeforeEach
    void setUp() {
        rule = new DefaultPasswordRule();
        conf = new DefaultPasswordRuleConf();
        conf.setMinLength(8);
        conf.setMaxLength(16);
        conf.setUppercase(1);
        conf.setLowercase(1);
        conf.setDigit(1);
        conf.setSpecial(1);
        conf.getSpecialChars().add('!');
        conf.setUsernameAllowed(false);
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

    private User user(final String username) {
        User user = mock(User.class);
        when(user.getUsername()).thenReturn(username);
        return user;
    }

    private LinkedAccount account(final String password, final CipherAlgorithm algorithm,
                                  final boolean canDecode) {
        LinkedAccount account = mock(LinkedAccount.class);
        when(account.getPassword()).thenReturn(password);
        if (password != null) {
            when(account.canDecodeSecrets()).thenReturn(canDecode);
        }
        if (canDecode && password != null) {
            when(account.getCipherAlgorithm()).thenReturn(algorithm);
        }
        return account;
    }

    private void decoding(final String encoded, final CipherAlgorithm algorithm, final String clear)
            throws Exception {
        when(encryptorManager.getInstance()).thenReturn(encryptor);
        when(encryptor.decode(encoded, algorithm)).thenReturn(clear);
    }

    @Test
    @DisplayName("BA1 password valida con lista vietata vuota")
    void ba01ValidPassword() {
        assertDoesNotThrow(() -> rule.enforce(USERNAME, VALID, new ArrayList<>()));
    }

    @Test
    @DisplayName("BA2 password di 7 caratteri inferiore al minimo")
    void ba02BelowMinimumLength() {
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce(USERNAME, "Ab3!cde", List.of()));
    }

    @Test
    @DisplayName("BA3 password di 8 caratteri al limite minimo")
    void ba03AtMinimumLength() {
        assertDoesNotThrow(() -> rule.enforce(USERNAME, VALID, List.of()));
    }

    @Test
    @DisplayName("BA4 password di 16 caratteri al limite massimo")
    void ba04AtMaximumLength() {
        assertDoesNotThrow(() -> rule.enforce(USERNAME, "Ab3!cdefghijklmn", List.of()));
    }

    @Test
    @DisplayName("BA5 password di 17 caratteri superiore al massimo")
    void ba05AboveMaximumLength() {
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce(USERNAME, "Ab3!cdefghijklmno", List.of()));
    }

    @Test
    @DisplayName("BA6 password senza maiuscole")
    void ba06MissingUppercase() {
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce(USERNAME, "ab3!cdef", List.of()));
    }

    @Test
    @DisplayName("BA7 password senza minuscole")
    void ba07MissingLowercase() {
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce(USERNAME, "AB3!CDEF", List.of()));
    }

    @Test
    @DisplayName("BA8 password senza cifre")
    void ba08MissingDigit() {
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce(USERNAME, "Abc!defg", List.of()));
    }

    @Test
    @DisplayName("BA9 password senza caratteri speciali richiesti")
    void ba09MissingSpecial() {
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce(USERNAME, "Ab3xcdef", List.of()));
    }

    @Test
    @DisplayName("BA10 password uguale allo username vietato")
    void ba10UsernameNotAllowed() {
        conf.setMinLength(0);
        conf.setUppercase(0);
        conf.setDigit(0);
        conf.setSpecial(0);
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce(USERNAME, USERNAME, List.of()));
    }

    @Test
    @DisplayName("BA11 username nullo con password valida")
    void ba11NullUsername() {
        assertDoesNotThrow(() -> rule.enforce(null, VALID, List.of()));
    }

    @Test
    @DisplayName("BA12 parola vietata come password intera")
    void ba12ForbiddenWholeWord() {
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce(USERNAME, VALID, List.of(VALID)));
    }

    @Test
    @DisplayName("BA13 parola vietata solo come sottostringa con opzione attiva")
    void ba13ForbiddenSubstring() {
        conf.setNotPermittedAsSubstrings(true);
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce(USERNAME, "Ab3!admin", List.of("admin")));
    }

    @Test
    @DisplayName("BA14 sottostringa ammessa quando il controllo e' solo sulla parola intera")
    void ba14SubstringAllowedWhenDisabled() {
        conf.setNotPermittedAsSubstrings(false);
        assertDoesNotThrow(() -> rule.enforce(USERNAME, "Ab3!admin", List.of("admin")));
    }

    @Test
    @DisplayName("BA15 confronto della parola vietata senza distinzione maiuscole")
    void ba15ForbiddenCaseInsensitive() {
        conf.setNotPermittedAsSubstrings(true);
        conf.setNotPermittedCaseSensitive(false);
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce(USERNAME, "Ab3!ADMIN", List.of("admin")));
    }

    @Test
    @DisplayName("BA16 confronto della parola vietata con distinzione maiuscole")
    void ba16ForbiddenCaseSensitive() {
        conf.setNotPermittedAsSubstrings(true);
        conf.setNotPermittedCaseSensitive(true);
        assertDoesNotThrow(() -> rule.enforce(USERNAME, "Ab3!ADMIN", List.of("admin")));
    }

    @Test
    @DisplayName("BA17 parole vietate duplicate non impediscono la validazione")
    void ba17DuplicateForbiddenWords() {
        conf.setNotPermittedAsSubstrings(true);
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce(USERNAME, "Ab3!admin", List.of("admin", "admin", "other")));
    }

    @Test
    @DisplayName("BA18 parola vietata al contrario con controllo inverso attivo")
    void ba18ForbiddenBackwards() {
        conf.setNotPermittedAsSubstrings(true);
        conf.setNotPermittedBackwards(true);
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce(USERNAME, "Ab3!nimda", List.of("admin")));
    }

    @Test
    @DisplayName("BA19 carattere illegale presente")
    void ba19IllegalCharacter() {
        conf.getIllegalChars().add('#');
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce(USERNAME, "Ab3!cde#", List.of()));
    }

    @Test
    @DisplayName("BA20 parola vietata definita direttamente nella configurazione")
    void ba20ConfiguredForbiddenWord() {
        conf.getWordsNotPermitted().add("Ab3!cdef");
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce(USERNAME, VALID, List.of()));
    }

    @Test
    @DisplayName("BB1 password nulla ignorata dall'overload username")
    void bb01NullPassword() {
        assertDoesNotThrow(() -> rule.enforce(USERNAME, (String) null));
    }

    @Test
    @DisplayName("BB2 password valida nell'overload username")
    void bb02ValidPassword() {
        assertDoesNotThrow(() -> rule.enforce(USERNAME, VALID));
    }

    @Test
    @DisplayName("BB3 password non valida nell'overload username")
    void bb03InvalidPassword() {
        assertThrows(PasswordPolicyException.class, () -> rule.enforce(USERNAME, "Ab3!cde"));
    }

    @Test
    @DisplayName("BC1 password nulla dell'utente ignorata senza leggere attributi")
    void bc01NullUserPassword() {
        assertDoesNotThrow(() -> rule.enforce((User) null, null));
    }

    @Test
    @DisplayName("BC2 utente senza schemi vietati e password valida")
    void bc02ValidUserPassword() {
        assertDoesNotThrow(() -> rule.enforce(user(USERNAME), VALID));
    }

    @Test
    @DisplayName("BC3 password dell'utente troppo corta")
    void bc03InvalidUserPassword() {
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce(user(USERNAME), "Ab3!cde"));
    }

    @Test
    @DisplayName("BC4 attributo utente vietato come sottostringa")
    void bc04ForbiddenUserAttribute() {
        conf.getSchemasNotPermitted().add("firstName");
        conf.setNotPermittedAsSubstrings(true);
        User user = user(USERNAME);
        PlainAttr firstName = attribute("admin");
        when(user.getPlainAttr("firstName")).thenReturn(Optional.of(firstName));
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce(user, "Ab3!admin"));
    }

    @Test
    @DisplayName("BC5 schemi mancanti e attributi vuoti ignorati")
    void bc05MissingAndEmptyAttributes() {
        conf.getSchemasNotPermitted().addAll(List.of("missing", "empty"));
        User user = user(USERNAME);
        when(user.getPlainAttr("missing")).thenReturn(Optional.empty());
        PlainAttr empty = attribute();
        when(user.getPlainAttr("empty")).thenReturn(Optional.of(empty));
        assertDoesNotThrow(() -> rule.enforce(user, VALID));
    }

    @Test
    @DisplayName("BC6 piu' valori di attributi utente controllati")
    void bc06MultipleUserAttributeValues() {
        conf.getSchemasNotPermitted().addAll(List.of("firstName", "city"));
        conf.setNotPermittedAsSubstrings(true);
        User user = user(USERNAME);
        PlainAttr firstName = attribute("other", "unused");
        when(user.getPlainAttr("firstName")).thenReturn(Optional.of(firstName));
        PlainAttr city = attribute("admin");
        when(user.getPlainAttr("city")).thenReturn(Optional.of(city));
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce(user, "Ab3!admin"));
    }

    @Test
    @DisplayName("BD1 account senza password ignorato")
    void bd01AccountWithoutPassword() {
        LinkedAccount account = account(null, CipherAlgorithm.AES, true);
        assertDoesNotThrow(() -> rule.enforce(account));
        verify(encryptorManager, never()).getInstance();
    }

    @Test
    @DisplayName("BD2 account con segreto non decodificabile ignorato")
    void bd02CannotDecodeSecrets() {
        LinkedAccount account = account("hash", CipherAlgorithm.SHA256, false);
        assertDoesNotThrow(() -> rule.enforce(account));
        verify(encryptorManager, never()).getInstance();
    }

    @Test
    @DisplayName("BD3 account AES con password valida decodificata")
    void bd03ValidDecodedPassword() throws Exception {
        LinkedAccount account = account("encrypted", CipherAlgorithm.AES, true);
        when(account.getUsername()).thenReturn(USERNAME);
        decoding("encrypted", CipherAlgorithm.AES, VALID);
        assertDoesNotThrow(() -> rule.enforce(account));
        verify(encryptor).decode("encrypted", CipherAlgorithm.AES);
    }

    @Test
    @DisplayName("BD4 account AES con password decodificata troppo corta")
    void bd04InvalidDecodedPassword() throws Exception {
        LinkedAccount account = account("encrypted", CipherAlgorithm.AES, true);
        when(account.getUsername()).thenReturn(USERNAME);
        decoding("encrypted", CipherAlgorithm.AES, "Ab3!cde");
        assertThrows(PasswordPolicyException.class, () -> rule.enforce(account));
    }

    @Test
    @DisplayName("BD5 errore di decodifica gestito senza eccezioni")
    void bd05DecodeFailure() throws Exception {
        LinkedAccount account = account("broken", CipherAlgorithm.AES, true);
        when(encryptorManager.getInstance()).thenReturn(encryptor);
        when(encryptor.decode("broken", CipherAlgorithm.AES)).thenThrow(new InvalidKeyException("bad key"));
        assertDoesNotThrow(() -> rule.enforce(account));
    }

    @Test
    @DisplayName("BD6 decodifica nulla ignorata")
    void bd06NullDecodedPassword() throws Exception {
        LinkedAccount account = account("encrypted", CipherAlgorithm.AES, true);
        decoding("encrypted", CipherAlgorithm.AES, null);
        assertDoesNotThrow(() -> rule.enforce(account));
    }

    @Test
    @DisplayName("BD7 attributo dell'account vietato nella password decodificata")
    void bd07ForbiddenAccountAttribute() throws Exception {
        conf.getSchemasNotPermitted().add("city");
        conf.setNotPermittedAsSubstrings(true);
        LinkedAccount account = account("encrypted", CipherAlgorithm.AES, true);
        when(account.getUsername()).thenReturn(USERNAME);
        PlainAttr city = attribute("admin");
        when(account.getPlainAttr("city")).thenReturn(Optional.of(city));
        decoding("encrypted", CipherAlgorithm.AES, "Ab3!admin");
        assertThrows(PasswordPolicyException.class, () -> rule.enforce(account));
    }

    @Test
    @DisplayName("BD8 attributi account mancanti o vuoti ignorati")
    void bd08MissingAccountAttributes() throws Exception {
        conf.getSchemasNotPermitted().addAll(List.of("missing", "empty"));
        LinkedAccount account = account("encrypted", CipherAlgorithm.AES, true);
        when(account.getUsername()).thenReturn(USERNAME);
        when(account.getPlainAttr("missing")).thenReturn(Optional.empty());
        PlainAttr empty = attribute();
        when(account.getPlainAttr("empty")).thenReturn(Optional.of(empty));
        decoding("encrypted", CipherAlgorithm.AES, VALID);
        assertDoesNotThrow(() -> rule.enforce(account));
    }

    @Test
    @DisplayName("BE1 configurazione corretta conservata")
    void be01Configuration() {
        assertSame(conf, rule.getConf());
    }

    @Test
    @DisplayName("BE2 configurazione di tipo errato rifiutata")
    void be02WrongConfigurationType() {
        assertThrows(IllegalArgumentException.class,
                () -> rule.setConf(mock(org.apache.syncope.common.lib.policy.PasswordRuleConf.class)));
    }
}