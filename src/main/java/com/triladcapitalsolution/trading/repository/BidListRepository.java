package com.triladcapitalsolution.trading.repository;

import com.triladcapitalsolution.trading.domain.BidList;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BidListRepository extends JpaRepository<BidList, Integer> {
}
