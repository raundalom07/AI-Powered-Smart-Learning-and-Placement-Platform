package com.smartlearning.backend.controller;

import com.smartlearning.backend.dto.SavedJobResponse;
import com.smartlearning.backend.service.SavedJobService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/student/saved-jobs")
@RequiredArgsConstructor
public class SavedJobController {

    private final SavedJobService savedJobService;

    @PostMapping("/{jobId}")
    public SavedJobResponse saveJob(
            Authentication authentication,
            @PathVariable Long jobId) {

        return savedJobService.saveJob(authentication.getName(), jobId);
    }

    @GetMapping
    public List<SavedJobResponse> getSavedJobs(
            Authentication authentication) {

        return savedJobService.getSavedJobs(authentication.getName());
    }

    @GetMapping("/count")
    public long getSavedJobsCount(
            Authentication authentication) {

        return savedJobService.getSavedJobsCount(authentication.getName());
    }

    @DeleteMapping("/{jobId}")
    public String removeSavedJob(
            Authentication authentication,
            @PathVariable Long jobId) {

        savedJobService.removeSavedJob(authentication.getName(), jobId);
        return "Saved job removed successfully.";
    }
}