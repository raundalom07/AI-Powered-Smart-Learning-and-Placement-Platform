package com.smartlearning.backend.service;

import com.smartlearning.backend.dto.JobApplicationRequest;
import com.smartlearning.backend.dto.JobApplicationResponse;
import org.springframework.data.domain.Page;
import java.util.List;

public interface JobApplicationService {

    JobApplicationResponse createJobApplication(
        String email,
        JobApplicationRequest request);

    Page<JobApplicationResponse> getAllJobApplications(
        int page,
        int size,
        String sortBy,
        String sortDir);

    JobApplicationResponse getJobApplicationById(Long id);

    JobApplicationResponse updateJobApplication(Long id, JobApplicationRequest request);

    void deleteJobApplication(Long id);
}