# Ecommerce-Services

A microservices-based e-commerce backend built with Spring Boot. The system is split into independently deployable services that communicate via REST and share a centralized OAuth2 authorization layer.

---

## Services

| Service | Port | Description |
|---------|------|-------------|
| [UserService](./user-service/) | `8080` | Authentication, authorization, OAuth2/OIDC server |
| [ProductService](./Product-Service/) | `8081` | Product catalog management |

---

## Architecture

```
┌──────────────────────────────────────────────────────────────┐
│                          Clients                             │
│            (Postman / Frontend / Other Services)             │
└────────────┬─────────────────────────┬───────────────────────┘
             │                         │
┌────────────▼──────────┐   ┌──────────▼──────────────────────┐
│     UserService       │   │        ProductService           │
│     (port 8080)       │   │        (port 8081)              │
│                       │   │                                 │
│  - Signup / Login     │   │  - CRUD for products            │
│  - Token Validation   │◄──│  - JWT validation via           │
│  - OAuth2 / OIDC      │   │    UserService issuer           │
│  - JWT issuance       │   │  - MySQL + FakeStore API        │
└────────────┬──────────┘   └──────────┬──────────────────────┘
             │                         │
┌────────────▼─────────────────────────▼──────────────────────┐
│                       MySQL Databases                        │
│             UserService DB · productService DB               │
└──────────────────────────────────────────────────────────────┘
```

---

## Getting Started

### Prerequisites
- Java 21+
- Maven 3.8+
- MySQL 8+

### 1. Clone the repository
```bash
git clone https://github.com/susmithachowdarymamillapalli/ecommerce-services.git
cd ecommerce-services
```

### 2. Set up databases
```sql
CREATE DATABASE UserService;
CREATE DATABASE productService;
```

### 3. Set environment variables

**UserService:**
```bash
export DB_URL=jdbc:mysql://localhost:3306/UserService
export DB_USERNAME=root
export DB_PASSWORD=your_password
```

**ProductService:**
```bash
export DB_URL=jdbc:mysql://localhost:3306/productService
export DB_USERNAME=root
export DB_PASSWORD=your_password
```

### 4. Start services in order

> UserService **must** start first — ProductService depends on it for JWT validation.

```bash
# Terminal 1 — Start UserService
cd user-service
./mvnw spring-boot:run

# Terminal 2 — Start ProductService
cd Product-Service
./mvnw spring-boot:run
```

---

## Tech Stack

| Technology | Purpose |
|------------|---------|
| Java 21 | Language |
| Spring Boot | Microservice framework |
| Spring Security | Authentication & authorization |
| Spring Authorization Server | OAuth2 / OIDC server |
| Spring Data JPA | Database ORM |
| MySQL | Persistence |
| Flyway | Database migrations |
| Lombok | Boilerplate reduction |

---

## Service Documentation

- [UserService README](./user-service/README.md)
- [ProductService README](./Product-Service/README.md)
