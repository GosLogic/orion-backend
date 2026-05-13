package com.goslogic.orion.orionapi.dispatch.domain.model;

import java.time.Instant;

public class TripStop {

    private Long id;
    private Long routeSheetId;
    private Long locationId;
    private int stopOrder;
    private StopStatus status;
    private Instant arrivalTime;
    private Instant departureTime;
    private Instant estimatedArrival;

    public TripStop() {}

    public TripStop(Long id, Long routeSheetId, Long locationId, int stopOrder) {
        this.id = id;
        this.routeSheetId = routeSheetId;
        this.locationId = locationId;
        this.stopOrder = stopOrder;
        this.status = StopStatus.PENDING;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getRouteSheetId() { return routeSheetId; }
    public void setRouteSheetId(Long routeSheetId) { this.routeSheetId = routeSheetId; }

    public Long getLocationId() { return locationId; }
    public void setLocationId(Long locationId) { this.locationId = locationId; }

    public int getStopOrder() { return stopOrder; }
    public void setStopOrder(int stopOrder) { this.stopOrder = stopOrder; }

    public StopStatus getStatus() { return status; }
    public void setStatus(StopStatus status) { this.status = status; }

    public Instant getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(Instant arrivalTime) { this.arrivalTime = arrivalTime; }

    public Instant getDepartureTime() { return departureTime; }
    public void setDepartureTime(Instant departureTime) { this.departureTime = departureTime; }

    public Instant getEstimatedArrival() { return estimatedArrival; }
    public void setEstimatedArrival(Instant estimatedArrival) { this.estimatedArrival = estimatedArrival; }
}
