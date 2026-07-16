package com.smartlearning.backend.service.impl;

import com.smartlearning.backend.dto.StudentDashboardResponse;
import com.smartlearning.backend.entity.StudentProfile;
import com.smartlearning.backend.entity.User;
import com.smartlearning.backend.repository.InterviewScheduleRepository;
import com.smartlearning.backend.repository.JobApplicationRepository;
import com.smartlearning.backend.repository.StudentProfileRepository;
import com.smartlearning.backend.repository.UserRepository;
import com.smartlearning.backend.service.StudentDashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class StudentDashboardServiceImpl implements StudentDashboardService {

    private final UserRepository userRepository;
    private final StudentProfileRepository studentProfileRepository;
    private final JobApplicationRepository jobApplicationRepository;
    private final InterviewScheduleRepository interviewScheduleRepository;

    @Override
    public StudentDashboardResponse getDashboard(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        System.out.println("Logged in email: " + email);
        System.out.println("User ID: " + user.getId());

        StudentProfile profile = studentProfileRepository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Student profile not found"));

        long appliedJobs =
                jobApplicationRepository.countByStudentId(profile.getId());

        long shortlistedJobs =
                jobApplicationRepository.countByStudentIdAndStatus(
                        profile.getId(),
                        "SHORTLISTED"
                );

        long selectedJobs =
                jobApplicationRepository.countByStudentIdAndStatus(
                        profile.getId(),
                        "SELECTED"
                );

        long upcomingInterviews =
                interviewScheduleRepository.countByApplicationStudentId(
                        profile.getId()
                );

        boolean resumeUploaded =
                profile.getResumeUrl() != null &&
                !profile.getResumeUrl().isBlank();

        int completion = 0;

        if (profile.getCollege() != null) completion += 15;
        if (profile.getBranch() != null) completion += 15;
        if (profile.getSkills() != null) completion += 20;
        if (profile.getResumeUrl() != null) completion += 25;
        if (profile.getCgpa() != null) completion += 25;

        return new StudentDashboardResponse(
                appliedJobs,
                shortlistedJobs,
                selectedJobs,
                upcomingInterviews,
                resumeUploaded,
                completion
        );
    }
}