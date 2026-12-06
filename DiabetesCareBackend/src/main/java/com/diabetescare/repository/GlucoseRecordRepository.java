package com.diabetescare.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.diabetescare.entity.GlucoseRecord;

public interface GlucoseRecordRepository extends JpaRepository<GlucoseRecord, Long> {

    List<GlucoseRecord> findByUserId(Long userId);
}