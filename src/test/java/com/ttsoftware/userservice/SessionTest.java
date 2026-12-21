package com.ttsoftware.userservice;

import com.ttsoftware.userservice.application.config.JwtTokenUtil;
import java.util.*;
import org.junit.jupiter.api.Test;
import org.springframework.security.core.userdetails.User;
import static org.junit.jupiter.api.Assertions.*;

class SessionTest {
    @Test
    void tokenSurvivesRestartWithoutCarryingPassword() {
        var key = new byte[64];
        new java.security.SecureRandom().nextBytes(key);
        var encoded = Base64.getEncoder().encodeToString(key);
        var user = User.withUsername("user@example.invalid")
                .password(UUID.randomUUID().toString()).roles("USER").build();
        var token = new JwtTokenUtil(encoded).generateToken(user, user.getUsername(), Set.of());
        assertTrue(new JwtTokenUtil(encoded).validateToken(token, user));
        String payload = new String(Base64.getUrlDecoder().decode(token.split("[.]")[1]),
                java.nio.charset.StandardCharsets.UTF_8);
        assertFalse(payload.contains(user.getPassword()));
    }
}
