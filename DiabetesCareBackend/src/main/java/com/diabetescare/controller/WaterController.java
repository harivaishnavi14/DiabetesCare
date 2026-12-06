package com.diabetescare.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.diabetescare.entity.WaterRecord;
import com.diabetescare.repository.WaterRecordRepository;

@RestController
@RequestMapping("/api/water")
@CrossOrigin(origins = "*")
public class WaterController {

    private final WaterRecordRepository waterRecordRepository;

    public WaterController(WaterRecordRepository waterRecordRepository) {
        this.waterRecordRepository = waterRecordRepository;
    }

    @PostMapping
    public ResponseEntity<WaterRecord> saveWater(
            @RequestBody WaterRecord waterRecord) {

        WaterRecord savedRecord =
                waterRecordRepository.save(waterRecord);

        return ResponseEntity.ok(savedRecord);
    }

    @GetMapping("/patient/{userId}")
    public ResponseEntity<List<WaterRecord>> getPatientWater(
            @PathVariable Long userId) {

        List<WaterRecord> records =
                waterRecordRepository.findByUserId(userId);

        return ResponseEntity.ok(records);
    }
}