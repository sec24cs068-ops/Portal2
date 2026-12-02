package com.jobportal.controller;

import com.jobportal.entity.Job;
import com.jobportal.exception.ResourceNotFoundException;
import com.jobportal.repository.JobRepository;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

/** TEAMMATE PART (public listings). Anyone can read open jobs and internships. */
@RestController
@RequestMapping("/api/jobs")
public class PublicJobController {
    private final JobRepository jobRepository;

    public PublicJobController(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    @GetMapping
    public List<Job> openJobs() {
        return jobRepository.findByApplicationDeadlineGreaterThanEqual(LocalDate.now());
    }

    @GetMapping("/{id}")
    public Job one(@PathVariable Long id) {
        return jobRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found with id " + id));
    }
}
