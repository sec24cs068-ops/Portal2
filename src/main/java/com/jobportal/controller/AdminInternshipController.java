package com.jobportal.controller;

import com.jobportal.dto.InternshipRequestDTO;
import com.jobportal.entity.Job;
import com.jobportal.service.AdminInternshipService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin/internships")
public class AdminInternshipController {
    private final AdminInternshipService internshipService;

    public AdminInternshipController(AdminInternshipService internshipService) {
        this.internshipService = internshipService;
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> create(@Valid @RequestBody InternshipRequestDTO dto) {
        Job job = internshipService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                "id", job.getId(), "message", "Internship created successfully"));
    }

    @GetMapping
    public List<Job> getAll() {
        return internshipService.getAll();
    }

    @GetMapping("/{id}")
    public Job getById(@PathVariable Long id) {
        return internshipService.getById(id);
    }

    @PutMapping("/{id}")
    public Map<String, Object> update(@PathVariable Long id, @Valid @RequestBody InternshipRequestDTO dto) {
        Job job = internshipService.update(id, dto);
        return Map.of("id", job.getId(), "message", "Internship updated successfully");
    }

    @DeleteMapping("/{id}")
    public Map<String, Object> delete(@PathVariable Long id) {
        internshipService.delete(id);
        return Map.of("message", "Internship deleted successfully");
    }
}
