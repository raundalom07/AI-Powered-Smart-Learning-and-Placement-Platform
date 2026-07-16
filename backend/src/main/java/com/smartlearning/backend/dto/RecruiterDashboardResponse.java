package com.smartlearning.backend.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RecruiterDashboardResponse {

    private Long totalJobs;

    private Long totalApplications;

    private Long shortlistedCandidates;

    private Long selectedCandidates;

    private Long scheduledInterviews;

}