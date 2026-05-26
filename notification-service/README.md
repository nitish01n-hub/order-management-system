# Notification Service

Port: 8086

## APIs

- POST /api/notifications
- GET /api/notifications/{recipient}

## Kafka Consumer

Consumes from topic:

```text
order-events
```

## Database

```sql
CREATE DATABASE notification_db;
```

## Swagger

```text
http://localhost:8086/swagger-ui/index.html
```
