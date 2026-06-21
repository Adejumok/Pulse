package com.example.notification.handler;

import com.example.notification.event.NotificationEvent;
import com.example.notification.model.NotificationChannel;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class InAppNotificationHandler implements NotificationHandler {

    private static final Logger log = LoggerFactory.getLogger(InAppNotificationHandler.class);

    @Override
    public NotificationChannel supportedChannel() {
        return NotificationChannel.IN_APP;
    }

    @Override
    public void handle(NotificationEvent event) {
        // TODO: replace with real in-app delivery (websocket push, feed insert, etc.)
        log.info("[IN_APP] Delivering to user {} -> \"{}\" (eventId={})",
                event.userId(), event.message(), event.eventId());
    }
}
