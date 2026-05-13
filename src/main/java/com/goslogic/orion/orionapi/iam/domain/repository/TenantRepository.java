package com.goslogic.orion.orionapi.iam.domain.repository;

import com.goslogic.orion.orionapi.iam.domain.model.Tenant;

import java.util.List;
import java.util.Optional;

public interface TenantRepository {
    Tenant save(Tenant tenant);
    Optional<Tenant> findById(Long id);
    List<Tenant> findAll();
    void deleteById(Long id);
    boolean existsById(Long id);
}
