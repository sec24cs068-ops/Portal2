package com.jobportal.controller;

import com.jobportal.dto.ApplicationResponseDTO;
import com.jobportal.dto.ApplicationStatusDTO;
import com.jobportal.service.AdminApplicationService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin/applications")
public class AdminApplicationController {
    private final AdminApplicationService applicationService;

    public AdminApplicationController(AdminApplicationService applicationService) {
        this.applicationService = applicationService;
    }

    @GetMapping
    public List<ApplicationResponseDTO> getAll() {
        return applicationService.getAll();
    }

    @GetMapping("/{id}")
    public ApplicationResponseDTO getById(@PathVariable Long id) {
        return applicationService.getById(id);
    }

    @PutMapping("/{id}/status")
    public Map<String, Object> updateStatus(@PathVariable Long id, @Valid @RequestBody ApplicationStatusDTO dto) {
        ApplicationResponseDTO updated = applicationService.updateStatus(id, dto.status());
        return Map.of("id", updated.id(), "status", updated.status(), "message", "Application status updated");
    }
}
