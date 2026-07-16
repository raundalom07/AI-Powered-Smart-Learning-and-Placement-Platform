package com.smartlearning.backend.controller;

import com.smartlearning.backend.dto.RecruiterDashboardResponse;
import com.smartlearning.backend.service.RecruiterDashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/recruiter/dashboard")
@RequiredArgsConstructor
public class RecruiterDashboardController {

    private final RecruiterDashboardService recruiterDashboardService;

    @GetMapping
    public RecruiterDashboardResponse getDashboard(
            Authentication authentication) {

        String email = authentication.getName();

        return recruiterDashboardService.getDashboard(email);
    }
}