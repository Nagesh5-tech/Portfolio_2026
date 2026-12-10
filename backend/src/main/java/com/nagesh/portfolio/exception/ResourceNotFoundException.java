package com.nagesh.portfolio.exception;

/**
 * Thrown when a requested portfolio resource cannot be found.
 */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }
}
