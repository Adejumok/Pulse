package com.example.notification.producer;

import com.example.notification.config.KafkaTopics;
import com.example.notification.event.NotificationEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class NotificationProducer {

    private static final Logger log = LoggerFactory.getLogger(NotificationProducer.class);

    private final KafkaTemplate<String, NotificationEvent> kafkaTemplate;

    public NotificationProducer(KafkaTemplate<String, NotificationEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publish(NotificationEvent event) {
        // Keyed by userId: all events for the same user land on the same partition,
        // guaranteeing per-user ordering. Without a key Kafka round-robins across
        // partitions and ordering is not guaranteed.
        kafkaTemplate.send(KafkaTopics.NOTIFICATIONS, event.userId(), event)
                .whenComplete((result, ex) -> {
                    if (ex != null) {
                        log.error("Failed to publish event {} for user {}",
                                event.eventId(), event.userId(), ex);
                    } else {
                        log.info("Published event {} for user {} to partition {} offset {}",
                                event.eventId(),
                                event.userId(),
                                result.getRecordMetadata().partition(),
                                result.getRecordMetadata().offset());
                    }
                });
    }
}
