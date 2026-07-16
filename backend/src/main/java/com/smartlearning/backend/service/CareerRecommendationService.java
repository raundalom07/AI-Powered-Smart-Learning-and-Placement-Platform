package com.smartlearning.backend.service;

import com.smartlearning.backend.entity.CareerRecommendation;

import java.util.List;
import java.util.Optional;

public interface CareerRecommendationService {

    CareerRecommendation saveCareerRecommendation(CareerRecommendation careerRecommendation);

    List<CareerRecommendation> getAllCareerRecommendations();

    Optional<CareerRecommendation> getCareerRecommendationById(Long id);

    CareerRecommendation updateCareerRecommendation(Long id, CareerRecommendation careerRecommendation);

    void deleteCareerRecommendation(Long id);
}