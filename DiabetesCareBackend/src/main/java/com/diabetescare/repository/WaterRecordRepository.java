package com.diabetescare.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.diabetescare.entity.WaterRecord;

public interface WaterRecordRepository extends JpaRepository<WaterRecord, Long> {

    List<WaterRecord> findByUserId(Long userId);
}
