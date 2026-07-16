package com.smartlearning.backend.repository;

import com.smartlearning.backend.entity.InterviewSchedule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface InterviewScheduleRepository
        extends JpaRepository<InterviewSchedule, Long> {

    long countByApplicationJobRecruiterProfileId(
            Long recruiterProfileId);

      long countByApplicationStudentId(Long studentId); 

      boolean existsByApplicationId(Long applicationId);

      Page<InterviewSchedule> findAll(Pageable pageable);
}