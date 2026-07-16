package com.smartlearning.backend.controller;

import com.smartlearning.backend.dto.JobPostingResponse;
import com.smartlearning.backend.service.JobPostingService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import org.springframework.data.domain.Page;

@RestController
@RequestMapping("/api/student/jobs")
@RequiredArgsConstructor
public class StudentJobController {

    private final JobPostingService jobPostingService;

    @GetMapping
    public Page<JobPostingResponse> getAllJobs(

            @RequestParam(defaultValue = "0") int page,

            @RequestParam(defaultValue = "10") int size,

            @RequestParam(defaultValue = "jobTitle") String sortBy,

            @RequestParam(defaultValue = "asc") String sortDir) {

        return jobPostingService.getAllJobPostings(
                page,
                size,
                sortBy,
                sortDir);
    }
}