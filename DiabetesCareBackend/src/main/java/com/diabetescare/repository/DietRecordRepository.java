package com.diabetescare.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.diabetescare.entity.DietRecord;

public interface DietRecordRepository extends JpaRepository<DietRecord, Long> {

    List<DietRecord> findByUserId(Long userId);
}
