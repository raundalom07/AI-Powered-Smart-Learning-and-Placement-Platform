package com.smartlearning.backend.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.smartlearning.backend.dto.JobApplicationRequest;
import com.smartlearning.backend.dto.JobApplicationResponse;
import com.smartlearning.backend.entity.JobApplication;
import com.smartlearning.backend.entity.JobPosting;
import com.smartlearning.backend.entity.StudentProfile;
import com.smartlearning.backend.repository.InterviewScheduleRepository;
import com.smartlearning.backend.repository.JobApplicationRepository;
import com.smartlearning.backend.repository.JobPostingRepository;
import com.smartlearning.backend.repository.StudentProfileRepository;
import com.smartlearning.backend.service.JobApplicationService;
import com.smartlearning.backend.repository.InterviewScheduleRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class JobApplicationServiceImpl implements JobApplicationService {

    private final JobApplicationRepository jobApplicationRepository;
    private final StudentProfileRepository studentProfileRepository;
    private final JobPostingRepository jobPostingRepository;
    private final InterviewScheduleRepository interviewScheduleRepository;


    @Override
    public JobApplicationResponse createJobApplication(String email,
                                                    JobApplicationRequest request) {

        StudentProfile student = studentProfileRepository.findByUserEmail(email)
                .orElseThrow(() -> new RuntimeException("Student profile not found"));

        JobPosting job = jobPostingRepository.findById(request.getJobId())
                .orElseThrow(() -> new RuntimeException("Job not found"));

        if (jobApplicationRepository
                .findByStudentIdAndJobId(student.getId(), job.getId())
                .isPresent()) {

            throw new RuntimeException("You have already applied for this job.");
        }

        JobApplication application = JobApplication.builder()
                .student(student)
                .job(job)
                .coverLetter(request.getCoverLetter())
                .status("APPLIED")
                .build();

        JobApplication saved = jobApplicationRepository.save(application);

        return mapToResponse(saved);
    }

    @Override
        public Page<JobApplicationResponse> getAllJobApplications(
                int page,
                int size,
                String sortBy,
                String sortDir) {

        Sort sort = sortDir.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        return jobApplicationRepository
                .findAll(pageable)
                .map(this::mapToResponse);
        }

    @Override
    public JobApplicationResponse getJobApplicationById(Long id) {

        JobApplication application = jobApplicationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Job Application not found"));

        return mapToResponse(application);
    }

    @Override
    public JobApplicationResponse updateJobApplication(Long id,
                                                    JobApplicationRequest request) {

        JobApplication application = jobApplicationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Job Application not found"));

        application.setCoverLetter(request.getCoverLetter());

        JobApplication updated = jobApplicationRepository.save(application);

        return mapToResponse(updated);
    }

    @Override
    public void deleteJobApplication(Long id) {

        JobApplication application = jobApplicationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Job Application not found."));

        if (interviewScheduleRepository.existsByApplicationId(id)) {
                throw new ResponseStatusException(
                        HttpStatus.CONFLICT,
                        "Cannot delete application because an interview has already been scheduled."
                );
        }

        jobApplicationRepository.delete(application);
    }

    private JobApplicationResponse mapToResponse(JobApplication application) {

        return JobApplicationResponse.builder()
                .id(application.getId())
                .studentName(
                        application.getStudent().getUser().getFirstName()
                                + " "
                                + application.getStudent().getUser().getLastName())
                .studentEmail(application.getStudent().getUser().getEmail())
                .companyName(application.getJob().getCompanyName())
                .jobTitle(application.getJob().getJobTitle())
                .coverLetter(application.getCoverLetter())
                .status(application.getStatus())
                .aiResumeScore(
                        application.getAiResumeScore() == null
                                ? null
                                : application.getAiResumeScore().doubleValue())
                .applicationDate(application.getApplicationDate())
                .build();
    }
}