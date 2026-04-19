# ProductService — Product Management Microservice

A Spring Boot microservice that handles product catalog management. Supports dual data sources — a real MySQL database and the FakeStore API — with OAuth2 JWT-based security integrated with the UserService authorization server.

---

## Architecture

```
┌─────────────────────────────────────────────────────────┐
│                        Clients                          │
│         (Postman / Other Microservices / Browser)       │
└──────────────────────┬──────────────────────────────────┘
                       │ HTTP  (JWT Bearer Token)
┌──────────────────────▼──────────────────────────────────┐
│                  ProductController                      │
│   GET/POST/PUT/PATCH/DELETE  /product  /product/{id}    │
└──────────────────────┬──────────────────────────────────┘
                       │
          ┌────────────┴─────────────┐
          │                          │
┌─────────▼──────────┐   ┌───────────▼──────────────────┐
│  ProductDBService  │   │   FakeStoreProductService     │
│  (MySQL backend)   │   │   (FakeStore API backend)     │
└─────────┬──────────┘   └──────────────────────────────┘
          │
┌─────────▼──────────────────────────┐
│   ProductRepository / CategoryRepo │
└─────────┬──────────────────────────┘
          │
┌─────────▼──────────────────────────┐
│          MySQL Database             │
│       products · categories        │
└────────────────────────────────────┘

┌─────────────────────────────────────────────────────────┐
│     UserService (OAuth2 Authorization Server)           │
│     Validates JWT tokens · Issues scopes                │
└─────────────────────────────────────────────────────────┘
```

---

## Features

- **Full CRUD** — Create, read, update, partial update, and delete products
- **Dual Service Strategy** — Switch between real DB (`ProductDBService`) and FakeStore API (`FakeStoreProductService`) via `@Qualifier`
- **OAuth2 JWT Security** — All endpoints protected; JWT validated against UserService issuer
- **Category Management** — Auto-creates categories if they don't exist
- **Global Exception Handling** — Consistent JSON error responses for `ProductNotFoundException` and `NullPointerException`
- **Flyway Ready** — Database migration support configured

---

## Tech Stack

| Technology | Version | Purpose |
|------------|---------|---------|
| Java | 21 | Language |
| Spring Boot | 4.0.3 | Framework |
| Spring Security | (managed) | OAuth2 JWT resource server |
| Spring Data JPA | (managed) | Database access |
| MySQL | 8+ | Persistence |
| Flyway | 12.1.1 | Database migrations |
| Lombok | (managed) | Boilerplate reduction |

---

## API Endpoints

| Method | Endpoint | Description | Auth Required |
|--------|----------|-------------|---------------|
| `GET` | `/product` | Get all products | JWT (USEREMAIL scope) |
| `GET` | `/product/{id}` | Get product by ID | JWT (USEREMAIL scope) |
| `POST` | `/product` | Create a new product | JWT (USEREMAIL scope) |
| `PUT` | `/product/{id}` | Full update of a product | JWT (USEREMAIL scope) |
| `PATCH` | `/product/{id}` | Partial update of a product | JWT (USEREMAIL scope) |
| `DELETE` | `/product/{id}` | Delete a product | JWT (USEREMAIL scope) |

---

## Request / Response Examples

### Get Product by ID
```http
GET /product/1
Authorization: Bearer <jwt_token>
```
```json
// 200 OK
{
  "id": 1,
  "title": "Sample Product",
  "description": "A great product",
  "price": 49.99,
  "imageUrl": "https://example.com/image.jpg",
  "category": "Electronics"
}
```

### Create Product
```http
POST /product
Authorization: Bearer <jwt_token>
Content-Type: application/json

{
  "title": "New Product",
  "description": "Product description",
  "price": 29.99,
  "imageUrl": "https://example.com/image.jpg",
  "categoryName": "Books"
}
```
```json
// 200 OK
{
  "id": 2,
  "title": "New Product",
  "description": "Product description",
  "price": 29.99,
  "imageUrl": "https://example.com/image.jpg",
  "category": "Books"
}
```

### Error Response Format
```json
// 404 Not Found
{
  "status": "FAILURE",
  "errorMessage": "Product not found with id: 99"
}
```

---

## Getting Started

### Prerequisites
- Java 21+
- Maven 3.8+
- MySQL 8+
- UserService running on port `8080` (for JWT validation)

### 1. Clone the repository
```bash
git clone <your-repo-url>
cd ecommerce-services/Product-Service
```

### 2. Set up the database
```sql
CREATE DATABASE productService;
```

### 3. Configure credentials
Set the following environment variables:

```bash
export DB_URL=jdbc:mysql://localhost:3306/productService
export DB_USERNAME=root
export DB_PASSWORD=your_password
```

### 4. Run the application
```bash
./mvnw spring-boot:run
```

The service starts on **`http://localhost:8081`**

> Make sure UserService is running on port `8080` before starting this service — it is used as the OAuth2 JWT issuer.

---

## Project Structure

```
src/main/java/com/ProjectCapstone/project/
├── Calculator/             # Calculator utility (demo/learning module)
├── Configurations/         # RestTemplate bean, SecurityConfig (OAuth2)
├── Controllers/            # REST controllers (ProductController)
├── DTOs/                   # Request/Response data transfer objects
├── Exceptions/             # ProductNotFoundException + GlobalExceptionHandler
├── Models/                 # JPA entities (Product, Category, BaseModel)
├── Repositories/           # Spring Data JPA repositories
├── Services/               # ProductService interface, DBService, FakeStoreService
└── commons/                # AuthenticationCommons utility
```

---

## Microservice Integration

This service is part of the **Ecommerce-Services** monorepo and works alongside:

- **UserService** (`port 8080`) — OAuth2 Authorization Server that issues JWT tokens used to authenticate requests to this service.

To get a token, authenticate via UserService and pass the JWT as `Authorization: Bearer <token>` on all requests.
