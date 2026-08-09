# Notification Service

A Spring Boot application that accepts notification requests via REST and delivers them asynchronously through Kafka.

## How it works

```
POST /api/notifications
        │
        ▼
 NotificationController
        │
        ▼
 NotificationProducer ──► Kafka topic: notifications
                                        │
                                        ▼
                             NotificationConsumer
                                        │
                          ┌─────────────┴─────────────┐
                          ▼                           ▼
               EmailNotificationHandler    InAppNotificationHandler
```

## Prerequisites

- Java 21
- Maven
- Kafka running on `localhost:9092`

## Running Kafka locally

Download Kafka from https://kafka.apache.org/downloads, extract it, then run:

```bash
# 1. Generate a cluster ID
.\bin\windows\kafka-storage.bat random-uuid

# 2. Format storage (paste your UUID from step 1)
.\bin\windows\kafka-storage.bat format -t <your-uuid> -c .\config\server.properties --standalone

# 3. Start the broker
.\bin\windows\kafka-server-start.bat .\config\server.properties
```

On Mac/Linux, replace `.\bin\windows\` with `./bin/` and `.bat` with `.sh`.

## Running the app

```bash
mvn spring-boot:run
```

## API

### Send a notification

```
POST http://localhost:8080/api/notifications
Content-Type: application/json

{
  "userId": "u1",
  "message": "Hello!",
  "channel": "EMAIL"
}
```

`channel` accepts `EMAIL` or `IN_APP`.

**Response `202 Accepted`:**
```json
{
  "eventId": "3f6b1c2d-...",
  "status": "ACCEPTED"
}
```

**Response `400 Bad Request` (validation failure):**
```json
{
  "status": "VALIDATION_FAILED",
  "errors": {
    "channel": "channel must be EMAIL or IN_APP"
  }
}
```

### Swagger UI

```
http://localhost:8080/swagger-ui.html
```

## Project structure

```
src/main/java/com/example/notification/
├── controller/
│   ├── NotificationController.java      # POST /api/notifications
│   └── GlobalExceptionHandler.java      # 400 responses for validation errors
├── producer/
│   └── NotificationProducer.java        # Publishes events to Kafka
├── consumer/
│   └── NotificationConsumer.java        # Reads from Kafka, dispatches to handlers
├── handler/
│   ├── NotificationHandler.java         # Interface — one impl per channel
│   ├── EmailNotificationHandler.java    # Stub: logs only, replace with SES/SendGrid
│   └── InAppNotificationHandler.java    # Stub: logs only, replace with push/websocket
├── event/
│   └── NotificationEvent.java           # Kafka payload (userId, message, channel, timestamp)
├── dto/
│   └── NotificationRequest.java         # REST request body
├── model/
│   └── NotificationChannel.java         # Enum: EMAIL, IN_APP
└── config/
    ├── KafkaProducerConfig.java
    ├── KafkaConsumerConfig.java
    └── KafkaTopics.java
```

## Adding a new channel

1. Add the value to `NotificationChannel.java`
2. Create a new `@Component` that implements `NotificationHandler`
3. That's it — the consumer picks it up automatically

## Tech stack

| Layer | Technology |
|---|---|
| Framework | Spring Boot 4.1.0 |
| Messaging | Apache Kafka + spring-kafka 4.1.0 |
| Serialization | Jackson 3 (JacksonJsonSerializer/Deserializer) |
| Validation | Jakarta Bean Validation |
| API Docs | SpringDoc OpenAPI 3.0.3 (Swagger UI) |
| Java | 21 |
