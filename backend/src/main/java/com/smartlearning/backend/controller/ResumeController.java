package com.smartlearning.backend.controller;

import com.smartlearning.backend.dto.ResumeRequest;
import com.smartlearning.backend.dto.ResumeResponse;
import com.smartlearning.backend.service.ResumeService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/student/resume")
@RequiredArgsConstructor
public class ResumeController {

    private final ResumeService resumeService;

    @PostMapping
    public ResumeResponse uploadResume(
            Authentication authentication,
            @RequestBody ResumeRequest request) {

        return resumeService.uploadResume(authentication.getName(), request);
    }

    @GetMapping
    public ResumeResponse getResume(
            Authentication authentication) {

        return resumeService.getResume(authentication.getName());
    }

    @PutMapping
    public ResumeResponse updateResume(
            Authentication authentication,
            @RequestBody ResumeRequest request) {

        return resumeService.updateResume(authentication.getName(), request);
    }

    @DeleteMapping
    public String deleteResume(
            Authentication authentication) {

        resumeService.deleteResume(authentication.getName());

        return "Resume deleted successfully.";
    }

    @PostMapping("/upload")
    public String uploadResumeFile(
            Authentication authentication,
            @RequestParam("file") MultipartFile file) {

        resumeService.uploadResumeFile(authentication.getName(), file);

        return "Resume uploaded successfully.";
    }
}