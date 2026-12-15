package com.jobportal.service;

import com.jobportal.exception.DuplicateApplicationException;
import com.jobportal.exception.InvalidInputException;
import com.jobportal.exception.ResourceNotFoundException;
import com.jobportal.model.*;
import com.jobportal.repository.ApplicationRepository;
import com.jobportal.repository.JobRepository;
import com.jobportal.repository.JobSeekerProfileRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

/**
 * Handles job application submission and prevents duplicate applications.
 */
@Service
public class ApplicationServiceImpl implements ApplicationService {

    private final ApplicationRepository applicationRepository;
    private final JobRepository jobRepository;
    private final JobSeekerProfileRepository seekerRepository;

    public ApplicationServiceImpl(ApplicationRepository applicationRepository,
                                  JobRepository jobRepository,
                                  JobSeekerProfileRepository seekerRepository) {
        this.applicationRepository = applicationRepository;
        this.jobRepository = jobRepository;
        this.seekerRepository = seekerRepository;
    }

    @Override
    @Transactional
    public Application applyToJob(Long jobId, String seekerEmail) {
        JobSeekerProfile seeker = seekerRepository.findByUserEmail(seekerEmail)
                .orElseThrow(() -> new ResourceNotFoundException("Job seeker profile not found"));

        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found"));

        if (job.getStatus() != JobStatus.OPEN) {
            throw new InvalidInputException("This job is closed and no longer accepting applications");
        }

        if (applicationRepository.existsByJobAndSeeker(job, seeker)) {
            throw new DuplicateApplicationException("You have already applied for this job");
        }

        Application application = new Application();
        application.setJob(job);
        application.setSeeker(seeker);
        application.setAppliedDate(LocalDate.now());
        application.setStatus(ApplicationStatus.APPLIED);

        return applicationRepository.save(application);
    }

    @Override
    public List<Application> getSeekerApplications(String seekerEmail) {
        JobSeekerProfile seeker = seekerRepository.findByUserEmail(seekerEmail)
                .orElseThrow(() -> new ResourceNotFoundException("Job seeker profile not found"));
        return applicationRepository.findBySeekerOrderByAppliedDateDesc(seeker);
    }
}
