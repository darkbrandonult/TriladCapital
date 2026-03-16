package com.triladcapitalsolution.trading.domain;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

// Mapped to the 'curve_point' table - stores interest rate curve data; managed by CurvePointService
@Data
@Entity
@Table(name = "curve_point")
public class CurvePoint {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    @Column(name = "curve_id")
    private Integer curveId;
    
    @Column(name = "as_of_date")
    private LocalDateTime asOfDate;
    
    @Column(name = "term")
    private Double term;
    
    // Column renamed to curve_value to avoid H2 reserved keyword conflict during tests
    @Column(name = "curve_value")
    private Double value;
    
    @Column(name = "creation_date")
    private LocalDateTime creationDate;
}
