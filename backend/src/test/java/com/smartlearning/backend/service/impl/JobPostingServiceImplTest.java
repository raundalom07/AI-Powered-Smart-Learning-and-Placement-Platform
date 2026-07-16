package com.smartlearning.backend.service.impl;

import com.smartlearning.backend.dto.JobPostingRequest;
import com.smartlearning.backend.dto.JobPostingResponse;
import com.smartlearning.backend.entity.JobPosting;
import com.smartlearning.backend.entity.RecruiterProfile;
import com.smartlearning.backend.entity.User;
import com.smartlearning.backend.repository.JobPostingRepository;
import com.smartlearning.backend.repository.RecruiterProfileRepository;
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
class JobPostingServiceImplTest {

    @Mock
    private JobPostingRepository jobPostingRepository;

    @Mock
    private RecruiterProfileRepository recruiterProfileRepository;

    @InjectMocks
    private JobPostingServiceImpl jobPostingService;

    private RecruiterProfile recruiter;
    private JobPosting job;
    private JobPostingRequest request;

    @BeforeEach
    void setUp() {

        User user = new User();
        user.setFirstName("Rahul");
        user.setLastName("Sharma");
        user.setEmail("recruiter@gmail.com");

        recruiter = new RecruiterProfile();
        recruiter.setId(1L);
        recruiter.setUser(user);

        job = JobPosting.builder()
                .id(1L)
                .companyName("Microsoft")
                .jobTitle("Java Developer")
                .recruiterProfile(recruiter)
                .build();

        request = new JobPostingRequest();
        request.setCompanyName("Microsoft");
        request.setJobTitle("Java Developer");
    }

    @Test
    void shouldCreateJobSuccessfully() {

        when(recruiterProfileRepository.findByUserEmail("recruiter@gmail.com"))
                .thenReturn(Optional.of(recruiter));

        when(jobPostingRepository.save(any(JobPosting.class)))
                .thenReturn(job);

        JobPostingResponse response =
                jobPostingService.createJob(
                        "recruiter@gmail.com",
                        request
                );

        assertNotNull(response);

        assertEquals("Microsoft", response.getCompanyName());

        assertEquals("Java Developer", response.getJobTitle());

        verify(jobPostingRepository).save(any(JobPosting.class));
    }
}