package com.smartlearning.backend.controller;

import com.smartlearning.backend.dto.InterviewScheduleRequest;
import com.smartlearning.backend.dto.InterviewScheduleResponse;
import com.smartlearning.backend.service.InterviewScheduleService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/interviews")
@RequiredArgsConstructor
public class InterviewScheduleController {

    private final InterviewScheduleService interviewScheduleService;

    @PostMapping
    public InterviewScheduleResponse createInterview(
            @RequestBody InterviewScheduleRequest interviewScheduleRequest) {

        return interviewScheduleService.scheduleInterview(interviewScheduleRequest);
    }

    
    @GetMapping
    public ResponseEntity<Page<InterviewScheduleResponse>> getAllInterviews(

            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "interviewDate") String sortBy) {

        return ResponseEntity.ok(
                interviewScheduleService.getAllInterviews(page, size, sortBy)
        );
    }

    @GetMapping("/{id}")
    public InterviewScheduleResponse getInterviewById(
            @PathVariable Long id) {

        return interviewScheduleService.getInterviewById(id);
    }

    @PutMapping("/{id}")
    public InterviewScheduleResponse updateInterview(
            @PathVariable Long id,
            @RequestBody InterviewScheduleRequest interviewScheduleRequest) {

        return interviewScheduleService.updateInterview(id, interviewScheduleRequest);
    }

    @DeleteMapping("/{id}")
    public String deleteInterview(
            @PathVariable Long id) {

        interviewScheduleService.deleteInterview(id);

        return "Interview deleted successfully.";
    }
}