package com.triladcapitalsolution.trading.domain;

// Defines the two valid roles in the system - used in DataInitializer and RegisterRequest validation
// Spring Security reads the role string from the User entity via UserDetailsServiceImpl
public enum Role {
    ROLE_USER,
    ROLE_ADMIN
}
