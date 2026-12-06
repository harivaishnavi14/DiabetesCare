package com.diabetescare.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.diabetescare.entity.DietRecord;
import com.diabetescare.entity.GlucoseRecord;
import com.diabetescare.entity.Medicine;
import com.diabetescare.entity.ExerciseRecord;
import com.diabetescare.entity.SleepRecord;
import com.diabetescare.entity.WaterRecord;

import com.diabetescare.repository.DietRecordRepository;
import com.diabetescare.repository.GlucoseRecordRepository;
import com.diabetescare.repository.MedicineRepository;
import com.diabetescare.repository.ExerciseRecordRepository;
import com.diabetescare.repository.SleepRecordRepository;
import com.diabetescare.repository.WaterRecordRepository;

@Service
public class HealthScoreService {

    private final GlucoseRecordRepository glucoseRecordRepository;
    private final MedicineRepository medicineRepository;
    private final DietRecordRepository dietRecordRepository;
    private final ExerciseRecordRepository exerciseRecordRepository;
    private final SleepRecordRepository sleepRecordRepository;
    private final WaterRecordRepository waterRecordRepository;

    public HealthScoreService(
            GlucoseRecordRepository glucoseRecordRepository,
            MedicineRepository medicineRepository,
            DietRecordRepository dietRecordRepository,
            ExerciseRecordRepository exerciseRecordRepository,
            SleepRecordRepository sleepRecordRepository,
            WaterRecordRepository waterRecordRepository) {

        this.glucoseRecordRepository = glucoseRecordRepository;
        this.medicineRepository = medicineRepository;
        this.dietRecordRepository = dietRecordRepository;
        this.exerciseRecordRepository = exerciseRecordRepository;
        this.sleepRecordRepository = sleepRecordRepository;
        this.waterRecordRepository = waterRecordRepository;
    }

    public int calculateGlucoseScore(Long userId) {
        List<GlucoseRecord> records =
                glucoseRecordRepository.findByUserId(userId);

        if (records.isEmpty()) return 0;

        GlucoseRecord latestRecord = records.get(records.size() - 1);
        Double glucoseLevel = latestRecord.getGlucoseLevel();

        if (glucoseLevel == null) return 0;
        if (glucoseLevel >= 70 && glucoseLevel <= 140) return 100;
        if (glucoseLevel > 140 && glucoseLevel <= 180) return 80;
        if (glucoseLevel > 180 && glucoseLevel <= 250) return 60;

        return 40;
    }

    public int calculateMedicationScore(Long userId) {
        List<Medicine> medicines =
                medicineRepository.findByUserId(userId);

        return medicines.isEmpty() ? 0 : 100;
    }

    public int calculateNutritionScore(Long userId) {
        List<DietRecord> meals =
                dietRecordRepository.findByUserId(userId);

        return meals.isEmpty() ? 0 : 100;
    }

    public int calculateExerciseScore(Long userId) {
        List<ExerciseRecord> records =
                exerciseRecordRepository.findByUserId(userId);

        return records.isEmpty() ? 0 : 100;
    }

    public int calculateSleepScore(Long userId) {
        List<SleepRecord> records =
                sleepRecordRepository.findByUserId(userId);

        return records.isEmpty() ? 0 : 100;
    }

    public int calculateHydrationScore(Long userId) {
        List<WaterRecord> records =
                waterRecordRepository.findByUserId(userId);

        return records.isEmpty() ? 0 : 100;
    }

    public int calculateHealthScore(
            int glucoseScore,
            int medicationScore,
            int nutritionScore,
            int exerciseScore,
            int sleepScore,
            int hydrationScore) {

        int total = glucoseScore + medicationScore + nutritionScore
                + exerciseScore + sleepScore + hydrationScore;

        return total / 6;
    }
}