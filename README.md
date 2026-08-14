# Real-Time Fraud Detection System

A production-grade microservices system that detects fraudulent transactions in real-time using Java Spring Boot, Apache Kafka, PostgreSQL, and React.

## Architecture

Transaction Service (8081) → Kafka → Fraud Service (8082) → React Dashboard (3001)

## Services

- **Transaction Service** — REST API to create and manage transactions
- **Fraud Service** — Consumes Kafka events and analyzes transactions for fraud
- **React Frontend** — Live dashboard showing transaction status and charts

## Fraud Detection Rules

- Amount > $5,000 → BLOCKED
- Merchant Category: GAMBLING, CRYPTO, WIRE_TRANSFER → FLAGGED
- Amount > $1,000 → FLAGGED
- Everything else → APPROVED

## Tech Stack

- Java 21, Spring Boot 4.1
- Apache Kafka 4.2
- PostgreSQL 18
- React 18, Recharts
- Docker
- Lombok, Spring Data JPA, Spring Security

## How to Run

Start Docker containers first, then run each service and the frontend.

## API Endpoints

- GET /api/v1/transactions — Get all transactions
- POST /api/v1/transactions — Create a transaction
- GET /api/v1/transactions/{id} — Get transaction by ID
- PUT /api/v1/transactions/{id}/status?status=APPROVED — Update status

## Dashboard

Open http://localhost:3001 to view the live fraud detection dashboard.
