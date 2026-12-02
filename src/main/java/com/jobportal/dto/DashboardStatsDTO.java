package com.jobportal.dto;

public record DashboardStatsDTO(
        long totalStudents,
        long totalJobs,
        long totalInternships,
        long totalApplications,
        long pendingApplications,
        long shortlistedApplications,
        long selectedApplications,
        long rejectedApplications) {
}
