package com.smartlearning.backend.repository;

import com.smartlearning.backend.entity.Resume;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ResumeRepository extends JpaRepository<Resume, Long> {

    Optional<Resume> findByStudentProfileId(Long studentProfileId);

}