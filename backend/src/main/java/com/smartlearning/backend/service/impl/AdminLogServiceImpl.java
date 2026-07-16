package com.smartlearning.backend.service.impl;

import com.smartlearning.backend.entity.AdminLog;
import com.smartlearning.backend.repository.AdminLogRepository;
import com.smartlearning.backend.service.AdminLogService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AdminLogServiceImpl implements AdminLogService {

    private final AdminLogRepository adminLogRepository;

    @Override
    public AdminLog saveAdminLog(AdminLog adminLog) {
        return adminLogRepository.save(adminLog);
    }

    @Override
    public List<AdminLog> getAllAdminLogs() {
        return adminLogRepository.findAll();
    }

    @Override
    public Optional<AdminLog> getAdminLogById(Long id) {
        return adminLogRepository.findById(id);
    }

    @Override
    public AdminLog updateAdminLog(Long id, AdminLog adminLog) {
        adminLog.setId(id);
        return adminLogRepository.save(adminLog);
    }

    @Override
    public void deleteAdminLog(Long id) {
        adminLogRepository.deleteById(id);
    }
}