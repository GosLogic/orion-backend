package com.goslogic.orion.orionapi.dispatch.infrastructure.clients;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.Map;

/**
 * FleetClient — Internal API Client (C4 infrastructure component).
 * In a real microservices deployment, this client queries the FleetService
 * over HTTP to check vehicle/driver availability before creating a route sheet.
 *
 * In this monolithic demo, DispatchBusinessServiceImpl uses the repositories
 * directly. This class is present to represent the C4 dependency and provide
 * the integration point when the services are split.
 */
@Component
public class FleetClient {

    private final RestClient restClient;

    public FleetClient(@Value("${fleet.service.url:http://localhost:8080/api}") String fleetServiceUrl) {
        this.restClient = RestClient.builder()
                .baseUrl(fleetServiceUrl)
                .build();
    }

    // TODO: call GET /v1/fleet/vehicles/{id} to verify vehicle availability
    public Map<String, Object> getVehicle(Long vehicleId) {
        throw new UnsupportedOperationException(
                "FleetClient.getVehicle is a stub — wire to FleetService HTTP endpoint in microservices mode");
    }

    // TODO: call GET /v1/fleet/drivers/{id} to verify driver availability
    public Map<String, Object> getDriver(Long driverId) {
        throw new UnsupportedOperationException(
                "FleetClient.getDriver is a stub — wire to FleetService HTTP endpoint in microservices mode");
    }
}
