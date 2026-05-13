package com.goslogic.orion.orionapi.dispatch.domain.model;

import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class RouteSheet {

    private Long id;
    private Long tenantId;
    private LocalDate date;
    private Long vehicleId;
    private Long driverId;
    private RouteSheetStatus status;
    private Instant createdAt;
    private List<TripStop> stops = new ArrayList<>();

    public RouteSheet() {}

    public RouteSheet(Long id, Long tenantId, LocalDate date, Long vehicleId, Long driverId) {
        this.id = id;
        this.tenantId = tenantId;
        this.date = date;
        this.vehicleId = vehicleId;
        this.driverId = driverId;
        this.status = RouteSheetStatus.DRAFT;
        this.createdAt = Instant.now();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getTenantId() { return tenantId; }
    public void setTenantId(Long tenantId) { this.tenantId = tenantId; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public Long getVehicleId() { return vehicleId; }
    public void setVehicleId(Long vehicleId) { this.vehicleId = vehicleId; }

    public Long getDriverId() { return driverId; }
    public void setDriverId(Long driverId) { this.driverId = driverId; }

    public RouteSheetStatus getStatus() { return status; }
    public void setStatus(RouteSheetStatus status) { this.status = status; }

    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }

    public List<TripStop> getStops() { return stops; }
    public void setStops(List<TripStop> stops) { this.stops = stops; }
}
