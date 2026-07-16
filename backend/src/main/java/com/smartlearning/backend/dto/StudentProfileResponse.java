package com.smartlearning.backend.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class StudentProfileResponse {

    private Long id;

    private String college;

    private String branch;

    private Integer passingYear;

    private Double cgpa;

    private String skills;

    private String resumeUrl;

    private String studentName;

    private String email;
}