# Product Service

Port: `8082`

## APIs

- `POST /api/products`
- `GET /api/products`
- `GET /api/products/{sku}`
- `PUT /api/products/{sku}`
- `DELETE /api/products/{sku}`

## Swagger

```text
http://localhost:8082/swagger-ui/index.html
```

## Database

```sql
CREATE DATABASE product_db;
```

Update MySQL username/password in:

```text
src/main/resources/application.yml
```

## Run

```bash
mvn clean install
mvn spring-boot:run
```
