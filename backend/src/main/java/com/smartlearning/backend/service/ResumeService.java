package com.smartlearning.backend.service;

import org.springframework.web.multipart.MultipartFile;
import com.smartlearning.backend.dto.ResumeRequest;
import com.smartlearning.backend.dto.ResumeResponse;

public interface ResumeService {

    ResumeResponse uploadResume(String email, ResumeRequest request);

    ResumeResponse getResume(String email);

    ResumeResponse updateResume(String email, ResumeRequest request);

    void deleteResume(String email);

    void uploadResumeFile(String email, MultipartFile file);
}