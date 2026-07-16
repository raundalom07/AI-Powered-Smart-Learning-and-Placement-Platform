package com.smartlearning.backend.service;

import com.smartlearning.backend.entity.AIGeneratedContent;

import java.util.List;
import java.util.Optional;

public interface AIGeneratedContentService {

    AIGeneratedContent saveAIGeneratedContent(AIGeneratedContent aiGeneratedContent);

    List<AIGeneratedContent> getAllAIGeneratedContents();

    Optional<AIGeneratedContent> getAIGeneratedContentById(Long id);

    AIGeneratedContent updateAIGeneratedContent(Long id, AIGeneratedContent aiGeneratedContent);

    void deleteAIGeneratedContent(Long id);
}