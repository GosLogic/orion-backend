package com.goslogic.orion.orionapi.fleet.services.impl;

import com.goslogic.orion.orionapi.fleet.domain.model.Driver;
import com.goslogic.orion.orionapi.fleet.domain.model.Vehicle;
import com.goslogic.orion.orionapi.fleet.domain.model.VehicleStatus;
import com.goslogic.orion.orionapi.fleet.domain.repository.DriverRepository;
import com.goslogic.orion.orionapi.fleet.domain.repository.VehicleRepository;
import com.goslogic.orion.orionapi.fleet.services.AssetManagerService;
import com.goslogic.orion.orionapi.shared.domain.DomainException;
import com.goslogic.orion.orionapi.shared.domain.NotFoundException;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class AssetManagerServiceImpl implements AssetManagerService {

    private final VehicleRepository vehicleRepository;
    private final DriverRepository driverRepository;

    public AssetManagerServiceImpl(VehicleRepository vehicleRepository, DriverRepository driverRepository) {
        this.vehicleRepository = vehicleRepository;
        this.driverRepository = driverRepository;
    }

    @Override
    public Vehicle createVehicle(Long tenantId, Long vehicleTypeId, String plate, String brand,
                                  String model, Integer year, BigDecimal loadCapacityTn) {
        if (vehicleRepository.existsByPlate(plate)) {
            throw new DomainException("Vehicle with plate '" + plate + "' already exists");
        }
        Vehicle vehicle = new Vehicle(null, tenantId, vehicleTypeId, plate, brand, model, year, loadCapacityTn);
        return vehicleRepository.save(vehicle);
    }

    @Override
    public Vehicle findVehicleById(Long id) {
        return vehicleRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Vehicle", id));
    }

    @Override
    public List<Vehicle> findAllVehicles() {
        return vehicleRepository.findAll();
    }

    @Override
    public Vehicle updateVehicle(Long id, String brand, String model, Integer year, BigDecimal loadCapacityTn) {
        Vehicle vehicle = findVehicleById(id);
        vehicle.setBrand(brand);
        vehicle.setModel(model);
        vehicle.setYear(year);
        vehicle.setLoadCapacityTn(loadCapacityTn);
        return vehicleRepository.save(vehicle);
    }

    @Override
    public Vehicle changeVehicleStatus(Long id, VehicleStatus newStatus) {
        Vehicle vehicle = findVehicleById(id);
        vehicle.setStatus(newStatus);
        return vehicleRepository.save(vehicle);
    }

    @Override
    public void deleteVehicle(Long id) {
        if (!vehicleRepository.existsById(id)) {
            throw new NotFoundException("Vehicle", id);
        }
        vehicleRepository.deleteById(id);
    }

    @Override
    public Driver createDriver(Long tenantId, Long userId, String licenseNumber, String licenseCategory) {
        Driver driver = new Driver(null, userId, tenantId, licenseNumber, licenseCategory);
        return driverRepository.save(driver);
    }

    @Override
    public Driver findDriverById(Long id) {
        return driverRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Driver", id));
    }

    @Override
    public List<Driver> findAllDrivers() {
        return driverRepository.findAll();
    }

    @Override
    public Driver updateDriver(Long id, String licenseNumber, String licenseCategory) {
        Driver driver = findDriverById(id);
        driver.setLicenseNumber(licenseNumber);
        driver.setLicenseCategory(licenseCategory);
        return driverRepository.save(driver);
    }

    @Override
    public void deleteDriver(Long id) {
        if (!driverRepository.existsById(id)) {
            throw new NotFoundException("Driver", id);
        }
        driverRepository.deleteById(id);
    }
}
