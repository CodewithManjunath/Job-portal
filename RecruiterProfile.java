package com.jobportal.model;

import com.jobportal.exception.InvalidInputException;
import jakarta.persistence.*;

/**
 * Stores company details for a RECRUITER user.
 */
@Entity
@Table(name = "recruiter_profile")
@AttributeOverride(name = "id", column = @Column(name = "recruiter_id"))
public class RecruiterProfile extends BaseEntity {

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    @Column(name = "company_name", nullable = false, length = 150)
    private String companyName;

    @Column(length = 1000)
    private String description;

    @Column(nullable = false, length = 100)
    private String contact;

    public RecruiterProfile() {}

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        if (companyName == null || companyName.trim().isEmpty()) {
            throw new InvalidInputException("Company name cannot be empty");
        }
        this.companyName = companyName.trim();
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description != null ? description.trim() : null;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        if (contact == null || contact.trim().isEmpty()) {
            throw new InvalidInputException("Company contact cannot be empty");
        }
        this.contact = contact.trim();
    }

    @Override
    public String toString() {
        return "RecruiterProfile{recruiterId=" + getId() + ", companyName='" + companyName + "'}";
    }
}
