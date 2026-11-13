package org.digis.ad.config;

import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.ldap.core.LdapTemplate;
import org.springframework.ldap.core.support.LdapContextSource;

import java.util.HashMap;
import java.util.Map;

@Configuration
public class LdapConfig {
    private static final Logger log = LoggerFactory.getLogger(LdapConfig.class);

    /**
     * Атрибуты, которые JNDI должен возвращать как {@code byte[]}, а не как
     * строку. Без этого бинарные значения AD декодируются как текст и теряют
     * часть байт, из-за чего GUID/SID невозможно восстановить.
     */
    private static final String DEFAULT_BINARY_ATTRIBUTES =
            "objectGUID objectSid msExchArchiveGUID msExchMailboxGuid "
                    + "msExchBlockedSendersHash msExchSafeRecipientsHash "
                    + "msExchSafeSenderHash msExchSafeSendersHash";

    @Value("${spring.ldap.urls}")
    private String url;

    @Value("${spring.ldap.base}")
    private String base;

    @Value("${spring.ldap.username}")
    private String username;

    @Value("${spring.ldap.password}")
    private String password;

    @Value("${spring.ldap.base-environment.java.naming.ldap.attributes.binary:" + DEFAULT_BINARY_ATTRIBUTES + "}")
    private String binaryAttributes;

    @Bean
    public LdapContextSource contextSource(){
        LdapContextSource contextSource = new LdapContextSource();
        contextSource.setUrl(url);
        contextSource.setBase(base);
        contextSource.setUserDn(username);
        contextSource.setPassword(password);
        contextSource.setPooled(true);
        contextSource.setReferral("follow");
        contextSource.setBaseEnvironmentProperties(baseEnvironmentProperties());
        contextSource.afterPropertiesSet();
        return contextSource;
    }

    /**
     * Заставляет JNDI возвращать бинарные атрибуты AD как {@code byte[]}.
     * <p>
     * Значение {@code java.naming.ldap.attributes.binary} — список имён
     * атрибутов через пробел.
     */
    private Map<String, Object> baseEnvironmentProperties() {
        Map<String, Object> environment = new HashMap<>();
        if (binaryAttributes != null && !binaryAttributes.isBlank()) {
            environment.put("java.naming.ldap.attributes.binary", binaryAttributes.trim());
        }
        return environment;
    }

    @PostConstruct
    public void init(){
        log.info("Reading configuration data...");
        log.info("LDAP URL: {}", url);
        log.info("LDAP BASE: {}", base);
        log.info("LDAP username: {}", username);
    }

    @Bean
    public LdapTemplate ldapTemplate(){
        return new LdapTemplate(contextSource());
    }
}
