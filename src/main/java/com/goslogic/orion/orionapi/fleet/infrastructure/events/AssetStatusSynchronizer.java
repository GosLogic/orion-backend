package com.goslogic.orion.orionapi.fleet.infrastructure.events;

import com.goslogic.orion.orionapi.fleet.domain.model.VehicleStatus;
import com.goslogic.orion.orionapi.fleet.services.AssetManagerService;
import org.springframework.stereotype.Component;

/**
 * AssetStatusSynchronizer — Event Handler (C4 infrastructure component).
 * Listens to external events (e.g. from MessageBroker via ActiveMQ) and updates
 * asset statuses accordingly.
 * In this demo, the method is called directly; in production wire to a
 * @JmsListener or @RabbitListener.
 */
@Component
public class AssetStatusSynchronizer {

    private final AssetManagerService assetManagerService;

    public AssetStatusSynchronizer(AssetManagerService assetManagerService) {
        this.assetManagerService = assetManagerService;
    }

    public void onAssetEvent(Long vehicleId, String eventType) {
        // TODO: parse eventType and map to VehicleStatus transition
        // Example: "TRIP_STARTED" -> ON_ROUTE, "TRIP_COMPLETED" -> AVAILABLE
    }
}
