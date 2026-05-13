package com.goslogic.orion.orionapi.shared.domain;

public record TenantId(Long value) {

    public TenantId {
        if (value == null || value <= 0) {
            throw new DomainException("TenantId must be a positive number");
        }
    }
}
