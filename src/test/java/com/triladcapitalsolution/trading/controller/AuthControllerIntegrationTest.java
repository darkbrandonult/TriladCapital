package com.triladcapitalsolution.trading.controller;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.triladcapitalsolution.trading.dto.RegisterRequest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.ActiveProfiles;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import static org.assertj.core.api.Assertions.assertThat;

// Integration test: boots full Spring context on a random port against H2 (test profile)
// Uses Java's built-in HttpClient (Spring Boot 4 removed TestRestTemplate)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")                   // loads application-test.properties — uses H2, not MySQL
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)   // resets H2 between tests
class AuthControllerIntegrationTest {

    // Spring injects the actual random port chosen for this test run
    @LocalServerPort
    private int port;

    // Create locally — ObjectMapper auto-config may not be active in test slice context
    private final ObjectMapper objectMapper = new ObjectMapper();
    private HttpClient httpClient;

    @BeforeEach
    void setUp() {
        // Java 11+ built-in HTTP client — no external library needed
        httpClient = HttpClient.newHttpClient();
    }

    @Test
    void register_newUser_returns201() throws Exception {
        RegisterRequest req = buildRegisterRequest("integration_trader", "Test@1234", "Integration Trader");

        HttpResponse<String> response = post("/api/auth/register", req);

        assertThat(response.statusCode()).isEqualTo(201);
        assertThat(response.body()).contains("integration_trader");
    }

    @Test
    void login_validCredentials_returns200WithToken() throws Exception {
        // Register first so the user exists in the H2 test DB
        post("/api/auth/register", buildRegisterRequest("login_test_user", "Login@5678", "Login Test"));

        String loginBody = "{\"username\":\"login_test_user\",\"password\":\"Login@5678\"}";
        HttpResponse<String> response = postJson("/api/auth/login", loginBody);

        assertThat(response.statusCode()).isEqualTo(200);
        JsonNode json = objectMapper.readTree(response.body());
        assertThat(json.get("token").asText()).isNotBlank();
        assertThat(json.get("username").asText()).isEqualTo("login_test_user");
        assertThat(json.get("role").asText()).isEqualTo("ROLE_USER");
    }

    @Test
    void login_wrongPassword_returns401() throws Exception {
        post("/api/auth/register", buildRegisterRequest("bad_login_user", "Correct@Password", "Bad Login"));

        String loginBody = "{\"username\":\"bad_login_user\",\"password\":\"Wrong@Password\"}";
        HttpResponse<String> response = postJson("/api/auth/login", loginBody);

        // GlobalExceptionHandler maps BadCredentialsException → 401 Unauthorized
        assertThat(response.statusCode()).isEqualTo(401);
    }

    @Test
    void register_duplicateUsername_returns409() throws Exception {
        RegisterRequest req = buildRegisterRequest("duplicate_user", "Pass@1234", "Duplicate");

        // First call must succeed
        assertThat(post("/api/auth/register", req).statusCode()).isEqualTo(201);

        // Second call with same username → GlobalExceptionHandler returns 409 Conflict
        assertThat(post("/api/auth/register", req).statusCode()).isEqualTo(409);
    }

    // ── Helpers ──────────────────────────────────────────────────────────────

    private RegisterRequest buildRegisterRequest(String username, String password, String fullname) {
        RegisterRequest req = new RegisterRequest();
        req.setUsername(username);
        req.setPassword(password);
        req.setFullname(fullname);
        req.setRole("ROLE_USER");
        return req;
    }

    private HttpResponse<String> post(String path, Object body) throws Exception {
        return postJson(path, objectMapper.writeValueAsString(body));
    }

    private HttpResponse<String> postJson(String path, String json) throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create("http://localhost:" + port + path))
            .header("Content-Type", "application/json")
            .POST(HttpRequest.BodyPublishers.ofString(json))
            .build();
        return httpClient.send(request, HttpResponse.BodyHandlers.ofString());
    }
}
