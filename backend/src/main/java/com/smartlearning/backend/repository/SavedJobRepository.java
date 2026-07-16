package com.smartlearning.backend.repository;

import com.smartlearning.backend.entity.JobPosting;
import com.smartlearning.backend.entity.SavedJob;
import com.smartlearning.backend.entity.StudentProfile;
import org.springframework.data.jpa.repository.JpaRepository;


import java.util.List;
import java.util.Optional;

public interface SavedJobRepository extends JpaRepository<SavedJob, Long> {

    List<SavedJob> findByStudent(StudentProfile student);

    Optional<SavedJob> findByStudentAndJob(StudentProfile student, JobPosting job);

    void deleteByStudentAndJob(StudentProfile student, JobPosting job);

    long countByStudent(StudentProfile student);
}