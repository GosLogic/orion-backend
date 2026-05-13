package com.goslogic.orion.orionapi.dispatch.presentation.dto;

import com.goslogic.orion.orionapi.dispatch.domain.model.RouteSheet;
import com.goslogic.orion.orionapi.dispatch.domain.model.RouteSheetStatus;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

public record RouteSheetResponse(
        Long id,
        Long tenantId,
        LocalDate date,
        Long vehicleId,
        Long driverId,
        RouteSheetStatus status,
        Instant createdAt,
        List<TripStopResponse> stops
) {
    public static RouteSheetResponse from(RouteSheet r) {
        List<TripStopResponse> stopResponses = r.getStops().stream()
                .map(TripStopResponse::from)
                .toList();
        return new RouteSheetResponse(r.getId(), r.getTenantId(), r.getDate(),
                r.getVehicleId(), r.getDriverId(), r.getStatus(), r.getCreatedAt(), stopResponses);
    }
}
