package com.jobportal.service;

import com.jobportal.dto.JobRequestDTO;
import com.jobportal.entity.Job;
import com.jobportal.entity.JobType;
import com.jobportal.exception.ResourceNotFoundException;
import com.jobportal.repository.ApplicationRepository;
import com.jobportal.repository.JobRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminJobService {
    private final JobRepository jobRepository;
    private final ApplicationRepository applicationRepository;

    public AdminJobService(JobRepository jobRepository, ApplicationRepository applicationRepository) {
        this.jobRepository = jobRepository;
        this.applicationRepository = applicationRepository;
    }

    public Job create(JobRequestDTO dto) {
        Job job = new Job();
        copy(dto, job);
        return jobRepository.save(job);
    }

    public List<Job> getAll() {
        return jobRepository.findByJobTypeNot(JobType.INTERNSHIP);
    }

    public Job getById(Long id) {
        Job job = jobRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found with id " + id));
        if (job.getJobType() == JobType.INTERNSHIP) {
            throw new ResourceNotFoundException("Job not found with id " + id + " (it is an internship)");
        }
        return job;
    }

    public Job update(Long id, JobRequestDTO dto) {
        Job job = getById(id);
        copy(dto, job);
        return jobRepository.save(job);
    }

    public void delete(Long id) {
        Job job = getById(id);
        if (applicationRepository.existsByJob(job)) {
            throw new IllegalArgumentException("Cannot delete this job because students have already applied to it");
        }
        jobRepository.delete(job);
    }

    private void copy(JobRequestDTO dto, Job job) {
        if (dto.jobType() == JobType.INTERNSHIP) {
            throw new IllegalArgumentException("Use /api/admin/internships to manage internships");
        }
        job.setTitle(dto.title().trim());
        job.setCompanyName(dto.companyName().trim());
        job.setDescription(dto.description().trim());
        job.setLocation(dto.location().trim());
        job.setJobType(dto.jobType());
        job.setSalary(dto.salary());
        job.setEligibility(dto.eligibility().trim());
        job.setRequiredSkills(dto.requiredSkills().trim());
        job.setApplicationDeadline(dto.applicationDeadline());
        job.setWorkMode(dto.workMode());
        job.setCategory(dto.category());
    }
}
