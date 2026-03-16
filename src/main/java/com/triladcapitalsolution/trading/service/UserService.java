package com.triladcapitalsolution.trading.service;

import com.triladcapitalsolution.trading.domain.User;
import com.triladcapitalsolution.trading.dto.UserDTO;
import com.triladcapitalsolution.trading.exception.ResourceNotFoundException;
import com.triladcapitalsolution.trading.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

// Business logic for User CRUD - called by UserController; uses PasswordEncoder to hash passwords before storing
// Note: for admin-managed user accounts; for self-registration use AuthService instead
@Service
@Transactional
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<User> findAll() {
        return userRepository.findAll();
    }

    public User findById(Integer id) {
        // Throws ResourceNotFoundException if not found - caught by GlobalExceptionHandler
        return userRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("User", id));
    }

    // Used by UserController to look up a user by login name without going through the security layer
    public User findByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    public User save(UserDTO userDTO) {
        User user = new User();
        user.setUsername(userDTO.getUsername());
        // Always encode before persisting - raw passwords must never be stored
        user.setPassword(passwordEncoder.encode(userDTO.getPassword()));
        user.setFullname(userDTO.getFullname());
        user.setRole(userDTO.getRole());
        return userRepository.save(user);
    }

    public User update(Integer id, UserDTO userDTO) {
        User user = findById(id);
        user.setUsername(userDTO.getUsername());
        // Only re-encode if a new password was supplied in the update request
        if (userDTO.getPassword() != null && !userDTO.getPassword().isEmpty()) {
            user.setPassword(passwordEncoder.encode(userDTO.getPassword()));
        }
        user.setFullname(userDTO.getFullname());
        user.setRole(userDTO.getRole());
        return userRepository.save(user);
    }

    public void delete(Integer id) {
        userRepository.deleteById(id);
    }
}
