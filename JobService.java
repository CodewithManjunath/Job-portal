package com.jobportal.service;

import com.jobportal.model.Job;
import org.springframework.data.domain.Page;

/**
 * Service interface for querying and searching job openings.
 * Demonstrates Method Overloading: searchJobs(keyword) and searchJobs(keyword, location).
 */
public interface JobService {
    Page<Job> getOpenJobs(int page, int size);
    Page<Job> searchJobs(String keyword);
    Page<Job> searchJobs(String keyword, String location);
    Page<Job> searchJobs(String keyword, String location, int page, int size);
    Job getJobById(Long id);
}
