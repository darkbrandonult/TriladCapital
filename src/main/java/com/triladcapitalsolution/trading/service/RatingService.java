package com.triladcapitalsolution.trading.service;

import com.triladcapitalsolution.trading.domain.Rating;
import com.triladcapitalsolution.trading.dto.RatingDTO;
import com.triladcapitalsolution.trading.exception.ResourceNotFoundException;
import com.triladcapitalsolution.trading.repository.RatingRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

// Business logic for Rating CRUD - called by RatingController; maps RatingDTO fields to the Rating entity
@Service
@Transactional
public class RatingService {

    private final RatingRepository ratingRepository;

    public RatingService(RatingRepository ratingRepository) {
        this.ratingRepository = ratingRepository;
    }

    public List<Rating> findAll() {
        return ratingRepository.findAll();
    }

    public Rating findById(Integer id) {
        // Throws ResourceNotFoundException if not found - caught by GlobalExceptionHandler
        return ratingRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Rating", id));
    }

    public Rating save(RatingDTO dto) {
        Rating rating = new Rating();
        rating.setMoodysRating(dto.getMoodysRating());
        rating.setSandPRating(dto.getSandPRating());
        rating.setFitchRating(dto.getFitchRating());
        rating.setOrderNumber(dto.getOrderNumber());
        return ratingRepository.save(rating);
    }

    public Rating update(Integer id, RatingDTO dto) {
        Rating rating = findById(id);
        rating.setMoodysRating(dto.getMoodysRating());
        rating.setSandPRating(dto.getSandPRating());
        rating.setFitchRating(dto.getFitchRating());
        rating.setOrderNumber(dto.getOrderNumber());
        return ratingRepository.save(rating);
    }

    public void delete(Integer id) {
        ratingRepository.deleteById(id);
    }
}
