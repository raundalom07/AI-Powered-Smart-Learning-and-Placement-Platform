package com.smartlearning.backend.service;

import com.smartlearning.backend.entity.Flashcard;

import java.util.List;
import java.util.Optional;

public interface FlashcardService {

    Flashcard saveFlashcard(Flashcard flashcard);

    List<Flashcard> getAllFlashcards();

    Optional<Flashcard> getFlashcardById(Long id);

    Flashcard updateFlashcard(Long id, Flashcard flashcard);

    void deleteFlashcard(Long id);
}