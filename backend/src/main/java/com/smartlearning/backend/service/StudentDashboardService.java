package com.smartlearning.backend.service;

import com.smartlearning.backend.dto.StudentDashboardResponse;

public interface StudentDashboardService {

    StudentDashboardResponse getDashboard(String email);

}