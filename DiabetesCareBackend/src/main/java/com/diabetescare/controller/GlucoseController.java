package com.diabetescare.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.diabetescare.entity.GlucoseRecord;
import com.diabetescare.repository.GlucoseRecordRepository;

@RestController
@RequestMapping("/api/glucose")
@CrossOrigin(origins = "*")
public class GlucoseController {

    private final GlucoseRecordRepository glucoseRecordRepository;

    public GlucoseController(GlucoseRecordRepository glucoseRecordRepository) {
        this.glucoseRecordRepository = glucoseRecordRepository;
    }

    @PostMapping
    public ResponseEntity<GlucoseRecord> saveGlucose(
            @RequestBody GlucoseRecord glucoseRecord) {

        GlucoseRecord savedRecord =
                glucoseRecordRepository.save(glucoseRecord);

        return ResponseEntity.ok(savedRecord);
    }

    @GetMapping("/patient/{userId}")
    public ResponseEntity<List<GlucoseRecord>> getPatientReadings(
            @PathVariable Long userId) {

        List<GlucoseRecord> readings =
                glucoseRecordRepository.findByUserId(userId);

        return ResponseEntity.ok(readings);
    }
}