package com.jobportal.model;

import com.jobportal.exception.InvalidInputException;
import jakarta.persistence.*;

/**
 * Stores extended profile details and resume file path for a JOB_SEEKER.
 */
@Entity
@Table(name = "job_seeker_profile")
@AttributeOverride(name = "id", column = @Column(name = "seeker_id"))
public class JobSeekerProfile extends BaseEntity {

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    @Column(length = 255)
    private String education;

    @Column(length = 500)
    private String skills;

    @Column(nullable = false, length = 20)
    private String phone;

    @Column(name = "resume_path", length = 255)
    private String resumePath;

    public JobSeekerProfile() {}

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public String getEducation() {
        return education;
    }

    public void setEducation(String education) {
        this.education = education != null ? education.trim() : null;
    }

    public String getSkills() {
        return skills;
    }

    public void setSkills(String skills) {
        this.skills = skills != null ? skills.trim() : null;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        if (phone == null || phone.trim().isEmpty()) {
            throw new InvalidInputException("Phone number cannot be empty");
        }
        this.phone = phone.trim();
    }

    public String getResumePath() {
        return resumePath;
    }

    public void setResumePath(String resumePath) {
        this.resumePath = resumePath;
    }

    @Override
    public String toString() {
        return "JobSeekerProfile{seekerId=" + getId() + ", phone='" + phone + "', skills='" + skills + "'}";
    }
}
