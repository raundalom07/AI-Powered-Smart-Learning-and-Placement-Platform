package com.smartlearning.backend.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
@Builder
public class InterviewScheduleResponse {

    private Long id;

    private Long applicationId;

    private String studentName;

    private String companyName;

    private String jobTitle;

    private LocalDate interviewDate;

    private LocalTime interviewTime;

    private String mode;

    private String meetingLink;

    private String remarks;

    private String status;
}