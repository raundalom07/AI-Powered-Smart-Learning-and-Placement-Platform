package com.smartlearning.backend.service;

import com.smartlearning.backend.entity.StudyPlan;

import java.util.List;
import java.util.Optional;

public interface StudyPlanService {

    StudyPlan saveStudyPlan(StudyPlan studyPlan);

    List<StudyPlan> getAllStudyPlans();

    Optional<StudyPlan> getStudyPlanById(Long id);

    StudyPlan updateStudyPlan(Long id, StudyPlan studyPlan);

    void deleteStudyPlan(Long id);
}