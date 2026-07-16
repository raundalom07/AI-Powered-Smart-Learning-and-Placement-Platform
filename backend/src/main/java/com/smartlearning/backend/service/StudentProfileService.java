package com.smartlearning.backend.service;

import com.smartlearning.backend.dto.StudentProfileRequest;
import com.smartlearning.backend.dto.StudentProfileResponse;

public interface StudentProfileService {

    StudentProfileResponse createProfile(String email, StudentProfileRequest request);

    StudentProfileResponse getProfile(String email);

    StudentProfileResponse updateProfile(String email, StudentProfileRequest request);
    
}