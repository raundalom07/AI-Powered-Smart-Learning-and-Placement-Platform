package com.smartlearning.backend.service.impl;

import com.smartlearning.backend.entity.QuizQuestion;
import com.smartlearning.backend.repository.QuizQuestionRepository;
import com.smartlearning.backend.service.QuizQuestionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class QuizQuestionServiceImpl implements QuizQuestionService {

    private final QuizQuestionRepository quizQuestionRepository;

    @Override
    public QuizQuestion saveQuizQuestion(QuizQuestion quizQuestion) {
        return quizQuestionRepository.save(quizQuestion);
    }

    @Override
    public List<QuizQuestion> getAllQuizQuestions() {
        return quizQuestionRepository.findAll();
    }

    @Override
    public Optional<QuizQuestion> getQuizQuestionById(Long id) {
        return quizQuestionRepository.findById(id);
    }

    @Override
    public QuizQuestion updateQuizQuestion(Long id, QuizQuestion quizQuestion) {
        quizQuestion.setId(id);
        return quizQuestionRepository.save(quizQuestion);
    }

    @Override
    public void deleteQuizQuestion(Long id) {
        quizQuestionRepository.deleteById(id);
    }
}