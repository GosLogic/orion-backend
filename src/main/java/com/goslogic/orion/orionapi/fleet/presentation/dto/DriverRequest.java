package com.goslogic.orion.orionapi.fleet.presentation.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record DriverRequest(
        @NotNull(message = "Tenant ID is required")
        @Positive Long tenantId,

        @NotNull(message = "User ID is required")
        @Positive Long userId,

        @NotBlank(message = "License number is required")
        String licenseNumber,

        @NotBlank(message = "License category is required")
        String licenseCategory
) {}
