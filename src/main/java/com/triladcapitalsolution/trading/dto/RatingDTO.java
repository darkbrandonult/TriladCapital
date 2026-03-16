package com.triladcapitalsolution.trading.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

// Carries credit rating data from the request body to RatingService; all three agency ratings are required
@Data
public class RatingDTO {

    private Integer id;

    @NotBlank(message = "Moody's rating is required")
    private String moodysRating;

    @NotBlank(message = "S&P rating is required")
    private String sandPRating;

    @NotBlank(message = "Fitch rating is required")
    private String fitchRating;

    @NotNull(message = "Order number is required")
    @Positive(message = "Order number must be positive")
    private Integer orderNumber;
}
