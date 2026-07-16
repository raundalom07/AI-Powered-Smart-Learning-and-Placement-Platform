package com.smartlearning.backend.service.impl;

import com.smartlearning.backend.entity.CareerRecommendation;
import com.smartlearning.backend.repository.CareerRecommendationRepository;
import com.smartlearning.backend.service.CareerRecommendationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CareerRecommendationServiceImpl implements CareerRecommendationService {

    private final CareerRecommendationRepository careerRecommendationRepository;

    @Override
    public CareerRecommendation saveCareerRecommendation(CareerRecommendation careerRecommendation) {
        return careerRecommendationRepository.save(careerRecommendation);
    }

    @Override
    public List<CareerRecommendation> getAllCareerRecommendations() {
        return careerRecommendationRepository.findAll();
    }

    @Override
    public Optional<CareerRecommendation> getCareerRecommendationById(Long id) {
        return careerRecommendationRepository.findById(id);
    }

    @Override
    public CareerRecommendation updateCareerRecommendation(Long id, CareerRecommendation careerRecommendation) {
        careerRecommendation.setId(id);
        return careerRecommendationRepository.save(careerRecommendation);
    }

    @Override
    public void deleteCareerRecommendation(Long id) {
        careerRecommendationRepository.deleteById(id);
    }
}