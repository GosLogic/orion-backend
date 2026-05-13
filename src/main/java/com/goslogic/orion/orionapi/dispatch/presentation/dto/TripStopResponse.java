package com.goslogic.orion.orionapi.dispatch.presentation.dto;

import com.goslogic.orion.orionapi.dispatch.domain.model.StopStatus;
import com.goslogic.orion.orionapi.dispatch.domain.model.TripStop;

import java.time.Instant;

public record TripStopResponse(
        Long id,
        Long routeSheetId,
        Long locationId,
        int stopOrder,
        StopStatus status,
        Instant estimatedArrival
) {
    public static TripStopResponse from(TripStop s) {
        return new TripStopResponse(s.getId(), s.getRouteSheetId(), s.getLocationId(),
                s.getStopOrder(), s.getStatus(), s.getEstimatedArrival());
    }
}
