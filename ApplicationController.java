package com.jobportal.controller;

import com.jobportal.model.Application;
import com.jobportal.service.ApplicationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Endpoints for Job Seekers to apply to jobs and view their submitted applications.
 */
@RestController
public class ApplicationController {

    private final ApplicationService applicationService;

    public ApplicationController(ApplicationService applicationService) {
        this.applicationService = applicationService;
    }

    @PostMapping("/api/jobs/{id}/apply")
    public ResponseEntity<Map<String, Object>> applyToJob(@PathVariable("id") Long jobId,
                                                          Authentication auth) {
        Application app = applicationService.applyToJob(jobId, auth.getName());
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Application submitted successfully!");
        response.put("applicationId", app.getId());
        response.put("status", app.getStatus());
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/api/seeker/applications")
    public ResponseEntity<List<Application>> getMyApplications(Authentication auth) {
        return ResponseEntity.ok(applicationService.getSeekerApplications(auth.getName()));
    }
}
