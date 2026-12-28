package org.apache.syncope.core.spring.policy;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.spy;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;
import org.apache.syncope.common.lib.policy.DefaultPasswordRuleConf;
import org.apache.syncope.common.lib.types.AttrSchemaType;
import org.apache.syncope.common.lib.types.CipherAlgorithm;
import org.apache.syncope.core.persistence.api.EncryptorManager;
import org.apache.syncope.core.persistence.api.entity.PlainAttr;
import org.apache.syncope.core.persistence.api.entity.PlainAttrValue;
import org.apache.syncope.core.persistence.api.entity.PlainSchema;
import org.apache.syncope.core.persistence.api.entity.user.LinkedAccount;
import org.apache.syncope.core.persistence.api.entity.user.User;
import org.apache.syncope.core.spring.security.DefaultCredentialChecker;
import org.apache.syncope.core.spring.security.DefaultEncryptorManager;
import org.apache.syncope.core.spring.security.SecurityProperties;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class DefaultPasswordRuleIntegrationTest {

    private static final String SYSTEM_KEY = "0123456789abcdef";

    private static final String USERNAME = "nicola";

    private static final String VALID_PASSWORD = "Password1!";

    private static final String INVALID_PASSWORD = "password";

    private EncryptorManager ruleEncryptor;

    private DefaultPasswordRule rule;

    @BeforeEach
    void setUp() {
        ruleEncryptor = spy(encryptorManager(SYSTEM_KEY));
        rule = new DefaultPasswordRule();
        rule.encryptorManager = ruleEncryptor;
        rule.setConf(policy());
    }

    private static EncryptorManager encryptorManager(final String aesKey) {
        SecurityProperties properties = new SecurityProperties();
        properties.setAesSecretKey(aesKey);
        return new DefaultEncryptorManager(mock(DefaultCredentialChecker.class), properties);
    }

    private static DefaultPasswordRuleConf policy() {
        DefaultPasswordRuleConf conf = new DefaultPasswordRuleConf();
        conf.setMinLength(8);
        conf.setMaxLength(16);
        conf.setUppercase(1);
        conf.setLowercase(1);
        conf.setDigit(1);
        conf.setSpecial(1);
        conf.getSpecialChars().add('!');
        return conf;
    }

    private static String encodedWith(final String password, final CipherAlgorithm algorithm) throws Exception {
        return encryptorManager(SYSTEM_KEY).getInstance().encode(password, algorithm);
    }

    private static LinkedAccount savedAccount(final String encodedPassword, final CipherAlgorithm algorithm) {
        LinkedAccount account = mock(LinkedAccount.class);
        when(account.getUsername()).thenReturn(USERNAME);
        when(account.getPassword()).thenReturn(encodedPassword);
        when(account.getCipherAlgorithm()).thenReturn(algorithm);
        when(account.canDecodeSecrets()).thenReturn(algorithm != null && algorithm.isInvertible());
        return account;
    }

    private static PlainSchema schema(final String key, final AttrSchemaType type, final String conversionPattern) {
        PlainSchema schema = mock(PlainSchema.class);
        when(schema.getKey()).thenReturn(key);
        when(schema.getType()).thenReturn(type);
        when(schema.getConversionPattern()).thenReturn(conversionPattern);
        return schema;
    }

    private static PlainAttr attributeEnteredAs(final PlainSchema schema, final String enteredValue) {
        PlainAttr attr = new PlainAttr();
        attr.setPlainSchema(schema);
        PlainAttrValue value = new PlainAttrValue();
        value.setAttr(attr);
        value.parseValue(schema, enteredValue);
        attr.add(value);
        return attr;
    }

    private static User userWith(final PlainAttr attr) {
        User user = mock(User.class);
        when(user.getUsername()).thenReturn(USERNAME);
        when(user.getPlainAttr(attr.getSchema())).thenReturn(Optional.of(attr));
        return user;
    }

    private void forbidValuesOf(final String schemaKey) {
        DefaultPasswordRuleConf conf = policy();
        conf.setNotPermittedAsSubstrings(true);
        conf.getSchemasNotPermitted().add(schemaKey);
        rule.setConf(conf);
    }

    @Test
    @DisplayName("I1 AES, password valida: accettata")
    void i1ValidAesPasswordAccepted() throws Exception {
        String encoded = encodedWith(VALID_PASSWORD, CipherAlgorithm.AES);
        LinkedAccount account = savedAccount(encoded, CipherAlgorithm.AES);

        assertDoesNotThrow(() -> rule.enforce(account));
        verify(ruleEncryptor).getInstance();
    }

    @Test
    @DisplayName("I2 AES, password non valida: rifiutata")
    void i2InvalidAesPasswordRejected() throws Exception {
        String encoded = encodedWith(INVALID_PASSWORD, CipherAlgorithm.AES);
        LinkedAccount account = savedAccount(encoded, CipherAlgorithm.AES);

        assertThrows(PasswordPolicyException.class, () -> rule.enforce(account));
        verify(ruleEncryptor).getInstance();
    }

    @Test
    @DisplayName("I3 MLKEM, password non valida: rifiutata")
    void i3InvalidMlKemPasswordRejected() throws Exception {
        String encoded = encodedWith(INVALID_PASSWORD, CipherAlgorithm.MLKEM);
        LinkedAccount account = savedAccount(encoded, CipherAlgorithm.MLKEM);

        assertThrows(PasswordPolicyException.class, () -> rule.enforce(account));
        verify(ruleEncryptor).getInstance();
    }

    @Test
    @DisplayName("I4 password con il cognome vietato: rifiutata")
    void i4ForbiddenSurnameRejected() {
        PlainSchema surnameSchema = schema("cognome", AttrSchemaType.String, null);
        PlainAttr surname = attributeEnteredAs(surnameSchema, "Violante");
        User user = userWith(surname);
        forbidValuesOf("cognome");

        assertThrows(PasswordPolicyException.class, () -> rule.enforce(user, "Violante2024!"));
    }

    @Test
    @DisplayName("I5 password con la data di nascita vietata: rifiutata")
    void i5ForbiddenBirthDateRejected() {
        PlainSchema birthDateSchema = schema("dataNascita", AttrSchemaType.Date, "dd/MM/yyyy");
        PlainAttr birthDate = attributeEnteredAs(birthDateSchema, "22/05/2000");
        User user = userWith(birthDate);
        forbidValuesOf("dataNascita");

        assertThrows(PasswordPolicyException.class, () -> rule.enforce(user, "Ab22/05/2000!"));
    }
}