package com.diabetescare.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.diabetescare.entity.HealthScore;

public interface HealthScoreRepository extends JpaRepository<HealthScore, Long> {

    Optional<HealthScore> findByUserId(Long userId);
}
