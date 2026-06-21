package com.example.notification.handler;

import com.example.notification.event.NotificationEvent;
import com.example.notification.model.NotificationChannel;

/**
 * One implementation per channel. The consumer dispatches to whichever handler
 * matches the event's channel. Adding SMS later means adding a new @Component,
 * not touching the consumer.
 */
public interface NotificationHandler {

    NotificationChannel supportedChannel();

    void handle(NotificationEvent event);
}
