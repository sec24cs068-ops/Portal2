package com.jobportal.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

/** One table for both jobs and internships. jobType = INTERNSHIP means internship. */
@Entity
@Table(name = "jobs")
@Getter @Setter @NoArgsConstructor
public class Job {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String companyName;

    @Column(nullable = false, length = 2000)
    private String description;

    @Column(nullable = false)
    private String location;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private JobType jobType;

    private BigDecimal salary;      // used by jobs
    private BigDecimal stipend;     // used by internships
    private String duration;        // used by internships, e.g. "3 months"

    @Column(nullable = false)
    private String eligibility;

    @Column(nullable = false)
    private String requiredSkills;

    @Column(nullable = false)
    private LocalDate applicationDeadline;

    private String workMode;        // Full Time / Hybrid / Work From Home (used by frontend cards)
    private String category;        // e.g. Web Development (used by frontend cards)
}
