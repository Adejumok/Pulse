package com.example.notification.event;

import com.example.notification.model.NotificationChannel;

import java.time.Instant;
import java.util.UUID;

/**
 * The Kafka payload. Carries an id + timestamp now -- cheap to add today,
 * expensive to retrofit once consumers depend on the schema.
 */
public record NotificationEvent(
        String eventId,
        String userId,
        String message,
        NotificationChannel channel,
        Instant occurredAt
) {

    public static NotificationEvent of(String userId, String message, NotificationChannel channel) {
        return new NotificationEvent(
                UUID.randomUUID().toString(),
                userId,
                message,
                channel,
                Instant.now()
        );
    }
}
