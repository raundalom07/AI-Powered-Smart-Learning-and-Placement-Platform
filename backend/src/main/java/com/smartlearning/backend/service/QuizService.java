package com.smartlearning.backend.service;

import com.smartlearning.backend.entity.Quiz;

import java.util.List;
import java.util.Optional;

public interface QuizService {

    Quiz saveQuiz(Quiz quiz);

    List<Quiz> getAllQuizzes();

    Optional<Quiz> getQuizById(Long id);

    Quiz updateQuiz(Long id, Quiz quiz);

    void deleteQuiz(Long id);
}