package com.smartlearning.backend.service.impl;

import com.smartlearning.backend.entity.ResumeAnalysis;
import com.smartlearning.backend.repository.ResumeAnalysisRepository;
import com.smartlearning.backend.service.ResumeAnalysisService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ResumeAnalysisServiceImpl implements ResumeAnalysisService {

    private final ResumeAnalysisRepository resumeAnalysisRepository;

    @Override
    public ResumeAnalysis saveResumeAnalysis(ResumeAnalysis resumeAnalysis) {
        return resumeAnalysisRepository.save(resumeAnalysis);
    }

    @Override
    public List<ResumeAnalysis> getAllResumeAnalyses() {
        return resumeAnalysisRepository.findAll();
    }

    @Override
    public Optional<ResumeAnalysis> getResumeAnalysisById(Long id) {
        return resumeAnalysisRepository.findById(id);
    }

    @Override
    public ResumeAnalysis updateResumeAnalysis(Long id, ResumeAnalysis resumeAnalysis) {
        resumeAnalysis.setId(id);
        return resumeAnalysisRepository.save(resumeAnalysis);
    }

    @Override
    public void deleteResumeAnalysis(Long id) {
        resumeAnalysisRepository.deleteById(id);
    }
}