package com.jobportal.service;

import com.jobportal.dto.JobRequest;
import com.jobportal.model.Application;
import com.jobportal.model.Job;
import com.jobportal.model.RecruiterProfile;
import java.util.List;

public interface RecruiterService {
    RecruiterProfile getRecruiterProfile(String email);
    Job postJob(String recruiterEmail, JobRequest request);
    List<Job> getOwnJobs(String recruiterEmail);
    List<Application> getApplicantsForJob(Long jobId, String recruiterEmail);
    Application updateApplicationStatus(Long applicationId, String statusStr, String recruiterEmail);
}
