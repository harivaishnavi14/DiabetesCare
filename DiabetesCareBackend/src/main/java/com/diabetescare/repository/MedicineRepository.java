package com.diabetescare.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.diabetescare.entity.Medicine;

public interface MedicineRepository extends JpaRepository<Medicine, Long> {

    List<Medicine> findByUserId(Long userId);
}