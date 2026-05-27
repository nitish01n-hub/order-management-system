# Order Management System – Microservices Architecture

![Java](https://img.shields.io/badge/Java-17-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.3.5-brightgreen)
![Spring Cloud](https://img.shields.io/badge/Spring%20Cloud-2023.0.3-blue)
![MySQL](https://img.shields.io/badge/MySQL-8-blue)
![Kafka](https://img.shields.io/badge/Kafka-EventDriven-black)
![Docker](https://img.shields.io/badge/Docker-Containerized-blue)
![Swagger](https://img.shields.io/badge/API-Swagger-green)
![CI](https://img.shields.io/badge/CI-GitHub%20Actions-success)

A production-style **Order Management System** built using **Java 17, Spring Boot, Spring Cloud, MySQL, Kafka, Redis, Docker, Eureka, API Gateway, JWT Security, OpenFeign, Swagger, Validation, and Global Exception Handling**.

This project demonstrates a real-world microservices backend architecture including authentication, product management, inventory validation, order processing, payment handling, notification flow, service discovery, centralized routing, and containerized infrastructure.

---

# Project Overview

The system allows users to:

- Register and login securely using JWT authentication
- Manage products and inventory
- Place customer orders
- Process payments
- Send notifications
- Access services through API Gateway
- Register services dynamically using Eureka Discovery Server

Each microservice owns its own database and responsibility, following microservices best practices.

---

# Architecture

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

# Project Screenshots

## Eureka Dashboard

All microservices successfully registered with Eureka Discovery Server.

![Eureka Dashboard](screenshots/eureka-all-services.png)

---

## Docker Infrastructure

Kafka, Zookeeper, Redis, and isolated MySQL containers running through Docker Compose.

![Docker Infrastructure](screenshots/docker-containers.png)

---

# Swagger Documentation

## Auth Service

![Auth Swagger](screenshots/auth-swagger.png)

---

## Product Service

![Product Swagger](screenshots/product-swagger.png)

---

## Inventory Service

![Inventory Swagger](screenshots/inventory-swagger.png)

---

## Order Service

![Order Swagger](screenshots/order-swagger.png)

---

## Payment Service

![Payment Swagger](screenshots/payment-swagger.png)

---

## Notification Service

![Notification Swagger](screenshots/notification-swagger.png)

---

# API Flow Screenshots

## User Registration

![Register API](screenshots/register-api.png)

---

## User Login With JWT

![Login API](screenshots/login-api-token.png)

---

## Create Product

![Create Product](screenshots/create-product-api.png)

---

## Add Inventory

![Add Inventory](screenshots/add-inventory-api.png)

---

## Place Order

![Place Order](screenshots/place-order-api.png)

---

## Process Payment

![Payment API](screenshots/payment-api.png)

---

## Send Notification

![Notification API](screenshots/notification-api.png)

---

# Microservices

| Service | Port | Responsibility |
|---|---:|---|
| discovery-server | 8761 | Eureka service registry |
| config-server | 8888 | Centralized configuration management |
| api-gateway | 8080 | Centralized routing and security |
| auth-service | 8081 | Authentication and JWT generation |
| product-service | 8082 | Product catalog management |
| inventory-service | 8083 | Inventory and stock management |
| order-service | 8084 | Order placement and inventory integration |
| payment-service | 8085 | Payment processing |
| notification-service | 8086 | Notification handling and Kafka consumer structure |

---

# Tech Stack

| Category | Technology |
|---|---|
| Language | Java 17 |
| Framework | Spring Boot 3 |
| Microservices | Spring Cloud |
| Service Discovery | Eureka Server |
| API Gateway | Spring Cloud Gateway |
| Security | Spring Security, JWT |
| Database | MySQL |
| ORM | Spring Data JPA, Hibernate |
| Inter-Service Communication | OpenFeign |
| Messaging | Kafka |
| Caching | Redis / Caffeine-ready structure |
| Documentation | Swagger / OpenAPI |
| Containerization | Docker, Docker Compose |
| Build Tool | Maven |
| CI/CD | GitHub Actions |
| Testing Tool | Postman |

---

# Key Features

- Multi-module Maven microservices architecture
- Eureka-based service discovery
- API Gateway centralized routing
- JWT-based authentication and authorization
- Separate database per microservice
- Product and inventory management
- Order lifecycle management
- Payment transaction processing
- Notification handling
- Kafka-ready event-driven structure
- Redis-ready caching support
- Swagger API documentation
- Dockerized infrastructure
- Request validation
- Global exception handling
- Layered clean architecture

---

# Folder Structure

```text
Order-Management-System/
│
├── discovery-server/
├── config-server/
├── api-gateway/
├── auth-service/
├── product-service/
├── inventory-service/
├── order-service/
├── payment-service/
├── notification-service/
│
├── screenshots/
├── postman/
│
├── docker-compose.yml
├── pom.xml
└── README.md
```

---

# Prerequisites

Install the following:

- Java 17+
- Maven 3.9+
- Docker Desktop
- MySQL
- Git
- Postman

Check installed versions:

```bash
java -version
mvn -version
docker --version
```

---

# Database Setup

Create databases manually if running locally without Docker:

```sql
CREATE DATABASE auth_db;
CREATE DATABASE product_db;
CREATE DATABASE inventory_db;
CREATE DATABASE order_db;
CREATE DATABASE payment_db;
CREATE DATABASE notification_db;
```

Update MySQL username/password inside each service `application.yml`.

---

# Build Project

From root folder:

```bash
mvn clean install
```

Skip tests if required:

```bash
mvn clean install -DskipTests
```

---

# Run Services Locally

Start services in this order:

## 1. Discovery Server

```bash
cd discovery-server
mvn spring-boot:run
```

Eureka Dashboard:

```text
http://localhost:8761
```

---

## 2. Config Server

```bash
cd config-server
mvn spring-boot:run
```

---

## 3. API Gateway

```bash
cd api-gateway
mvn spring-boot:run
```

Gateway URL:

```text
http://localhost:8080
```

---

## 4. Auth Service

```bash
cd auth-service
mvn spring-boot:run
```

Swagger:

```text
http://localhost:8081/swagger-ui/index.html
```

---

## 5. Product Service

```bash
cd product-service
mvn spring-boot:run
```

Swagger:

```text
http://localhost:8082/swagger-ui/index.html
```

---

## 6. Inventory Service

```bash
cd inventory-service
mvn spring-boot:run
```

Swagger:

```text
http://localhost:8083/swagger-ui/index.html
```

---

## 7. Order Service

```bash
cd order-service
mvn spring-boot:run
```

Swagger:

```text
http://localhost:8084/swagger-ui/index.html
```

---

## 8. Payment Service

```bash
cd payment-service
mvn spring-boot:run
```

Swagger:

```text
http://localhost:8085/swagger-ui/index.html
```

---

## 9. Notification Service

```bash
cd notification-service
mvn spring-boot:run
```

Swagger:

```text
http://localhost:8086/swagger-ui/index.html
```

---

# Run Using Docker Compose

Build all services first:

```bash
mvn clean package -DskipTests
```

Run complete infrastructure:

```bash
docker compose up --build
```

Stop containers:

```bash
docker compose down
```

---

# API Flow

Recommended testing order:

```text
1. Register user
2. Login and copy JWT token
3. Create product
4. Add inventory
5. Place order
6. Process payment
7. Send notification
```

---

# Main API Endpoints

## Auth Service

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/auth/register` | Register user |
| POST | `/api/auth/login` | Login and generate JWT |
| GET | `/api/users/profile` | Get authenticated profile |
| GET | `/api/admin/dashboard` | Admin-only endpoint |

---

## Product Service

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/products` | Create product |
| GET | `/api/products` | Get products |
| GET | `/api/products/{sku}` | Get product by SKU |
| PUT | `/api/products/{sku}` | Update product |
| DELETE | `/api/products/{sku}` | Deactivate product |

---

## Inventory Service

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/inventory` | Add stock |
| GET | `/api/inventory/{sku}` | Get stock |
| PUT | `/api/inventory/{sku}/reduce?quantity=1` | Reduce stock |

---

## Order Service

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/orders` | Place order |
| GET | `/api/orders/{orderNumber}` | Get order |
| GET | `/api/orders/customer/{email}` | Customer orders |

---

## Payment Service

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/payments` | Process payment |
| GET | `/api/payments/{transactionId}` | Get payment |

---

## Notification Service

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/notifications` | Send notification |
| GET | `/api/notifications/{recipient}` | Get notifications |

---

# Sample Requests

## Register

```json
{
  "fullName": "Nitish Kumar",
  "email": "nitish@gmail.com",
  "password": "password123"
}
```

---

## Login

```json
{
  "email": "nitish@gmail.com",
  "password": "password123"
}
```

---

## Create Product

```json
{
  "sku": "IPHONE-15",
  "name": "iPhone 15",
  "description": "Apple iPhone 15 128GB",
  "price": 79999.00
}
```

---

## Add Inventory

```json
{
  "sku": "IPHONE-15",
  "quantity": 50
}
```

---

## Place Order

```json
{
  "customerEmail": "nitish@gmail.com",
  "sku": "IPHONE-15",
  "quantity": 2,
  "unitPrice": 79999.00
}
```

---

## Process Payment

```json
{
  "orderNumber": "ORD-12345678",
  "amount": 159998.00
}
```

---

## Send Notification

```json
{
  "recipient": "nitish@gmail.com",
  "subject": "Order Confirmation",
  "message": "Your order has been placed successfully."
}
```

---

# Authentication

JWT token is generated after successful login.

Use token in secured APIs:

```text
Authorization: Bearer <JWT_TOKEN>
```

---

# Swagger URLs

| Service | URL |
|---|---|
| Auth Service | http://localhost:8081/swagger-ui/index.html |
| Product Service | http://localhost:8082/swagger-ui/index.html |
| Inventory Service | http://localhost:8083/swagger-ui/index.html |
| Order Service | http://localhost:8084/swagger-ui/index.html |
| Payment Service | http://localhost:8085/swagger-ui/index.html |
| Notification Service | http://localhost:8086/swagger-ui/index.html |

---

# Architecture Highlights

- Database-per-service architecture
- Eureka-based service discovery
- API Gateway centralized routing
- JWT stateless authentication
- OpenFeign inter-service communication
- Kafka-ready event-driven structure
- Dockerized infrastructure
- Redis-ready caching structure
- Layered clean architecture
- DTO and validation pattern
- Swagger API documentation
- GitHub Actions CI workflow

---

# CI/CD Pipeline

GitHub Actions workflow configured for automated Maven build validation.

Workflow file:

```text
.github/workflows/ci.yaml
```

---

# Resume Description

Designed and developed a distributed Order Management System using Java 17, Spring Boot, Spring Cloud, Eureka, API Gateway, JWT Security, MySQL, Kafka, Redis, Docker, OpenFeign, and Swagger. Implemented authentication, centralized routing, inventory validation, order lifecycle management, payment processing, notification handling, service discovery, exception handling, request validation, and containerized deployment using Docker Compose. Integrated CI workflow using GitHub Actions and followed microservices best practices including database-per-service architecture and inter-service communication.

---

# Interview Explanation

This project demonstrates:

- Microservice decomposition
- API Gateway pattern
- Service discovery using Eureka
- JWT authentication and role-based authorization
- Database-per-service architecture
- Feign Client inter-service communication
- Kafka-ready asynchronous design
- Docker containerization
- Distributed backend system design
- Real-world order lifecycle implementation

---

# Future Improvements

- Add centralized logging using ELK
- Add distributed tracing using Zipkin
- Add Kubernetes manifests
- Add Jenkins deployment pipeline
- Add refresh token support
- Add payment rollback flow
- Add Resilience4j circuit breaker
- Add integration testing using Testcontainers
- Add complete Kafka producer flow