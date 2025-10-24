# Altares Reservation System

****This project implements a table reservation system using a microservices architecture based on Spring Boot, orchestrated with Docker Compose.****

## Project Structure

```
Altares/
├── auth/
├── discovery/
├── gateway/
├── reservation/
├── restaurant/
└── docker-compose.yml
   ```

## Technologies Used

- **Language** : Java 21
- **Framework** : Spring Boot
- **Base de données** : H2
- **Build Tool** : Maven
- **Tests** : JUnit 5, Wiremock
- **Orchestration** : Docker, Docker Compose
- **API Documentation** : Swagger/OpenAPI
- **Autres** : IntelliJ IDEA, Lombok
- **Security** : Spring Security, JWT

## Prerequisites

- **Docker** and **Docker Compose** must be installed and running locally
- **Java 21** and **Maven 3.8+** for local build

## Setup Instructions

1. **Clone the repository**
   ```bash
   git clone 
   cd Alt

2. **Build Docker images locally**
   ```bash
   mvn clean install -DskipTests
   ```
   This command compiles all microservices and creates the required Docker images.


3. **Start all microservices with Docker Compose**
   ```bash
   docker-compose up -d
   ```
   This will start all services, the database, the discovery service, the API gateway, and the load balancer as defined in `docker-compose.yml`.


4. **Access Swagger API documentation**

    - Open [http://localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html) to explore all endpoints exposed via the gateway.

## Main Endpoints (examples)

All endpoints are exposed via the API gateway:

- **Reservations**:  
  `GET /api/v1/reservation`
- **Restaurants**:  
  `GET /api/v1/restaurant`
- **Authentication**:  
  `POST /api/v1/auth/getToken`

See Swagger for the full list.

## Running Tests

- **Unit and integration tests**:
  ```bash
  mvn clean verify
  ```
- **WireMock** is used to mock external dependencies during integration tests, enabling reliable and isolated testing.
    ###  Note on Tests
  - Due to time constraints, only one example of an integration test and one example of a unit test are available in the `reservation` service. These examples illustrate the recommended structure for other microservices.

## Technical Choices

### Why Liquibase over Flyway?

- Native support for YAML/XML/JSON for complex migration scripts.
- Automatic rollback and schema versioning.
- Detailed change history, ideal for team collaboration.
- Easy integration with Spring Boot and Maven.

### Why WireMock for Integration Testing?

- Allows mocking of external HTTP services.
- Enables integration tests without relying on the real state of other microservices.
- Fast to configure and integrate into the Maven pipeline.

## Scaling Microservices

To increase the number of instances of a microservice (e.g., `restaurant`):
```bash
docker-compose up --scale restaurant-service=3
```
This will launch 3 instances of the `restaurant` service behind the load balancer.

## Stopping the Infrastructure

```bash
docker-compose down
```
