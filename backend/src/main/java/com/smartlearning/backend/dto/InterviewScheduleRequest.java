package com.smartlearning.backend.dto;

import lombok.Data;
import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class InterviewScheduleRequest {

    private Long applicationId;

    private LocalDate interviewDate;

    private LocalTime interviewTime;

    private String mode;

    private String meetingLink;

    private String remarks;
}