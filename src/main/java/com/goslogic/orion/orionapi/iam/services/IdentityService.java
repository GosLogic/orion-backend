package com.goslogic.orion.orionapi.iam.services;

import com.goslogic.orion.orionapi.iam.domain.model.User;

public interface IdentityService {
    User register(Long tenantId, String email, String password, String firstName, String lastName);
    User authenticate(String email, String password);
    User findById(Long id);
}
