package com.jobportal.model;

import jakarta.persistence.*;
import java.time.LocalDate;

/**
 * Junction entity linking a JobSeekerProfile to a Job.
 * Enforces database-level uniqueness so a seeker cannot apply twice to the same job.
 */
@Entity
@Table(name = "application", uniqueConstraints = {
    @UniqueConstraint(name = "uk_job_seeker", columnNames = {"job_id", "seeker_id"})
})
@AttributeOverride(name = "id", column = @Column(name = "application_id"))
public class Application extends BaseEntity {

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "job_id", nullable = false)
    private Job job;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "seeker_id", nullable = false)
    private JobSeekerProfile seeker;

    @Column(name = "applied_date", nullable = false)
    private LocalDate appliedDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private ApplicationStatus status = ApplicationStatus.APPLIED;

    public Application() {}

    public Job getJob() {
        return job;
    }

    public void setJob(Job job) {
        this.job = job;
    }

    public JobSeekerProfile getSeeker() {
        return seeker;
    }

    public void setSeeker(JobSeekerProfile seeker) {
        this.seeker = seeker;
    }

    public LocalDate getAppliedDate() {
        return appliedDate;
    }

    public void setAppliedDate(LocalDate appliedDate) {
        this.appliedDate = appliedDate;
    }

    public ApplicationStatus getStatus() {
        return status;
    }

    public void setStatus(ApplicationStatus status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Application{applicationId=" + getId() + ", status=" + status + ", appliedDate=" + appliedDate + "}";
    }
}
