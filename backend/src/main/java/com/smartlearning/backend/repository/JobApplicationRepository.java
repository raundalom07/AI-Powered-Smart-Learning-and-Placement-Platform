package com.smartlearning.backend.repository;

import com.smartlearning.backend.entity.JobApplication;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface JobApplicationRepository extends JpaRepository<JobApplication, Long> {

    List<JobApplication> findByStudentId(Long studentId);

    List<JobApplication> findByJobId(Long jobId);

    Optional<JobApplication> findByStudentIdAndJobId(Long studentId, Long jobId);

    long countByJobRecruiterProfileId(Long recruiterProfileId);

    long countByJobRecruiterProfileIdAndStatus(
            Long recruiterProfileId,
            String status);

    long countByStudentId(Long studentId);

    long countByStudentIdAndStatus(Long studentId, String status);
}