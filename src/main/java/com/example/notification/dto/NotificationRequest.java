package com.example.notification.dto;

import com.example.notification.model.NotificationChannel;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * Inbound REST payload. Kept separate from NotificationEvent (the Kafka payload)
 * on purpose -- the API contract and the wire format are allowed to diverge
 * (the event carries an id/timestamp the API caller never needs to supply).
 */
public record NotificationRequest(

        @NotBlank(message = "userId must not be blank")
        String userId,

        @NotBlank(message = "message must not be blank")
        String message,

        @NotNull(message = "channel must be EMAIL or IN_APP")
        NotificationChannel channel
) {
}
