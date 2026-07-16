package com.smartlearning.backend.dto;

import lombok.Data;

@Data
public class StudentProfileRequest {

    private String college;

    private String branch;

    private Integer passingYear;

    private Double cgpa;

    private String skills;

    private String resumeUrl;
}