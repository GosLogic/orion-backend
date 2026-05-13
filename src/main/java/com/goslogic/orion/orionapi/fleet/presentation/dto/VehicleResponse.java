package com.goslogic.orion.orionapi.fleet.presentation.dto;

import com.goslogic.orion.orionapi.fleet.domain.model.Vehicle;
import com.goslogic.orion.orionapi.fleet.domain.model.VehicleStatus;

import java.math.BigDecimal;
import java.time.Instant;

public record VehicleResponse(
        Long id,
        Long tenantId,
        Long vehicleTypeId,
        String plate,
        String brand,
        String model,
        Integer year,
        BigDecimal loadCapacityTn,
        VehicleStatus status,
        BigDecimal virtualOdometer,
        Instant createdAt
) {
    public static VehicleResponse from(Vehicle v) {
        return new VehicleResponse(v.getId(), v.getTenantId(), v.getVehicleTypeId(),
                v.getPlate(), v.getBrand(), v.getModel(), v.getYear(),
                v.getLoadCapacityTn(), v.getStatus(), v.getVirtualOdometer(), v.getCreatedAt());
    }
}
