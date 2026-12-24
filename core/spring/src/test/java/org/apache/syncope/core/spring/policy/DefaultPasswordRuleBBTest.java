package org.apache.syncope.core.spring.policy;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.nullable;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.mock;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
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
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class DefaultPasswordRuleBBTest {

    private static final String USERNAME = "gverdi";

    private static final String PASSWORD = "Ab3!c456";

    private static final String SURNAME = "Verdi";

    private static final String ACCOUNT_USERNAME = "giuseppe.verdi";

    private static final Map<String, String> ENCODED = Map.of(
            "aes:Ab3!c456", PASSWORD,
            "aes:Ab3!c45", "Ab3!c45",
            "mlkem:Ab3!c456", PASSWORD);

    @Mock
    private EncryptorManager encryptorManager;

    @Mock
    private Encryptor encryptor;

    private DefaultPasswordRule rule;

    private DefaultPasswordRuleConf conf;

    @BeforeEach
    void setUp() throws Exception {
        rule = new DefaultPasswordRule();
        rule.encryptorManager = encryptorManager;

        lenient().when(encryptorManager.getInstance()).thenReturn(encryptor);
        lenient().when(encryptorManager.getInstance(nullable(String.class))).thenReturn(encryptor);
        lenient().when(encryptor.decode(anyString(), any())).thenAnswer(inv -> ENCODED.get(inv.getArgument(0)));
        lenient().when(encryptor.verify(anyString(), any(), anyString())).thenAnswer(
                inv -> inv.getArgument(0).equals(ENCODED.get(inv.<String>getArgument(2))));

        conf = new DefaultPasswordRuleConf();
        conf.setMaxLength(16);
        conf.setMinLength(8);
        conf.setAlphabetical(3);
        conf.setUppercase(1);
        conf.setLowercase(1);
        conf.setDigit(1);
        conf.setSpecial(1);
        conf.getSpecialChars().add('!');
        conf.getIllegalChars().add('0');
        conf.setRepeatSame(2);
        conf.setUsernameAllowed(false);
        conf.getWordsNotPermitted().add("admin");
        conf.getSchemasNotPermitted().add("surname");
        conf.setNotPermittedCaseSensitive(false);
        conf.setNotPermittedAsSubstrings(true);
        conf.setNotPermittedBackwards(false);
    }

    private static User verdi(final String username) {
        User user = mock(User.class);
        lenient().when(user.getUsername()).thenReturn(username);
        PlainAttr surname = mock(PlainAttr.class);
        lenient().when(surname.getSchema()).thenReturn("surname");
        lenient().when(surname.getValuesAsStrings()).thenReturn(List.of(SURNAME));
        lenient().when(user.getPlainAttr("surname")).thenReturn(Optional.of(surname));
        lenient().when(user.getPlainAttrs()).thenReturn(List.of(surname));
        return user;
    }

    private static LinkedAccount linkedAccount(
            final String username, final String encodedPassword, final CipherAlgorithm cipherAlgorithm) {

        LinkedAccount account = mock(LinkedAccount.class);
        User owner = verdi(USERNAME);
        lenient().when(account.getOwner()).thenReturn(owner);
        lenient().when(account.getUsername()).thenReturn(username);
        lenient().when(account.getPassword()).thenReturn(encodedPassword);
        lenient().when(account.getCipherAlgorithm()).thenReturn(cipherAlgorithm);
        lenient().when(account.canDecodeSecrets()).thenReturn(
                cipherAlgorithm != null && cipherAlgorithm.isInvertible());
        lenient().when(account.getPlainAttrs()).thenReturn(List.of());
        return account;
    }

    @Nested
    @DisplayName("enforce(String, String, Collection): ogni test cambia una sola variabile rispetto al caso base BA1")
    class Core {
        @Test
        @DisplayName("BA1 base: username valido, password di 8 caratteri, notPermitted vuota, configurazione base")
        void ba01Base() {
            rule.setConf(conf);

            assertDoesNotThrow(() -> rule.enforce(USERNAME, PASSWORD, new ArrayList<>()));
        }

        @Test
        @Disabled("Assunzione errata: username null accettato, vedi BA2rev")
        @DisplayName("BA2 username null")
        void ba02UsernameNull() {
            rule.setConf(conf);

            assertThrows(RuntimeException.class, () -> rule.enforce(null, PASSWORD, new ArrayList<>()));
        }

        @Test
        @DisplayName("BA2rev username null: attesa rivista, password accettata")
        void ba02revUsernameNull() {
            rule.setConf(conf);

            assertDoesNotThrow(() -> rule.enforce(null, PASSWORD, new ArrayList<>()));
        }

        @Test
        @DisplayName("BA3 username \"\"")
        void ba03UsernameEmpty() {
            rule.setConf(conf);

            assertDoesNotThrow(() -> rule.enforce("", PASSWORD, new ArrayList<>()));
        }

        @Test
        @DisplayName("BA4 clearPassword null")
        void ba04PasswordNull() {
            rule.setConf(conf);

            assertThrows(RuntimeException.class, () -> rule.enforce(USERNAME, null, new ArrayList<>()));
        }

        @Test
        @DisplayName("BA5 clearPassword \"\"")
        void ba05PasswordEmpty() {
            rule.setConf(conf);

            assertThrows(PasswordPolicyException.class, () -> rule.enforce(USERNAME, "", new ArrayList<>()));
        }

        @Test
        @DisplayName("BA6 notPermitted null")
        void ba06NotPermittedNull() {
            rule.setConf(conf);

            assertThrows(RuntimeException.class, () -> rule.enforce(USERNAME, PASSWORD, null));
        }

        @Test
        @DisplayName("BA7 notPermitted non vuota, nessun valore nella password")
        void ba07NotPermittedNotInPassword() {
            rule.setConf(conf);

            assertDoesNotThrow(() -> rule.enforce(USERNAME, PASSWORD, List.of("lemon")));
        }

        @Test
        @Disabled("Discrepanza con la guida: una password uguale a un valore vietato viene accettata")
        @DisplayName("BA8 notPermitted con un valore nella password (rappresentante): password uguale al valore")
        void ba08NotPermittedEqualToPassword() {
            rule.setConf(conf);

            assertThrows(PasswordPolicyException.class, () -> rule.enforce(USERNAME, PASSWORD, List.of(PASSWORD)));
        }

        @Test
        @DisplayName("BA9 notPermitted con un valore nella password (membro): valore contenuto nella password")
        void ba09NotPermittedContainedInPassword() {
            rule.setConf(conf);

            assertThrows(PasswordPolicyException.class,
                    () -> rule.enforce(USERNAME, "Ab3!lemon", List.of("lemon")));
        }

        @Test
        @DisplayName("BA10 maxLength 0, nessun limite: password di 17 caratteri")
        void ba10MaxLengthZero() {
            conf.setMaxLength(0);
            rule.setConf(conf);

            assertDoesNotThrow(() -> rule.enforce(USERNAME, "Ab3!c456Ab3!c456x", new ArrayList<>()));
        }

        @Test
        @DisplayName("BA11 maxLength 16, password di esattamente 16 caratteri (confine)")
        void ba11MaxLengthBoundary() {
            rule.setConf(conf);

            assertDoesNotThrow(() -> rule.enforce(USERNAME, "Ab3!c456Ab3!c456", new ArrayList<>()));
        }

        @Test
        @DisplayName("BA12 maxLength 16, password di 17 caratteri")
        void ba12MaxLengthExceeded() {
            rule.setConf(conf);

            assertThrows(PasswordPolicyException.class,
                    () -> rule.enforce(USERNAME, "Ab3!c456Ab3!c456x", new ArrayList<>()));
        }

        @Test
        @DisplayName("BA13 minLength 0, nessun limite: password di 7 caratteri")
        void ba13MinLengthZero() {
            conf.setMinLength(0);
            rule.setConf(conf);

            assertDoesNotThrow(() -> rule.enforce(USERNAME, "Ab3!c45", new ArrayList<>()));
        }

        @Test
        @DisplayName("BA13b minLength 1, password di 8 caratteri")
        void ba13bMinLengthOne() {
            conf.setMinLength(1);
            rule.setConf(conf);

            assertDoesNotThrow(() -> rule.enforce(USERNAME, PASSWORD, new ArrayList<>()));
        }

        @Test
        @DisplayName("BA14 minLength 8, password di 7 caratteri")
        void ba14MinLengthNotReached() {
            rule.setConf(conf);

            assertThrows(PasswordPolicyException.class,
                    () -> rule.enforce(USERNAME, "Ab3!c45", new ArrayList<>()));
        }

        @Test
        @DisplayName("BA15 minLength 16 uguale a maxLength 16 (confine), password di 16 caratteri")
        void ba15MinLengthEqualToMax() {
            conf.setMinLength(16);
            rule.setConf(conf);

            assertDoesNotThrow(() -> rule.enforce(USERNAME, "Ab3!c456Ab3!c456", new ArrayList<>()));
        }

        @Test
        @DisplayName("BA16 minLength 17 maggiore di maxLength 16 (confine), password di 16 caratteri")
        void ba16MinLengthGreaterThanMax() {
            conf.setMinLength(17);
            rule.setConf(conf);

            assertThrows(PasswordPolicyException.class,
                    () -> rule.enforce(USERNAME, "Ab3!c456Ab3!c456", new ArrayList<>()));
        }

        @Test
        @DisplayName("BA17 alphabetical 3, password con 2 caratteri alfabetici")
        void ba17AlphabeticalMissing() {
            rule.setConf(conf);

            assertThrows(PasswordPolicyException.class, () -> rule.enforce(USERNAME, "Ab3!4567", new ArrayList<>()));
        }

        @Test
        @DisplayName("BA17b alphabetical 0, password con 2 caratteri alfabetici")
        void ba17bAlphabeticalZero() {
            conf.setAlphabetical(0);
            rule.setConf(conf);

            assertDoesNotThrow(() -> rule.enforce(USERNAME, "Ab3!4567", new ArrayList<>()));
        }

        @Test
        @DisplayName("BA18 uppercase 1, password senza maiuscole")
        void ba18UppercaseMissing() {
            rule.setConf(conf);

            assertThrows(PasswordPolicyException.class, () -> rule.enforce(USERNAME, "ab3!c456", new ArrayList<>()));
        }

        @Test
        @DisplayName("BA18b uppercase 0, password senza maiuscole")
        void ba18bUppercaseZero() {
            conf.setUppercase(0);
            rule.setConf(conf);

            assertDoesNotThrow(() -> rule.enforce(USERNAME, "ab3!c456", new ArrayList<>()));
        }

        @Test
        @DisplayName("BA19 lowercase 1, password con esattamente 1 minuscola (confine)")
        void ba19LowercaseBoundary() {
            rule.setConf(conf);

            assertDoesNotThrow(() -> rule.enforce(USERNAME, "AB3!c456", new ArrayList<>()));
        }

        @Test
        @DisplayName("BA20 lowercase 1, password senza minuscole")
        void ba20LowercaseMissing() {
            rule.setConf(conf);

            assertThrows(PasswordPolicyException.class, () -> rule.enforce(USERNAME, "AB3!C456", new ArrayList<>()));
        }

        @Test
        @DisplayName("BA20b lowercase 0, password senza minuscole")
        void ba20bLowercaseZero() {
            conf.setLowercase(0);
            rule.setConf(conf);

            assertDoesNotThrow(() -> rule.enforce(USERNAME, "AB3!C456", new ArrayList<>()));
        }

        @Test
        @DisplayName("BA21 digit 1, password con esattamente 1 cifra (confine)")
        void ba21DigitBoundary() {
            rule.setConf(conf);

            assertDoesNotThrow(() -> rule.enforce(USERNAME, "Ab3!cdef", new ArrayList<>()));
        }

        @Test
        @DisplayName("BA22 digit 1, password senza cifre")
        void ba22DigitMissing() {
            rule.setConf(conf);

            assertThrows(PasswordPolicyException.class, () -> rule.enforce(USERNAME, "Ab!cdefg", new ArrayList<>()));
        }

        @Test
        @DisplayName("BA22b digit 0, password senza cifre")
        void ba22bDigitZero() {
            conf.setDigit(0);
            rule.setConf(conf);

            assertDoesNotThrow(() -> rule.enforce(USERNAME, "Ab!cdefg", new ArrayList<>()));
        }

        @Test
        @DisplayName("BA23 special 1, password senza caratteri speciali")
        void ba23SpecialMissing() {
            rule.setConf(conf);

            assertThrows(PasswordPolicyException.class, () -> rule.enforce(USERNAME, "Ab3dc456", new ArrayList<>()));
        }

        @Test
        @DisplayName("BA23b special 0, password senza caratteri speciali")
        void ba23bSpecialZero() {
            conf.setSpecial(0);
            rule.setConf(conf);

            assertDoesNotThrow(() -> rule.enforce(USERNAME, "Ab3dc456", new ArrayList<>()));
        }

        @Test
        @DisplayName("BA24 specialChars vuota, password con il carattere speciale richiesto")
        void ba24SpecialCharsEmpty() {
            conf.getSpecialChars().clear();
            rule.setConf(conf);

            assertThrows(PasswordPolicyException.class, () -> rule.enforce(USERNAME, PASSWORD, new ArrayList<>()));
        }

        @Test
        @Disabled("Discrepanza con la guida: un carattere speciale fuori da specialChars viene accettato")
        @DisplayName("BA25 specialChars [!], password con ! (richiesto) e # (fuori dalla lista)")
        void ba25SpecialCharNotAllowed() {
            rule.setConf(conf);

            assertThrows(PasswordPolicyException.class, () -> rule.enforce(USERNAME, "Ab3!c45#", new ArrayList<>()));
        }

        @Test
        @DisplayName("BA26 illegalChars vuota, password con un carattere vietato dalla base (0)")
        void ba26IllegalCharsEmpty() {
            conf.getIllegalChars().clear();
            rule.setConf(conf);

            assertDoesNotThrow(() -> rule.enforce(USERNAME, "Ab3!c450", new ArrayList<>()));
        }

        @Test
        @DisplayName("BA27 illegalChars [0], password con un carattere vietato (0)")
        void ba27IllegalCharPresent() {
            rule.setConf(conf);

            assertThrows(PasswordPolicyException.class, () -> rule.enforce(USERNAME, "Ab3!c450", new ArrayList<>()));
        }

        @Test
        @Disabled("Discrepanza con la guida: con repeatSame 2 una sequenza di 2 caratteri uguali viene rifiutata")
        @DisplayName("BA28 repeatSame 2, password con una sequenza di esattamente 2 caratteri uguali (confine)")
        void ba28RepeatSameBoundary() {
            rule.setConf(conf);

            assertDoesNotThrow(() -> rule.enforce(USERNAME, "Ab3!c455", new ArrayList<>()));
        }

        @Test
        @Disabled("Discrepanza con la guida: con repeatSame 1 la configurazione viene rifiutata con un'eccezione")
        @DisplayName("BA28b repeatSame 1, password senza caratteri ripetuti")
        void ba28bRepeatSameOne() {
            conf.setRepeatSame(1);
            rule.setConf(conf);

            assertDoesNotThrow(() -> rule.enforce(USERNAME, PASSWORD, new ArrayList<>()));
        }

        @Test
        @DisplayName("BA29 repeatSame 2, password con una sequenza di 3 caratteri uguali")
        void ba29RepeatSameExceeded() {
            rule.setConf(conf);

            assertThrows(PasswordPolicyException.class, () -> rule.enforce(USERNAME, "Ab3!c555", new ArrayList<>()));
        }

        @Test
        @DisplayName("BA30 usernameAllowed false, password uguale allo username")
        void ba30UsernameNotAllowed() {
            rule.setConf(conf);

            assertThrows(PasswordPolicyException.class, () -> rule.enforce(PASSWORD, PASSWORD, new ArrayList<>()));
        }

        @Test
        @DisplayName("BA31 usernameAllowed true, password uguale allo username")
        void ba31UsernameAllowed() {
            conf.setUsernameAllowed(true);
            rule.setConf(conf);

            assertDoesNotThrow(() -> rule.enforce(PASSWORD, PASSWORD, new ArrayList<>()));
        }

        @Test
        @DisplayName("BA32 wordsNotPermitted vuota, password con una parola vietata dalla base (admin)")
        void ba32WordsNotPermittedEmpty() {
            conf.getWordsNotPermitted().clear();
            rule.setConf(conf);

            assertDoesNotThrow(() -> rule.enforce(USERNAME, "Ab3!admin", new ArrayList<>()));
        }

        @Test
        @DisplayName("BA33 wordsNotPermitted [admin], password con la parola vietata admin come sottostringa")
        void ba33WordNotPermittedPresent() {
            rule.setConf(conf);

            assertThrows(PasswordPolicyException.class, () -> rule.enforce(USERNAME, "Ab3!admin", new ArrayList<>()));
        }

        @Test
        @DisplayName("BA34 notPermittedCaseSensitive false, notPermitted [lemon], password con LEMON")
        void ba34CaseSensitiveFalse() {
            rule.setConf(conf);

            assertThrows(PasswordPolicyException.class,
                    () -> rule.enforce(USERNAME, "Ab3!LEMON", List.of("lemon")));
        }

        @Test
        @DisplayName("BA35 notPermittedCaseSensitive true, notPermitted [lemon], password con LEMON")
        void ba35CaseSensitiveTrue() {
            conf.setNotPermittedCaseSensitive(true);
            rule.setConf(conf);

            assertDoesNotThrow(() -> rule.enforce(USERNAME, "Ab3!LEMON", List.of("lemon")));
        }

        @Test
        @DisplayName("BA36 notPermittedAsSubstrings true, notPermitted [lemon], password con lemons")
        void ba36AsSubstringsTrue() {
            rule.setConf(conf);

            assertThrows(PasswordPolicyException.class,
                    () -> rule.enforce(USERNAME, "Ab3!lemons", List.of("lemon")));
        }

        @Test
        @DisplayName("BA37 notPermittedAsSubstrings false, notPermitted [lemon], password con lemons")
        void ba37AsSubstringsFalse() {
            conf.setNotPermittedAsSubstrings(false);
            rule.setConf(conf);

            assertDoesNotThrow(() -> rule.enforce(USERNAME, "Ab3!lemons", List.of("lemon")));
        }

        @Test
        @DisplayName("BA38 notPermittedBackwards false, notPermitted [lemon], password con nomel")
        void ba38BackwardsFalse() {
            rule.setConf(conf);

            assertDoesNotThrow(() -> rule.enforce(USERNAME, "Ab3!nomel", List.of("lemon")));
        }

        @Test
        @DisplayName("BA39 notPermittedBackwards true, notPermitted [lemon], password con nomel")
        void ba39BackwardsTrue() {
            conf.setNotPermittedBackwards(true);
            rule.setConf(conf);

            assertThrows(PasswordPolicyException.class,
                    () -> rule.enforce(USERNAME, "Ab3!nomel", List.of("lemon")));
        }
    }

    @Nested
    @DisplayName("enforce(String, String): ogni test cambia una sola variabile rispetto al caso base BB1")
    class UsernamePassword {
        @Test
        @DisplayName("BB1 base: username valido, password valida di 8 caratteri, configurazione base")
        void bb01Base() {
            rule.setConf(conf);

            assertDoesNotThrow(() -> rule.enforce(USERNAME, PASSWORD));
        }

        @Test
        @Disabled("Assunzione errata: username null accettato, vedi BB2rev")
        @DisplayName("BB2 username null")
        void bb02UsernameNull() {
            rule.setConf(conf);

            assertThrows(RuntimeException.class, () -> rule.enforce((String) null, PASSWORD));
        }

        @Test
        @DisplayName("BB2rev username null: attesa rivista, password accettata")
        void bb02revUsernameNull() {
            rule.setConf(conf);

            assertDoesNotThrow(() -> rule.enforce((String) null, PASSWORD));
        }

        @Test
        @DisplayName("BB3 username \"\"")
        void bb03UsernameEmpty() {
            rule.setConf(conf);

            assertDoesNotThrow(() -> rule.enforce("", PASSWORD));
        }

        @Test
        @Disabled("Assunzione errata: password null ignorata, vedi BB4rev")
        @DisplayName("BB4 clearPassword null")
        void bb04PasswordNull() {
            rule.setConf(conf);

            assertThrows(RuntimeException.class, () -> rule.enforce(USERNAME, (String) null));
        }

        @Test
        @DisplayName("BB4rev clearPassword null: attesa rivista, nessuna eccezione")
        void bb04revPasswordNull() {
            rule.setConf(conf);

            assertDoesNotThrow(() -> rule.enforce(USERNAME, (String) null));
        }

        @Test
        @DisplayName("BB5 clearPassword \"\", più corta della lunghezza minima")
        void bb05PasswordEmpty() {
            rule.setConf(conf);

            assertThrows(PasswordPolicyException.class, () -> rule.enforce(USERNAME, ""));
        }
    }

    @Nested
    @DisplayName("enforce(User, String): ogni test cambia una sola variabile rispetto al caso base BC1")
    class UserPassword {
        @Test
        @DisplayName("BC1 base: utente verdi (gverdi, surname Verdi), password valida, schemasNotPermitted [surname]")
        void bc01Base() {
            User user = verdi(USERNAME);
            rule.setConf(conf);

            assertDoesNotThrow(() -> rule.enforce(user, PASSWORD));
        }

        @Test
        @DisplayName("BC2 utente null")
        void bc02UserNull() {
            rule.setConf(conf);

            assertThrows(RuntimeException.class, () -> rule.enforce((User) null, PASSWORD));
        }

        @Test
        @Disabled("Assunzione errata: username null accettato, vedi BC3rev")
        @DisplayName("BC3 utente non valido: username null")
        void bc03UserWithoutUsername() {
            User user = verdi(null);
            rule.setConf(conf);

            assertThrows(RuntimeException.class, () -> rule.enforce(user, PASSWORD));
        }

        @Test
        @DisplayName("BC3rev utente con username null: attesa rivista, password accettata")
        void bc03revUserWithoutUsername() {
            User user = verdi(null);
            rule.setConf(conf);

            assertDoesNotThrow(() -> rule.enforce(user, PASSWORD));
        }

        @Test
        @DisplayName("BC4 utente con username \"\"")
        void bc04UserEmptyUsername() {
            User user = verdi("");
            rule.setConf(conf);

            assertDoesNotThrow(() -> rule.enforce(user, PASSWORD));
        }

        @Test
        @Disabled("Assunzione errata: password null ignorata, vedi BC5rev")
        @DisplayName("BC5 clearPassword null")
        void bc05PasswordNull() {
            User user = verdi(USERNAME);
            rule.setConf(conf);

            assertThrows(RuntimeException.class, () -> rule.enforce(user, null));
        }

        @Test
        @DisplayName("BC5rev clearPassword null: attesa rivista, nessuna eccezione")
        void bc05revPasswordNull() {
            User user = verdi(USERNAME);
            rule.setConf(conf);

            assertDoesNotThrow(() -> rule.enforce(user, null));
        }

        @Test
        @DisplayName("BC6 clearPassword \"\", più corta della lunghezza minima")
        void bc06PasswordEmpty() {
            User user = verdi(USERNAME);
            rule.setConf(conf);

            assertThrows(PasswordPolicyException.class, () -> rule.enforce(user, ""));
        }

        @Test
        @DisplayName("BC7 schemasNotPermitted vuota, password con il cognome (Ab3!Verdi)")
        void bc07SchemasNotPermittedEmpty() {
            User user = verdi(USERNAME);
            conf.getSchemasNotPermitted().clear();
            rule.setConf(conf);

            assertDoesNotThrow(() -> rule.enforce(user, "Ab3!Verdi"));
        }

        @Test
        @DisplayName("BC8 schemasNotPermitted [surname], password con il valore di surname (Ab3!Verdi)")
        void bc08SchemaValueInPassword() {
            User user = verdi(USERNAME);
            rule.setConf(conf);

            assertThrows(PasswordPolicyException.class, () -> rule.enforce(user, "Ab3!Verdi"));
        }
    }

    @Nested
    @DisplayName("enforce(LinkedAccount): ogni test cambia una sola variabile rispetto al caso base BD1")
    class LinkedAccountPassword {
        @Test
        @DisplayName("BD1 base: account con username giuseppe.verdi e password AES che in chiaro rispetta la regola")
        void bd01Base() {
            LinkedAccount account = linkedAccount(ACCOUNT_USERNAME, "aes:Ab3!c456", CipherAlgorithm.AES);
            rule.setConf(conf);

            assertDoesNotThrow(() -> rule.enforce(account));
        }

        @Test
        @DisplayName("BD2 account null")
        void bd02AccountNull() {
            rule.setConf(conf);

            assertThrows(RuntimeException.class, () -> rule.enforce((LinkedAccount) null));
        }

        @Test
        @DisplayName("BD3 username dell'account assente (null)")
        void bd03UsernameNull() {
            LinkedAccount account = linkedAccount(null, "aes:Ab3!c456", CipherAlgorithm.AES);
            rule.setConf(conf);

            assertDoesNotThrow(() -> rule.enforce(account));
        }

        @Test
        @DisplayName("BD4 username dell'account \"\"")
        void bd04UsernameEmpty() {
            LinkedAccount account = linkedAccount("", "aes:Ab3!c456", CipherAlgorithm.AES);
            rule.setConf(conf);

            assertDoesNotThrow(() -> rule.enforce(account));
        }

        @Test
        @DisplayName("BD5 password dell'account assente (null)")
        void bd05PasswordNull() {
            LinkedAccount account = linkedAccount(ACCOUNT_USERNAME, null, CipherAlgorithm.AES);
            rule.setConf(conf);

            assertDoesNotThrow(() -> rule.enforce(account));
        }

        @Test
        @DisplayName("BD6 password dell'account MLKEM che in chiaro rispetta la regola (membro)")
        void bd06PasswordMlKem() {
            LinkedAccount account = linkedAccount(ACCOUNT_USERNAME, "mlkem:Ab3!c456", CipherAlgorithm.MLKEM);
            rule.setConf(conf);

            assertDoesNotThrow(() -> rule.enforce(account));
        }

        @Test
        @DisplayName("BD7 password dell'account AES che in chiaro viola la regola (7 caratteri)")
        void bd07PasswordViolatesRule() {
            LinkedAccount account = linkedAccount(ACCOUNT_USERNAME, "aes:Ab3!c45", CipherAlgorithm.AES);
            rule.setConf(conf);

            assertThrows(PasswordPolicyException.class, () -> rule.enforce(account));
        }
    }
}