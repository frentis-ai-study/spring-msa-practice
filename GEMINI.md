
# Project Overview

This project, `labshoppubsub-0126`, is a microservices-based e-commerce application. It consists of three core backend services: `order`, `inventory`, and `delivery`, an API gateway, and a Vue.js frontend. The services communicate with each other using Kafka as a message broker. The monolith version of this application is in the `lab-shop-monolith-230822` directory.

The monolith version of this application is in the `lab-shop-monolith-230822` directory.

## Architecture

*   **Frontend:** A Vue.js application using Vuetify for UI components.
*   **Backend:**
    *   **API Gateway:** A Spring Cloud Gateway application that routes requests to the appropriate microservices.
    *   **Microservices:**
        *   `order`: Manages orders.
        *   `inventory`: Manages product inventory.
        *   `delivery`: Manages deliveries.
    *   All backend services are Spring Boot applications built with Java 11 and Maven.
*   **Messaging:** Kafka is used for asynchronous communication between the microservices.

## Building and Running

### Prerequisites

*   Java 11
*   Maven
*   Node.js and npm
*   Docker and Docker Compose
*   httpie

### 1. Start Kafka

```bash
cd /Users/existmaster/msa-example/labshoppubsub-0126/kafka
docker-compose up
```

### 2. Run Backend Services

In separate terminals, run each of the following commands:

```bash
cd /Users/existmaster/msa-example/labshoppubsub-0126/order
mvn spring-boot:run

cd /Users/existmaster/msa-example/labshoppubsub-0126/inventory
mvn spring-boot:run

cd /Users/existmaster/msa-example/labshoppubsub-0126/delivery
mvn spring-boot:run
```

### 3. Run API Gateway

```bash
cd /Users/existmaster/msa-example/labshoppubsub-0126/gateway
mvn spring-boot:run
```

### 4. Run Frontend

```bash
cd /Users/existmaster/msa-example/labshoppubsub-0126/frontend
npm install
npm run serve
```

The application should now be accessible at http://localhost:8088.

## Deployment

The project is designed to be deployed on Kubernetes. The `kubernetes/template.yml` file contains the deployment and service configurations for the `order`, `inventory`, and `delivery` microservices. The container images are expected to be pushed to a container registry and the `username` in the image name should be replaced with the actual username.

## CI/CD

A GitHub Actions workflow is configured to automatically build and push Docker images for the `order`, `inventory`, and `delivery` services to the GitHub Container Registry. This workflow is triggered on every push to a tag. The workflow file is located at `.github/workflows/github-action.yml`.

## Development Conventions

*   The backend services follow a standard Spring Boot project structure.
*   Each service has its own `README.md` with more specific details.
*   The frontend is a Vue.js application with a standard project structure.
*   Testing is done with Cucumber.
