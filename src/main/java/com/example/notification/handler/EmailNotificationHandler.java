package com.example.notification.handler;

import com.example.notification.event.NotificationEvent;
import com.example.notification.model.NotificationChannel;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class EmailNotificationHandler implements NotificationHandler {

    private static final Logger log = LoggerFactory.getLogger(EmailNotificationHandler.class);

    @Override
    public NotificationChannel supportedChannel() {
        return NotificationChannel.EMAIL;
    }

    @Override
    public void handle(NotificationEvent event) {
        // TODO: replace with real email provider integration (SES, SendGrid, etc.)
        log.info("[EMAIL] Sending to user {} -> \"{}\" (eventId={})",
                event.userId(), event.message(), event.eventId());
    }
}
