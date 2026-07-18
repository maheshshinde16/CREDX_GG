package com.credx.matcher.security;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class JwtServiceTest {
    @Test
    void issuedTokenCanBeValidated() {
        JwtService jwt = new JwtService("credx-demo-secret-key-change-me-32chars", 60);
        String token = jwt.issue("student").token();

        assertThat(jwt.subject(token)).contains("student");
    }

    @Test
    void tamperedTokenIsRejected() {
        JwtService jwt = new JwtService("credx-demo-secret-key-change-me-32chars", 60);
        String token = jwt.issue("student").token() + "x";

        assertThat(jwt.subject(token)).isEmpty();
    }
}
