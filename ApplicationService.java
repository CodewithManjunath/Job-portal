package com.jobportal.service;

import com.jobportal.model.Application;
import java.util.List;

public interface ApplicationService {
    Application applyToJob(Long jobId, String seekerEmail);
    List<Application> getSeekerApplications(String seekerEmail);
}
