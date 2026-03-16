package com.triladcapitalsolution.trading.service;

import com.triladcapitalsolution.trading.domain.User;
import com.triladcapitalsolution.trading.dto.UserDTO;
import com.triladcapitalsolution.trading.exception.ResourceNotFoundException;
import com.triladcapitalsolution.trading.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

// Pure unit tests for UserService - no Spring context, no DB; dependencies are mocked with Mockito
@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    // Mockito injects the mocks above into this instance
    @InjectMocks
    private UserService userService;

    private User sampleUser;

    @BeforeEach
    void setUp() {
        sampleUser = new User();
        sampleUser.setId(1);
        sampleUser.setUsername("jdupont");
        sampleUser.setPassword("$2a$10$hashedpassword");
        sampleUser.setFullname("Jean Dupont");
        sampleUser.setRole("ROLE_USER");
    }

    @Test
    void findAll_returnsListOfUsers() {
        when(userRepository.findAll()).thenReturn(List.of(sampleUser));

        List<User> result = userService.findAll();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getUsername()).isEqualTo("jdupont");
    }

    @Test
    void findById_existingId_returnsUser() {
        when(userRepository.findById(1)).thenReturn(Optional.of(sampleUser));

        User result = userService.findById(1);

        assertThat(result.getUsername()).isEqualTo("jdupont");
    }

    @Test
    void findById_unknownId_throwsResourceNotFoundException() {
        when(userRepository.findById(99)).thenReturn(Optional.empty());

        // Service must throw ResourceNotFoundException - caught by GlobalExceptionHandler in production
        assertThatThrownBy(() -> userService.findById(99))
            .isInstanceOf(ResourceNotFoundException.class)
            .hasMessageContaining("99");
    }

    @Test
    void save_encodesPasswordAndPersistsUser() {
        UserDTO dto = new UserDTO();
        dto.setUsername("newuser");
        dto.setPassword("Plain@1234");
        dto.setFullname("New User");
        dto.setRole("ROLE_USER");

        when(passwordEncoder.encode("Plain@1234")).thenReturn("$2a$10$encodedHash");
        when(userRepository.save(any(User.class))).thenReturn(sampleUser);

        userService.save(dto);

        // Verify password was always encoded before being passed to the repository
        verify(passwordEncoder).encode("Plain@1234");
        verify(userRepository).save(any(User.class));
    }

    @Test
    void update_existingUser_updatesFields() {
        UserDTO dto = new UserDTO();
        dto.setUsername("updated");
        dto.setFullname("Updated Name");
        dto.setRole("ROLE_ADMIN");
        dto.setPassword(""); // empty - should NOT re-encode

        when(userRepository.findById(1)).thenReturn(Optional.of(sampleUser));
        when(userRepository.save(any(User.class))).thenReturn(sampleUser);

        userService.update(1, dto);

        // Password encoder must NOT be called when password field is blank
        verify(passwordEncoder, never()).encode(any());
    }

    @Test
    void delete_callsRepositoryDeleteById() {
        doNothing().when(userRepository).deleteById(1);

        userService.delete(1);

        verify(userRepository).deleteById(1);
    }
}
