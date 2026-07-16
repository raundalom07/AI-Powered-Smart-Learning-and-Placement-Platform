package com.smartlearning.backend.controller;

import com.smartlearning.backend.dto.JobPostingRequest;
import com.smartlearning.backend.dto.JobPostingResponse;
import com.smartlearning.backend.service.JobPostingService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recruiter/jobs")
@RequiredArgsConstructor
public class RecruiterJobController {

    private final JobPostingService jobPostingService;

    @PostMapping
    public JobPostingResponse createJob(
            Authentication authentication,
            @RequestBody JobPostingRequest request) {

        return jobPostingService.createJob(
                authentication.getName(),
                request);
    }

    @GetMapping
    public List<JobPostingResponse> getRecruiterJobs(
            Authentication authentication) {

        return jobPostingService.getRecruiterJobs(
                authentication.getName());
    }

    @PutMapping("/{id}")
    public JobPostingResponse updateJob(
            @PathVariable Long id,
            Authentication authentication,
            @RequestBody JobPostingRequest request) {

        return jobPostingService.updateJob(
                id,
                authentication.getName(),
                request);
    }

    @DeleteMapping("/{id}")
    public String deleteJob(
            @PathVariable Long id,
            Authentication authentication) {

        jobPostingService.deleteJob(
                id,
                authentication.getName());

        return "Job deleted successfully.";
    }
}