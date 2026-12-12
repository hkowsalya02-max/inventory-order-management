# Inventory and Order Management
Early development milestone: product creation, lookup and stock decrement with transactional row locking. This is not yet a complete order management system.
## Local setup
Install Java 21, Maven and Docker. Run `docker compose up -d`, then `mvn test` and `mvn spring-boot:run`.
## API
- POST /api/products with JSON {"sku":"SKU-1","name":"Keyboard","price":49.99,"stock":20}
- GET /api/products
- GET /api/products/{id}
- POST /api/products/{id}/reserve with JSON {"quantity":2}
The reserve endpoint currently decrements stock only; durable reservations, releases and idempotency are planned.
## Roadmap
Order lifecycle, durable reservations, database migrations, integration and concurrency tests, JWT authorization, Kafka outbox, API documentation.
Local-only development credentials are not for production. Do not expose the unauthenticated API publicly.
Initial implementation drafted with AI assistance; review and run tests locally before relying on it.
