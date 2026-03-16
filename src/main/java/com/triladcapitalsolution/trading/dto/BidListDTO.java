package com.triladcapitalsolution.trading.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

// Carries bid data from the request body to BidListService; only required fields are validated, optionals pass through freely
@Data
public class BidListDTO {

    private Integer id;

    @NotBlank(message = "Account is required")
    private String account;

    @NotBlank(message = "Type is required")
    private String type;

    @NotNull(message = "Bid quantity is required")
    private Double bidQuantity;

    private Double askQuantity;
    private Double bid;
    private Double ask;
    private String benchmark;
    private String commentary;
    private String security;
    private String status;
    private String trader;
    private String book;
}
