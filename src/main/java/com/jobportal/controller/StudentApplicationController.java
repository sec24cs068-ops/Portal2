package com.jobportal.controller;

import com.jobportal.dto.ApplicationResponseDTO;
import com.jobportal.service.StudentApplicationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

/** TEAMMATE PART (student applications). Students apply and track status here. */
@RestController
@RequestMapping("/api/student/applications")
public class StudentApplicationController {
    private final StudentApplicationService service;

    public StudentApplicationController(StudentApplicationService service) {
        this.service = service;
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ApplicationResponseDTO> apply(@RequestParam Long jobId,
                                                        @RequestParam String phone,
                                                        @RequestParam String college,
                                                        @RequestParam String skills,
                                                        @RequestParam("resume") MultipartFile resume,
                                                        Authentication auth) throws IOException {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.apply(auth.getName(), jobId, phone, college, skills, resume));
    }

    @GetMapping
    public List<ApplicationResponseDTO> mine(Authentication auth) {
        return service.myApplications(auth.getName());
    }
}
