package com.triladcapitalsolution.trading.service;

import com.triladcapitalsolution.trading.domain.User;
import com.triladcapitalsolution.trading.dto.JwtResponse;
import com.triladcapitalsolution.trading.dto.LoginRequest;
import com.triladcapitalsolution.trading.dto.RegisterRequest;
import com.triladcapitalsolution.trading.exception.ResourceNotFoundException;
import com.triladcapitalsolution.trading.repository.UserRepository;
import com.triladcapitalsolution.trading.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

// Handles register and login logic - called by AuthController
// Talks to: UserRepository (DB), PasswordEncoder (hashing), AuthenticationManager (credential check), JwtUtil (token gen)
@Service
@Transactional
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authenticationManager;

    // JwtUtil is responsible for creating the token after a successful login
    @Autowired
    private JwtUtil jwtUtil;

    // Registers a new user - encodes their password before saving
    public User register(RegisterRequest request) {
        if (userRepository.findByUsername(request.getUsername()) != null) {
            throw new IllegalArgumentException("Username already exists: " + request.getUsername());
        }

        User user = new User();
        user.setUsername(request.getUsername());
        // Always store hashed passwords, never plaintext
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setFullname(request.getFullname());
        user.setRole(request.getRole());

        return userRepository.save(user);
    }

    // Authenticates credentials then returns a JWT - this token is what the client uses for all future requests
    public JwtResponse login(LoginRequest request) {
        // AuthenticationManager checks username/password against the DB via UserDetailsServiceImpl
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );

        // Pull the authenticated user to generate the token and build the response
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        String token = jwtUtil.generateToken(userDetails);

        // Fetch the role from DB to include in the response for frontend use
        User user = userRepository.findByUsername(request.getUsername());
        if (user == null) throw new ResourceNotFoundException("User not found: " + request.getUsername());

        return new JwtResponse(token, userDetails.getUsername(), user.getRole());
    }
}
