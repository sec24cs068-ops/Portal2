package com.jobportal.controller;

import com.jobportal.dto.JobRequestDTO;
import com.jobportal.entity.Job;
import com.jobportal.service.AdminJobService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin/jobs")
public class AdminJobController {
    private final AdminJobService jobService;

    public AdminJobController(AdminJobService jobService) {
        this.jobService = jobService;
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> create(@Valid @RequestBody JobRequestDTO dto) {
        Job job = jobService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                "id", job.getId(), "title", job.getTitle(), "companyName", job.getCompanyName(),
                "message", "Job created successfully"));
    }

    @GetMapping
    public List<Job> getAll() {
        return jobService.getAll();
    }

    @GetMapping("/{id}")
    public Job getById(@PathVariable Long id) {
        return jobService.getById(id);
    }

    @PutMapping("/{id}")
    public Map<String, Object> update(@PathVariable Long id, @Valid @RequestBody JobRequestDTO dto) {
        Job job = jobService.update(id, dto);
        return Map.of("id", job.getId(), "message", "Job updated successfully");
    }

    @DeleteMapping("/{id}")
    public Map<String, Object> delete(@PathVariable Long id) {
        jobService.delete(id);
        return Map.of("message", "Job deleted successfully");
    }
}
