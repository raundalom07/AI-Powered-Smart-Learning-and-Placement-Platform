package com.smartlearning.backend.service;

import com.smartlearning.backend.entity.ResumeAnalysis;

import java.util.List;
import java.util.Optional;

public interface ResumeAnalysisService {

    ResumeAnalysis saveResumeAnalysis(ResumeAnalysis resumeAnalysis);

    List<ResumeAnalysis> getAllResumeAnalyses();

    Optional<ResumeAnalysis> getResumeAnalysisById(Long id);

    ResumeAnalysis updateResumeAnalysis(Long id, ResumeAnalysis resumeAnalysis);

    void deleteResumeAnalysis(Long id);
}