package com.triladcapitalsolution.trading.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

// Payload sent by the client to POST /api/auth/register → received by AuthController
@Data
public class RegisterRequest {

    @NotBlank(message = "Username is required")
    private String username;

    // Password must be 8+ chars, contain uppercase, a number, and a special character
    @NotBlank(message = "Password is required")
    @Pattern(
        regexp = "^(?=.*[A-Z])(?=.*[0-9])(?=.*[!@#$%^&*]).{8,}$",
        message = "Password must be 8+ characters with uppercase, number, and special character"
    )
    private String password;

    @NotBlank(message = "Full name is required")
    private String fullname;

    // Role assigned to the new user e.g. ROLE_USER or ROLE_ADMIN
    @NotBlank(message = "Role is required")
    private String role;
}
