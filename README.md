# F1 Microservices
 
Formula 1 statistics application built as a set of Spring Boot microservices: drivers, teams and races, each with its own PostgreSQL database, orchestrated with Docker Compose.
 
## Architecture
 
```mermaid
flowchart LR
    subgraph Services
        D[driver-service :8081]
        T[team-service :8082]
        R[race-service :8083]
    end
    T -->|REST| D
    R -->|REST| D
    D --> DB1[(driverdb :5433)]
    T --> DB2[(teamdb :5434)]
    R --> DB3[(racedb :5435)]
```
 
| Service | Port | Database | Depends on |
|---|---|---|---|
| `driver-service` | 8081 | `driverdb` (PostgreSQL, port 5433) | — |
| `team-service` | 8082 | `teamdb` (PostgreSQL, port 5434) | `driver-service` |
| `race-service` | 8083 | `racedb` (PostgreSQL, port 5435) | `driver-service` |
 
The repository also contains the `eureka-server` (service discovery) and `api-gateway` modules.
 
Each service owns its data (database per service), and services talk to each other over REST.
 
## Tech stack
 
- Java 17, Spring Boot 3
- Spring Cloud (Eureka, OpenFeign)
- PostgreSQL 15
- Gradle
- Docker, Docker Compose
## Getting started
 
Requirements: Docker and Docker Compose.
 
```bash
git clone https://github.com/BegzatMamatkarimov/f1-microservices.git
cd f1-microservices
docker compose up --build
```
 
Once the containers are up, the services are available on:
 
- driver-service: http://localhost:8081
- team-service: http://localhost:8082
- race-service: http://localhost:8083
To stop everything and remove the containers:
 
```bash
docker compose down
```
 
Add `-v` to also delete the database volumes.
 
## Author
 
Begzat Mamatkarimov — Java backend developer.
[GitHub](https://github.com/BegzatMamatkarimov)
 
