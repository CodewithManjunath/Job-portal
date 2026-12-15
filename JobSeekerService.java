package com.jobportal.service;

import com.jobportal.dto.ProfileRequest;
import com.jobportal.model.JobSeekerProfile;
import org.springframework.core.io.Resource;
import org.springframework.web.multipart.MultipartFile;

public interface JobSeekerService {
    JobSeekerProfile getProfileByEmail(String email);
    JobSeekerProfile updateProfile(String email, ProfileRequest request);
    JobSeekerProfile uploadResume(String email, MultipartFile file);
    Resource downloadResumeWithAccessCheck(Long seekerId, String requesterEmail);
}
