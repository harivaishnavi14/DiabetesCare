package com.diabetescare.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.diabetescare.entity.Medicine;
import com.diabetescare.repository.MedicineRepository;

@RestController
@RequestMapping("/api/medicines")
@CrossOrigin(origins = "*")
public class MedicineController {

    private final MedicineRepository medicineRepository;

    public MedicineController(MedicineRepository medicineRepository) {
        this.medicineRepository = medicineRepository;
    }

    @PostMapping
    public ResponseEntity<Medicine> saveMedicine(
            @RequestBody Medicine medicine) {

        Medicine savedMedicine =
                medicineRepository.save(medicine);

        return ResponseEntity.ok(savedMedicine);
    }

    @GetMapping("/patient/{userId}")
    public ResponseEntity<List<Medicine>> getPatientMedicines(
            @PathVariable Long userId) {

        List<Medicine> medicines =
                medicineRepository.findByUserId(userId);

        return ResponseEntity.ok(medicines);
    }
}