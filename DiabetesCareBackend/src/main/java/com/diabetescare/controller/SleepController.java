package com.diabetescare.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.diabetescare.entity.SleepRecord;
import com.diabetescare.repository.SleepRecordRepository;

@RestController
@RequestMapping("/api/sleep")
@CrossOrigin(origins = "*")
public class SleepController {

    private final SleepRecordRepository sleepRecordRepository;

    public SleepController(
            SleepRecordRepository sleepRecordRepository) {

        this.sleepRecordRepository = sleepRecordRepository;
    }

    @PostMapping
    public ResponseEntity<SleepRecord> saveSleep(
            @RequestBody SleepRecord sleepRecord) {

        SleepRecord savedSleep =
                sleepRecordRepository.save(sleepRecord);

        return ResponseEntity.ok(savedSleep);
    }

    @GetMapping("/patient/{userId}")
    public ResponseEntity<List<SleepRecord>> getPatientSleep(
            @PathVariable Long userId) {

        List<SleepRecord> sleepRecords =
                sleepRecordRepository.findByUserId(userId);

        return ResponseEntity.ok(sleepRecords);
    }
}