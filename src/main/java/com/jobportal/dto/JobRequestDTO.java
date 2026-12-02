package com.jobportal.dto;

import com.jobportal.entity.JobType;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;

public record JobRequestDTO(
        @NotBlank(message = "Job title is required") String title,
        @NotBlank(message = "Company name is required") String companyName,
        @NotBlank(message = "Job description is required") @Size(max = 2000, message = "Description is too long") String description,
        @NotBlank(message = "Location is required") String location,
        @NotNull(message = "Job type is required (FULL_TIME, PART_TIME, CONTRACT)") JobType jobType,
        @NotNull(message = "Salary is required") @Positive(message = "Salary must be greater than 0") BigDecimal salary,
        @NotBlank(message = "Eligibility is required") String eligibility,
        @NotBlank(message = "Required skills are required") String requiredSkills,
        @NotNull(message = "Application deadline is required") @FutureOrPresent(message = "Deadline cannot be in the past") LocalDate applicationDeadline,
        String workMode,
        String category) {
}
