# order-service

Orders. Stores only the user ID and the product ID. The user comes from the Bearer token (validated through `user-service`), and the product is checked through `product-service`.

- Stack: Java 25, Spring Boot 4.1, Spring Security, Spring Data JPA, Liquibase, PostgreSQL 18
- Port: `8080` inside the container, `8083` on the host
- Database: `orders`

## Endpoints

| Method | Path | Auth | Purpose |
|--------|------|------|---------|
| POST | `/api/orders` | Bearer | Place an order, body `{"productId": 1}` |
| GET | `/api/orders` | Bearer | Current user's orders |
| GET | `/api/orders/{id}` | Bearer | One of the current user's orders |
| GET | `/actuator/health` | no | Health check |

## Run with Docker

From the project root (see `.env.example` for overrides):

```bash
docker compose up --build order-db order-service user-db user-service product-db product-service
```

## Run locally without Docker

1. Start PostgreSQL with database `orders`, user `orders`, password `orders` on port `5435`.
2. Start `user-service` (port `8091`) and `product-service` (port `8082`), or point `USER_SERVICE_URL` and `PRODUCT_SERVICE_URL` at them.
3. Run the service:

```bash
./mvnw spring-boot:run
```
