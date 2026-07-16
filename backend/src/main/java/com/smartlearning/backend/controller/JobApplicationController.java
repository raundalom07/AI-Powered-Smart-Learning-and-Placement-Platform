package com.smartlearning.backend.controller;

import com.smartlearning.backend.dto.JobApplicationRequest;
import com.smartlearning.backend.dto.JobApplicationResponse;
import com.smartlearning.backend.service.JobApplicationService;
import org.springframework.security.core.Authentication;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import org.springframework.data.domain.Page;

@RestController
@RequestMapping("/api/job-applications")
@RequiredArgsConstructor
public class JobApplicationController {

    private final JobApplicationService jobApplicationService;

    @PostMapping
    public JobApplicationResponse createJobApplication(
            Authentication authentication,
            @RequestBody JobApplicationRequest request) {

        return jobApplicationService.createJobApplication(
                authentication.getName(),
                request);
    }

    @GetMapping
    public Page<JobApplicationResponse> getAllJobApplications(

            @RequestParam(defaultValue = "0") int page,

            @RequestParam(defaultValue = "10") int size,

            @RequestParam(defaultValue = "id") String sortBy,

            @RequestParam(defaultValue = "asc") String sortDir) {

        return jobApplicationService.getAllJobApplications(
                page,
                size,
                sortBy,
                sortDir);
    }

    @GetMapping("/{id}")
    public JobApplicationResponse getJobApplicationById(
            @PathVariable Long id) {

        return jobApplicationService.getJobApplicationById(id);
    }

    @PutMapping("/{id}")
    public JobApplicationResponse updateJobApplication(
            @PathVariable Long id,
            @RequestBody JobApplicationRequest request) {

        return jobApplicationService.updateJobApplication(id, request);
    }

    @DeleteMapping("/{id}")
    public String deleteJobApplication(
            @PathVariable Long id) {

        jobApplicationService.deleteJobApplication(id);
        return "Job Application deleted successfully.";
    }
}