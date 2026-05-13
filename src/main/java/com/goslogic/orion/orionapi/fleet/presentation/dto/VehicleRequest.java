package com.goslogic.orion.orionapi.fleet.presentation.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record VehicleRequest(
        @NotNull(message = "Tenant ID is required")
        @Positive Long tenantId,

        @NotNull(message = "Vehicle type ID is required")
        @Positive Long vehicleTypeId,

        @NotBlank(message = "Plate is required")
        String plate,

        @NotBlank(message = "Brand is required")
        String brand,

        @NotBlank(message = "Model is required")
        String model,

        @NotNull(message = "Year is required")
        @Min(value = 1990, message = "Year must be 1990 or later")
        Integer year,

        @NotNull(message = "Load capacity is required")
        @Positive(message = "Load capacity must be positive")
        BigDecimal loadCapacityTn
) {}
