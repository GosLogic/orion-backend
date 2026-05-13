package com.goslogic.orion.orionapi.iam.domain.repository;

import com.goslogic.orion.orionapi.iam.domain.model.User;

import java.util.List;
import java.util.Optional;

public interface UserRepository {
    User save(User user);
    Optional<User> findById(Long id);
    Optional<User> findByEmail(String email);
    List<User> findByTenantId(Long tenantId);
    void deleteById(Long id);
    boolean existsByEmail(String email);
}
