package com.smartlearning.backend.service.impl;

import com.smartlearning.backend.dto.JobPostingRequest;
import com.smartlearning.backend.dto.JobPostingResponse;
import com.smartlearning.backend.entity.JobPosting;
import com.smartlearning.backend.entity.RecruiterProfile;
import com.smartlearning.backend.repository.JobPostingRepository;
import com.smartlearning.backend.repository.RecruiterProfileRepository;
import com.smartlearning.backend.service.JobPostingService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class JobPostingServiceImpl implements JobPostingService {

    private final JobPostingRepository jobPostingRepository;
    private final RecruiterProfileRepository recruiterProfileRepository;

    @Override
    public JobPostingResponse createJob(String email, JobPostingRequest request) {

        RecruiterProfile recruiter = recruiterProfileRepository
                .findByUserEmail(email)
                .orElseThrow(() -> new RuntimeException("Recruiter profile not found"));

        JobPosting job = JobPosting.builder()
                .companyName(request.getCompanyName())
                .jobTitle(request.getJobTitle())
                .description(request.getDescription())
                .location(request.getLocation())
                .salary(request.getSalary())
                .jobType(request.getJobType())
                .applicationDeadline(request.getApplicationDeadline())
                .recruiterProfile(recruiter)
                .build();

        JobPosting saved = jobPostingRepository.save(job);

        return mapToResponse(saved);
    }

    @Override
    public Page<JobPostingResponse> getAllJobPostings(
                int page,
                int size,
                String sortBy,
                String sortDir) {

        Sort sort = sortDir.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        return jobPostingRepository.findAll(pageable)
                .map(this::mapToResponse);
        }

        @Override
        public List<JobPostingResponse> getRecruiterJobs(String email) {

                RecruiterProfile recruiter = recruiterProfileRepository
                        .findByUserEmail(email)
                        .orElseThrow(() -> new RuntimeException("Recruiter profile not found"));

                return jobPostingRepository.findByRecruiterProfileId(recruiter.getId())
                        .stream()
                        .map(this::mapToResponse)
                        .collect(Collectors.toList());
        }

    @Override
    public JobPostingResponse updateJob(Long jobId, String email, JobPostingRequest request) {

        RecruiterProfile recruiter = recruiterProfileRepository
                .findByUserEmail(email)
                .orElseThrow(() -> new RuntimeException("Recruiter profile not found"));

        JobPosting job = jobPostingRepository.findById(jobId)
                .orElseThrow(() -> new RuntimeException("Job not found"));

        if (!job.getRecruiterProfile().getId().equals(recruiter.getId())) {
            throw new RuntimeException("Unauthorized");
        }

        job.setCompanyName(request.getCompanyName());
        job.setJobTitle(request.getJobTitle());
        job.setDescription(request.getDescription());
        job.setLocation(request.getLocation());
        job.setSalary(request.getSalary());
        job.setJobType(request.getJobType());
        job.setApplicationDeadline(request.getApplicationDeadline());

        return mapToResponse(jobPostingRepository.save(job));
    }

    @Override
    public void deleteJob(Long jobId, String email) {

        RecruiterProfile recruiter = recruiterProfileRepository
                .findByUserEmail(email)
                .orElseThrow(() -> new RuntimeException("Recruiter profile not found"));

        JobPosting job = jobPostingRepository.findById(jobId)
                .orElseThrow(() -> new RuntimeException("Job not found"));

        if (!job.getRecruiterProfile().getId().equals(recruiter.getId())) {
            throw new RuntimeException("Unauthorized");
        }

        jobPostingRepository.delete(job);
    }

    @Override
    public List<JobPostingResponse> getAllJobs() {

        return jobPostingRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    private JobPostingResponse mapToResponse(JobPosting job) {

        return JobPostingResponse.builder()
                .id(job.getId())
                .companyName(job.getCompanyName())
                .jobTitle(job.getJobTitle())
                .description(job.getDescription())
                .location(job.getLocation())
                .salary(job.getSalary())
                .jobType(job.getJobType())
                .applicationDeadline(job.getApplicationDeadline())
                .recruiterName(
                        job.getRecruiterProfile().getUser().getFirstName() + " " +
                        job.getRecruiterProfile().getUser().getLastName())
                .recruiterEmail(
                        job.getRecruiterProfile().getUser().getEmail())
                .build();
    }
}