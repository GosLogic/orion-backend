package com.goslogic.orion.orionapi.notification.infrastructure;

import org.springframework.stereotype.Component;

/**
 * EmailAdapter — Infrastructure Adapter / ACL for SendGrid (C4).
 * TODO: Implement email sending via SendGrid REST API using RestClient.
 * Encapsulates the external email provider so NotificationDispatcher
 * remains provider-agnostic.
 */
@Component
public class EmailAdapter {

    public void send(String to, String subject, String htmlBody) {
        // TODO: POST to SendGrid /v3/mail/send
        throw new UnsupportedOperationException("EmailAdapter is a stub — wire to SendGrid in production");
    }
}
