package com.goslogic.orion.orionapi.dispatch.domain.repository;

import com.goslogic.orion.orionapi.dispatch.domain.model.RouteSheet;

import java.util.List;
import java.util.Optional;

public interface RouteSheetRepository {
    RouteSheet save(RouteSheet routeSheet);
    Optional<RouteSheet> findById(Long id);
    List<RouteSheet> findAll();
    List<RouteSheet> findByTenantId(Long tenantId);
    void deleteById(Long id);
    boolean existsById(Long id);
}
