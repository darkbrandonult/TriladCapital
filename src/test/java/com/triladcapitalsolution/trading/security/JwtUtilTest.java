package com.triladcapitalsolution.trading.security;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.Collections;

import static org.assertj.core.api.Assertions.*;

// Unit tests for JwtUtil - verifies token generation, username extraction, expiry, and validation
// Uses ReflectionTestUtils to inject @Value fields without Spring context
class JwtUtilTest {

    private JwtUtil jwtUtil;

    // A real UserDetails object - simulates what UserDetailsServiceImpl returns
    private UserDetails userDetails;

    @BeforeEach
    void setUp() {
        jwtUtil = new JwtUtil();
        // Inject the @Value fields manually since we have no Spring context in this unit test
        ReflectionTestUtils.setField(jwtUtil, "secret", "TestSecretKeyForJWTTriladCapital2024!!XYZ");
        ReflectionTestUtils.setField(jwtUtil, "expiration", 86400000L);

        userDetails = new User("jdupont", "$2a$10$hashed", Collections.emptyList());
    }

    @Test
    void generateToken_returnsNonNullToken() {
        String token = jwtUtil.generateToken(userDetails);

        assertThat(token).isNotBlank();
        // JWT format is always three Base64 segments separated by dots
        assertThat(token.split("\\.")).hasSize(3);
    }

    @Test
    void extractUsername_returnsCorrectUsername() {
        String token = jwtUtil.generateToken(userDetails);

        String extracted = jwtUtil.extractUsername(token);

        assertThat(extracted).isEqualTo("jdupont");
    }

    @Test
    void validateToken_validToken_returnsTrue() {
        String token = jwtUtil.generateToken(userDetails);

        boolean valid = jwtUtil.validateToken(token, userDetails);

        assertThat(valid).isTrue();
    }

    @Test
    void validateToken_differentUser_returnsFalse() {
        String token = jwtUtil.generateToken(userDetails);

        // Token belongs to jdupont but we validate against a different user
        UserDetails otherUser = new User("otheruser", "pass", Collections.emptyList());
        boolean valid = jwtUtil.validateToken(token, otherUser);

        assertThat(valid).isFalse();
    }

    @Test
    void generateToken_expiredToken_failsValidation() throws InterruptedException {
        // Set expiration to 1ms so the token expires immediately
        ReflectionTestUtils.setField(jwtUtil, "expiration", 1L);
        String token = jwtUtil.generateToken(userDetails);

        Thread.sleep(10); // give it time to expire

        // validateToken should return false because the token is expired
        assertThatThrownBy(() -> jwtUtil.validateToken(token, userDetails));
    }
}
