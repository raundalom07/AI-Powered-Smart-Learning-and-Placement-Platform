package com.smartlearning.backend.service;

import com.smartlearning.backend.dto.JobPostingRequest;
import com.smartlearning.backend.dto.JobPostingResponse;
import org.springframework.data.domain.Page;
import java.util.List;

public interface JobPostingService {

    JobPostingResponse createJob(String email, JobPostingRequest request);

    Page<JobPostingResponse> getAllJobPostings(int page, int size, String sortBy, String sortDir);

    List<JobPostingResponse> getRecruiterJobs(String email);

    JobPostingResponse updateJob(Long jobId, String email, JobPostingRequest request);

    void deleteJob(Long jobId, String email);

    List<JobPostingResponse> getAllJobs();
}