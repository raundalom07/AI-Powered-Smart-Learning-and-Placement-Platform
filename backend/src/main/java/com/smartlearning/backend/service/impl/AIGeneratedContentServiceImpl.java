package com.smartlearning.backend.service.impl;

import com.smartlearning.backend.entity.AIGeneratedContent;
import com.smartlearning.backend.repository.AIGeneratedContentRepository;
import com.smartlearning.backend.service.AIGeneratedContentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AIGeneratedContentServiceImpl implements AIGeneratedContentService {

    private final AIGeneratedContentRepository aiGeneratedContentRepository;

    @Override
    public AIGeneratedContent saveAIGeneratedContent(AIGeneratedContent aiGeneratedContent) {
        return aiGeneratedContentRepository.save(aiGeneratedContent);
    }

    @Override
    public List<AIGeneratedContent> getAllAIGeneratedContents() {
        return aiGeneratedContentRepository.findAll();
    }

    @Override
    public Optional<AIGeneratedContent> getAIGeneratedContentById(Long id) {
        return aiGeneratedContentRepository.findById(id);
    }

    @Override
    public AIGeneratedContent updateAIGeneratedContent(Long id, AIGeneratedContent aiGeneratedContent) {
        aiGeneratedContent.setId(id);
        return aiGeneratedContentRepository.save(aiGeneratedContent);
    }

    @Override
    public void deleteAIGeneratedContent(Long id) {
        aiGeneratedContentRepository.deleteById(id);
    }
}