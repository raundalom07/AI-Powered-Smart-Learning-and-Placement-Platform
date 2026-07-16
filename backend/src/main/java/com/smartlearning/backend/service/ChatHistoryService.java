package com.smartlearning.backend.service;

import com.smartlearning.backend.entity.ChatHistory;

import java.util.List;
import java.util.Optional;

public interface ChatHistoryService {

    ChatHistory saveChatHistory(ChatHistory chatHistory);

    List<ChatHistory> getAllChatHistories();

    Optional<ChatHistory> getChatHistoryById(Long id);

    ChatHistory updateChatHistory(Long id, ChatHistory chatHistory);

    void deleteChatHistory(Long id);
}