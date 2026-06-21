package com.example.notification.consumer;

import com.example.notification.config.KafkaTopics;
import com.example.notification.event.NotificationEvent;
import com.example.notification.handler.NotificationHandler;
import com.example.notification.model.NotificationChannel;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

@Component
public class NotificationConsumer {

    private static final Logger log = LoggerFactory.getLogger(NotificationConsumer.class);

    private final Map<NotificationChannel, NotificationHandler> handlersByChannel;

    // Spring injects every NotificationHandler bean here. Add a new implementation
    // and it's automatically wired in -- no edits needed in this class.
    public NotificationConsumer(List<NotificationHandler> handlers) {
        this.handlersByChannel = new EnumMap<>(NotificationChannel.class);
        for (NotificationHandler handler : handlers) {
            handlersByChannel.put(handler.supportedChannel(), handler);
        }
    }

    @KafkaListener(topics = KafkaTopics.NOTIFICATIONS, groupId = "${spring.kafka.consumer.group-id}")
    public void consume(NotificationEvent event) {
        log.info("Consumed event {} for user {} channel {}",
                event.eventId(), event.userId(), event.channel());

        NotificationHandler handler = handlersByChannel.get(event.channel());
        if (handler == null) {
            log.warn("No handler registered for channel {} (eventId={}) - dropping",
                    event.channel(), event.eventId());
            return;
        }
        handler.handle(event);
    }
}
