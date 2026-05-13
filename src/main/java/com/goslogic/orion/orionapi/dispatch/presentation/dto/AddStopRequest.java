package com.goslogic.orion.orionapi.dispatch.presentation.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record AddStopRequest(
        @NotNull(message = "Location ID is required")
        @Positive Long locationId
) {}
