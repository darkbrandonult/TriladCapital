package com.triladcapitalsolution.trading.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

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
