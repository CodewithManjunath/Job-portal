package com.jobportal.repository;

import com.jobportal.model.Job;
import com.jobportal.model.JobStatus;
import com.jobportal.model.RecruiterProfile;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface JobRepository extends JpaRepository<Job, Long> {

    Page<Job> findByStatusOrderByPostedDateDesc(JobStatus status, Pageable pageable);

    List<Job> findByRecruiterOrderByPostedDateDesc(RecruiterProfile recruiter);

    @Query("SELECT j FROM Job j WHERE j.status = :status " +
           "AND (:keyword = '' OR LOWER(j.title) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
           "OR LOWER(j.skills) LIKE LOWER(CONCAT('%', :keyword, '%'))) " +
           "AND (:location = '' OR LOWER(j.location) LIKE LOWER(CONCAT('%', :location, '%'))) " +
           "ORDER BY j.postedDate DESC, j.id DESC")
    Page<Job> searchOpenJobs(@Param("status") JobStatus status,
                             @Param("keyword") String keyword,
                             @Param("location") String location,
                             Pageable pageable);
}
