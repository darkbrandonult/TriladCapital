package com.triladcapitalsolution.trading.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

// Payload sent by the client to POST /api/auth/login → received by AuthController
@Data
public class LoginRequest {

    @NotBlank(message = "Username is required")
    private String username;

    @NotBlank(message = "Password is required")
    private String password;
}
