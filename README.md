# Bargo

Bargo is a shipment tracking and delivery platform written in Java.

A package can travel through several cities, carriers, and transportation networks before reaching its destination. For customers, it is one shipment, but tracking information is often scattered across different systems.

Bargo aims to bring that journey together, from choosing a shipping option and booking a courier to tracking a shipment throughout its journey.

## Development

Bargo is currently in early development. The first public release, `v0.1.0`, focuses on shipment registration, carrier integration, tracking events, and shipment status and history retrieval.

- [Roadmap](https://github.com/users/Amir-Golmoradi/projects/8)
- [Milestones](https://github.com/Amir-Golmoradi/Bargo/milestones)
- [Issues](https://github.com/Amir-Golmoradi/Bargo/issues)
- [Releases](https://github.com/Amir-Golmoradi/Bargo/releases)

## Architecture

Bargo is being developed as a modular monolith with hexagonal architecture within its application modules. The architecture will evolve according to domain and operational requirements.

## Technology Stack

The initial technology stack consists of:

- Java 25
- Spring Boot & Spring Modulith
- Gradle (Kotlin DSL)
- PostgreSQL, jOOQ & Flyway
- JUnit, Testcontainers & ArchUnit

Apache Kafka is planned for asynchronous event processing.
