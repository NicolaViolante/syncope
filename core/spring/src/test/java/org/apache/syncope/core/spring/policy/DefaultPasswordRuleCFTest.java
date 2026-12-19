package org.apache.syncope.core.spring.policy;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.nullable;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.mock;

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
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class DefaultPasswordRuleCFTest {

    private static final String USERNAME = "gverdi";

    private static final String SURNAME = "Verdi";

    private static final String ACCOUNT_USERNAME = "giuseppe.verdi";

    private static final Map<String, String> ENCODED = Map.of(
            "aes:Ab3!c456", "Ab3!c456",
            "aes:Ab3!Verdi", "Ab3!Verdi");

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
        rule.setConf(conf);
    }

    private static LinkedAccount linkedAccount(final String encodedPassword, final CipherAlgorithm cipherAlgorithm) {
        LinkedAccount account = mock(LinkedAccount.class);
        User owner = mock(User.class);
        lenient().when(owner.getUsername()).thenReturn(USERNAME);
        lenient().when(account.getOwner()).thenReturn(owner);
        lenient().when(account.getUsername()).thenReturn(ACCOUNT_USERNAME);
        lenient().when(account.getPassword()).thenReturn(encodedPassword);
        lenient().when(account.getCipherAlgorithm()).thenReturn(cipherAlgorithm);
        lenient().when(account.canDecodeSecrets()).thenReturn(
                cipherAlgorithm != null && cipherAlgorithm.isInvertible());
        lenient().when(account.getPlainAttrs()).thenReturn(List.of());
        return account;
    }

    @Nested
    @DisplayName("enforce(User, String): test white-box su righe e rami non coperti dai test BB")
    class EnforceUser {

        @Test
        @DisplayName("CBC1 utente senza valore per lo schema vietato surname, password che contiene Verdi")
        void cbc01UserWithoutSchemaValue() {
            User user = mock(User.class);
            lenient().when(user.getUsername()).thenReturn(USERNAME);
            lenient().when(user.getPlainAttr("surname")).thenReturn(Optional.empty());

            assertDoesNotThrow(() -> rule.enforce(user, "Ab3!Verdi"));
        }
    }

    @Nested
    @DisplayName("enforce(LinkedAccount): test white-box su righe e rami non coperti dai test BB")
    class EnforceLinkedAccount {

        @Test
        @DisplayName("CBD1 password dell'account con hash SHA1, non decifrabile")
        void cbd01HashedPassword() {
            LinkedAccount account = linkedAccount("5baa61e4c9b93f3f0682250b6cf8331b7ee68fd8", CipherAlgorithm.SHA1);

            assertDoesNotThrow(() -> rule.enforce(account));
        }

        @Test
        @DisplayName("CBD2 password dell'account AES che la decifratura non riesce a leggere")
        void cbd02UndecodablePassword() throws Exception {
            lenient().when(encryptor.decode(eq("aes:corrotta"), any())).
                    thenThrow(new IllegalArgumentException("valore cifrato non valido"));
            LinkedAccount account = linkedAccount("aes:corrotta", CipherAlgorithm.AES);

            assertDoesNotThrow(() -> rule.enforce(account));
        }

        @Test
        @DisplayName("CBD3 account con attributo surname Verdi, password AES che in chiaro contiene Verdi")
        void cbd03SchemaValueInAccountPassword() {
            LinkedAccount account = linkedAccount("aes:Ab3!Verdi", CipherAlgorithm.AES);
            PlainAttr surname = mock(PlainAttr.class);
            lenient().when(surname.getSchema()).thenReturn("surname");
            lenient().when(surname.getValuesAsStrings()).thenReturn(List.of(SURNAME));
            lenient().when(account.getPlainAttr("surname")).thenReturn(Optional.of(surname));
            lenient().when(account.getPlainAttrs()).thenReturn(List.of(surname));

            assertThrows(PasswordPolicyException.class, () -> rule.enforce(account));
        }
    }
}