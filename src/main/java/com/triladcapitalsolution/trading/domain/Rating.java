package com.triladcapitalsolution.trading.domain;

import jakarta.persistence.*;
import lombok.Data;

// Mapped to the 'rating' table - stores Moody's, S&P, and Fitch credit ratings; managed by RatingService
@Data
@Entity
@Table(name = "rating")
public class Rating {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    @Column(name = "moodys_rating")
    private String moodysRating;
    
    @Column(name = "sandp_rating")
    private String sandPRating;
    
    @Column(name = "fitch_rating")
    private String fitchRating;
    
    @Column(name = "order_number")
    private Integer orderNumber;
}
