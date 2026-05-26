# Notification Service

The `notification-service` stores notification records and includes Kafka consumer structure for order event notifications.

## Responsibilities

- Send notification manually through REST API
- Store notification records
- Fetch notifications by recipient
- Consume Kafka order events using `order-events` topic

## Port

```text
8086
```

## Database

```text
notification_db
```

## Main Technologies

- Java 17
- Spring Boot
- Spring Data JPA
- MySQL
- Spring Kafka
- Eureka Client
- Swagger/OpenAPI
- Jakarta Validation

## APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/notifications` | Send notification |
| GET | `/api/notifications/{recipient}` | Get notifications by recipient |

## Kafka

Consumer topic:

```text
order-events
```

Consumer group:

```text
notification-service-group
```

## Sample Request

```json
{
  "recipient": "nitish@gmail.com",
  "subject": "Order Confirmation",
  "message": "Your order has been placed successfully."
}
```

## Swagger

```text
http://localhost:8086/swagger-ui/index.html
```

## Run

```bash
mvn clean install
mvn spring-boot:run
```
