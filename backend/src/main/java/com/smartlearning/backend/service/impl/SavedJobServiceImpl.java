package com.smartlearning.backend.service.impl;

import com.smartlearning.backend.dto.SavedJobResponse;
import com.smartlearning.backend.entity.JobPosting;
import com.smartlearning.backend.entity.SavedJob;
import com.smartlearning.backend.entity.StudentProfile;
import com.smartlearning.backend.repository.JobPostingRepository;
import com.smartlearning.backend.repository.SavedJobRepository;
import com.smartlearning.backend.repository.StudentProfileRepository;
import com.smartlearning.backend.service.SavedJobService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SavedJobServiceImpl implements SavedJobService {

    private final SavedJobRepository savedJobRepository;
    private final StudentProfileRepository studentProfileRepository;
    private final JobPostingRepository jobPostingRepository;

    @Override
    public SavedJobResponse saveJob(String email, Long jobId) {

        StudentProfile student = studentProfileRepository.findByUserEmail(email)
                .orElseThrow(() -> new RuntimeException("Student profile not found"));

        JobPosting job = jobPostingRepository.findById(jobId)
                .orElseThrow(() -> new RuntimeException("Job not found"));

        if (savedJobRepository.findByStudentAndJob(student, job).isPresent()) {
            throw new RuntimeException("Job already saved");
        }

        SavedJob savedJob = SavedJob.builder()
                .student(student)
                .job(job)
                .build();

        SavedJob saved = savedJobRepository.save(savedJob);

        return mapToResponse(saved);
    }

    @Override
    public List<SavedJobResponse> getSavedJobs(String email) {

        StudentProfile student = studentProfileRepository.findByUserEmail(email)
                .orElseThrow(() -> new RuntimeException("Student profile not found"));

        return savedJobRepository.findByStudent(student)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional
    public void removeSavedJob(String email, Long jobId) {

        StudentProfile student = studentProfileRepository.findByUserEmail(email)
                .orElseThrow(() -> new RuntimeException("Student profile not found"));

        JobPosting job = jobPostingRepository.findById(jobId)
                .orElseThrow(() -> new RuntimeException("Job not found"));

        savedJobRepository.deleteByStudentAndJob(student, job);
    }

    @Override
    public long getSavedJobsCount(String email) {

        StudentProfile student = studentProfileRepository.findByUserEmail(email)
                .orElseThrow(() -> new RuntimeException("Student profile not found"));

        return savedJobRepository.countByStudent(student);
    }

    private SavedJobResponse mapToResponse(SavedJob savedJob) {

        return SavedJobResponse.builder()
                .id(savedJob.getId())
                .jobId(savedJob.getJob().getId())
                .companyName(savedJob.getJob().getCompanyName())
                .jobTitle(savedJob.getJob().getJobTitle())
                .location(savedJob.getJob().getLocation())
                .build();
    }
}