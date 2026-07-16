package com.smartlearning.backend.repository;

import com.smartlearning.backend.entity.AdminLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdminLogRepository extends JpaRepository<AdminLog, Long> {

}