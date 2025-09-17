package com.amc.request.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ProductRequestDTO {

    @NotNull(message = "Product id is required")
    @Min(value = 1, message = "Product id must be a positive integer")
    private Integer productID;
    @NotBlank(message = "Product code is required")
    private String productCode;
    @NotBlank(message = "Product name is required")
    private String productName;

    private Boolean isActive;
    private Integer productGroupId;
}
