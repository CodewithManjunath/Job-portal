package com.jobportal.exception;

import org.springframework.http.HttpStatus;

/**
 * Thrown when a requested database record or file does not exist (HTTP 404).
 */
public class ResourceNotFoundException extends AppException {
    public ResourceNotFoundException(String message) {
        super(message, HttpStatus.NOT_FOUND);
    }
}
