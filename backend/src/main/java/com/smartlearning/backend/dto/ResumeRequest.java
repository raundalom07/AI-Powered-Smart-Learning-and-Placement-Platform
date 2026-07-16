package com.smartlearning.backend.dto;

import lombok.Data;

@Data
public class ResumeRequest {

    private String fileName;

    private String fileType;

    private String filePath;

    private Long fileSize;
}