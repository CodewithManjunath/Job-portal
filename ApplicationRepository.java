package com.jobportal.repository;

import com.jobportal.model.Application;
import com.jobportal.model.Job;
import com.jobportal.model.JobSeekerProfile;
import com.jobportal.model.RecruiterProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ApplicationRepository extends JpaRepository<Application, Long> {
    boolean existsByJobAndSeeker(Job job, JobSeekerProfile seeker);
    List<Application> findByJobOrderByAppliedDateDesc(Job job);
    List<Application> findBySeekerOrderByAppliedDateDesc(JobSeekerProfile seeker);
    boolean existsBySeekerAndJobRecruiter(JobSeekerProfile seeker, RecruiterProfile recruiter);
}
