package com.jobportal.controller;

import com.jobportal.dto.LoginRequest;
import com.jobportal.dto.RegisterRequest;
import com.jobportal.model.User;
import com.jobportal.service.AuthService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * Handles public registration, login, and current session inspection endpoints.
 */
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register/seeker")
    public ResponseEntity<Map<String, Object>> registerSeeker(@Valid @RequestBody RegisterRequest request) {
        User user = authService.registerSeeker(request);
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Job seeker registered successfully! Please log in.");
        response.put("userId", user.getId());
        response.put("role", user.getRole());
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PostMapping("/register/recruiter")
    public ResponseEntity<Map<String, Object>> registerRecruiter(@Valid @RequestBody RegisterRequest request) {
        User user = authService.registerRecruiter(request);
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Recruiter registered successfully! Please log in.");
        response.put("userId", user.getId());
        response.put("role", user.getRole());
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(@Valid @RequestBody LoginRequest request,
                                                     HttpServletRequest httpRequest,
                                                     HttpServletResponse httpResponse) {
        User user = authService.login(request, httpRequest, httpResponse);
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Login successful");
        response.put("userId", user.getId());
        response.put("name", user.getName());
        response.put("email", user.getEmail());
        response.put("role", user.getRole());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/me")
    public ResponseEntity<Map<String, Object>> getCurrentSessionUser(Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()
                || "anonymousUser".equals(authentication.getPrincipal())) {
            Map<String, Object> unauth = new HashMap<>();
            unauth.put("authenticated", false);
            return ResponseEntity.ok(unauth);
        }

        User user = authService.getCurrentUser(authentication.getName());
        Map<String, Object> response = new HashMap<>();
        response.put("authenticated", true);
        response.put("userId", user.getId());
        response.put("name", user.getName());
        response.put("email", user.getEmail());
        response.put("role", user.getRole());
        return ResponseEntity.ok(response);
    }
}
