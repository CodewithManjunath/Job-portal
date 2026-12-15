package com.jobportal.exception;

import org.springframework.http.HttpStatus;

/**
 * Thrown when a job seeker tries to apply to the same job more than once (HTTP 409).
 */
public class DuplicateApplicationException extends AppException {
    public DuplicateApplicationException(String message) {
        super(message, HttpStatus.CONFLICT);
    }
}
