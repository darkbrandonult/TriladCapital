package com.triladcapitalsolution.trading.controller;

import com.triladcapitalsolution.trading.domain.Rating;
import com.triladcapitalsolution.trading.dto.RatingDTO;
import com.triladcapitalsolution.trading.service.RatingService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// REST API for rating management - requires a valid JWT token (see SecurityConfig); delegates all logic to RatingService
@RestController
@RequestMapping("/api/rating")
public class RatingController {

    @Autowired
    private RatingService ratingService;

    @GetMapping
    public ResponseEntity<List<Rating>> getAllRatings() {
        List<Rating> ratings = ratingService.findAll();
        return ResponseEntity.ok(ratings);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Rating> getRatingById(@PathVariable Integer id) {
        Rating rating = ratingService.findById(id);
        return ResponseEntity.ok(rating);
    }

    @PostMapping
    public ResponseEntity<Rating> createRating(@Valid @RequestBody RatingDTO ratingDTO) {
        Rating savedRating = ratingService.save(ratingDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedRating);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Rating> updateRating(@PathVariable Integer id, @Valid @RequestBody RatingDTO ratingDTO) {
        Rating updatedRating = ratingService.update(id, ratingDTO);
        return ResponseEntity.ok(updatedRating);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRating(@PathVariable Integer id) {
        ratingService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
