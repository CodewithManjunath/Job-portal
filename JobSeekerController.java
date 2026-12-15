package com.jobportal.controller;

import com.jobportal.dto.ProfileRequest;
import com.jobportal.model.JobSeekerProfile;
import com.jobportal.service.JobSeekerService;
import jakarta.validation.Valid;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.HashMap;
import java.util.Map;

/**
 * Endpoints for Job Seeker profile management and secure resume upload/download.
 */
@RestController
@RequestMapping("/api/seeker")
public class JobSeekerController {

    private final JobSeekerService jobSeekerService;

    public JobSeekerController(JobSeekerService jobSeekerService) {
        this.jobSeekerService = jobSeekerService;
    }

    @GetMapping("/profile")
    public ResponseEntity<JobSeekerProfile> getProfile(Authentication auth) {
        return ResponseEntity.ok(jobSeekerService.getProfileByEmail(auth.getName()));
    }

    @PutMapping("/profile")
    public ResponseEntity<Map<String, Object>> updateProfile(@Valid @RequestBody ProfileRequest request,
                                                             Authentication auth) {
        JobSeekerProfile updated = jobSeekerService.updateProfile(auth.getName(), request);
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Profile updated successfully");
        response.put("profile", updated);
        return ResponseEntity.ok(response);
    }

    @PostMapping(value = "/resume", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Map<String, Object>> uploadResume(@RequestParam("file") MultipartFile file,
                                                            Authentication auth) {
        JobSeekerProfile updated = jobSeekerService.uploadResume(auth.getName(), file);
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Resume uploaded successfully (PDF)");
        response.put("hasResume", updated.getResumePath() != null);
        response.put("seekerId", updated.getId());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/resume/{seekerId}")
    public ResponseEntity<Resource> viewResume(@PathVariable Long seekerId, Authentication auth) {
        Resource pdfResource = jobSeekerService.downloadResumeWithAccessCheck(seekerId, auth.getName());
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_PDF)
                .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"resume_" + seekerId + ".pdf\"")
                .body(pdfResource);
    }
}
