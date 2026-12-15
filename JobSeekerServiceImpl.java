package com.jobportal.service;

import com.jobportal.dto.ProfileRequest;
import com.jobportal.exception.ResourceNotFoundException;
import com.jobportal.model.JobSeekerProfile;
import com.jobportal.model.RecruiterProfile;
import com.jobportal.model.Role;
import com.jobportal.model.User;
import com.jobportal.repository.ApplicationRepository;
import com.jobportal.repository.JobSeekerProfileRepository;
import com.jobportal.repository.RecruiterProfileRepository;
import com.jobportal.repository.UserRepository;
import org.springframework.core.io.Resource;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

/**
 * Manages Job Seeker profile updates, resume uploads, and role-based resume access checks.
 */
@Service
public class JobSeekerServiceImpl implements JobSeekerService {

    private final JobSeekerProfileRepository seekerProfileRepository;
    private final RecruiterProfileRepository recruiterProfileRepository;
    private final ApplicationRepository applicationRepository;
    private final UserRepository userRepository;
    private final FileStorageService fileStorageService;

    public JobSeekerServiceImpl(JobSeekerProfileRepository seekerProfileRepository,
                                RecruiterProfileRepository recruiterProfileRepository,
                                ApplicationRepository applicationRepository,
                                UserRepository userRepository,
                                FileStorageService fileStorageService) {
        this.seekerProfileRepository = seekerProfileRepository;
        this.recruiterProfileRepository = recruiterProfileRepository;
        this.applicationRepository = applicationRepository;
        this.userRepository = userRepository;
        this.fileStorageService = fileStorageService;
    }

    @Override
    public JobSeekerProfile getProfileByEmail(String email) {
        return seekerProfileRepository.findByUserEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Job seeker profile not found"));
    }

    @Override
    @Transactional
    public JobSeekerProfile updateProfile(String email, ProfileRequest request) {
        JobSeekerProfile profile = getProfileByEmail(email);
        profile.setEducation(request.getEducation());
        profile.setSkills(request.getSkills());
        profile.setPhone(request.getPhone());
        return seekerProfileRepository.save(profile);
    }

    @Override
    @Transactional
    public JobSeekerProfile uploadResume(String email, MultipartFile file) {
        JobSeekerProfile profile = getProfileByEmail(email);
        String oldResumePath = profile.getResumePath();

        String newResumePath = fileStorageService.store(file);
        profile.setResumePath(newResumePath);
        JobSeekerProfile saved = seekerProfileRepository.save(profile);

        if (oldResumePath != null && !oldResumePath.isBlank()) {
            fileStorageService.delete(oldResumePath);
        }
        return saved;
    }

    @Override
    public Resource downloadResumeWithAccessCheck(Long seekerId, String requesterEmail) {
        JobSeekerProfile targetProfile = seekerProfileRepository.findById(seekerId)
                .orElseThrow(() -> new ResourceNotFoundException("Job seeker not found"));

        User requester = userRepository.findByEmail(requesterEmail)
                .orElseThrow(() -> new ResourceNotFoundException("Requester not found"));

        boolean authorized = false;

        if (requester.getRole() == Role.ADMIN) {
            authorized = true;
        } else if (requester.getRole() == Role.JOB_SEEKER) {
            authorized = targetProfile.getUser().getId().equals(requester.getId());
        } else if (requester.getRole() == Role.RECRUITER) {
            RecruiterProfile recruiter = recruiterProfileRepository.findByUser(requester)
                    .orElseThrow(() -> new ResourceNotFoundException("Recruiter profile not found"));
            authorized = applicationRepository.existsBySeekerAndJobRecruiter(targetProfile, recruiter);
        }

        if (!authorized) {
            throw new AccessDeniedException("You do not have permission to view this resume");
        }

        return fileStorageService.loadAsResource(targetProfile.getResumePath());
    }
}
