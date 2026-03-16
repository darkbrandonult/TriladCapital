package com.triladcapitalsolution.trading.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

// Response object returned to the client after a successful login - contains the JWT token
// Client stores this token and sends it as "Authorization: Bearer <token>" on every subsequent request
@Data
@AllArgsConstructor
public class JwtResponse {

    // The signed JWT token the client will use for authentication
    private String token;

    // Token type is always "Bearer" for JWT
    private String type = "Bearer";

    // The username associated with this token
    private String username;

    // User role returned so the frontend can control UI access
    private String role;

    public JwtResponse(String token, String username, String role) {
        this.token = token;
        this.username = username;
        this.role = role;
    }
}
