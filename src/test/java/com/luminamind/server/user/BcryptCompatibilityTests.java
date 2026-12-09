package com.luminamind.server.user;

import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BcryptCompatibilityTests {

    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    // created with bcryptjs in the Node server, password "Test@12345"
    private static final String NODE_HASH = "$2b$10$A9F8dMsYVV609etTnHWLLuP/jghN3esYDZYC1IVIhNOv1p.J50mN6";

    @Test
    void verifiesHashCreatedByNode() {
        assertTrue(encoder.matches("Test@12345", NODE_HASH));
        assertFalse(encoder.matches("wrong-password", NODE_HASH));
    }
}