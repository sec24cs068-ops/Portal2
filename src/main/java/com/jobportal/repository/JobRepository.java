package com.jobportal.repository;

import com.jobportal.entity.Job;
import com.jobportal.entity.JobType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface JobRepository extends JpaRepository<Job, Long> {
    long countByJobType(JobType type);
    long countByJobTypeNot(JobType type);
    List<Job> findByJobType(JobType type);
    List<Job> findByJobTypeNot(JobType type);
    List<Job> findByApplicationDeadlineGreaterThanEqual(LocalDate date);
}
