package com.goslogic.orion.orionapi.iam.presentation.dto;

import com.goslogic.orion.orionapi.iam.domain.model.Tenant;
import com.goslogic.orion.orionapi.iam.domain.model.TenantStatus;

import java.time.Instant;

public record TenantResponse(
        Long id,
        String name,
        String ruc,
        TenantStatus status,
        Instant createdAt
) {
    public static TenantResponse from(Tenant tenant) {
        return new TenantResponse(
                tenant.getId(),
                tenant.getName(),
                tenant.getRuc(),
                tenant.getStatus(),
                tenant.getCreatedAt()
        );
    }
}
