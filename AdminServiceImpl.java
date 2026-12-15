package com.jobportal.service;

import com.jobportal.exception.InvalidInputException;
import com.jobportal.exception.ResourceNotFoundException;
import com.jobportal.model.Job;
import com.jobportal.model.Role;
import com.jobportal.model.User;
import com.jobportal.repository.JobRepository;
import com.jobportal.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Provides administrative capabilities: user activation/deactivation and job moderation.
 */
@Service
public class AdminServiceImpl implements AdminService {

    private final UserRepository userRepository;
    private final JobRepository jobRepository;

    public AdminServiceImpl(UserRepository userRepository, JobRepository jobRepository) {
        this.userRepository = userRepository;
        this.jobRepository = jobRepository;
    }

    @Override
    public Page<User> getManagedUsers(int page, int size) {
        List<Role> targetRoles = Arrays.asList(Role.JOB_SEEKER, Role.RECRUITER);
        return userRepository.findByRoleIn(
                targetRoles,
                PageRequest.of(Math.max(page, 0), size, Sort.by(Sort.Direction.DESC, "id"))
        );
    }

    @Override
    @Transactional
    public User setUserActiveStatus(Long userId, boolean active) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        if (user.getRole() == Role.ADMIN) {
            throw new InvalidInputException("Cannot modify active status of an ADMIN account");
        }

        user.setActive(active);
        return userRepository.save(user);
    }

    @Override
    public List<Job> getAllJobs() {
        return jobRepository.findAll(Sort.by(Sort.Direction.DESC, "postedDate", "id"))
                .stream()
                .filter(job -> job.getRecruiter() != null)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public void deleteJob(Long jobId) {
        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found"));
        jobRepository.delete(job);
    }
}
