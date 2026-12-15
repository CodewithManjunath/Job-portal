package com.jobportal.exception;

import org.springframework.http.HttpStatus;

/**
 * Thrown when user input or business rules fail validation (HTTP 400).
 */
public class InvalidInputException extends AppException {
    public InvalidInputException(String message) {
        super(message, HttpStatus.BAD_REQUEST);
    }
}
