# Auth Service

Port: `8081`

## APIs

- `POST /api/auth/register`
- `POST /api/auth/login`
- `GET /api/users/profile`
- `GET /api/admin/dashboard`

## Swagger

```text
http://localhost:8081/swagger-ui/index.html
```

## Database

```sql
CREATE DATABASE auth_db;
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
