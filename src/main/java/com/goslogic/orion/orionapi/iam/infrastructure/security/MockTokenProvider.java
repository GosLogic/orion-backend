package com.goslogic.orion.orionapi.iam.infrastructure.security;

import com.goslogic.orion.orionapi.iam.domain.model.User;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Base64;
import java.util.stream.Collectors;

/**
 * MockTokenProvider generates a non-cryptographic demo token.
 * In production, replace with a proper JWT library (e.g. nimbus-jose-jwt).
 * Token format (base64): tenantId|userId|roles|exp
 */
@Component
public class MockTokenProvider {

    public String generateToken(User user) {
        String roles = user.getRoles().stream()
                .map(r -> r.getName())
                .collect(Collectors.joining(","));
        if (roles.isBlank()) {
            roles = "ADMIN";
        }
        String exp = Instant.now().plus(8, ChronoUnit.HOURS).toString();
        String raw = user.getTenantId() + "|" + user.getId() + "|" + roles + "|" + exp;
        return Base64.getEncoder().encodeToString(raw.getBytes(StandardCharsets.UTF_8));
    }
}
