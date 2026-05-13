package com.goslogic.orion.orionapi.iam.presentation.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record TenantRequest(
        @NotBlank(message = "Name is required")
        String name,

        @NotBlank(message = "RUC is required")
        @Size(min = 11, max = 11, message = "RUC must be exactly 11 digits")
        String ruc
) {}
