# Order Management System – Microservices Architecture

A production-style **Order Management System** built using **Java 17, Spring Boot, Spring Cloud, MySQL, Kafka, Redis, Docker, Eureka, API Gateway, JWT Security, Feign Client, Swagger, Validation, and Global Exception Handling**.

This project is designed to demonstrate practical microservices concepts used in real backend systems such as authentication, product management, inventory validation, order processing, payment handling, and notification logging.

---

## 1. Project Overview

The system allows customers to register, login, browse products, check inventory, place orders, process payments, and trigger notifications.

The project follows a distributed microservices architecture where each service has a separate responsibility, database, and API layer.

---

## 2. Architecture

```text
Client / Postman / Swagger
        |
        v
API Gateway :8080
        |
        +--> Auth Service :8081
        +--> Product Service :8082
        +--> Inventory Service :8083
        +--> Order Service :8084
        +--> Payment Service :8085
        +--> Notification Service :8086
        |
        v
Eureka Discovery Server :8761
```

---

## 3. Microservices

| Service | Port | Responsibility |
|---|---:|---|
| discovery-server | 8761 | Service registry using Eureka |
| api-gateway | 8080 | Central routing and JWT validation |
| auth-service | 8081 | User registration, login, JWT generation, role-based security |
| product-service | 8082 | Product catalog management |
| inventory-service | 8083 | Stock creation, lookup, and stock reduction |
| order-service | 8084 | Order placement and inventory integration |
| payment-service | 8085 | Payment processing and transaction generation |
| notification-service | 8086 | Notification logging and Kafka consumer structure |

---

## 4. Tech Stack

| Category | Technology |
|---|---|
| Language | Java 17 |
| Framework | Spring Boot 3 |
| Microservices | Spring Cloud, Eureka, API Gateway |
| Security | Spring Security, JWT |
| Database | MySQL |
| ORM | Spring Data JPA, Hibernate |
| Communication | REST, OpenFeign |
| Messaging | Kafka |
| Caching | Redis / Caffeine structure |
| Documentation | Swagger / OpenAPI |
| Containerization | Docker, Docker Compose |
| Build Tool | Maven |
| Testing Tool | Postman |

---

## 5. Key Features

- Multi-module Maven microservices project
- Service discovery using Eureka
- Centralized routing using API Gateway
- JWT-based authentication
- Role-based authorization
- Separate database per service
- Product CRUD operations
- Inventory stock management
- Order placement with inventory validation
- Payment transaction processing
- Notification logging
- Kafka-ready notification consumer
- Redis/cache-ready product service
- Swagger API documentation
- Docker Compose based infrastructure
- Global exception handling
- Request validation using Jakarta Validation
- Clean layered architecture

---

## 6. Folder Structure

```text
Order-Management-System/
│
├── discovery-server/
├── api-gateway/
├── auth-service/
├── product-service/
├── inventory-service/
├── order-service/
├── payment-service/
├── notification-service/
│
├── postman/
│   └── Order-Management-System.postman_collection.json
│
├── docker-compose.yml
├── pom.xml
└── README.md
```

---

## 7. Prerequisites

Install the following:

- Java 17+
- Maven 3.9+
- MySQL or Docker
- Docker Desktop
- Postman
- Git

Check versions:

```bash
java -version
mvn -version
docker --version
```

---

## 8. Database Setup

If running services locally without Docker, create these databases manually:

```sql
CREATE DATABASE auth_db;
CREATE DATABASE product_db;
CREATE DATABASE inventory_db;
CREATE DATABASE order_db;
CREATE DATABASE payment_db;
CREATE DATABASE notification_db;
```

Update MySQL username/password in each service `application.yml` if required.

---

## 9. Build Project

From root folder:

```bash
mvn clean install
```

To skip tests:

```bash
mvn clean install -DskipTests
```

---

## 10. Run Services Locally

Start services in this order:

### 1. Discovery Server

```bash
cd discovery-server
mvn spring-boot:run
```

URL:

```text
http://localhost:8761
```

### 2. API Gateway

```bash
cd api-gateway
mvn spring-boot:run
```

URL:

```text
http://localhost:8080
```

### 3. Auth Service

```bash
cd auth-service
mvn spring-boot:run
```

Swagger:

```text
http://localhost:8081/swagger-ui/index.html
```

### 4. Product Service

```bash
cd product-service
mvn spring-boot:run
```

Swagger:

```text
http://localhost:8082/swagger-ui/index.html
```

### 5. Inventory Service

```bash
cd inventory-service
mvn spring-boot:run
```

Swagger:

```text
http://localhost:8083/swagger-ui/index.html
```

### 6. Order Service

```bash
cd order-service
mvn spring-boot:run
```

Swagger:

```text
http://localhost:8084/swagger-ui/index.html
```

### 7. Payment Service

```bash
cd payment-service
mvn spring-boot:run
```

Swagger:

```text
http://localhost:8085/swagger-ui/index.html
```

### 8. Notification Service

```bash
cd notification-service
mvn spring-boot:run
```

Swagger:

```text
http://localhost:8086/swagger-ui/index.html
```

---

## 11. Run Using Docker Compose

