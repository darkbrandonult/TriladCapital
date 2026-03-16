package com.triladcapitalsolution.trading.exception;

// Thrown by any service when findById() finds no match; caught by GlobalExceptionHandler which returns a 404 response
public class ResourceNotFoundException extends RuntimeException {
    
    public ResourceNotFoundException(String message) {
        super(message);
    }
    
    public ResourceNotFoundException(String resourceName, Integer id) {
        super(String.format("%s not found with id: %d", resourceName, id));
    }
}
