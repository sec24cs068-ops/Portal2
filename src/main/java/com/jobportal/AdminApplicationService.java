package com.jobportal.service;

import com.jobportal.dto.ApplicationResponseDTO;
import com.jobportal.entity.Application;
import com.jobportal.entity.ApplicationStatus;
import com.jobportal.exception.ResourceNotFoundException;
import com.jobportal.repository.ApplicationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminApplicationService {
    private final ApplicationRepository applicationRepository;

    public AdminApplicationService(ApplicationRepository applicationRepository) {
        this.applicationRepository = applicationRepository;
    }

    public List<ApplicationResponseDTO> getAll() {
        return applicationRepository.findAll().stream().map(ApplicationResponseDTO::from).toList();
    }

    public ApplicationResponseDTO getById(Long id) {
        return ApplicationResponseDTO.from(find(id));
    }

    public ApplicationResponseDTO updateStatus(Long id, ApplicationStatus status) {
        Application app = find(id);
        app.setStatus(status);
        return ApplicationResponseDTO.from(applicationRepository.save(app));
    }

    private Application find(Long id) {
        return applicationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Application not found with id " + id));
    }
}
