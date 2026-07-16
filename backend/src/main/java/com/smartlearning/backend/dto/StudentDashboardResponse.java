package com.smartlearning.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudentDashboardResponse {

    private long appliedJobs;
    private long shortlistedJobs;
    private long selectedJobs;
    private long upcomingInterviews;
    private boolean resumeUploaded;
    private int profileCompletion;

}