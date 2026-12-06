package com.diabetescare.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.diabetescare.entity.ExerciseRecord;

public interface ExerciseRecordRepository extends JpaRepository<ExerciseRecord, Long> {

    List<ExerciseRecord> findByUserId(Long userId);
}