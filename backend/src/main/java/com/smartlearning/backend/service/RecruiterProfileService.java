package com.smartlearning.backend.service;

import com.smartlearning.backend.entity.RecruiterProfile;

import java.util.List;
import java.util.Optional;

public interface RecruiterProfileService {

    RecruiterProfile saveRecruiterProfile(RecruiterProfile recruiterProfile);

    List<RecruiterProfile> getAllRecruiterProfiles();

    Optional<RecruiterProfile> getRecruiterProfileById(Long id);

    RecruiterProfile updateRecruiterProfile(Long id, RecruiterProfile recruiterProfile);

    void deleteRecruiterProfile(Long id);
}