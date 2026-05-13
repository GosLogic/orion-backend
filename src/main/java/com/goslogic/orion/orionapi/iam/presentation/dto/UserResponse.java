package com.goslogic.orion.orionapi.iam.presentation.dto;

import com.goslogic.orion.orionapi.iam.domain.model.User;

import java.time.Instant;

public record UserResponse(
        Long id,
        Long tenantId,
        String email,
        String firstName,
        String lastName,
        boolean active,
        Instant createdAt
) {
    public static UserResponse from(User user) {
        return new UserResponse(
                user.getId(),
                user.getTenantId(),
                user.getEmail(),
                user.getFirstName(),
                user.getLastName(),
                user.isActive(),
                user.getCreatedAt()
        );
    }
}
