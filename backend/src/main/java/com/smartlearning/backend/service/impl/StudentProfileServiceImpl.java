package com.smartlearning.backend.service.impl;

import com.smartlearning.backend.dto.StudentProfileRequest;
import com.smartlearning.backend.dto.StudentProfileResponse;
import com.smartlearning.backend.entity.StudentProfile;
import com.smartlearning.backend.entity.User;
import com.smartlearning.backend.repository.StudentProfileRepository;
import com.smartlearning.backend.repository.UserRepository;
import com.smartlearning.backend.service.StudentProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class StudentProfileServiceImpl implements StudentProfileService {

    private final StudentProfileRepository studentProfileRepository;
    private final UserRepository userRepository;

    @Override
    public StudentProfileResponse createProfile(String email, StudentProfileRequest request) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        StudentProfile profile = new StudentProfile();

        profile.setUser(user);
        profile.setCollege(request.getCollege());
        profile.setBranch(request.getBranch());
        profile.setPassingYear(request.getPassingYear());
        profile.setCgpa(request.getCgpa());
        profile.setSkills(request.getSkills());
        profile.setResumeUrl(request.getResumeUrl());

        StudentProfile saved = studentProfileRepository.save(profile);

        return StudentProfileResponse.builder()
                .id(saved.getId())
                .college(saved.getCollege())
                .branch(saved.getBranch())
                .passingYear(saved.getPassingYear())
                .cgpa(saved.getCgpa())
                .skills(saved.getSkills())
                .resumeUrl(saved.getResumeUrl())
                .studentName(saved.getUser().getFirstName() + " " + saved.getUser().getLastName())
                .email(saved.getUser().getEmail())
                .build();
    }

    @Override
    public StudentProfileResponse getProfile(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        StudentProfile profile = studentProfileRepository.findByUserEmail(email)
                .orElseThrow(() -> new RuntimeException("Profile not found"));

        return StudentProfileResponse.builder()
                .id(profile.getId())
                .college(profile.getCollege())
                .branch(profile.getBranch())
                .passingYear(profile.getPassingYear())
                .cgpa(profile.getCgpa())
                .skills(profile.getSkills())
                .resumeUrl(profile.getResumeUrl())
                .studentName(profile.getUser().getFirstName() + " " + profile.getUser().getLastName())
                .email(profile.getUser().getEmail())
                .build();
    }

    @Override
    public StudentProfileResponse updateProfile(String email, StudentProfileRequest request) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        StudentProfile profile = studentProfileRepository.findByUserEmail(email)
                .orElseThrow(() -> new RuntimeException("Profile not found"));

        profile.setCollege(request.getCollege());
        profile.setBranch(request.getBranch());
        profile.setPassingYear(request.getPassingYear());
        profile.setCgpa(request.getCgpa());
        profile.setSkills(request.getSkills());
        profile.setResumeUrl(request.getResumeUrl());

        StudentProfile updated = studentProfileRepository.save(profile);

        return StudentProfileResponse.builder()
                .id(updated.getId())
                .college(updated.getCollege())
                .branch(updated.getBranch())
                .passingYear(updated.getPassingYear())
                .cgpa(updated.getCgpa())
                .skills(updated.getSkills())
                .resumeUrl(updated.getResumeUrl())
                .studentName(updated.getUser().getFirstName() + " " + updated.getUser().getLastName())
                .email(updated.getUser().getEmail())
                .build();
    }
}