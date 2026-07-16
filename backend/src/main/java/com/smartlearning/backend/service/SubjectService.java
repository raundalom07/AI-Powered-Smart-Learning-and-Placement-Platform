package com.smartlearning.backend.service;

import com.smartlearning.backend.entity.Subject;

import java.util.List;
import java.util.Optional;

public interface SubjectService {

    Subject saveSubject(Subject subject);

    List<Subject> getAllSubjects();

    Optional<Subject> getSubjectById(Long id);

    Subject updateSubject(Long id, Subject subject);

    void deleteSubject(Long id);
}