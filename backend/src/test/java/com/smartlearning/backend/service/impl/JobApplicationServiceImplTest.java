package com.smartlearning.backend.service.impl;

import com.smartlearning.backend.dto.JobApplicationRequest;
import com.smartlearning.backend.dto.JobApplicationResponse;
import com.smartlearning.backend.entity.JobApplication;
import com.smartlearning.backend.entity.JobPosting;
import com.smartlearning.backend.entity.StudentProfile;
import com.smartlearning.backend.entity.User;
import com.smartlearning.backend.repository.InterviewScheduleRepository;
import com.smartlearning.backend.repository.JobApplicationRepository;
import com.smartlearning.backend.repository.JobPostingRepository;
import com.smartlearning.backend.repository.StudentProfileRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class JobApplicationServiceImplTest {

    @Mock
    private JobApplicationRepository jobApplicationRepository;

    @Mock
    private StudentProfileRepository studentProfileRepository;

    @Mock
    private JobPostingRepository jobPostingRepository;

    @Mock
    private InterviewScheduleRepository interviewScheduleRepository;

    @InjectMocks
    private JobApplicationServiceImpl jobApplicationService;

    private StudentProfile student;
    private JobPosting job;
    private JobApplication application;
    private JobApplicationRequest request;

    @BeforeEach
    void setUp() {

        User user = new User();
        user.setFirstName("Om");
        user.setLastName("Raundal");
        user.setEmail("om3@gmail.com");

        student = new StudentProfile();
        student.setId(1L);
        student.setUser(user);

        job = new JobPosting();
        job.setId(2L);
        job.setCompanyName("Microsoft");
        job.setJobTitle("Java Developer");

        request = new JobApplicationRequest();
        request.setJobId(2L);
        request.setCoverLetter("Spring Boot Developer");

        application = JobApplication.builder()
                .id(1L)
                .student(student)
                .job(job)
                .coverLetter(request.getCoverLetter())
                .status("APPLIED")
                .build();
    }

    @Test
    void shouldCreateJobApplicationSuccessfully() {

        when(studentProfileRepository.findByUserEmail("om3@gmail.com"))
                .thenReturn(Optional.of(student));

        when(jobPostingRepository.findById(2L))
                .thenReturn(Optional.of(job));

        when(jobApplicationRepository.findByStudentIdAndJobId(1L,2L))
                .thenReturn(Optional.empty());

        when(jobApplicationRepository.save(any(JobApplication.class)))
                .thenReturn(application);

        JobApplicationResponse response =
                jobApplicationService.createJobApplication(
                        "om3@gmail.com",
                        request
                );

        assertNotNull(response);

        assertEquals("Microsoft", response.getCompanyName());

        assertEquals("Java Developer", response.getJobTitle());

        verify(jobApplicationRepository).save(any(JobApplication.class));
    }

    @Test
    void shouldThrowExceptionWhenAlreadyApplied() {
        when(studentProfileRepository.findByUserEmail("om3@gmail.com"))
                .thenReturn(Optional.of(student));

        when(jobPostingRepository.findById(2L))
                .thenReturn(Optional.of(job));

        when(jobApplicationRepository.findByStudentIdAndJobId(1L, 2L))
                .thenReturn(Optional.of(application));

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> jobApplicationService.createJobApplication("om3@gmail.com", request)
        );

        assertEquals("You have already applied for this job.", exception.getMessage());

        verify(jobApplicationRepository, never()).save(any());
    }

    @Test
    void shouldThrowExceptionWhenStudentNotFound() {

        when(studentProfileRepository.findByUserEmail("om3@gmail.com"))
                .thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> jobApplicationService.createJobApplication("om3@gmail.com", request)
        );

        assertEquals("Student profile not found", exception.getMessage());
    }

    @Test
    void shouldThrowExceptionWhenJobNotFound() {

        when(studentProfileRepository.findByUserEmail("om3@gmail.com"))
                .thenReturn(Optional.of(student));

        when(jobPostingRepository.findById(2L))
                .thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> jobApplicationService.createJobApplication("om3@gmail.com", request)
        );

        assertEquals("Job not found", exception.getMessage());
    }

    @Test
    void shouldReturnJobApplicationById() {

        when(jobApplicationRepository.findById(1L))
                .thenReturn(Optional.of(application));

        JobApplicationResponse response = jobApplicationService.getJobApplicationById(1L);

        assertNotNull(response);
        assertEquals("Microsoft", response.getCompanyName());
    }

    @Test
    void shouldDeleteJobApplication() {

        when(jobApplicationRepository.findById(1L))
                .thenReturn(Optional.of(application));

        when(interviewScheduleRepository.existsByApplicationId(1L))
                .thenReturn(false);

        jobApplicationService.deleteJobApplication(1L);

        verify(jobApplicationRepository).delete(application);
    }

    @Test
    void shouldNotDeleteApplicationWhenInterviewExists() {

        when(jobApplicationRepository.findById(1L))
                .thenReturn(Optional.of(application));

        when(interviewScheduleRepository.existsByApplicationId(1L))
                .thenReturn(true);

        assertThrows(
                org.springframework.web.server.ResponseStatusException.class,
                () -> jobApplicationService.deleteJobApplication(1L)
        );

        verify(jobApplicationRepository, never()).delete(any());
    }
}