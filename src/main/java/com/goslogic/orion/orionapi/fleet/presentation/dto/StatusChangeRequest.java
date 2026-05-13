package com.goslogic.orion.orionapi.fleet.presentation.dto;

import com.goslogic.orion.orionapi.fleet.domain.model.VehicleStatus;
import jakarta.validation.constraints.NotNull;

public record StatusChangeRequest(
        @NotNull(message = "Status is required")
        VehicleStatus status
) {}
