package com.smartlearning.backend.service;

import com.smartlearning.backend.entity.Note;

import java.util.List;
import java.util.Optional;

public interface NoteService {

    Note saveNote(Note note);

    List<Note> getAllNotes();

    Optional<Note> getNoteById(Long id);

    Note updateNote(Long id, Note note);

    void deleteNote(Long id);
}