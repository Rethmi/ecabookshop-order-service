# 👥 EcaBookshop - Order Service Microservice (`ecabookshop-order-service`)

---

Order management microservice for the EcaBookshop system.

## 📌 Repository Information & Metadata

* **Student Name:** Sainsa Rethmi Thennakoon
* **Student Number:** 241722038
* **Slack Handle:** Rethmi Thennakoon
* **GCP Project ID:** `ecabookshop-app-2026`
* 

## Project Description

The **Order Service** is a core business domain microservice responsible for managing order-related business functionality within the EcaBookshop backend.

Built using **Spring Boot 3.4.1**, **Spring Data JPA**, and **Hibernate**, it manages relational order persistence and handles customer orders, order details, and order processing workflows. The service integrates with other EcaBookshop microservices to support reliable and scalable order management.

### 🌟 Key Features & Capabilities

* **Order Management:** Create, retrieve, update, and manage customer orders and their associated order details.

* **Relational Order Persistence:** Stores order information and relationships using **MySQL**, **Spring Data JPA**, and **Hibernate**.

* **RESTful API:** Provides REST endpoints for performing order-related operations and integrating with other services.

* **Aspect-Oriented Logging & Error Handling:** Provides standardized logging and **Problem Details API** responses for consistent error handling.

* **Service Discovery Registration:** Automatically registers with **Eureka** as `ORDER-SERVICE` and communicates with other microservices through service discovery.



## Technology Stack

- Java
- Spring Boot
- Spring Cloud
- Spring Data
- Maven
- Git / GitHub
- Database technology configured by the project
- Google Cloud Platform

## Setup / Getting Started

Clone the repository:

```bash
git clone https://github.com/Rethmi/ecabookshop-order-service.git
cd ecabookshop-order-service
```

Build the project:

```bash
mvn clean install
```

Run the application:

```bash
mvn spring-boot:run
```

Ensure the required Config Server, Service Registry, and database configuration is available.

## Deployment

The Order Service is designed to run as an independent microservice within the EcaBookshop backend infrastructure.
