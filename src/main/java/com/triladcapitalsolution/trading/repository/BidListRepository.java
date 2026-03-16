package com.triladcapitalsolution.trading.repository;

import com.triladcapitalsolution.trading.domain.BidList;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// Data access layer for BidList - inherits findAll, findById, save, deleteById from JpaRepository
@Repository
public interface BidListRepository extends JpaRepository<BidList, Integer> {
}
