package com.evaluacion.platform.u202019498.bd2.interfaces.rest.resources;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;

import java.time.LocalDateTime;

public record CreateInspectionRecordRequest(
    @NotBlank(message = "Vehicle code is required")
    String vehicleCode,
    
    @NotBlank(message = "Infrastructure type is required")
    String infrastructureType,
    
    @NotBlank(message = "Parameter is required")
    String parameter,
    
    @NotNull(message = "Measured value is required")
    Double measuredValue,
    
    @NotNull(message = "Inspected at is required")
    @PastOrPresent(message = "Inspected at cannot be in the future")
    LocalDateTime inspectedAt
) {
}

