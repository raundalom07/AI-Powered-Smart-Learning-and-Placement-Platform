package com.smartlearning.backend.service;

import com.smartlearning.backend.entity.AdminLog;

import java.util.List;
import java.util.Optional;

public interface AdminLogService {

    AdminLog saveAdminLog(AdminLog adminLog);

    List<AdminLog> getAllAdminLogs();

    Optional<AdminLog> getAdminLogById(Long id);

    AdminLog updateAdminLog(Long id, AdminLog adminLog);

    void deleteAdminLog(Long id);
}