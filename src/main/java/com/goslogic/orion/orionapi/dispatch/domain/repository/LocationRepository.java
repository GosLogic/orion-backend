package com.goslogic.orion.orionapi.dispatch.domain.repository;

import com.goslogic.orion.orionapi.dispatch.domain.model.Location;

import java.util.List;
import java.util.Optional;

public interface LocationRepository {
    Location save(Location location);
    Optional<Location> findById(Long id);
    List<Location> findAll();
    List<Location> findByTenantId(Long tenantId);
    void deleteById(Long id);
}
