package com.smartlearning.backend.service.impl;

import com.smartlearning.backend.entity.QuizResult;
import com.smartlearning.backend.repository.QuizResultRepository;
import com.smartlearning.backend.service.QuizResultService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class QuizResultServiceImpl implements QuizResultService {

    private final QuizResultRepository quizResultRepository;

    @Override
    public QuizResult saveQuizResult(QuizResult quizResult) {
        return quizResultRepository.save(quizResult);
    }

    @Override
    public List<QuizResult> getAllQuizResults() {
        return quizResultRepository.findAll();
    }

    @Override
    public Optional<QuizResult> getQuizResultById(Long id) {
        return quizResultRepository.findById(id);
    }

    @Override
    public QuizResult updateQuizResult(Long id, QuizResult quizResult) {
        quizResult.setId(id);
        return quizResultRepository.save(quizResult);
    }

    @Override
    public void deleteQuizResult(Long id) {
        quizResultRepository.deleteById(id);
    }
}