package com.luminamind.server.auth;

import org.junit.jupiter.api.Test;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class JwtCompatibilityTests {

    private static final String SECRET = "throwaway-secret-for-tests-0123456789abcdef";
    private static final String NODE_TOKEN = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJyb2xlcyI6WyJwYXRpZW50Il0sImlhdCI6MTc5NzU5OTYxMSwiZXhwIjo0OTUzMzU5NjExLCJzdWIiOiI2NjVmMWMyZThmMWIyYTAwMTIzNDU2NzgifQ.5maBUeIAMuLeWmIzhEGMOxzRIddrpgcHD5peRIZ_2EA";

    @Test
    void readsTokenCreatedByNode() {
        SecretKey key = new SecretKeySpec(SECRET.getBytes(StandardCharsets.UTF_8), "HmacSHA256");
        NimbusJwtDecoder decoder = NimbusJwtDecoder.withSecretKey(key)
                .macAlgorithm(MacAlgorithm.HS256)
                .build();

        Jwt jwt = decoder.decode(NODE_TOKEN);

        assertEquals("665f1c2e8f1b2a0012345678", jwt.getSubject());
        assertEquals(List.of("patient"), jwt.getClaimAsStringList("roles"));
    }
}