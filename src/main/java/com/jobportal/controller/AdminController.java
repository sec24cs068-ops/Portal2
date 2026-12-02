package com.jobportal.controller;

import com.jobportal.dto.DashboardStatsDTO;
import com.jobportal.service.AdminService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin")
public class AdminController {
    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @GetMapping("/dashboard/stats")
    public DashboardStatsDTO stats() {
        return adminService.getStats();
    }
}
