package com.goslogic.orion.orionapi.fleet.presentation.dto;

import com.goslogic.orion.orionapi.fleet.domain.model.Driver;
import com.goslogic.orion.orionapi.fleet.domain.model.DriverStatus;

import java.time.LocalDate;

public record DriverResponse(
        Long id,
        Long userId,
        Long tenantId,
        String licenseNumber,
        String licenseCategory,
        LocalDate licenseExpiry,
        DriverStatus status
) {
    public static DriverResponse from(Driver d) {
        return new DriverResponse(d.getId(), d.getUserId(), d.getTenantId(),
                d.getLicenseNumber(), d.getLicenseCategory(),
                d.getLicenseExpiry(), d.getStatus());
    }
}
