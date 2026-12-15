package com.jobportal.service;

import com.jobportal.model.Job;
import com.jobportal.model.User;
import org.springframework.data.domain.Page;
import java.util.List;

public interface AdminService {
    Page<User> getManagedUsers(int page, int size);
    User setUserActiveStatus(Long userId, boolean active);
    List<Job> getAllJobs();
    void deleteJob(Long jobId);
}
