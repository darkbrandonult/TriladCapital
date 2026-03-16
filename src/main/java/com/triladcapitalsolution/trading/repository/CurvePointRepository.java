package com.triladcapitalsolution.trading.repository;

import com.triladcapitalsolution.trading.domain.CurvePoint;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// Data access layer for CurvePoint - inherits findAll, findById, save, deleteById from JpaRepository
@Repository
public interface CurvePointRepository extends JpaRepository<CurvePoint, Integer> {
}
