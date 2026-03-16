package com.triladcapitalsolution.trading.repository;

import com.triladcapitalsolution.trading.domain.Rating;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// Data access layer for Rating - inherits findAll, findById, save, deleteById from JpaRepository
@Repository
public interface RatingRepository extends JpaRepository<Rating, Integer> {
}
