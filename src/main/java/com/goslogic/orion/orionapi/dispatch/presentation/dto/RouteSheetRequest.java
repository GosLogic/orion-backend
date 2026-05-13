package com.goslogic.orion.orionapi.dispatch.presentation.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.LocalDate;

public record RouteSheetRequest(
        @NotNull(message = "Tenant ID is required")
        @Positive Long tenantId,

        @NotNull(message = "Date is required")
        LocalDate date,

        @NotNull(message = "Vehicle ID is required")
        @Positive Long vehicleId,

        @NotNull(message = "Driver ID is required")
        @Positive Long driverId
) {}
