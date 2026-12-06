package com.diabetescare.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.diabetescare.entity.DietRecord;
import com.diabetescare.repository.DietRecordRepository;

@RestController
@RequestMapping("/api/diet")
@CrossOrigin(origins = "*")
public class DietController {

    private final DietRecordRepository dietRecordRepository;

    public DietController(DietRecordRepository dietRecordRepository) {
        this.dietRecordRepository = dietRecordRepository;
    }

    @PostMapping
    public ResponseEntity<DietRecord> saveMeal(
            @RequestBody DietRecord dietRecord) {

        DietRecord savedMeal =
                dietRecordRepository.save(dietRecord);

        return ResponseEntity.ok(savedMeal);
    }

    @GetMapping("/patient/{userId}")
    public ResponseEntity<List<DietRecord>> getPatientMeals(
            @PathVariable Long userId) {

        List<DietRecord> meals =
                dietRecordRepository.findByUserId(userId);

        return ResponseEntity.ok(meals);
    }
}