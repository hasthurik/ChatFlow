# ChatFlow

Microservice-based chat backend built with Java and Spring Boot.

## Modules

- `user-service` — manages user accounts and settings, persists data in PostgreSQL with Flyway migrations, and consumes registration events via Apache Kafka.

## Tech Stack

- Java, Spring Boot, Spring Security, Spring Data JPA
- Apache Kafka, Kafka UI
- PostgreSQL, Flyway
- Spring Actuator, Micrometer / Prometheus
- Docker Compose, Maven, Lombok

## API Endpoints (`user-service`)

| Method | Path | Description |
| :--- | :--- | :--- |
| `GET` | `/users` | Get all users |
| `POST` | `/users` | Register a new user |
| `PUT` | `/users` | Update user data |
| `DELETE` | `/users` | Delete user by UUID |

## Running Locally

1. Start PostgreSQL, Zookeeper, Kafka, and Kafka UI:

```bash
cd user-service
docker compose up -d
```

Services exposed by Docker Compose:
- PostgreSQL: `localhost:5433` (`mydb`)
- Kafka: `localhost:9092`
- Kafka UI: `http://localhost:8088`

2. Run the application:

```bash
./mvnw spring-boot:run
```

Flyway migrations (`V1__init.sql`, `V2__insert_test_data.sql`) run automatically on startup.
