package com.goslogic.orion.orionapi.fleet.domain.model;

import java.math.BigDecimal;
import java.time.Instant;

public class Vehicle {

    private Long id;
    private Long tenantId;
    private Long vehicleTypeId;
    private String plate;
    private String brand;
    private String model;
    private Integer year;
    private BigDecimal loadCapacityTn;
    private VehicleStatus status;
    private BigDecimal virtualOdometer;
    private Long defaultDriverId;
    private Instant createdAt;

    public Vehicle() {}

    public Vehicle(Long id, Long tenantId, Long vehicleTypeId, String plate,
                   String brand, String model, Integer year, BigDecimal loadCapacityTn) {
        this.id = id;
        this.tenantId = tenantId;
        this.vehicleTypeId = vehicleTypeId;
        this.plate = plate;
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.loadCapacityTn = loadCapacityTn;
        this.status = VehicleStatus.AVAILABLE;
        this.virtualOdometer = BigDecimal.ZERO;
        this.createdAt = Instant.now();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getTenantId() { return tenantId; }
    public void setTenantId(Long tenantId) { this.tenantId = tenantId; }

    public Long getVehicleTypeId() { return vehicleTypeId; }
    public void setVehicleTypeId(Long vehicleTypeId) { this.vehicleTypeId = vehicleTypeId; }

    public String getPlate() { return plate; }
    public void setPlate(String plate) { this.plate = plate; }

    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public Integer getYear() { return year; }
    public void setYear(Integer year) { this.year = year; }

    public BigDecimal getLoadCapacityTn() { return loadCapacityTn; }
    public void setLoadCapacityTn(BigDecimal loadCapacityTn) { this.loadCapacityTn = loadCapacityTn; }

    public VehicleStatus getStatus() { return status; }
    public void setStatus(VehicleStatus status) { this.status = status; }

    public BigDecimal getVirtualOdometer() { return virtualOdometer; }
    public void setVirtualOdometer(BigDecimal virtualOdometer) { this.virtualOdometer = virtualOdometer; }

    public Long getDefaultDriverId() { return defaultDriverId; }
    public void setDefaultDriverId(Long defaultDriverId) { this.defaultDriverId = defaultDriverId; }

    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}
