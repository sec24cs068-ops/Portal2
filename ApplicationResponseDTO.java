package com.jobportal.dto;

import com.jobportal.entity.Application;
import com.jobportal.entity.ApplicationStatus;

import java.time.LocalDate;

public record ApplicationResponseDTO(
        Long id,
        String applicantName,
        String applicantEmail,
        String phone,
        String college,
        String skills,
        Long jobId,
        String jobTitle,
        String companyName,
        LocalDate appliedDate,
        String resumeName,
        ApplicationStatus status) {

    public static ApplicationResponseDTO from(Application a) {
        return new ApplicationResponseDTO(
                a.getId(), a.getStudent().getName(), a.getStudent().getEmail(),
                a.getPhone(), a.getCollege(), a.getSkills(),
                a.getJob().getId(), a.getJob().getTitle(), a.getJob().getCompanyName(),
                a.getAppliedDate(), a.getResumeFileName(), a.getStatus());
    }
}
