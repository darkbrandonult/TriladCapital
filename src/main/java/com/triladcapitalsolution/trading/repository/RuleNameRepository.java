package com.triladcapitalsolution.trading.repository;

import com.triladcapitalsolution.trading.domain.RuleName;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// Data access layer for RuleName - inherits findAll, findById, save, deleteById from JpaRepository
@Repository
public interface RuleNameRepository extends JpaRepository<RuleName, Integer> {
}
