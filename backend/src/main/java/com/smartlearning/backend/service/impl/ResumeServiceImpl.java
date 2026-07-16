package com.smartlearning.backend.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.smartlearning.backend.dto.ResumeRequest;
import com.smartlearning.backend.dto.ResumeResponse;
import com.smartlearning.backend.entity.Resume;
import com.smartlearning.backend.entity.StudentProfile;
import com.smartlearning.backend.repository.ResumeRepository;
import com.smartlearning.backend.repository.StudentProfileRepository;
import com.smartlearning.backend.service.FileStorageService;
import com.smartlearning.backend.service.ResumeService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ResumeServiceImpl implements ResumeService {

    private final ResumeRepository resumeRepository;
    private final StudentProfileRepository studentProfileRepository;
    private final FileStorageService fileStorageService;

    @Override
    public ResumeResponse uploadResume(String email, ResumeRequest request) {

        StudentProfile profile = studentProfileRepository.findByUserEmail(email)
                .orElseThrow(() -> new RuntimeException("Student profile not found"));

        Resume resume = new Resume();

        resume.setFileName(request.getFileName());
        resume.setFileType(request.getFileType());
        resume.setFilePath(request.getFilePath());
        resume.setFileSize(request.getFileSize());
        resume.setStudentProfile(profile);

        Resume saved = resumeRepository.save(resume);

        return ResumeResponse.builder()
                .id(saved.getId())
                .fileName(saved.getFileName())
                .fileType(saved.getFileType())
                .filePath(saved.getFilePath())
                .fileSize(saved.getFileSize())
                .studentName(profile.getUser().getFirstName() + " " + profile.getUser().getLastName())
                .email(profile.getUser().getEmail())
                .build();
    }

    @Override
    public ResumeResponse getResume(String email) {

        StudentProfile profile = studentProfileRepository.findByUserEmail(email)
                .orElseThrow(() -> new RuntimeException("Student profile not found"));

        Resume resume = resumeRepository.findByStudentProfileId(profile.getId())
                .orElseThrow(() -> new RuntimeException("Resume not found"));

        return ResumeResponse.builder()
                .id(resume.getId())
                .fileName(resume.getFileName())
                .fileType(resume.getFileType())
                .filePath(resume.getFilePath())
                .fileSize(resume.getFileSize())
                .studentName(profile.getUser().getFirstName() + " " + profile.getUser().getLastName())
                .email(profile.getUser().getEmail())
                .build();
    }

    @Override
    public ResumeResponse updateResume(String email, ResumeRequest request) {

        StudentProfile profile = studentProfileRepository.findByUserEmail(email)
                .orElseThrow(() -> new RuntimeException("Student profile not found"));

        Resume resume = resumeRepository.findByStudentProfileId(profile.getId())
                .orElseThrow(() -> new RuntimeException("Resume not found"));

        resume.setFileName(request.getFileName());
        resume.setFileType(request.getFileType());
        resume.setFilePath(request.getFilePath());
        resume.setFileSize(request.getFileSize());

        Resume updated = resumeRepository.save(resume);

        return ResumeResponse.builder()
                .id(updated.getId())
                .fileName(updated.getFileName())
                .fileType(updated.getFileType())
                .filePath(updated.getFilePath())
                .fileSize(updated.getFileSize())
                .studentName(profile.getUser().getFirstName() + " " + profile.getUser().getLastName())
                .email(profile.getUser().getEmail())
                .build();
    }

    @Override
    public void deleteResume(String email) {

        StudentProfile profile = studentProfileRepository.findByUserEmail(email)
                .orElseThrow(() -> new RuntimeException("Student profile not found"));

        Resume resume = resumeRepository.findByStudentProfileId(profile.getId())
                .orElseThrow(() -> new RuntimeException("Resume not found"));

        resumeRepository.delete(resume);
    }

    @Override
    public void uploadResumeFile(String email, MultipartFile file) {

        StudentProfile profile = studentProfileRepository.findByUserEmail(email)
                .orElseThrow(() -> new RuntimeException("Student profile not found"));

        Resume resume = resumeRepository.findByStudentProfileId(profile.getId())
                .orElseThrow(() -> new RuntimeException("Resume not found"));

        String fileName = fileStorageService.storeFile(file);

        resume.setFileName(fileName);
        resume.setFilePath("uploads/" + fileName);
        resume.setFileType(file.getContentType());
        resume.setFileSize(file.getSize());

        resumeRepository.save(resume);
    }
}