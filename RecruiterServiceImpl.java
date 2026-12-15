package com.jobportal.service;

import com.jobportal.dto.JobRequest;
import com.jobportal.exception.InvalidInputException;
import com.jobportal.exception.ResourceNotFoundException;
import com.jobportal.model.*;
import com.jobportal.repository.ApplicationRepository;
import com.jobportal.repository.JobRepository;
import com.jobportal.repository.RecruiterProfileRepository;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

/**
 * Handles recruiter job posting, applicant viewing, and application status updates with strict ownership verification.
 */
@Service
public class RecruiterServiceImpl implements RecruiterService {

    private final RecruiterProfileRepository recruiterRepository;
    private final JobRepository jobRepository;
    private final ApplicationRepository applicationRepository;

    public RecruiterServiceImpl(RecruiterProfileRepository recruiterRepository,
                                JobRepository jobRepository,
                                ApplicationRepository applicationRepository) {
        this.recruiterRepository = recruiterRepository;
        this.jobRepository = jobRepository;
        this.applicationRepository = applicationRepository;
    }

    @Override
    public RecruiterProfile getRecruiterProfile(String email) {
        return recruiterRepository.findByUserEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Recruiter profile not found"));
    }

    @Override
    @Transactional
    public Job postJob(String recruiterEmail, JobRequest request) {
        RecruiterProfile recruiter = getRecruiterProfile(recruiterEmail);

        Job job = new Job();
        job.setRecruiter(recruiter);
        job.setTitle(request.getTitle());
        job.setDescription(request.getDescription());
        job.setSkills(request.getSkills());
        job.setLocation(request.getLocation());
        job.setPostedDate(LocalDate.now());
        job.setStatus(JobStatus.OPEN);

        return jobRepository.save(job);
    }

    @Override
    public List<Job> getOwnJobs(String recruiterEmail) {
        RecruiterProfile recruiter = getRecruiterProfile(recruiterEmail);
        return jobRepository.findByRecruiterOrderByPostedDateDesc(recruiter);
    }

    @Override
    public List<Application> getApplicantsForJob(Long jobId, String recruiterEmail) {
        RecruiterProfile recruiter = getRecruiterProfile(recruiterEmail);
        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found"));

        if (!job.getRecruiter().getId().equals(recruiter.getId())) {
            throw new AccessDeniedException("You can only view applicants for your own job postings");
        }

        return applicationRepository.findByJobOrderByAppliedDateDesc(job);
    }

    @Override
    @Transactional
    public Application updateApplicationStatus(Long applicationId, String statusStr, String recruiterEmail) {
        RecruiterProfile recruiter = getRecruiterProfile(recruiterEmail);
        Application application = applicationRepository.findById(applicationId)
                .orElseThrow(() -> new ResourceNotFoundException("Application not found"));

        if (!application.getJob().getRecruiter().getId().equals(recruiter.getId())) {
            throw new AccessDeniedException("You can only update applications for your own job postings");
        }

        if (statusStr == null || statusStr.isBlank()) {
            throw new InvalidInputException("Status is required");
        }

        try {
            ApplicationStatus newStatus = ApplicationStatus.valueOf(statusStr.trim().toUpperCase());
            application.setStatus(newStatus);
            return applicationRepository.save(application);
        } catch (IllegalArgumentException e) {
            throw new InvalidInputException("Invalid status. Allowed values: APPLIED, SHORTLISTED, REJECTED");
        }
    }
}
