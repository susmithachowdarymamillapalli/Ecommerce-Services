# UserService — Centralized Authentication & Authorization Service

A production-ready Spring Boot microservice that handles user registration, authentication, token-based session management, and OAuth2/OIDC authorization using Spring Authorization Server with JPA-backed persistence.

---

## Architecture

```
┌─────────────────────────────────────────────────────────┐
│                        Clients                          │
│         (Postman / Other Microservices / Browser)       │
└──────────────────────┬──────────────────────────────────┘
                       │ HTTP
┌──────────────────────▼──────────────────────────────────┐
│                   UserController                        │
│         /users/signup  /login  /validate  /logout       │
└──────────────────────┬──────────────────────────────────┘
                       │
┌──────────────────────▼──────────────────────────────────┐
│                   UserServiceImpl                       │
│     BCrypt hashing · SecureRandom tokens · Validation   │
└─────────────┬────────────────────────┬──────────────────┘
              │                        │
┌─────────────▼──────────┐  ┌──────────▼─────────────────┐
│    UserRepository      │  │     TokenRepository         │
└─────────────┬──────────┘  └──────────┬─────────────────┘
              │                        │
┌─────────────▼────────────────────────▼─────────────────┐
│                     MySQL Database                      │
│    users · roles · token · client · authorization      │
└─────────────────────────────────────────────────────────┘

┌─────────────────────────────────────────────────────────┐
│          Spring OAuth2 Authorization Server             │
│   Authorization Code · OIDC · JWT · JPA persistence     │
└─────────────────────────────────────────────────────────┘
```

---

## Features

- **User Registration** — BCrypt password hashing, duplicate email detection
- **Login / Logout** — Cryptographically secure token generation (`SecureRandom`), soft-delete on logout
- **Token Validation** — Used by other microservices to verify sessions
- **OAuth2 Authorization Server** — Full OIDC support, authorization code flow, JWT access tokens with custom claims (roles)
- **JPA-Persisted OAuth2 State** — Clients, authorizations, and consent stored in MySQL (not in-memory)
- **Role-Based Access Control** — Custom `UserDetailsService` with `GrantedAuthority` mapped from roles
- **Input Validation** — `@Valid` on all request DTOs with field-level error messages
- **Global Exception Handling** — Consistent JSON error responses with proper HTTP status codes
- **Secure Responses** — No sensitive data (hashed passwords, internal IDs) ever returned to clients

---

## Tech Stack

| Technology | Version | Purpose |
|------------|---------|---------|
| Java | 21 | Language |
| Spring Boot | 3.3.3 | Framework |
| Spring Security | (managed) | Authentication & Authorization |
| Spring Authorization Server | (managed) | OAuth2 / OIDC server |
| Spring Data JPA | (managed) | Database access |
| MySQL | 8+ | Persistence |
| Lombok | 1.18.34 | Boilerplate reduction |
| BCrypt | (via Spring Security) | Password hashing |

---

## API Endpoints

### User Management

| Method | Endpoint | Description | Auth Required |
|--------|----------|-------------|---------------|
| `POST` | `/users/signup` | Register a new user | No |
| `POST` | `/users/login` | Login and receive a session token | No |
| `POST` | `/users/validate` | Validate a session token (used by other services) | Bearer token |
| `POST` | `/users/logout` | Invalidate a session token | No |

### OAuth2 / OIDC (Spring Authorization Server)

| Endpoint | Description |
|----------|-------------|
| `GET /oauth2/authorize` | Authorization endpoint |
| `POST /oauth2/token` | Token endpoint |
| `GET /oauth2/jwks` | JWK Set (public keys) |
| `POST /oauth2/revoke` | Token revocation |
| `GET /connect/userinfo` | OIDC UserInfo endpoint |
| `GET /.well-known/openid-configuration` | OIDC discovery document |

---

## Request / Response Examples

### Sign Up
```http
POST /users/signup
Content-Type: application/json

{
  "name": "John Doe",
  "email": "john@example.com",
  "password": "securePass123"
}
```
```json
// 200 OK
{
  "name": "John Doe",
  "email": "john@example.com"
}
```

### Login
```http
POST /users/login
Content-Type: application/json

{
  "email": "john@example.com",
  "password": "securePass123"
}
```
```json
// 200 OK
{
  "token": "abc123...xyz",
  "email": "john@example.com"
}
```

### Validate Token
```http
POST /users/validate
Authorization: Bearer abc123...xyz
```
```json
// 200 OK
{
  "name": "John Doe",
  "email": "john@example.com",
  "roles": []
}
```

### Logout
```http
POST /users/logout
Content-Type: application/json

{
  "token": "abc123...xyz"
}
```
```
// 200 OK (empty body)
```

### Error Response Format
```json
// 401 Unauthorized
{
  "timestamp": "2026-04-18T10:30:00.123",
  "status": 401,
  "error": "Unauthorized",
  "message": "Invalid email or password"
}
```

---

## Getting Started

### Prerequisites
- Java 21+
- Maven 3.8+
- MySQL 8+

### 1. Clone the repository
```bash
git clone <your-repo-url>
cd UserService
```

### 2. Set up the database
```sql
CREATE DATABASE UserService;
```

### 3. Configure credentials
Set the following environment variables (or update `application.properties` for local dev):

```bash
export DB_URL=jdbc:mysql://localhost:3306/UserService
export DB_USERNAME=root
export DB_PASSWORD=your_password
```

### 4. Run the application
```bash
./mvnw spring-boot:run
```

The service starts on **`http://localhost:8080`**

---

## Project Structure

```
src/main/java/com/scalar/userService/UserService/
├── Configurations/         # BCrypt bean configuration
├── Controllers/            # REST controllers (UserController)
├── DTOs/                   # Request/Response data transfer objects
├── Exceptions/             # Custom exceptions + GlobalExceptionHandler
├── Models/                 # JPA entities (User, Role, Token, Client, ...)
├── Repositories/           # Spring Data JPA repositories
├── Security/               # OAuth2 config, UserDetailsService, authorities
└── Services/               # Business logic (UserServiceImpl, OAuth2 services)
```

---

## Security Design Decisions

| Decision | Reason |
|----------|--------|
| BCrypt for password hashing | Industry standard adaptive hash — resistant to brute force |
| `SecureRandom` for session tokens | Cryptographically unpredictable — not guessable unlike `java.util.Random` |
| Generic "Invalid email or password" message | Prevents email enumeration attacks |
| Soft-delete tokens on logout | Allows invalidating sessions without losing audit history |
| No sensitive fields in API responses | `hashedPassword`, DB IDs, internal flags never returned to clients |
