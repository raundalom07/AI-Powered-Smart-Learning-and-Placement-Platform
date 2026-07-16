package com.smartlearning.backend.dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JobApplicationResponse {

    private Long id;

    private String studentName;

    private String studentEmail;

    private String companyName;

    private String jobTitle;

    private String coverLetter;

    private String status;

    private Double aiResumeScore;

    private LocalDateTime applicationDate;

}