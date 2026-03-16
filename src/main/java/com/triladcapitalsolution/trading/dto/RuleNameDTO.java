package com.triladcapitalsolution.trading.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

// Carries rule configuration data from the request body to RuleNameService; all fields required so rules are never incomplete
@Data
public class RuleNameDTO {

    private Integer id;

    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "Description is required")
    private String description;

    @NotBlank(message = "Json is required")
    private String json;

    @NotBlank(message = "Template is required")
    private String template;

    @NotBlank(message = "SQL string is required")
    private String sqlStr;

    @NotBlank(message = "SQL part is required")
    private String sqlPart;
}
