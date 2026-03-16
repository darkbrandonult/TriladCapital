package com.triladcapitalsolution.trading.service;

import com.triladcapitalsolution.trading.domain.User;
import com.triladcapitalsolution.trading.dto.JwtResponse;
import com.triladcapitalsolution.trading.dto.LoginRequest;
import com.triladcapitalsolution.trading.dto.RegisterRequest;
import com.triladcapitalsolution.trading.repository.UserRepository;
import com.triladcapitalsolution.trading.security.JwtUtil;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

// Unit tests for AuthService - verifies registration, login, duplicate-user check, and JWT generation
@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock private UserRepository userRepository;
    @Mock private PasswordEncoder passwordEncoder;
    @Mock private AuthenticationManager authenticationManager;
    @Mock private JwtUtil jwtUtil;

    @InjectMocks
    private AuthService authService;

    private User sampleUser;

    @BeforeEach
    void setUp() {
        sampleUser = new User();
        sampleUser.setId(1);
        sampleUser.setUsername("jdupont");
        sampleUser.setPassword("$2a$10$hashed");
        sampleUser.setFullname("Jean Dupont");
        sampleUser.setRole("ROLE_USER");
    }

    @Test
    void register_newUser_savesWithEncodedPassword() {
        RegisterRequest req = new RegisterRequest();
        req.setUsername("newtrader");
        req.setPassword("Secure@123");
        req.setFullname("New Trader");
        req.setRole("ROLE_USER");

        // No existing user with this username
        when(userRepository.findByUsername("newtrader")).thenReturn(null);
        when(passwordEncoder.encode("Secure@123")).thenReturn("$encoded");
        when(userRepository.save(any(User.class))).thenAnswer(inv -> inv.getArgument(0));

        User result = authService.register(req);

        assertThat(result.getUsername()).isEqualTo("newtrader");
        assertThat(result.getPassword()).isEqualTo("$encoded");
        verify(passwordEncoder).encode("Secure@123");
    }

    @Test
    void register_duplicateUsername_throwsIllegalArgumentException() {
        RegisterRequest req = new RegisterRequest();
        req.setUsername("jdupont");
        req.setPassword("Secure@123");
        req.setFullname("Jean Dupont");
        req.setRole("ROLE_USER");

        // Simulate an already-taken username
        when(userRepository.findByUsername("jdupont")).thenReturn(sampleUser);

        assertThatThrownBy(() -> authService.register(req))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("jdupont");
    }

    @Test
    void login_validCredentials_returnsJwtResponse() {
        LoginRequest req = new LoginRequest();
        req.setUsername("jdupont");
        req.setPassword("Trader@2024");

        // Mock the authentication chain: AuthenticationManager → UserDetails → JwtUtil
        UserDetails userDetails = mock(UserDetails.class);
        when(userDetails.getUsername()).thenReturn("jdupont");

        Authentication auth = mock(Authentication.class);
        when(auth.getPrincipal()).thenReturn(userDetails);
        when(authenticationManager.authenticate(any(UsernamePasswordAuthenticationToken.class))).thenReturn(auth);

        when(jwtUtil.generateToken(userDetails)).thenReturn("mock.jwt.token");
        when(userRepository.findByUsername("jdupont")).thenReturn(sampleUser);

        JwtResponse response = authService.login(req);

        assertThat(response.getToken()).isEqualTo("mock.jwt.token");
        assertThat(response.getUsername()).isEqualTo("jdupont");
        assertThat(response.getRole()).isEqualTo("ROLE_USER");
    }

    @Test
    void login_wrongPassword_throwsBadCredentialsException() {
        LoginRequest req = new LoginRequest();
        req.setUsername("jdupont");
        req.setPassword("WrongPass");

        // AuthenticationManager throws BadCredentialsException on wrong credentials
        when(authenticationManager.authenticate(any())).thenThrow(new BadCredentialsException("Bad credentials"));

        assertThatThrownBy(() -> authService.login(req))
            .isInstanceOf(BadCredentialsException.class);
    }
}
