package com.smartlearning.backend.service;

import com.smartlearning.backend.dto.RecruiterDashboardResponse;

public interface RecruiterDashboardService {

    RecruiterDashboardResponse getDashboard(String email);

}