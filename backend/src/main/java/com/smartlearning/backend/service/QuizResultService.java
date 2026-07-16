package com.smartlearning.backend.service;

import com.smartlearning.backend.entity.QuizResult;

import java.util.List;
import java.util.Optional;

public interface QuizResultService {

    QuizResult saveQuizResult(QuizResult quizResult);

    List<QuizResult> getAllQuizResults();

    Optional<QuizResult> getQuizResultById(Long id);

    QuizResult updateQuizResult(Long id, QuizResult quizResult);

    void deleteQuizResult(Long id);
}