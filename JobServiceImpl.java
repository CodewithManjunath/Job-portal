package com.jobportal.service;

import com.jobportal.exception.ResourceNotFoundException;
import com.jobportal.model.Job;
import com.jobportal.model.JobStatus;
import com.jobportal.repository.JobRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

/**
 * Provides paginated listing and keyword/location search for OPEN jobs.
 */
@Service
public class JobServiceImpl implements JobService {

    private final JobRepository jobRepository;

    public JobServiceImpl(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    @Override
    public Page<Job> getOpenJobs(int page, int size) {
        return jobRepository.findByStatusOrderByPostedDateDesc(JobStatus.OPEN, PageRequest.of(page, size));
    }

    @Override
    public Page<Job> searchJobs(String keyword) {
        return searchJobs(keyword, "", 0, 6);
    }

    @Override
    public Page<Job> searchJobs(String keyword, String location) {
        return searchJobs(keyword, location, 0, 6);
    }

    @Override
    public Page<Job> searchJobs(String keyword, String location, int page, int size) {
        String cleanKeyword = (keyword != null) ? keyword.trim() : "";
        String cleanLocation = (location != null) ? location.trim() : "";
        return jobRepository.searchOpenJobs(
                JobStatus.OPEN,
                cleanKeyword,
                cleanLocation,
                PageRequest.of(Math.max(page, 0), size)
        );
    }

    @Override
    public Job getJobById(Long id) {
        return jobRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found with ID: " + id));
    }
}
