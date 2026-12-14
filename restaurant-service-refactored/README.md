# Food Delivery — Microservices

This project separates the original application into two independently runnable Spring Boot services.

## Services

| Service | Port | Responsibility | Data ownership |
|---|---:|---|---|
| Restaurant Service | 8081 | Stores menu items and prices; exposes `GET /menu/price` | Restaurant team |
| Order Service | 8082 | Accepts orders and stores order records; calls Restaurant Service over HTTP | Orders team |

The Order Service does **not** read the Restaurant Service's in-memory map or database. It communicates through the Restaurant Service API.

> For this lab, each service uses in-memory data, matching the starter program's simplicity. In a production system, each service would have its own database.

## Requirements

- Java 17+
- Maven 3.8+

## Run the application

Open two terminals in this project directory.

Terminal 1 — start Restaurant Service:

```bash
mvn -pl restaurant-service spring-boot:run
```

Terminal 2 — start Order Service:

```bash
mvn -pl order-service spring-boot:run
```

Start the Restaurant Service first, then the Order Service.

## Verify the behavior

### 1. Get a menu price

```bash
curl "http://localhost:8081/menu/price?item=pizza"
```

Expected response:

```text
120.0
```

### 2. Place a valid order

```bash
curl -X POST "http://localhost:8082/orders?customer=Ali&item=pizza"
```

Expected response:

```text
Order for pizza costs 120.0 EGP
```

### 3. Try an item that is not on the menu

```bash
curl -X POST "http://localhost:8082/orders?customer=Ali&item=sushi"
```

Expected response:

```text
Error: not on the menu
```

### 4. Get another menu price

```bash
curl "http://localhost:8081/menu/price?item=burger"
```

Expected response:

```text
90.0
```

## How this addresses the team notes

- **Independent releases:** Restaurant and Order are separate Spring Boot applications and can be built/deployed independently.
- **Independent scaling:** Order Service can run multiple instances without scaling Restaurant Service. A load balancer can distribute order traffic between those instances.
- **Data ownership:** Menu data is owned by Restaurant Service; order records are owned by Order Service.
- **Service communication:** Order Service requests a price through the Restaurant Service HTTP API.

## Important production considerations

The lab uses a fixed Restaurant Service URL and in-memory data to keep the example small. A production deployment would typically add service discovery or configuration-based service URLs, separate persistent databases, health checks, timeouts/retries, centralized logging, and a load balancer/autoscaling policy.

## Architecture decision write-up

The assignment says the architecture decision and reasons must be completed without AI. Write your own choice and reasoning in the submission form based on the team's notes. The implementation here demonstrates the Microservices structure.


## Single Responsibility Principle (SRP) refactoring

The classes are split by responsibility:

### Restaurant Service
- `MenuController`: handles HTTP requests and HTTP responses only.
- `MenuService`: contains menu lookup/application logic.
- `MenuRepository`: owns menu data access (currently in-memory).

### Order Service
- `OrderController`: handles the `/orders` HTTP endpoint only.
- `OrderService`: coordinates placing an order and obtaining its price.
- `OrderRepository`: owns order storage (currently in-memory).
- `RestaurantClient`: communicates with the Restaurant Service over HTTP.
- `RestaurantServiceExceptionHandler`: translates integration exceptions into HTTP responses.
- `RestaurantServiceException`: represents failures while communicating with Restaurant Service.

The public endpoints and successful/not-found order messages are preserved. The in-memory repositories are intentionally simple and can be replaced independently with database-backed implementations.
