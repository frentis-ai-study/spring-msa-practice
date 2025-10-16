# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Repository Overview

This is a **step-by-step MSA (Microservices Architecture) learning repository** that demonstrates the evolution from monolith to complete microservices architecture. The repository contains three progressive stages, each building upon previous concepts.

## Project Structure

```
msa-example/
├── step1-monolith/              # Monolith architecture baseline
├── step2-event-driven-msa/      # Event-driven microservices with Kafka
├── step3-complete-msa/          # Production-ready MSA with full infrastructure
└── README.md                    # Main documentation
```

## Architecture Patterns

### Domain-Driven Design (DDD)
All services follow DDD principles with clear separation:
- **domain/**: Aggregates, Entities, Events, Repositories
- **infra/**: Controllers, Event Handlers (PolicyHandler), HATEOAS processors
- **config/**: Kafka configuration, Bean definitions

### Event-Driven Architecture
- Events are published in JPA lifecycle hooks (`@PostPersist`, `@PostUpdate`)
- Event naming convention: `{Action}{Entity}` (e.g., `OrderPlaced`, `StockDecreased`)
- All events extend `AbstractEvent` base class
- Kafka topic name is consistent across services (e.g., `labshoppubsub`)

### Core Services
Each step contains these domain services:
- **Order**: Order management and placement
- **Inventory**: Stock management and reservation
- **Delivery**: Shipping and delivery tracking

## Technology Stack

### Backend (Java)
- **Spring Boot**: 2.3.1.RELEASE
- **Spring Cloud**: Hoxton.SR12
- **Spring Cloud Stream**: Germantown.SR1 (Kafka integration)
- **Java Version**: 11
- **Database**: H2 (in-memory for development)
- **Build Tool**: Maven

### Frontend (Vue.js)
- **Framework**: Vue 2.6.11
- **UI Library**: Vuetify 2.6.0
- **HTTP Client**: Axios

### Infrastructure
- **Message Broker**: Apache Kafka with Zookeeper
- **API Gateway**: Spring Cloud Gateway (step2+)
- **Container**: Docker & Docker Compose
- **Orchestration**: Kubernetes (step3)

## Running Services

### Step 1: Monolith
```bash
# Start Kafka infrastructure
cd step1-monolith/kafka
docker-compose up -d

# Run monolith application
cd ../monolith
mvn spring-boot:run

# Run inventory service
cd ../inventory
mvn spring-boot:run
```

### Step 2: Event-Driven MSA
```bash
# Start Kafka
cd step2-event-driven-msa/kafka
docker-compose up -d

# Each service must run in separate terminal
cd order && mvn spring-boot:run          # Port 8082
cd inventory && mvn spring-boot:run       # Port varies
cd delivery && mvn spring-boot:run        # Port varies

# Run API Gateway
cd gateway && mvn spring-boot:run         # Port 8080

# Run frontend
cd frontend
npm install
npm run serve                             # Port 8080
```

### Step 3: Complete MSA
```bash
# Start infrastructure
cd step3-complete-msa/infra
docker-compose up -d

# Services run same as Step 2
# Additional Kubernetes deployment available:
cd kubernetes
kubectl apply -f template.yml
```

## Testing Services

### API Testing (using httpie)
```bash
# Create order
http :8088/orders productId="PROD-001" qty=10 customerId="USER-001" amount=50000

# Check inventory
http :8088/inventories

# Check delivery status
http :8088/deliveries
```

### Kafka Message Monitoring
```bash
# Access Kafka container
cd kafka  # or infra for step3
docker-compose exec kafka /bin/bash

# Consume messages from topic
cd /bin
./kafka-console-consumer --bootstrap-server localhost:9092 --topic labshoppubsub --from-beginning
```

## Important Configuration Details

### Service Ports (Default Profile)
- Order Service: 8082
- Inventory Service: varies per step
- Delivery Service: varies per step
- API Gateway: 8080
- Frontend Dev Server: 8080

### Kafka Configuration
- Bootstrap Servers: `localhost:9092` (default profile)
- Topic Name: `labshoppubsub` (step2), varies in other steps
- Event bindings: `event-in`, `event-out` in application.yml

### Database
- All services use H2 in-memory database
- Schema auto-created via JPA
- Data is not persisted between restarts

## Development Workflow

### Adding New Event
1. Create event class in `domain/` extending `AbstractEvent`
2. Add event publishing in aggregate lifecycle method (`@PostPersist`, etc.)
3. Implement event handler in `PolicyHandler` of consuming service
4. Use `@StreamListener(KafkaProcessor.INPUT)` for consumption

### Adding New Aggregate
1. Create entity class in `domain/` with `@Entity` annotation
2. Create repository interface extending `PagingAndSortingRepository`
3. Add domain events as needed
4. Create controller in `infra/` for REST endpoints
5. Add HATEOAS processor if needed

### Maven Commands
```bash
# Clean build
mvn clean install

# Run tests
mvn test

# Run specific service
mvn spring-boot:run

# Package for deployment
mvn package
```

### Frontend Development
```bash
# Install dependencies
npm install

# Run dev server with hot reload
npm run serve

# Build for production
npm run build

# Lint code
npm run lint
```

## Multi-Profile Support

Each service supports multiple Spring profiles:

### `default` profile
- Kafka: `localhost:9092`
- Suitable for local development
- Each service runs on different port

### `docker` profile
- Kafka: `my-kafka:9092`
- Used when running in Docker Compose
- Services communicate via Docker network

## Troubleshooting

### Port Already in Use
```bash
# Find process using port (macOS)
lsof -i :8080

# Kill process
kill -9 <PID>
```

### Kafka Connection Failed
```bash
# Verify Kafka is running
docker-compose ps

# Check Kafka logs
docker-compose logs kafka

# Restart Kafka
docker-compose restart kafka
```

### Maven Build Issues
```bash
# Update dependencies
mvn clean install -U

# Skip tests if needed
mvn clean install -DskipTests
```

## External Tools & Modeling

- **MSAEz**: Event Storming and modeling tool used to design the architecture
- Links to models are in each step's README.md
- Models can be imported/exported for iterative development

## Key Differences Between Steps

### Step 1 → Step 2
- Monolith splits into independent microservices
- Adds API Gateway for unified entry point
- Introduces proper event-driven communication
- Adds frontend application

### Step 2 → Step 3
- Separates Kafka into dedicated `infra/` folder
- Production-ready Kubernetes manifests
- Enhanced deployment configurations
- Full CI/CD readiness
