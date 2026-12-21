package com.ttsoftware.userservice;

import org.junit.jupiter.api.Test;
import org.springframework.boot.env.YamlPropertySourceLoader;
import org.springframework.core.io.ClassPathResource;

import static org.junit.jupiter.api.Assertions.*;

class RuntimePolicyTest {
    @Test
    void requiresEncryptedPrivateConnectionsWithoutSchemaMutation() throws Exception {
        var config = new YamlPropertySourceLoader()
                .load("defaults", new ClassPathResource("application.yml")).getFirst();
        assertEquals("jdbc:mysql://10.114.0.4:3306/TOPTANCICEK?sslMode=REQUIRED",
                config.getProperty("spring.datasource.url"));
        assertEquals("none", config.getProperty("spring.jpa.hibernate.ddl-auto"));
        assertNotEquals(Boolean.TRUE, config.getProperty("spring.liquibase.enabled"));
        assertEquals("${DB_PASSWORD}", config.getProperty("spring.datasource.password"));
    }
}
