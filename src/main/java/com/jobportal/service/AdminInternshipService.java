package com.jobportal.service;

import com.jobportal.dto.InternshipRequestDTO;
import com.jobportal.entity.Job;
import com.jobportal.entity.JobType;
import com.jobportal.exception.ResourceNotFoundException;
import com.jobportal.repository.ApplicationRepository;
import com.jobportal.repository.JobRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/** Internships are saved in the same jobs table with jobType = INTERNSHIP. */
@Service
public class AdminInternshipService {
    private final JobRepository jobRepository;
    private final ApplicationRepository applicationRepository;

    public AdminInternshipService(JobRepository jobRepository, ApplicationRepository applicationRepository) {
        this.jobRepository = jobRepository;
        this.applicationRepository = applicationRepository;
    }

    public Job create(InternshipRequestDTO dto) {
        Job job = new Job();
        copy(dto, job);
        return jobRepository.save(job);
    }

    public List<Job> getAll() {
        return jobRepository.findByJobType(JobType.INTERNSHIP);
    }

    public Job getById(Long id) {
        Job job = jobRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Internship not found with id " + id));
        if (job.getJobType() != JobType.INTERNSHIP) {
            throw new ResourceNotFoundException("Internship not found with id " + id);
        }
        return job;
    }

    public Job update(Long id, InternshipRequestDTO dto) {
        Job job = getById(id);
        copy(dto, job);
        return jobRepository.save(job);
    }

    public void delete(Long id) {
        Job job = getById(id);
        if (applicationRepository.existsByJob(job)) {
            throw new IllegalArgumentException("Cannot delete this internship because students have already applied to it");
        }
        jobRepository.delete(job);
    }

    private void copy(InternshipRequestDTO dto, Job job) {
        job.setTitle(dto.title().trim());
        job.setCompanyName(dto.companyName().trim());
        job.setDescription(dto.description().trim());
        job.setLocation(dto.location().trim());
        job.setJobType(JobType.INTERNSHIP);
        job.setDuration(dto.duration().trim());
        job.setStipend(dto.stipend());
        job.setEligibility(dto.eligibility().trim());
        job.setRequiredSkills(dto.requiredSkills().trim());
        job.setApplicationDeadline(dto.applicationDeadline());
        job.setWorkMode(dto.workMode());
        job.setCategory(dto.category());
    }
}
