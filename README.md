# Smart WMS Service

Backend service for a **Warehouse & Order Management System (Mini WMS & OMS)** built with **Java 21**, **Spring Boot**, and **Modular Monolith (Spring Modulith)** architecture.

---

## Architecture & Design Principles

- **Modular Monolith (Microservice-ready):** Strict module boundaries verified by Spring Modulith; no cross-module entity relationships or direct repository injection.
- **Database Isolation Style:** No `@OneToMany` or `@ManyToMany` JPA mappings; join tables are modeled as explicit entities, and cross-module references store logical IDs only.
- **RBAC + Data Scope:** Permission-code-based authorization (`@PreAuthorize`) backed by Caffeine cache and warehouse-level ownership checks.
- **Event-Driven Communication:** Decoupled inter-module workflows using Spring Application Events.

---

## Tech Stack

- **Core:** Java 21, Spring Boot, Maven
- **Architecture:** Spring Modulith
- **Security:** Spring Security, OAuth2 Resource Server (JWT + HttpOnly Refresh Token)
- **Database & Migration:** MySQL, Spring Data JPA, Flyway
- **Mapping & Cache:** MapStruct, Caffeine Cache
- **Excel Processing:** Apache POI (Import with row-level error report, Template & Streaming Export)
- **API Docs:** SpringDoc OpenAPI (Swagger UI)

---

## Modules Overview

| Module | Responsibility |
| :--- | :--- |
| `common` | Shared `BaseEntity` (JPA Auditing), `ApiResponse`, `GlobalExceptionHandler`, `ExcelEngine`, `SecurityUtils` |
| `identity` | Authentication (JWT/Refresh Token), Users, Roles, Permissions, Warehouse Data Scope |
| `catalog` | Categories, Products, SKUs, Pricing & Minimum Stock Thresholds |
| `inventory` | Warehouses, Inventory Balances (Optimistic Locking), Stock Documents (Import/Export/Transfer), Stock Ledger, Stocktake |
| `order` | Order Lifecycle (State Machine), Stock Reservation/Deduction, Status Audit History |
| `notification` *(planned)* | Async Big Excel Export (`SXSSFWorkbook`), Event-driven & Scheduled Email Alerts |

---

## Roadmap

- [x] Project initialization & repository setup
- [ ] Common core (`BaseEntity`, `ApiResponse`, `GlobalExceptionHandler`, `ExcelEngine`)
- [ ] `identity` module (JWT Auth, RBAC Permission Matrix, Caffeine Cache)
- [ ] `catalog` module (Category, Product, SKU + Excel Import/Export)
- [ ] `inventory` module (Warehouse, Stock Balance with Optimistic Lock, Stock Documents)
- [ ] `order` module (Order State Machine + Stock Reservation)
- [ ] Background Jobs (Async Streaming Excel Export & Scheduled Low-Stock Email Alerts)

---

## Getting Started

### Prerequisites
- JDK 21+
- Maven 3.9+
- MySQL 8+

### Run Locally
```bash
git clone https://github.com/ncduy211/smart-wms-service.git
cd smart-wms-service
mvn spring-boot:run
```

> API documentation will be available at `/swagger-ui.html` once the application is running.

---

## Git Workflow

- `main`: Stable release snapshots
- `develop`: Integration branch (merge-only)
- `feat/*`, `fix/*`, `chore/*`: Feature development branches
