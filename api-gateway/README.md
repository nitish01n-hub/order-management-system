# API Gateway

The `api-gateway` is the centralized entry point for all client requests.

## Responsibilities

- Route requests to microservices
- Validate JWT token for secured routes
- Allow public auth routes
- Integrate with Eureka service discovery

## Port

```text
8080
```

## Main Technologies

- Spring Cloud Gateway
- Spring Security WebFlux
- JWT
- Eureka Client

## Routes

| Route | Target Service |
|---|---|
| `/api/auth/**` | auth-service |
| `/api/products/**` | product-service |
| `/api/inventory/**` | inventory-service |
| `/api/orders/**` | order-service |
| `/api/payments/**` | payment-service |
| `/api/notifications/**` | notification-service |

## Example URLs

```text
http://localhost:8080/api/auth/register
http://localhost:8080/api/products
http://localhost:8080/api/orders
```

## Run

```bash
mvn clean install
mvn spring-boot:run
```
