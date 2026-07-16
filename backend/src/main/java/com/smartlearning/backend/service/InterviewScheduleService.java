package com.smartlearning.backend.service;

import com.smartlearning.backend.dto.InterviewScheduleRequest;
import com.smartlearning.backend.dto.InterviewScheduleResponse;
import org.springframework.data.domain.Page;
import java.util.List;

public interface InterviewScheduleService {

    InterviewScheduleResponse scheduleInterview(InterviewScheduleRequest request);

    List<InterviewScheduleResponse> getAllInterviews();

    Page<InterviewScheduleResponse> getAllInterviews(int page, int size, String sortBy);

    InterviewScheduleResponse getInterviewById(Long id);

    InterviewScheduleResponse updateInterview(Long id, InterviewScheduleRequest request);

    void deleteInterview(Long id);
}