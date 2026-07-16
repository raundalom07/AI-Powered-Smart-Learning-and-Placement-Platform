package com.smartlearning.backend.repository;

import com.smartlearning.backend.entity.CareerRecommendation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CareerRecommendationRepository extends JpaRepository<CareerRecommendation, Long> {

}