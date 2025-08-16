# Circuit Breaker with Spring Cloud Gateway & Resilience4j

This project demonstrates how to implement **Circuit Breaker Pattern** in a microservices setup using **Spring Cloud Gateway** and **Resilience4j**.  
It helps in making the system fault-tolerant and prevents cascading failures when a service is down.

---

## 🚀 Prerequisites
- **Java 17+**
- **Maven 3+**
- **Spring Boot 3+**
- **Spring Cloud (2023+)**
- **Postman / Browser** for testing
- **Git** for version control

## 🔄 Circuit Breaker Lifecycle (State Transition)

Resilience4j manages the **state transitions** of Circuit Breaker:

1. **Closed (Healthy)**

   * All requests go to the service.
   * Keeps track of last `10 calls`.

2. **Failure Detection**

   * At least `5 calls` must be made.
   * If `50% or more fail`, the circuit breaker moves to **OPEN**.

3. **Open State**

   * Immediately fails all requests.
   * Stays open for `5 seconds`.

4. **Half-Open State**

   * After 5 seconds, allows `3 trial requests`.
   * If all succeed → goes back to **CLOSED**.
   * If any fail → goes back to **OPEN**.

```
CLOSED → (failures exceed threshold) → OPEN  
OPEN → (after wait duration) → HALF-OPEN  
HALF-OPEN → (success) → CLOSED  
HALF-OPEN → (failure) → OPEN
```

---

## 🧪 Testing

1. Start **Product** and **User** services.
2. Start the **API Gateway**.
3. Hit:

   * `http://localhost:8080/product/...`
   * `http://localhost:8080/user/...`
4. Stop one service (e.g., Product).
5. Call API 5 times → Circuit goes **OPEN**.
6. Wait 5s → Circuit goes **HALF-OPEN** (3 trial calls).
7. If successful → Circuit goes **CLOSED**, else stays **OPEN**.

