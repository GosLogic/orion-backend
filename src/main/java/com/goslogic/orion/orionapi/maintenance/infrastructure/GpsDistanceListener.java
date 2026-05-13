package com.goslogic.orion.orionapi.maintenance.infrastructure;

import org.springframework.stereotype.Component;

/**
 * GpsDistanceListener — Event Handler (C4 infrastructure component).
 * TODO: Wire to @JmsListener or @RabbitListener.
 * Receives accumulated distance events from TelemetryService to update
 * the virtual odometer and trigger preventive maintenance alerts.
 */
@Component
public class GpsDistanceListener {

    public void onDistanceAccumulated(Long vehicleId, double distanceKm) {
        // TODO: call maintenanceBusinessService.updateOdometerUsage(vehicleId, distanceKm)
    }
}
