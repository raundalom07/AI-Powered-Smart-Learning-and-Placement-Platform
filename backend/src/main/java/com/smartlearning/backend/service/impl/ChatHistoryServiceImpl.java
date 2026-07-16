package com.smartlearning.backend.service.impl;

import com.smartlearning.backend.entity.ChatHistory;
import com.smartlearning.backend.repository.ChatHistoryRepository;
import com.smartlearning.backend.service.ChatHistoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ChatHistoryServiceImpl implements ChatHistoryService {

    private final ChatHistoryRepository chatHistoryRepository;

    @Override
    public ChatHistory saveChatHistory(ChatHistory chatHistory) {
        return chatHistoryRepository.save(chatHistory);
    }

    @Override
    public List<ChatHistory> getAllChatHistories() {
        return chatHistoryRepository.findAll();
    }

    @Override
    public Optional<ChatHistory> getChatHistoryById(Long id) {
        return chatHistoryRepository.findById(id);
    }

    @Override
    public ChatHistory updateChatHistory(Long id, ChatHistory chatHistory) {
        chatHistory.setId(id);
        return chatHistoryRepository.save(chatHistory);
    }

    @Override
    public void deleteChatHistory(Long id) {
        chatHistoryRepository.deleteById(id);
    }
}