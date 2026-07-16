package com.smartlearning.backend.service;

import com.smartlearning.backend.entity.QuizQuestion;

import java.util.List;
import java.util.Optional;

public interface QuizQuestionService {

    QuizQuestion saveQuizQuestion(QuizQuestion quizQuestion);

    List<QuizQuestion> getAllQuizQuestions();

    Optional<QuizQuestion> getQuizQuestionById(Long id);

    QuizQuestion updateQuizQuestion(Long id, QuizQuestion quizQuestion);

    void deleteQuizQuestion(Long id);
}