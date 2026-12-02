package com.jobportal.service;

import com.jobportal.dto.DashboardStatsDTO;
import com.jobportal.entity.ApplicationStatus;
import com.jobportal.entity.JobType;
import com.jobportal.entity.Role;
import com.jobportal.repository.ApplicationRepository;
import com.jobportal.repository.JobRepository;
import com.jobportal.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminService {
    private final UserRepository userRepository;
    private final JobRepository jobRepository;
    private final ApplicationRepository applicationRepository;

    public AdminService(UserRepository userRepository, JobRepository jobRepository,
                        ApplicationRepository applicationRepository) {
        this.userRepository = userRepository;
        this.jobRepository = jobRepository;
        this.applicationRepository = applicationRepository;
    }

    public DashboardStatsDTO getStats() {
        return new DashboardStatsDTO(
                userRepository.countByRole(Role.STUDENT),
                jobRepository.countByJobTypeNot(JobType.INTERNSHIP),
                jobRepository.countByJobType(JobType.INTERNSHIP),
                applicationRepository.count(),
                applicationRepository.countByStatusIn(List.of(ApplicationStatus.APPLIED, ApplicationStatus.UNDER_REVIEW)),
                applicationRepository.countByStatus(ApplicationStatus.SHORTLISTED),
                applicationRepository.countByStatus(ApplicationStatus.SELECTED),
                applicationRepository.countByStatus(ApplicationStatus.REJECTED));
    }
}
