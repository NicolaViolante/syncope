package org.apache.syncope.core.spring.policy;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.nullable;
import static org.mockito.Mockito.mock;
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

public final class DefaultPasswordRuleRandoopHelper {

    private DefaultPasswordRuleRandoopHelper() {
    }

    public static DefaultPasswordRule rule(final boolean decodeFails, final DefaultPasswordRuleConf conf) {
        DefaultPasswordRule rule = new DefaultPasswordRule();
        rule.encryptorManager = encryptorManager(decodeFails);
        rule.setConf(conf);
        return rule;
    }

    public static User user(final String username, final String attrValue) {
        User user = mock(User.class);
        when(user.getUsername()).thenReturn(username);
        Optional<PlainAttr> plainAttr = attr(attrValue);
        when(user.getPlainAttr(anyString())).thenReturn(plainAttr);
        return user;
    }

    public static LinkedAccount linkedAccount(
            final String username,
            final String encodedPassword,
            final CipherAlgorithm cipherAlgorithm,
            final String attrValue) {

        LinkedAccount account = mock(LinkedAccount.class);
        when(account.getUsername()).thenReturn(username);
        when(account.getPassword()).thenReturn(encodedPassword);
        when(account.getCipherAlgorithm()).thenReturn(cipherAlgorithm);
        when(account.canDecodeSecrets()).thenReturn(cipherAlgorithm != null && cipherAlgorithm.isInvertible());
        Optional<PlainAttr> plainAttr = attr(attrValue);
        when(account.getPlainAttr(anyString())).thenReturn(plainAttr);
        return account;
    }

    private static Optional<PlainAttr> attr(final String value) {
        if (value == null) {
            return Optional.empty();
        }
        PlainAttr attr = mock(PlainAttr.class);
        when(attr.getValuesAsStrings()).thenReturn(List.of(value));
        return Optional.of(attr);
    }

    private static EncryptorManager encryptorManager(final boolean decodeFails) {
        EncryptorManager manager = mock(EncryptorManager.class);
        Encryptor encryptor = mock(Encryptor.class);
        when(manager.getInstance()).thenReturn(encryptor);
        when(manager.getInstance(nullable(String.class))).thenReturn(encryptor);
        try {
            if (decodeFails) {
                when(encryptor.decode(anyString(), any())).
                        thenThrow(new IllegalArgumentException("valore cifrato non valido"));
            } else {
                when(encryptor.decode(anyString(), any())).thenAnswer(inv -> inv.getArgument(0));
            }
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
        return manager;
    }
}