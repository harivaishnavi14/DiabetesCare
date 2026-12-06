package com.diabetescare.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "health_scores")
public class HealthScore {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long userId;

    @Column(nullable = false)
    private Integer score;

    private Integer glucoseScore;

    private Integer medicationScore;

    private Integer nutritionScore;

    private Integer exerciseScore;

    private Integer sleepScore;

    private Integer hydrationScore;

    public HealthScore() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Integer getScore() {
        return score;
    }

    public void setScore(Integer score) {
        this.score = score;
    }

    public Integer getGlucoseScore() {
        return glucoseScore;
    }

    public void setGlucoseScore(Integer glucoseScore) {
        this.glucoseScore = glucoseScore;
    }

    public Integer getMedicationScore() {
        return medicationScore;
    }

    public void setMedicationScore(Integer medicationScore) {
        this.medicationScore = medicationScore;
    }

    public Integer getNutritionScore() {
        return nutritionScore;
    }

    public void setNutritionScore(Integer nutritionScore) {
        this.nutritionScore = nutritionScore;
    }

    public Integer getExerciseScore() {
        return exerciseScore;
    }

    public void setExerciseScore(Integer exerciseScore) {
        this.exerciseScore = exerciseScore;
    }

    public Integer getSleepScore() {
        return sleepScore;
    }

    public void setSleepScore(Integer sleepScore) {
        this.sleepScore = sleepScore;
    }

    public Integer getHydrationScore() {
        return hydrationScore;
    }

    public void setHydrationScore(Integer hydrationScore) {
        this.hydrationScore = hydrationScore;
    }
}