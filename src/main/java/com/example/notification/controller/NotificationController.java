package com.example.notification.controller;

import com.example.notification.dto.NotificationRequest;
import com.example.notification.event.NotificationEvent;
import com.example.notification.producer.NotificationProducer;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    private final NotificationProducer producer;

    public NotificationController(NotificationProducer producer) {
        this.producer = producer;
    }

    @PostMapping
    public ResponseEntity<Map<String, String>> sendNotification(@Valid @RequestBody NotificationRequest request) {
        NotificationEvent event = NotificationEvent.of(
                request.userId(),
                request.message(),
                request.channel()
        );

        producer.publish(event);

        // 202: request accepted for async processing. A successful publish to Kafka
        // does not mean the notification has been delivered -- don't imply that.
        return ResponseEntity.status(HttpStatus.ACCEPTED)
                .body(Map.of(
                        "eventId", event.eventId(),
                        "status", "ACCEPTED"
                ));
    }
}
