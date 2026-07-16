package com.smartlearning.backend.service.impl;

import com.smartlearning.backend.entity.StudyPlan;
import com.smartlearning.backend.repository.StudyPlanRepository;
import com.smartlearning.backend.service.StudyPlanService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class StudyPlanServiceImpl implements StudyPlanService {

    private final StudyPlanRepository studyPlanRepository;

    @Override
    public StudyPlan saveStudyPlan(StudyPlan studyPlan) {
        return studyPlanRepository.save(studyPlan);
    }

    @Override
    public List<StudyPlan> getAllStudyPlans() {
        return studyPlanRepository.findAll();
    }

    @Override
    public Optional<StudyPlan> getStudyPlanById(Long id) {
        return studyPlanRepository.findById(id);
    }

    @Override
    public StudyPlan updateStudyPlan(Long id, StudyPlan studyPlan) {
        studyPlan.setId(id);
        return studyPlanRepository.save(studyPlan);
    }

    @Override
    public void deleteStudyPlan(Long id) {
        studyPlanRepository.deleteById(id);
    }
}