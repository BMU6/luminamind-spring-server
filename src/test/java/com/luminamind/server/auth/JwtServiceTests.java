package com.luminamind.server.auth;

import org.junit.jupiter.api.Test;
import org.springframework.security.oauth2.jwt.Jwt;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class JwtServiceTests {

    private static final String SECRET = "throwaway-secret-for-tests-0123456789abcdef";

    @Test
    void createdTokenCanBeParsed() {
        JwtService service = new JwtService(SECRET);

        String token = service.createAccessToken("665f1c2e8f1b2a0012345678", List.of("patient"));
        Jwt jwt = service.parse(token);

        assertEquals("665f1c2e8f1b2a0012345678", jwt.getSubject());
        assertEquals(List.of("patient"), jwt.getClaimAsStringList("roles"));

        //System.out.println("TOKEN: " + token); // temporary, we remove this line afterwards
    }
}