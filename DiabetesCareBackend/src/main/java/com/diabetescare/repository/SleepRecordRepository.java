package com.diabetescare.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.diabetescare.entity.SleepRecord;

public interface SleepRecordRepository extends JpaRepository<SleepRecord, Long> {

    List<SleepRecord> findByUserId(Long userId);
}
