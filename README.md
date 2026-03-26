# 💳 Billing Service

The **Billing Service** is the central business logic orchestrator in this microservices architecture. It is responsible for generating full invoices by aggregating data from the **Customer-Service** and **Inventory-Service**.

## 🚀 Key Features
- **OpenFeign**: Used for declarative and synchronous inter-service communication.
- **Data Aggregation**: Fetches `Customer` and `Product` details to build a complete `Invoice` object.
- **Service Discovery**: Registered as a client in the **Eureka** ecosystem.

---

## 🛡️ Fault Tolerance & Resilience (Circuit Breaker)
To ensure the system remains stable even when external services fail, this service implements the **Circuit Breaker Pattern** using **Resilience4j**.

### 🛠️ Why Circuit Breaker?
In a distributed environment, if the `Inventory-Service` or `Customer-Service` becomes slow or unreachable, it could cause a **Cascading Failure** across the entire system. The Circuit Breaker prevents this by:

1. **Monitoring**: It tracks the success/failure rate of requests sent via Feign clients.
2. **Tripping (Open State)**: If the failure rate exceeds a predefined threshold (e.g., 50% failure), the "circuit" opens. All subsequent calls to the failing service are blocked immediately to save resources.
3. **Fallback Mechanism**: When the circuit is **OPEN**, the service executes a **Fallback Method**. Instead of a 500 Error, it returns a "graceful" response (e.g., a default user profile or a "Service Temporarily Unavailable" message).
4. **Self-Healing (Half-Open)**: After a wait duration, it allows a few requests to pass through to check if the target service has recovered. If successful, it closes the circuit again.

### ⚙️ States Explained:
* 🟢 **CLOSED**: Everything is healthy; requests flow normally.
* 🔴 **OPEN**: Failures detected; requests are blocked and fallbacks are triggered.
* 🟡 **HALF-OPEN**: Testing the waters to see if the remote service is back online.

---

## 📡 API Endpoints
- `GET /bill/{id}`: Fetches a complete invoice with full customer and product details via Feign.

---

## 🛠️ Tech Stack
- **Java 21 / Spring Boot**
- **Spring Cloud OpenFeign**
- **Resilience4j** (Circuit Breaker)
- **H2**
