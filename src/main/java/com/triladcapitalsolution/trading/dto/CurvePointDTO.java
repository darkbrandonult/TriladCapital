package com.triladcapitalsolution.trading.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

// Carries curve point data from the request body to CurvePointService; asOfDate and creationDate are set automatically in the service
@Data
public class CurvePointDTO {

    private Integer id;

    @NotNull(message = "Curve ID is required")
    private Integer curveId;

    @NotNull(message = "Term is required")
    private Double term;

    @NotNull(message = "Value is required")
    private Double value;
}
