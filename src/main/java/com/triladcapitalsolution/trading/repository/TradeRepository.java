package com.triladcapitalsolution.trading.repository;

import com.triladcapitalsolution.trading.domain.Trade;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// Data access layer for Trade - inherits findAll, findById, save, deleteById from JpaRepository
@Repository
public interface TradeRepository extends JpaRepository<Trade, Integer> {
}
