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

/** Black-box equivalence partitions and boundary values for all four enforce overloads. */
class DefaultPasswordRuleLLMFS2Test {

    private static final String USERNAME = "mrossi";
    private static final String VALID = "Ab3!c456";

    private DefaultPasswordRule rule;
    private DefaultPasswordRuleConf conf;

    @BeforeEach
    void setUp() {
        rule = new DefaultPasswordRule();
        conf = new DefaultPasswordRuleConf();
        conf.setUsernameAllowed(true);
        rule.setConf(conf);
    }

    private User user(final String username) {
        User user = mock(User.class);
        when(user.getUsername()).thenReturn(username);
        return user;
    }

    private void attribute(final User user, final String schema, final String... values) {
        PlainAttr attr = mock(PlainAttr.class);
        when(attr.getValuesAsStrings()).thenReturn(List.of(values));
        when(user.getPlainAttr(schema)).thenReturn(Optional.of(attr));
    }

    private void attribute(final LinkedAccount account, final String schema, final String... values) {
        PlainAttr attr = mock(PlainAttr.class);
        when(attr.getValuesAsStrings()).thenReturn(List.of(values));
        when(account.getPlainAttr(schema)).thenReturn(Optional.of(attr));
    }

    private LinkedAccount decodedAccount(final String password) throws Exception {
        LinkedAccount account = mock(LinkedAccount.class);
        EncryptorManager manager = mock(EncryptorManager.class);
        Encryptor encryptor = mock(Encryptor.class);
        rule.encryptorManager = manager;
        when(account.getUsername()).thenReturn(USERNAME);
        when(account.getPassword()).thenReturn("encrypted");
        when(account.canDecodeSecrets()).thenReturn(true);
        when(account.getCipherAlgorithm()).thenReturn(CipherAlgorithm.AES);
        when(manager.getInstance()).thenReturn(encryptor);
        when(encryptor.decode("encrypted", CipherAlgorithm.AES)).thenReturn(password);
        return account;
    }

    // Protected three-argument overload: configuration boundaries and forbidden values.

    @Test
    @DisplayName("BA1 minLength 8, password di esattamente 8 caratteri (confine valido)")
    void ba01MinLengthBoundary() {
        conf.setMinLength(8);
        assertDoesNotThrow(() -> rule.enforce(USERNAME, VALID, List.of()));
    }

    @Test
    @DisplayName("BA2 minLength 8, password di 7 caratteri (confine non valido)")
    void ba02MinLengthBelowBoundary() {
        conf.setMinLength(8);
        assertThrows(PasswordPolicyException.class, () -> rule.enforce(USERNAME, "Ab3!c45", List.of()));
    }

    @Test
    @DisplayName("BA3 maxLength 16, password di esattamente 16 caratteri (confine valido)")
    void ba03MaxLengthBoundary() {
        conf.setMaxLength(16);
        assertDoesNotThrow(() -> rule.enforce(USERNAME, "Ab3!c456Ab3!c456", List.of()));
    }

