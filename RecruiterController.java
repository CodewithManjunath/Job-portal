package com.jobportal.controller;

import com.jobportal.dto.JobRequest;
import com.jobportal.model.Application;
import com.jobportal.model.Job;
import com.jobportal.model.RecruiterProfile;
import com.jobportal.service.RecruiterService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Endpoints for Recruiters to post jobs, list own jobs, view applicants, and update application statuses.
 */
@RestController
@RequestMapping("/api/recruiter")
public class RecruiterController {

    private final RecruiterService recruiterService;

    public RecruiterController(RecruiterService recruiterService) {
        this.recruiterService = recruiterService;
    }

    @GetMapping("/profile")
    public ResponseEntity<RecruiterProfile> getProfile(Authentication auth) {
        return ResponseEntity.ok(recruiterService.getRecruiterProfile(auth.getName()));
    }

    @PostMapping("/jobs")
    public ResponseEntity<Map<String, Object>> postJob(@Valid @RequestBody JobRequest request,
                                                     Authentication auth) {
        Job created = recruiterService.postJob(auth.getName(), request);
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Job posted successfully!");
        response.put("job", created);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/jobs")
    public ResponseEntity<List<Job>> getMyJobs(Authentication auth) {
        return ResponseEntity.ok(recruiterService.getOwnJobs(auth.getName()));
    }

    @GetMapping("/jobs/{id}/applicants")
    public ResponseEntity<List<Application>> getJobApplicants(@PathVariable("id") Long jobId,
                                                              Authentication auth) {
        return ResponseEntity.ok(recruiterService.getApplicantsForJob(jobId, auth.getName()));
    }

    @PutMapping("/applications/{id}/status")
    public ResponseEntity<Map<String, Object>> updateApplicationStatus(@PathVariable("id") Long applicationId,
                                                                       @RequestBody Map<String, String> body,
                                                                       Authentication auth) {
        String status = body.get("status");
        Application updated = recruiterService.updateApplicationStatus(applicationId, status, auth.getName());
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Applicant status updated to " + updated.getStatus());
        response.put("application", updated);
        return ResponseEntity.ok(response);
    }
}
