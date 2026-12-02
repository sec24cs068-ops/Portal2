package com.jobportal.service;

import com.jobportal.dto.ApplicationResponseDTO;
import com.jobportal.entity.Application;
import com.jobportal.entity.ApplicationStatus;
import com.jobportal.entity.Job;
import com.jobportal.entity.User;
import com.jobportal.exception.ResourceNotFoundException;
import com.jobportal.repository.ApplicationRepository;
import com.jobportal.repository.JobRepository;
import com.jobportal.repository.UserRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

/** TEAMMATE PART (student side). Needed so admins have applications to manage. */
@Service
public class StudentApplicationService {
    private final ApplicationRepository applicationRepository;
    private final JobRepository jobRepository;
    private final UserRepository userRepository;
    private final String uploadDir;

    public StudentApplicationService(ApplicationRepository applicationRepository, JobRepository jobRepository,
                                     UserRepository userRepository, @Value("${app.upload-dir}") String uploadDir) {
        this.applicationRepository = applicationRepository;
        this.jobRepository = jobRepository;
        this.userRepository = userRepository;
        this.uploadDir = uploadDir;
    }

    public ApplicationResponseDTO apply(String email, Long jobId, String phone, String college,
                                        String skills, MultipartFile resume) throws IOException {
        User student = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found with id " + jobId));

        if (!phone.matches("[0-9]{10}")) throw new IllegalArgumentException("Enter a valid 10-digit phone number");
        if (resume.isEmpty() || resume.getOriginalFilename() == null
                || !resume.getOriginalFilename().toLowerCase().endsWith(".pdf")) {
            throw new IllegalArgumentException("Please upload a PDF resume");
        }
        if (job.getApplicationDeadline().isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("The application deadline has passed");
        }
        if (applicationRepository.existsByStudentAndJob(student, job)) {
            throw new IllegalArgumentException("You have already applied for this opportunity");
        }

        Path dir = Paths.get(uploadDir);
        Files.createDirectories(dir);
        Path file = dir.resolve(UUID.randomUUID() + ".pdf");
        Files.copy(resume.getInputStream(), file);

        Application app = new Application();
        app.setStudent(student);
        app.setJob(job);
        app.setPhone(phone);
        app.setCollege(college);
        app.setSkills(skills);
        app.setResumeFileName(resume.getOriginalFilename());
        app.setResumePath(file.toString());
        app.setAppliedDate(LocalDate.now());
        app.setStatus(ApplicationStatus.APPLIED);
        return ApplicationResponseDTO.from(applicationRepository.save(app));
    }

    public List<ApplicationResponseDTO> myApplications(String email) {
        User student = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        return applicationRepository.findByStudent(student).stream().map(ApplicationResponseDTO::from).toList();
    }
}
