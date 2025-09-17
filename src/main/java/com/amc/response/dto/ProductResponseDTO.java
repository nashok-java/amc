package com.amc.response.dto;

import lombok.Data;

import java.time.Instant;
@Data
public class ProductResponseDTO {

    private Integer productID;
    private Instant createdOn;
    private Instant lastModifiedDate;
    private String productCode;
    private String productName;
    private Integer productGroupId;
    private String productGroupDescription;
    private Boolean isActive;
    private String createdBy;
    private String updatedBy;

}