Build project first:

```bash
mvn clean package -DskipTests
```

Run all services:

```bash
docker compose up --build
```

Stop all services:

```bash
docker compose down
```

---

## 12. API Flow

Recommended testing flow:

```text
1. Register user
2. Login user and copy JWT token
3. Create product
4. Add inventory for product SKU
5. Place order
6. Process payment
7. Send notification
```

---

## 13. Main API Endpoints

### Auth Service

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/auth/register` | Register user |
| POST | `/api/auth/login` | Login and get JWT |
| GET | `/api/users/profile` | Get logged-in user profile |
| GET | `/api/admin/dashboard` | Admin-only endpoint |

### Product Service

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/products` | Create product |
| GET | `/api/products` | Get active products |
| GET | `/api/products/{sku}` | Get product by SKU |
| PUT | `/api/products/{sku}` | Update product |
| DELETE | `/api/products/{sku}` | Deactivate product |

### Inventory Service

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/inventory` | Add or update stock |
| GET | `/api/inventory/{sku}` | Get stock by SKU |
| PUT | `/api/inventory/{sku}/reduce?quantity=1` | Reduce stock |

### Order Service

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/orders` | Place order |
| GET | `/api/orders/{orderNumber}` | Get order by order number |
| GET | `/api/orders/customer/{email}` | Get customer orders |

### Payment Service

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/payments` | Process payment |
| GET | `/api/payments/{transactionId}` | Get payment details |

### Notification Service

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/notifications` | Send notification |
| GET | `/api/notifications/{recipient}` | Get notifications by recipient |

---

## 14. Sample Requests

### Register

```json
{
  "fullName": "Nitish Kumar",
  "email": "nitish@gmail.com",
  "password": "password123"
}
```

### Login

```json
{
  "email": "nitish@gmail.com",
  "password": "password123"
}
```

### Create Product

```json
{
  "sku": "IPHONE-15",
  "name": "iPhone 15",
  "description": "Apple iPhone 15 128GB",
  "price": 79999.00
}
```

### Add Inventory

```json
{
  "sku": "IPHONE-15",
  "quantity": 50
}
```

### Place Order

```json
{
  "customerEmail": "nitish@gmail.com",
  "sku": "IPHONE-15",
  "quantity": 2,
  "unitPrice": 79999.00
}
```

### Process Payment

```json
{
  "orderNumber": "ORD-12345678",
  "amount": 159998.00
}
```

### Send Notification

```json
{
  "recipient": "nitish@gmail.com",
  "subject": "Order Confirmation",
  "message": "Your order has been placed successfully."
}
```

---

## 15. Authentication

The `auth-service` generates JWT token after login.

For secured APIs, pass token in header:

```text
Authorization: Bearer <JWT_TOKEN>
```

---

## 16. Swagger URLs

| Service | Swagger URL |
|---|---|
| Auth | http://localhost:8081/swagger-ui/index.html |
| Product | http://localhost:8082/swagger-ui/index.html |
| Inventory | http://localhost:8083/swagger-ui/index.html |
| Order | http://localhost:8084/swagger-ui/index.html |
| Payment | http://localhost:8085/swagger-ui/index.html |
| Notification | http://localhost:8086/swagger-ui/index.html |

---

## 17. Postman Collection

Import this file into Postman:

```text
postman/Order-Management-System.postman_collection.json
```

Set environment variables if needed:

```text
gatewayUrl = http://localhost:8080
authUrl = http://localhost:8081
productUrl = http://localhost:8082
inventoryUrl = http://localhost:8083
orderUrl = http://localhost:8084
paymentUrl = http://localhost:8085
notificationUrl = http://localhost:8086
token = JWT token after login
```

---

## 18. Important Notes

- First registered user becomes `ROLE_ADMIN`.
- Next users become `ROLE_CUSTOMER`.
- Product SKU should be unique.
- Inventory should exist before placing order.
- Order service calls Inventory service using Feign.
- Notification service includes Kafka consumer structure.
- Docker Compose provides MySQL, Redis, Kafka, and service containers.

---

## 19. Resume Description

**Order Management System – Microservices Architecture**

Built a distributed order management platform using Java 17, Spring Boot, Spring Cloud, Eureka, API Gateway, JWT Security, MySQL, Kafka, Redis, Docker, Feign Client, and Swagger. Implemented authentication, product catalog, inventory management, order processing, payment workflow, notification handling, service discovery, centralized routing, validation, exception handling, and containerized deployment.

---

## 20. Interview Explanation

This project demonstrates:

- Microservice decomposition
- API Gateway pattern
- Service discovery using Eureka
- JWT authentication and role-based authorization
- Database per service pattern
- Synchronous communication using Feign Client
- Event-driven readiness using Kafka
- Containerization using Docker Compose
- Clean layered architecture
- Real-world order lifecycle design

---

## 21. Future Improvements

- Add centralized config server
- Add distributed tracing using Zipkin
- Add centralized logging using ELK
- Add Kubernetes manifests
- Add Jenkins pipeline
- Add refresh token support
- Add payment failure rollback flow
- Add circuit breaker fallback methods
- Add integration tests with Testcontainers
