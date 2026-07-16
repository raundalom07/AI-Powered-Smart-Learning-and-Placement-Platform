package com.smartlearning.backend.service.impl;

import com.smartlearning.backend.dto.RecruiterDashboardResponse;
import com.smartlearning.backend.entity.RecruiterProfile;
import com.smartlearning.backend.repository.InterviewScheduleRepository;
import com.smartlearning.backend.repository.JobApplicationRepository;
import com.smartlearning.backend.repository.JobPostingRepository;
import com.smartlearning.backend.repository.RecruiterProfileRepository;
import com.smartlearning.backend.service.RecruiterDashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RecruiterDashboardServiceImpl
        implements RecruiterDashboardService {

    private final RecruiterProfileRepository recruiterProfileRepository;
    private final JobPostingRepository jobPostingRepository;
    private final JobApplicationRepository jobApplicationRepository;
    private final InterviewScheduleRepository interviewScheduleRepository;

    @Override
    public RecruiterDashboardResponse getDashboard(String email) {

        RecruiterProfile recruiter = recruiterProfileRepository
                .findByUserEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("Recruiter not found"));

        Long recruiterId = recruiter.getId();

        return RecruiterDashboardResponse.builder()
                .totalJobs(
                        jobPostingRepository.countByRecruiterProfileId(recruiterId))
                .totalApplications(
                        jobApplicationRepository.countByJobRecruiterProfileId(recruiterId))
                .shortlistedCandidates(
                        jobApplicationRepository
                                .countByJobRecruiterProfileIdAndStatus(
                                        recruiterId,
                                        "SHORTLISTED"))
                .selectedCandidates(
                        jobApplicationRepository
                                .countByJobRecruiterProfileIdAndStatus(
                                        recruiterId,
                                        "SELECTED"))
                .scheduledInterviews(
                        interviewScheduleRepository
                                .countByApplicationJobRecruiterProfileId(
                                        recruiterId))
                .build();
    }
}