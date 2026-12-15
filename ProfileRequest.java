package com.jobportal.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Data Transfer Object for updating a Job Seeker's profile.
 */
public class ProfileRequest {

    @Size(max = 255, message = "Education must be under 255 characters")
    private String education;

    @Size(max = 500, message = "Skills must be under 500 characters")
    private String skills;

    @NotBlank(message = "Phone number is required")
    @Size(min = 7, max = 20, message = "Phone number must be between 7 and 20 characters")
    private String phone;

    public String getEducation() { return education; }
    public void setEducation(String education) { this.education = education; }

    public String getSkills() { return skills; }
    public void setSkills(String skills) { this.skills = skills; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
}
