package com.diabetescare.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.diabetescare.entity.ExerciseRecord;
import com.diabetescare.repository.ExerciseRecordRepository;

@RestController
@RequestMapping("/api/exercise")
@CrossOrigin(origins = "*")
public class ExerciseController {

    private final ExerciseRecordRepository exerciseRecordRepository;

    public ExerciseController(
            ExerciseRecordRepository exerciseRecordRepository) {

        this.exerciseRecordRepository = exerciseRecordRepository;
    }

    @PostMapping
    public ResponseEntity<ExerciseRecord> saveExercise(
            @RequestBody ExerciseRecord exerciseRecord) {

        ExerciseRecord savedExercise =
                exerciseRecordRepository.save(exerciseRecord);

        return ResponseEntity.ok(savedExercise);
    }

    @GetMapping("/patient/{userId}")
    public ResponseEntity<List<ExerciseRecord>> getPatientExercises(
            @PathVariable Long userId) {

        List<ExerciseRecord> exercises =
                exerciseRecordRepository.findByUserId(userId);

        return ResponseEntity.ok(exercises);
    }
}