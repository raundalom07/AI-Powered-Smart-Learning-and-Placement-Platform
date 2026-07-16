package com.smartlearning.backend.service;

import com.smartlearning.backend.dto.SavedJobResponse;

import java.util.List;

public interface SavedJobService {

    SavedJobResponse saveJob(String email, Long jobId);

    List<SavedJobResponse> getSavedJobs(String email);

    void removeSavedJob(String email, Long jobId);

    long getSavedJobsCount(String email);
}