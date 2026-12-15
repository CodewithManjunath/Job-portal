package com.jobportal.controller;

import com.jobportal.model.Job;
import com.jobportal.service.JobService;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Endpoints for Job Seekers to browse, search, and inspect OPEN jobs.
 */
@RestController
@RequestMapping("/api/jobs")
public class JobController {

    private final JobService jobService;

    public JobController(JobService jobService) {
        this.jobService = jobService;
    }

    @GetMapping
    public ResponseEntity<Page<Job>> listOpenJobs(@RequestParam(defaultValue = "0") int page,
                                                  @RequestParam(defaultValue = "6") int size) {
        return ResponseEntity.ok(jobService.getOpenJobs(page, size));
    }

    @GetMapping("/search")
    public ResponseEntity<Page<Job>> searchJobs(@RequestParam(defaultValue = "") String keyword,
                                                @RequestParam(defaultValue = "") String location,
                                                @RequestParam(defaultValue = "0") int page,
                                                @RequestParam(defaultValue = "6") int size) {
        return ResponseEntity.ok(jobService.searchJobs(keyword, location, page, size));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Job> getJobDetails(@PathVariable Long id) {
        return ResponseEntity.ok(jobService.getJobById(id));
    }
}
