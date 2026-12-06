package com.diabetescare.controller;

import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.diabetescare.entity.HealthScore;
import com.diabetescare.repository.HealthScoreRepository;
import com.diabetescare.service.HealthScoreService;

@RestController
@RequestMapping("/api/health-score")
@CrossOrigin(origins = "*")
public class HealthScoreController {

    private final HealthScoreRepository healthScoreRepository;
    private final HealthScoreService healthScoreService;

    public HealthScoreController(
            HealthScoreRepository healthScoreRepository,
            HealthScoreService healthScoreService) {

        this.healthScoreRepository = healthScoreRepository;
        this.healthScoreService = healthScoreService;
    }

    @PostMapping("/calculate/{userId}")
    public ResponseEntity<HealthScore> calculateHealthScore(
            @PathVariable Long userId) {

        int glucoseScore =
                healthScoreService.calculateGlucoseScore(userId);

        int medicationScore =
                healthScoreService.calculateMedicationScore(userId);

        int nutritionScore =
                healthScoreService.calculateNutritionScore(userId);
        int exerciseScore =
                healthScoreService.calculateExerciseScore(userId);

        int sleepScore =
                healthScoreService.calculateSleepScore(userId);

        int hydrationScore =
                healthScoreService.calculateHydrationScore(userId);
        
        int overallScore =
                healthScoreService.calculateHealthScore(
                        glucoseScore,
                        medicationScore,
                        nutritionScore,
                        exerciseScore,
                        sleepScore,
                        hydrationScore
                );

        HealthScore healthScore =
                healthScoreRepository
                        .findByUserId(userId)
                        .orElse(new HealthScore());

        healthScore.setUserId(userId);
        healthScore.setGlucoseScore(glucoseScore);
        healthScore.setMedicationScore(medicationScore);
        healthScore.setNutritionScore(nutritionScore);
        healthScore.setExerciseScore(exerciseScore);
        healthScore.setSleepScore(sleepScore);
        healthScore.setHydrationScore(hydrationScore);
        healthScore.setScore(overallScore);

        HealthScore savedScore =
                healthScoreRepository.save(healthScore);

        return ResponseEntity.ok(savedScore);
    }

    @GetMapping("/patient/{userId}")
    public ResponseEntity<?> getHealthScore(
            @PathVariable Long userId) {

        Optional<HealthScore> score =
                healthScoreRepository.findByUserId(userId);

        if (score.isPresent()) {
            return ResponseEntity.ok(score.get());
        }

        return ResponseEntity.notFound().build();
    }
}