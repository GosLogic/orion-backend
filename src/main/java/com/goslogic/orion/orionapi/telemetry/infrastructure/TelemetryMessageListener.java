package com.goslogic.orion.orionapi.telemetry.infrastructure;

import org.springframework.stereotype.Component;

/**
 * TelemetryMessageListener — Event Handler (C4 infrastructure component).
 * TODO: Wire to @JmsListener or @RabbitListener consuming from MessageBroker.
 * Receives bursts of GPS coordinates from the mobile app and delegates
 * to TelemetryBusinessService for processing.
 */
@Component
public class TelemetryMessageListener {

    public void onGpsEvent(String rawPayload) {
        // TODO: deserialize rawPayload and call telemetryBusinessService.processCoordinates(...)
    }
}
