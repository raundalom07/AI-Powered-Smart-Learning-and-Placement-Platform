package com.smartlearning.backend.service.impl;

import com.smartlearning.backend.entity.RecruiterProfile;
import com.smartlearning.backend.repository.RecruiterProfileRepository;
import com.smartlearning.backend.service.RecruiterProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class RecruiterProfileServiceImpl implements RecruiterProfileService {

    private final RecruiterProfileRepository recruiterProfileRepository;

    @Override
    public RecruiterProfile saveRecruiterProfile(RecruiterProfile recruiterProfile) {
        return recruiterProfileRepository.save(recruiterProfile);
    }

    @Override
    public List<RecruiterProfile> getAllRecruiterProfiles() {
        return recruiterProfileRepository.findAll();
    }

    @Override
    public Optional<RecruiterProfile> getRecruiterProfileById(Long id) {
        return recruiterProfileRepository.findById(id);
    }

    @Override
    public RecruiterProfile updateRecruiterProfile(Long id, RecruiterProfile recruiterProfile) {
        recruiterProfile.setId(id);
        return recruiterProfileRepository.save(recruiterProfile);
    }

    @Override
    public void deleteRecruiterProfile(Long id) {
        recruiterProfileRepository.deleteById(id);
    }
}