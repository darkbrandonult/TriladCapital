package com.triladcapitalsolution.trading.controller;

import com.triladcapitalsolution.trading.domain.User;
import com.triladcapitalsolution.trading.dto.JwtResponse;
import com.triladcapitalsolution.trading.dto.LoginRequest;
import com.triladcapitalsolution.trading.dto.RegisterRequest;
import com.triladcapitalsolution.trading.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

// Entry point for unauthenticated users - these two endpoints are public (see SecurityConfig)
// AuthController → AuthService → (UserRepository + JwtUtil)
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    // POST /api/auth/register - creates a new user account, returns the saved user
    @PostMapping("/register")
    public ResponseEntity<User> register(@Valid @RequestBody RegisterRequest request) {
        User savedUser = authService.register(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedUser);
    }

    // POST /api/auth/login - validates credentials and returns a JWT token in JwtResponse
    // The client must attach this token as "Authorization: Bearer <token>" on all protected routes
    @PostMapping("/login")
    public ResponseEntity<JwtResponse> login(@Valid @RequestBody LoginRequest request) {
        JwtResponse jwtResponse = authService.login(request);
        return ResponseEntity.ok(jwtResponse);
    }
}
