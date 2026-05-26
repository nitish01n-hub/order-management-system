# Order Service

Port: `8084`

## APIs

- `POST /api/orders`
- `GET /api/orders/{orderNumber}`
- `GET /api/orders/customer/{customerEmail}`

## Swagger

```text
http://localhost:8084/swagger-ui/index.html
```

## Database

```sql
CREATE DATABASE order_db;
```

## Dependency

Inventory service should be running on port `8083`.

## Run

```bash
mvn clean install
mvn spring-boot:run
```
