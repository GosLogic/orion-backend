package com.goslogic.orion.orionapi.fleet.domain.repository;

import com.goslogic.orion.orionapi.fleet.domain.model.Vehicle;
import com.goslogic.orion.orionapi.fleet.domain.model.VehicleStatus;

import java.util.List;
import java.util.Optional;

public interface VehicleRepository {
    Vehicle save(Vehicle vehicle);
    Optional<Vehicle> findById(Long id);
    List<Vehicle> findAll();
    List<Vehicle> findByTenantId(Long tenantId);
    List<Vehicle> findByStatus(VehicleStatus status);
    void deleteById(Long id);
    boolean existsById(Long id);
    boolean existsByPlate(String plate);
}
