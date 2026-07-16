package com.smartlearning.backend.controller;

import com.smartlearning.backend.dto.StudentDashboardResponse;
import com.smartlearning.backend.service.StudentDashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/student/dashboard")
@RequiredArgsConstructor
public class StudentDashboardController {

    private final StudentDashboardService studentDashboardService;

    @GetMapping
    public StudentDashboardResponse getDashboard(Authentication authentication) {

        String email = authentication.getName();

        return studentDashboardService.getDashboard(email);
    }
}