package com.smartlearning.backend.repository;

import com.smartlearning.backend.entity.JobPosting;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JobPostingRepository extends JpaRepository<JobPosting, Long> {

    List<JobPosting> findByRecruiterProfileId(Long recruiterProfileId);

    long countByRecruiterProfileId(Long recruiterProfileId);
}