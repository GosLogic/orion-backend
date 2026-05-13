package com.goslogic.orion.orionapi.iam.presentation.dto;

public record TokenResponse(
        String token,
        String type,
        Long userId,
        Long tenantId
) {
    public static TokenResponse of(String token, Long userId, Long tenantId) {
        return new TokenResponse(token, "Bearer", userId, tenantId);
    }
}
