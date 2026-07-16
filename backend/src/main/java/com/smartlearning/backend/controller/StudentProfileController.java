package com.smartlearning.backend.controller;

import com.smartlearning.backend.dto.StudentProfileRequest;
import com.smartlearning.backend.dto.StudentProfileResponse;
import com.smartlearning.backend.service.StudentProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/student/profile")
@RequiredArgsConstructor
public class StudentProfileController {

    private final StudentProfileService studentProfileService;

    @PostMapping
    public StudentProfileResponse createProfile(
            Authentication authentication,
            @RequestBody StudentProfileRequest request) {

        String email = authentication.getName();
        return studentProfileService.createProfile(email, request);
    }

    @GetMapping
    public StudentProfileResponse getProfile(
            Authentication authentication) {

        String email = authentication.getName();
        return studentProfileService.getProfile(email);
    }

    @PutMapping
    public StudentProfileResponse updateProfile(
            Authentication authentication,
            @RequestBody StudentProfileRequest request) {

        String email = authentication.getName();
        return studentProfileService.updateProfile(email, request);
    }
}