# Phase 3: JWT Authentication & API Documentation - Complete Guide

## ✅ What Has Been Implemented

### 1. JWT Authentication System
- **User Entity**: User model with roles (ROLE_USER, ROLE_ADMIN)
- **UserRepository**: Data access for users
- **UserService**: User management and authentication
- **JwtService**: Token generation and validation
- **JwtAuthenticationFilter**: Filter that validates JWT tokens on each request
- **SecurityConfig**: Spring Security configuration
- **AuthController**: Login and registration endpoints

### 2. Swagger/OpenAPI Documentation
- **OpenAPIConfiguration**: Swagger UI setup with JWT authentication support
- **Swagger Annotations**: Added to all controllers for API documentation

## 🔐 Authentication Endpoints

### Register a New User
```bash
POST http://localhost:8080/api/auth/register
Content-Type: application/json

{
  "username": "testuser",
  "password": "password123",
  "email": "test@example.com"
}
```

**Response:**
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "type": "Bearer",
  "username": "testuser",
  "email": "test@example.com"
}
```

### Login
```bash
POST http://localhost:8080/api/auth/login
Content-Type: application/json

{
  "username": "testuser",
  "password": "password123"
}
```

**Response:** Same as registration - returns JWT token

## 📚 Protected Book Endpoints

### Public Endpoints (No Authentication Required)
- `GET /api/books` - Get all books
- `GET /api/books/{id}` - Get book by ID
- `GET /api/books/author/{author}` - Get books by author
- `GET /api/books/search?title={title}` - Search books

### Protected Endpoints (Require Authentication)

**Requires USER or ADMIN role:**
- `POST /api/books` - Create a book
- `PUT /api/books/{id}` - Update a book

**Requires ADMIN role only:**
- `DELETE /api/books/{id}` - Delete a book

### Using Protected Endpoints

Include the JWT token in the Authorization header:

```bash
curl -X POST http://localhost:8080/api/books \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer YOUR_JWT_TOKEN_HERE" \
  -d '{
    "title": "New Book",
    "author": "Author Name",
    "isbn": "978-1234567890",
    "description": "Book description",
    "publicationYear": 2024
  }'
```

## 📖 Swagger UI

Access the interactive API documentation at:
**http://localhost:8080/swagger-ui.html**

### Features:
- View all API endpoints
- See request/response schemas
- Test endpoints directly from the browser
- Authenticate using JWT token (click "Authorize" button)

### How to Use Swagger UI:
1. Start the application: `mvn spring-boot:run`
2. Open browser: `http://localhost:8080/swagger-ui.html`
3. Click "Authorize" button (🔒 icon)
4. Enter your JWT token (without "Bearer " prefix)
5. Click "Authorize" then "Close"
6. Now you can test protected endpoints directly!

## 🧪 Testing the Complete Flow

### Step 1: Register a User
```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "username": "admin",
    "password": "admin123",
    "email": "admin@example.com"
  }'
```

Save the `token` from the response.

### Step 2: Create a Book (Using Token)
```bash
curl -X POST http://localhost:8080/api/books \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer YOUR_TOKEN_HERE" \
  -d '{
    "title": "Spring Security Guide",
    "author": "John Doe",
    "isbn": "978-0123456789",
    "description": "A guide to Spring Security",
    "publicationYear": 2024
  }'
```

### Step 3: View All Books
```bash
curl http://localhost:8080/api/books
```
(No authentication needed)

### Step 4: Update a Book
```bash
curl -X PUT http://localhost:8080/api/books/1 \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer YOUR_TOKEN_HERE" \
  -d '{
    "title": "Updated Title",
    "author": "Updated Author",
    "isbn": "978-0123456789",
    "description": "Updated description",
    "publicationYear": 2024
  }'
```

### Step 5: Delete a Book (Admin Only)
```bash
curl -X DELETE http://localhost:8080/api/books/1 \
  -H "Authorization: Bearer YOUR_TOKEN_HERE"
```

**Note:** To delete books, you need an ADMIN role. Regular users can only create/update.

## 🔑 Creating an Admin User

Currently, registration creates users with ROLE_USER. To create an admin user, you can:

1. Register a regular user
2. Manually update the database to add ROLE_ADMIN role

Or add a data initialization script (future enhancement).

## 📋 New File Structure

```
src/main/java/com/microservices/bookapi/
├── BookApiApplication.java
├── config/
│   ├── SecurityConfig.java          ✅ NEW
│   └── OpenAPIConfiguration.java    ✅ NEW
├── controller/
│   ├── BookController.java          ✅ UPDATED (Security + Swagger)
│   └── AuthController.java          ✅ NEW
├── dto/
│   ├── LoginRequest.java            ✅ NEW
│   ├── LoginResponse.java           ✅ NEW
│   └── RegisterRequest.java         ✅ NEW
├── model/
│   ├── Book.java
│   ├── User.java                    ✅ NEW
│   └── Role.java                    ✅ NEW
├── repository/
│   ├── BookRepository.java
│   └── UserRepository.java          ✅ NEW
├── security/
│   └── JwtAuthenticationFilter.java ✅ NEW
└── service/
    ├── BookService.java
    ├── JwtService.java              ✅ NEW
    └── UserService.java             ✅ NEW
```

## 🔧 Configuration

### JWT Settings (application.properties)
- `jwt.secret`: Secret key for signing tokens (256+ bits)
- `jwt.expiration`: Token expiration time (default: 24 hours)

### Security Configuration
- CSRF disabled (for stateless JWT)
- Session management: STATELESS
- Public endpoints: `/api/auth/**`, `/swagger-ui/**`, `/api/books` (GET)
- Protected endpoints: All other `/api/books/**` operations

## 🎯 Key Features

1. **Stateless Authentication**: No server-side sessions
2. **Role-Based Access Control**: USER and ADMIN roles
3. **Token Expiration**: 24 hours (configurable)
4. **Interactive API Docs**: Swagger UI with authentication
5. **Secure Password Storage**: BCrypt hashing

## 🚀 Next Steps

Phase 3 is complete! You can now:
- Test authentication with curl/Postman
- Use Swagger UI for interactive testing
- Secure your API endpoints
- Document your API automatically

Ready for Phase 4: Dockerize the Application!

