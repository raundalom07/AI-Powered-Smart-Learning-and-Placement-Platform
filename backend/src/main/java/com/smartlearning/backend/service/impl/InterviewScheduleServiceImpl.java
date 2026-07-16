package com.smartlearning.backend.service.impl;

import com.smartlearning.backend.dto.InterviewScheduleRequest;
import com.smartlearning.backend.dto.InterviewScheduleResponse;
import com.smartlearning.backend.entity.InterviewSchedule;
import com.smartlearning.backend.entity.JobApplication;
import com.smartlearning.backend.repository.InterviewScheduleRepository;
import com.smartlearning.backend.repository.JobApplicationRepository;
import com.smartlearning.backend.service.InterviewScheduleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class InterviewScheduleServiceImpl implements InterviewScheduleService {

    private final InterviewScheduleRepository interviewScheduleRepository;
    private final JobApplicationRepository jobApplicationRepository;

    @Override
    public InterviewScheduleResponse scheduleInterview(InterviewScheduleRequest request) {
        JobApplication jobApplication = jobApplicationRepository.findById(request.getApplicationId())
                .orElseThrow(() -> new RuntimeException("Job Application not found"));

        InterviewSchedule interviewSchedule = InterviewSchedule.builder()
                .application(jobApplication)
                .interviewDate(request.getInterviewDate())
                .interviewTime(request.getInterviewTime())
                .mode(request.getMode())
                .meetingLink(request.getMeetingLink())
                .remarks(request.getRemarks())
                .status("SCHEDULED")
                .build();

        InterviewSchedule savedInterview = interviewScheduleRepository.save(interviewSchedule);
        return mapToResponse(savedInterview);
    }

    @Override
    public List<InterviewScheduleResponse> getAllInterviews() {
        return interviewScheduleRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public Page<InterviewScheduleResponse> getAllInterviews(int page, int size, String sortBy) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by(sortBy).ascending()
        );

        return interviewScheduleRepository
                .findAll(pageable)
                .map(this::mapToResponse);
    }

    @Override
    public InterviewScheduleResponse getInterviewById(Long id) {
        InterviewSchedule interviewSchedule = interviewScheduleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Interview not found"));
        return mapToResponse(interviewSchedule);
    }

    @Override
    public InterviewScheduleResponse updateInterview(Long id, InterviewScheduleRequest request) {
        InterviewSchedule interviewSchedule = interviewScheduleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Interview not found"));

        JobApplication jobApplication = jobApplicationRepository.findById(request.getApplicationId())
                .orElseThrow(() -> new RuntimeException("Job Application not found"));

        interviewSchedule.setApplication(jobApplication);
        interviewSchedule.setInterviewDate(request.getInterviewDate());
        interviewSchedule.setInterviewTime(request.getInterviewTime());
        interviewSchedule.setMode(request.getMode());
        interviewSchedule.setMeetingLink(request.getMeetingLink());
        interviewSchedule.setRemarks(request.getRemarks());

        InterviewSchedule updatedInterview = interviewScheduleRepository.save(interviewSchedule);
        return mapToResponse(updatedInterview);
    }

    @Override
    public void deleteInterview(Long id) {
        interviewScheduleRepository.deleteById(id);
    }

    private InterviewScheduleResponse mapToResponse(InterviewSchedule interview) {
        return InterviewScheduleResponse.builder()
                .id(interview.getId())
                .applicationId(interview.getApplication().getId())
                .studentName(interview.getApplication().getStudent().getUser().getFirstName() + " " + interview.getApplication().getStudent().getUser().getLastName())
                .companyName(interview.getApplication().getJob().getCompanyName())
                .jobTitle(interview.getApplication().getJob().getJobTitle())
                .interviewDate(interview.getInterviewDate())
                .interviewTime(interview.getInterviewTime())
                .mode(interview.getMode())
                .meetingLink(interview.getMeetingLink())
                .remarks(interview.getRemarks())
                .status(interview.getStatus())
                .build();
    }
}