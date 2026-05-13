package com.goslogic.orion.orionapi.fleet.services;

import com.goslogic.orion.orionapi.fleet.domain.model.Driver;
import com.goslogic.orion.orionapi.fleet.domain.model.Vehicle;
import com.goslogic.orion.orionapi.fleet.domain.model.VehicleStatus;

import java.math.BigDecimal;
import java.util.List;

public interface AssetManagerService {
    // Vehicles
    Vehicle createVehicle(Long tenantId, Long vehicleTypeId, String plate, String brand,
                          String model, Integer year, BigDecimal loadCapacityTn);
    Vehicle findVehicleById(Long id);
    List<Vehicle> findAllVehicles();
    Vehicle updateVehicle(Long id, String brand, String model, Integer year, BigDecimal loadCapacityTn);
    Vehicle changeVehicleStatus(Long id, VehicleStatus newStatus);
    void deleteVehicle(Long id);

    // Drivers
    Driver createDriver(Long tenantId, Long userId, String licenseNumber, String licenseCategory);
    Driver findDriverById(Long id);
    List<Driver> findAllDrivers();
    Driver updateDriver(Long id, String licenseNumber, String licenseCategory);
    void deleteDriver(Long id);
}
