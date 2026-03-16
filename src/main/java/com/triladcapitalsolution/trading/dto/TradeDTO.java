package com.triladcapitalsolution.trading.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

// Carries trade data from the request body to TradeService; tradeDate and creationDate are set automatically in the service
@Data
public class TradeDTO {

    private Integer id;

    @NotBlank(message = "Account is required")
    private String account;

    @NotBlank(message = "Type is required")
    private String type;

    private Double buyQuantity;
    private Double sellQuantity;
    private Double buyPrice;
    private Double sellPrice;
    private String security;
    private String status;
    private String trader;
    private String benchmark;
    private String book;
}
