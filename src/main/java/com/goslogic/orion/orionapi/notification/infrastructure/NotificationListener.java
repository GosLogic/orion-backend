package com.goslogic.orion.orionapi.notification.infrastructure;

import org.springframework.stereotype.Component;

/**
 * NotificationListener — Event Handler (C4 infrastructure component).
 * TODO: Wire to @JmsListener or @RabbitListener to consume critical alerts
 * (geofence breaches, maintenance alerts) from the MessageBroker.
 */
@Component
public class NotificationListener {

    public void onCriticalAlert(String alertPayload) {
        // TODO: parse alertPayload and call notificationDispatcher.dispatch(...)
    }
}
