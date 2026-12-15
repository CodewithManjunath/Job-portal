package com.jobportal.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.jobportal.exception.InvalidInputException;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a job vacancy posted by a Recruiter.
 * Deleting a Job automatically cascades to delete all its Applications.
 */
@Entity
@Table(name = "job", indexes = {
    @Index(name = "idx_job_status", columnList = "status"),
    @Index(name = "idx_job_location", columnList = "location")
})
@AttributeOverride(name = "id", column = @Column(name = "job_id"))
public class Job extends BaseEntity {

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "recruiter_id", nullable = false)
    private RecruiterProfile recruiter;

    @Column(nullable = false, length = 150)
    private String title;

    @Column(nullable = false, length = 2000)
    private String description;

    @Column(nullable = false, length = 500)
    private String skills;

    @Column(nullable = false, length = 100)
    private String location;

    @Column(name = "posted_date", nullable = false)
    private LocalDate postedDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private JobStatus status = JobStatus.OPEN;

    @JsonIgnore
    @OneToMany(mappedBy = "job", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Application> applications = new ArrayList<>();

    public Job() {}

    public RecruiterProfile getRecruiter() {
        return recruiter;
    }

    public void setRecruiter(RecruiterProfile recruiter) {
        this.recruiter = recruiter;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new InvalidInputException("Job title cannot be empty");
        }
        this.title = title.trim();
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        if (description == null || description.trim().isEmpty()) {
            throw new InvalidInputException("Job description cannot be empty");
        }
        this.description = description.trim();
    }

    public String getSkills() {
        return skills;
    }

    public void setSkills(String skills) {
        if (skills == null || skills.trim().isEmpty()) {
            throw new InvalidInputException("Required skills cannot be empty");
        }
        this.skills = skills.trim();
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        if (location == null || location.trim().isEmpty()) {
            throw new InvalidInputException("Job location cannot be empty");
        }
        this.location = location.trim();
    }

    public LocalDate getPostedDate() {
        return postedDate;
    }

    public void setPostedDate(LocalDate postedDate) {
        this.postedDate = postedDate;
    }

    public JobStatus getStatus() {
        return status;
    }

    public void setStatus(JobStatus status) {
        this.status = status;
    }

    public List<Application> getApplications() {
        return applications;
    }

    public void setApplications(List<Application> applications) {
        this.applications = applications;
    }

    @Override
    public String toString() {
        return "Job{jobId=" + getId() + ", title='" + title + "', location='" + location + "', status=" + status + "}";
    }
}
