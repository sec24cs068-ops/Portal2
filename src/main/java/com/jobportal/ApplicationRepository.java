package com.jobportal.repository;

import com.jobportal.entity.Application;
import com.jobportal.entity.ApplicationStatus;
import com.jobportal.entity.Job;
import com.jobportal.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.List;

public interface ApplicationRepository extends JpaRepository<Application, Long> {
    long countByStatus(ApplicationStatus status);
    long countByStatusIn(Collection<ApplicationStatus> statuses);
    List<Application> findByStudent(User student);
    boolean existsByStudentAndJob(User student, Job job);
    boolean existsByJob(Job job);
}
