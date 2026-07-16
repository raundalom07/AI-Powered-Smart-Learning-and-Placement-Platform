package com.smartlearning.backend.repository;

import com.smartlearning.backend.entity.StudentProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import com.smartlearning.backend.entity.User;
import java.util.Optional;

public interface StudentProfileRepository extends JpaRepository<StudentProfile, Long> {

    Optional<StudentProfile> findByUserEmail(String email);
    Optional<StudentProfile> findByUser(User user);

}