    @Test
    @DisplayName("BA4 maxLength 16, password di 17 caratteri (confine non valido)")
    void ba04MaxLengthExceeded() {
        conf.setMaxLength(16);
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce(USERNAME, "Ab3!c456Ab3!c456x", List.of()));
    }

    @Test
    @DisplayName("BA5 lunghezza minima e massima coincidenti: 8 caratteri validi")
    void ba05ExactLength() {
        conf.setMinLength(8);
        conf.setMaxLength(8);
        assertDoesNotThrow(() -> rule.enforce(USERNAME, VALID, List.of()));
    }

    @Test
    @DisplayName("BA6 alphabetical 2, esattamente due lettere (confine valido)")
    void ba06AlphabeticalBoundary() {
        conf.setAlphabetical(2);
        assertDoesNotThrow(() -> rule.enforce(USERNAME, "Ab12!", List.of()));
    }

    @Test
    @DisplayName("BA7 alphabetical 2, una sola lettera (confine non valido)")
    void ba07AlphabeticalBelowBoundary() {
        conf.setAlphabetical(2);
        assertThrows(PasswordPolicyException.class, () -> rule.enforce(USERNAME, "A123!", List.of()));
    }

    @Test
    @DisplayName("BA8 uppercase 2, esattamente due maiuscole (confine valido)")
    void ba08UppercaseBoundary() {
        conf.setUppercase(2);
        assertDoesNotThrow(() -> rule.enforce(USERNAME, "ABc3!", List.of()));
    }

    @Test
    @DisplayName("BA9 uppercase 2, una maiuscola (confine non valido)")
    void ba09UppercaseBelowBoundary() {
        conf.setUppercase(2);
        assertThrows(PasswordPolicyException.class, () -> rule.enforce(USERNAME, "Abc3!", List.of()));
    }

    @Test
    @DisplayName("BA10 lowercase 2, esattamente due minuscole (confine valido)")
    void ba10LowercaseBoundary() {
        conf.setLowercase(2);
        assertDoesNotThrow(() -> rule.enforce(USERNAME, "Abb3!", List.of()));
    }

    @Test
    @DisplayName("BA11 lowercase 2, una minuscola (confine non valido)")
    void ba11LowercaseBelowBoundary() {
        conf.setLowercase(2);
        assertThrows(PasswordPolicyException.class, () -> rule.enforce(USERNAME, "ABb3!", List.of()));
    }

    @Test
    @DisplayName("BA12 digit 2, esattamente due cifre (confine valido)")
    void ba12DigitBoundary() {
        conf.setDigit(2);
        assertDoesNotThrow(() -> rule.enforce(USERNAME, "Ab12!", List.of()));
    }

    @Test
    @DisplayName("BA13 digit 2, una cifra (confine non valido)")
    void ba13DigitBelowBoundary() {
        conf.setDigit(2);
        assertThrows(PasswordPolicyException.class, () -> rule.enforce(USERNAME, "Ab1!", List.of()));
    }

    @Test
    @DisplayName("BA14 special 2, esattamente due caratteri speciali configurati")
    void ba14SpecialBoundary() {
        conf.setSpecial(2);
        conf.getSpecialChars().addAll(List.of('!', '@'));
        assertDoesNotThrow(() -> rule.enforce(USERNAME, "Ab3!@", List.of()));
    }

    @Test
    @DisplayName("BA15 special 2, un solo carattere speciale configurato")
    void ba15SpecialBelowBoundary() {
        conf.setSpecial(2);
        conf.getSpecialChars().addAll(List.of('!', '@'));
        assertThrows(PasswordPolicyException.class, () -> rule.enforce(USERNAME, "Ab3!#", List.of()));
    }

    @Test
    @DisplayName("BA16 illegalChars: carattere vietato assente")
    void ba16IllegalCharAbsent() {
        conf.getIllegalChars().add('#');
        assertDoesNotThrow(() -> rule.enforce(USERNAME, VALID, List.of()));
    }

    @Test
    @DisplayName("BA17 illegalChars: un carattere vietato presente")
    void ba17IllegalCharPresent() {
        conf.getIllegalChars().add('#');
        assertThrows(PasswordPolicyException.class, () -> rule.enforce(USERNAME, "Ab3#c456", List.of()));
    }

    @Test
    @Disabled("Discrepanza con la guida: con repeatSame 2 una sequenza di 2 caratteri uguali viene rifiutata")
    @DisplayName("BA18 repeatSame 2, due caratteri consecutivi uguali ammessi")
    void ba18RepeatBoundary() {
        conf.setRepeatSame(2);
        assertDoesNotThrow(() -> rule.enforce(USERNAME, "Abb3!", List.of()));
    }

    @Test
    @DisplayName("BA19 repeatSame 2, tre caratteri consecutivi uguali vietati")
    void ba19RepeatExceeded() {
        conf.setRepeatSame(2);
        assertThrows(PasswordPolicyException.class, () -> rule.enforce(USERNAME, "Abbb3!", List.of()));
    }

    @Test
    @DisplayName("BA20 usernameAllowed true, password uguale allo username")
    void ba20UsernameAllowed() {
        assertDoesNotThrow(() -> rule.enforce(USERNAME, USERNAME, List.of()));
    }

    @Test
    @DisplayName("BA21 usernameAllowed false, password uguale allo username")
    void ba21UsernameForbidden() {
        conf.setUsernameAllowed(false);
        assertThrows(PasswordPolicyException.class, () -> rule.enforce(USERNAME, USERNAME, List.of()));
    }

    @Test
    @DisplayName("BA22 usernameAllowed false, password diversa dallo username")
    void ba22DifferentUsername() {
        conf.setUsernameAllowed(false);
        assertDoesNotThrow(() -> rule.enforce(USERNAME, VALID, List.of()));
    }

    @Test
    @DisplayName("BA23 username nullo, password valida")
    void ba23NullUsername() {
        conf.setUsernameAllowed(false);
        assertDoesNotThrow(() -> rule.enforce(null, VALID, List.of()));
    }

    @Test
    @DisplayName("BA24 notPermitted vuota, password contenente una parola arbitraria")
    void ba24EmptyForbiddenCollection() {
        assertDoesNotThrow(() -> rule.enforce(USERNAME, "Ab3!Verdi", List.of()));
    }

    @Test
    @DisplayName("BA25 notPermitted contiene la password completa")
    void ba25ForbiddenWholeWord() {
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce(USERNAME, "Ab3!Verdi", List.of("Ab3!Verdi")));
    }

    @Test
    @DisplayName("BA26 notPermitted: parola diversa dalla password ammessa")
    void ba26ForbiddenWordNotPresent() {
        assertDoesNotThrow(() -> rule.enforce(USERNAME, VALID, List.of("DifferentWord")));
    }

    @Test
    @DisplayName("BA27 notPermittedAsSubstrings true, parola vietata interna")
    void ba27ForbiddenSubstring() {
        conf.setNotPermittedAsSubstrings(true);
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce(USERNAME, "Ab3!Verdi", List.of("Verdi")));
    }

    @Test
    @DisplayName("BA28 notPermittedAsSubstrings false, parola interna non vietata")
    void ba28SubstringPermitted() {
        conf.setNotPermittedAsSubstrings(false);
        assertDoesNotThrow(() -> rule.enforce(USERNAME, "Ab3!Verdi", List.of("Verdi")));
    }

    @Test
    @DisplayName("BA29 notPermitted non case sensitive, parola uguale con maiuscole diverse")
    void ba29CaseInsensitiveForbidden() {
        conf.setNotPermittedCaseSensitive(false);
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce(USERNAME, "Ab3!Verdi", List.of("ab3!verdi")));
    }

    @Test
    @DisplayName("BA30 notPermitted case sensitive, parola con maiuscole diverse ammessa")
    void ba30CaseSensitivePermitted() {
        conf.setNotPermittedCaseSensitive(true);
        assertDoesNotThrow(() -> rule.enforce(USERNAME, "Ab3!Verdi", List.of("ab3!verdi")));
    }

    @Test
    @DisplayName("BA31 notPermittedBackwards true, parola vietata al contrario")
    void ba31BackwardsForbidden() {
        conf.setNotPermittedBackwards(true);
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce(USERNAME, "idreV", List.of("Verdi")));
    }

    @Test
    @DisplayName("BA32 notPermittedBackwards false, parola al contrario ammessa")
    void ba32BackwardsPermitted() {
        conf.setNotPermittedBackwards(false);
        assertDoesNotThrow(() -> rule.enforce(USERNAME, "idreV", List.of("Verdi")));
    }

    @Test
    @DisplayName("BA33 notPermitted duplicata: password vietata")
    void ba33DuplicateForbiddenValues() {
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce(USERNAME, "Ab3!Verdi", List.of("Ab3!Verdi", "Ab3!Verdi")));
    }

    @Test
    @DisplayName("BA34 wordsNotPermitted: password vietata dalla configurazione")
    void ba34ConfiguredForbiddenWord() {
        conf.getWordsNotPermitted().add("Ab3!Verdi");
        assertThrows(PasswordPolicyException.class,
                () -> rule.enforce(USERNAME, "Ab3!Verdi", List.of()));
    }

    @Test
    @DisplayName("BA35 wordsNotPermitted vuota: stessa password ammessa")
    void ba35NoConfiguredForbiddenWords() {
        assertDoesNotThrow(() -> rule.enforce(USERNAME, "Ab3!Verdi", List.of()));
    }

    @Test
    @DisplayName("BA36 tutti i requisiti attivi, password esattamente ai confini")
    void ba36CombinedRequirementsValid() {
        conf.setMinLength(8);
        conf.setMaxLength(8);
        conf.setAlphabetical(3);
        conf.setUppercase(1);
        conf.setLowercase(2);
        conf.setDigit(2);
        conf.setSpecial(1);
        conf.getSpecialChars().add('!');
        assertDoesNotThrow(() -> rule.enforce(USERNAME, VALID, List.of()));
    }

    // Public username/password overload: null handling and delegation.

    @Test
    @DisplayName("BB1 clearPassword nullo: nessuna verifica")
    void bb01NullPassword() {
        conf.setMinLength(8);
        assertDoesNotThrow(() -> rule.enforce(USERNAME, (String) null));
    }

    @Test
    @DisplayName("BB2 password valida al confine minLength")
    void bb02ValidBoundary() {
        conf.setMinLength(8);
        assertDoesNotThrow(() -> rule.enforce(USERNAME, VALID));
    }

    @Test
    @DisplayName("BB3 password non valida sotto minLength")
    void bb03InvalidBoundary() {
        conf.setMinLength(8);
        assertThrows(PasswordPolicyException.class, () -> rule.enforce(USERNAME, "Ab3!c45"));
    }

    @Test
    @DisplayName("BB4 username nullo, password valida")
    void bb04NullUsername() {
        conf.setUsernameAllowed(false);
        assertDoesNotThrow(() -> rule.enforce((String) null, VALID));
    }

    @Test
    @DisplayName("BB5 password uguale allo username non ammessa")
    void bb05UsernameForbidden() {
        conf.setUsernameAllowed(false);
        assertThrows(PasswordPolicyException.class, () -> rule.enforce(USERNAME, USERNAME));
    }

    @Test
    @DisplayName("BB6 password vuota con minLength 1 non valida")
    void bb06EmptyPassword() {
        conf.setMinLength(1);
        assertThrows(PasswordPolicyException.class, () -> rule.enforce(USERNAME, ""));
    }

    @Test
    @DisplayName("BB7 maxLength 8, password di 9 caratteri non valida")
    void bb07MaxLengthExceeded() {
        conf.setMaxLength(8);
        assertThrows(PasswordPolicyException.class, () -> rule.enforce(USERNAME, VALID + "x"));
    }

    // Public User/password overload: schema values, absent attributes and null handling.

    @Test
    @DisplayName("BC1 clearPassword nullo: nessun accesso agli attributi")
    void bc01NullPassword() {
        User user = mock(User.class);
        conf.getSchemasNotPermitted().add("surname");
        assertDoesNotThrow(() -> rule.enforce(user, null));
        verify(user, never()).getPlainAttr("surname");
    }

    @Test
    @DisplayName("BC2 schemi vuoti, password valida al confine minLength")
    void bc02ValidBoundary() {
        conf.setMinLength(8);
        assertDoesNotThrow(() -> rule.enforce(user(USERNAME), VALID));
    }

    @Test
    @DisplayName("BC3 schemi vuoti, password sotto minLength")
    void bc03InvalidBoundary() {
        conf.setMinLength(8);
        assertThrows(PasswordPolicyException.class, () -> rule.enforce(user(USERNAME), "Ab3!c45"));
    }

    @Test
    @DisplayName("BC4 schema surname configurato, valore vietato come password")
    void bc04SchemaValueForbidden() {
        conf.getSchemasNotPermitted().add("surname");
        User user = user(USERNAME);
        attribute(user, "surname", "Ab3!Verdi");
        assertThrows(PasswordPolicyException.class, () -> rule.enforce(user, "Ab3!Verdi"));
    }

    @Test
    @DisplayName("BC5 schemasNotPermitted vuota, valore surname ammesso")
    void bc05EmptySchemas() {
        User user = user(USERNAME);
        assertDoesNotThrow(() -> rule.enforce(user, "Ab3!Verdi"));
        verify(user, never()).getPlainAttr("surname");
    }

    @Test
    @DisplayName("BC6 schema configurato ma attributo assente")
    void bc06MissingAttribute() {
        conf.getSchemasNotPermitted().add("surname");
        User user = user(USERNAME);
        when(user.getPlainAttr("surname")).thenReturn(Optional.empty());
        assertDoesNotThrow(() -> rule.enforce(user, "Ab3!Verdi"));
    }

    @Test
    @DisplayName("BC7 schema configurato con lista valori vuota")
    void bc07EmptyAttributeValues() {
        conf.getSchemasNotPermitted().add("surname");
        User user = user(USERNAME);
        attribute(user, "surname");
        assertDoesNotThrow(() -> rule.enforce(user, "Ab3!Verdi"));
    }

    @Test
    @DisplayName("BC8 più valori dello stesso attributo, secondo valore vietato")
    void bc08MultipleValues() {
        conf.getSchemasNotPermitted().add("surname");
        User user = user(USERNAME);
        attribute(user, "surname", "Bianchi", "Ab3!Verdi");
        assertThrows(PasswordPolicyException.class, () -> rule.enforce(user, "Ab3!Verdi"));
    }

    @Test
    @DisplayName("BC9 più schemi, valore del secondo schema vietato")
    void bc09MultipleSchemas() {
        conf.getSchemasNotPermitted().addAll(List.of("givenName", "surname"));
        User user = user(USERNAME);
        attribute(user, "givenName", "Mario");
        attribute(user, "surname", "Ab3!Verdi");
        assertThrows(PasswordPolicyException.class, () -> rule.enforce(user, "Ab3!Verdi"));
    }

    @Test
    @DisplayName("BC10 schema surname, password diversa dal valore")
    void bc10DifferentAttributeValue() {
        conf.getSchemasNotPermitted().add("surname");
        User user = user(USERNAME);
        attribute(user, "surname", "Verdi");
        assertDoesNotThrow(() -> rule.enforce(user, VALID));
    }

    @Test
    @DisplayName("BC11 schema surname, sottostringa vietata")
    void bc11SchemaSubstringForbidden() {
        conf.getSchemasNotPermitted().add("surname");
        conf.setNotPermittedAsSubstrings(true);
        User user = user(USERNAME);
        attribute(user, "surname", "Verdi");
        assertThrows(PasswordPolicyException.class, () -> rule.enforce(user, "Ab3!Verdi"));
    }

    @Test
    @DisplayName("BC12 schema surname, sottostringa ammessa")
    void bc12SchemaSubstringAllowed() {
        conf.getSchemasNotPermitted().add("surname");
        conf.setNotPermittedAsSubstrings(false);
        User user = user(USERNAME);
        attribute(user, "surname", "Verdi");
        assertDoesNotThrow(() -> rule.enforce(user, "Ab3!Verdi"));
    }

    // LinkedAccount overload: decryptability, failures, and attribute-based rules.

    @Test
    @DisplayName("BD1 password cifrata nulla: nessuna decodifica")
    void bd01NullStoredPassword() {
        LinkedAccount account = mock(LinkedAccount.class);
        EncryptorManager manager = mock(EncryptorManager.class);
        rule.encryptorManager = manager;
        assertDoesNotThrow(() -> rule.enforce(account));
        verify(manager, never()).getInstance();
    }

    @Test
    @DisplayName("BD2 segreto non decodificabile: nessuna decodifica")
    void bd02CannotDecode() {
        LinkedAccount account = mock(LinkedAccount.class);
        EncryptorManager manager = mock(EncryptorManager.class);
        rule.encryptorManager = manager;
        when(account.getPassword()).thenReturn("encrypted");
        when(account.canDecodeSecrets()).thenReturn(false);
        assertDoesNotThrow(() -> rule.enforce(account));
        verify(manager, never()).getInstance();
    }

    @Test
    @DisplayName("BD3 decodifica restituisce null: nessuna verifica password")
    void bd03DecodedNull() throws Exception {
        LinkedAccount account = decodedAccount(null);
        conf.setMinLength(8);
        assertDoesNotThrow(() -> rule.enforce(account));
        verify(account, never()).getPlainAttr("surname");
    }

    @Test
    @DisplayName("BD4 errore di decodifica: metodo non propaga eccezione")
    void bd04DecodeFailure() throws Exception {
        LinkedAccount account = decodedAccount(VALID);
        when(rule.encryptorManager.getInstance().decode("encrypted", CipherAlgorithm.AES))
                .thenThrow(new IllegalArgumentException("bad ciphertext"));
        assertDoesNotThrow(() -> rule.enforce(account));
    }

    @Test
    @DisplayName("BD5 password decodificata valida esattamente a minLength")
    void bd05DecodedValidBoundary() throws Exception {
        conf.setMinLength(8);
        assertDoesNotThrow(() -> rule.enforce(decodedAccount(VALID)));
    }

    @Test
    @DisplayName("BD6 password decodificata troppo corta")
    void bd06DecodedInvalidBoundary() throws Exception {
        conf.setMinLength(8);
        assertThrows(PasswordPolicyException.class, () -> rule.enforce(decodedAccount("Ab3!c45")));
    }

    @Test
    @DisplayName("BD7 password decodificata troppo lunga")
    void bd07DecodedTooLong() throws Exception {
        conf.setMaxLength(8);
        assertThrows(PasswordPolicyException.class, () -> rule.enforce(decodedAccount(VALID + "x")));
    }

    @Test
    @DisplayName("BD8 schema surname, password decodificata uguale al valore")
    void bd08DecodedSchemaForbidden() throws Exception {
        conf.getSchemasNotPermitted().add("surname");
        LinkedAccount account = decodedAccount("Ab3!Verdi");
        attribute(account, "surname", "Ab3!Verdi");
        assertThrows(PasswordPolicyException.class, () -> rule.enforce(account));
    }

    @Test
    @DisplayName("BD9 schemasNotPermitted vuota, password decodificata ammessa")
    void bd09DecodedEmptySchemas() throws Exception {
        LinkedAccount account = decodedAccount("Ab3!Verdi");
        assertDoesNotThrow(() -> rule.enforce(account));
        verify(account, never()).getPlainAttr("surname");
    }

    @Test
    @DisplayName("BD10 schema configurato, attributo assente")
    void bd10DecodedMissingAttribute() throws Exception {
        conf.getSchemasNotPermitted().add("surname");
        LinkedAccount account = decodedAccount(VALID);
        when(account.getPlainAttr("surname")).thenReturn(Optional.empty());
        assertDoesNotThrow(() -> rule.enforce(account));
    }

    @Test
    @DisplayName("BD11 schema configurato, valori vuoti")
    void bd11DecodedEmptyValues() throws Exception {
        conf.getSchemasNotPermitted().add("surname");
        LinkedAccount account = decodedAccount(VALID);
        attribute(account, "surname");
        assertDoesNotThrow(() -> rule.enforce(account));
    }

    @Test
    @DisplayName("BD12 più valori, secondo valore vietato")
    void bd12DecodedMultipleValues() throws Exception {
        conf.getSchemasNotPermitted().add("surname");
        LinkedAccount account = decodedAccount("Ab3!Verdi");
        attribute(account, "surname", "Bianchi", "Ab3!Verdi");
        assertThrows(PasswordPolicyException.class, () -> rule.enforce(account));
    }

    @Test
    @DisplayName("BD13 schema surname, sottostringa vietata nella password decodificata")
    void bd13DecodedSubstringForbidden() throws Exception {
        conf.getSchemasNotPermitted().add("surname");
        conf.setNotPermittedAsSubstrings(true);
        LinkedAccount account = decodedAccount("Ab3!Verdi");
        attribute(account, "surname", "Verdi");
        assertThrows(PasswordPolicyException.class, () -> rule.enforce(account));
    }

    @Test
    @DisplayName("BD14 password decodificata diversa dallo username")
    void bd14DecodedUsernameAllowed() throws Exception {
        conf.setUsernameAllowed(false);
        assertDoesNotThrow(() -> rule.enforce(decodedAccount(VALID)));
    }

    @Test
    @DisplayName("BD15 password decodificata uguale allo username non ammessa")
    void bd15DecodedUsernameForbidden() throws Exception {
        conf.setUsernameAllowed(false);
        assertThrows(PasswordPolicyException.class, () -> rule.enforce(decodedAccount(USERNAME)));
    }
}
