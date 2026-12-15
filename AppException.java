package com.jobportal.exception;

import org.springframework.http.HttpStatus;

/**
 * Base custom runtime exception for the application.
 * Demonstrates OOP Inheritance: subclasses inherit status and message behavior.
 */
public class AppException extends RuntimeException {
    private final HttpStatus status;

    public AppException(String message, HttpStatus status) {
        super(message);
        this.status = status;
    }

    public HttpStatus getStatus() {
        return status;
    }

    @Override
    public String getMessage() {
        return super.getMessage();
    }
}
