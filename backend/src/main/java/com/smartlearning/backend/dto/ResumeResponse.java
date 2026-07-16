package com.smartlearning.backend.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ResumeResponse {

    private Long id;

    private String fileName;

    private String fileType;

    private String filePath;

    private Long fileSize;

    private String studentName;

    private String email;
}