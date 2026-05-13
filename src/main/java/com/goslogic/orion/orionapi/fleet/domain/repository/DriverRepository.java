package com.goslogic.orion.orionapi.fleet.domain.repository;

import com.goslogic.orion.orionapi.fleet.domain.model.Driver;

import java.util.List;
import java.util.Optional;

public interface DriverRepository {
    Driver save(Driver driver);
    Optional<Driver> findById(Long id);
    List<Driver> findAll();
    List<Driver> findByTenantId(Long tenantId);
    void deleteById(Long id);
    boolean existsById(Long id);
}
