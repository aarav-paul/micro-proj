# Book API - Spring Boot Microservices Platform

A Spring Boot REST API for managing books with PostgreSQL database, featuring JWT authentication, role-based access control, and Swagger/OpenAPI documentation.

## 🚀 Features

- ✅ RESTful API for book management (CRUD operations)
- ✅ JWT-based authentication
- ✅ Role-based access control (USER, ADMIN)
- ✅ Swagger/OpenAPI documentation
- ✅ PostgreSQL database with Docker
- ✅ Spring Security integration

## 📋 Prerequisites

- Java 17+
- Maven 3.6+
- Docker Desktop

## 🛠️ Getting Started

### 1. Clone the Repository

```bash
git clone <your-repo-url>
cd MicroservicesPlatform
```

### 2. Configure Application Properties

Copy the example configuration file:

```bash
cp application.properties.example src/main/resources/application.properties
```

Edit `src/main/resources/application.properties` and update:
- Database password
- JWT secret key (use a secure random string, at least 256 bits)

### 3. Start PostgreSQL Database

```bash
docker-compose up -d
```

This will start a PostgreSQL container on port **5433** (to avoid conflicts with local PostgreSQL).

### 4. Build the Application

```bash
mvn clean package
```

### 5. Run the Application

```bash
mvn spring-boot:run
```

Or run the JAR file:

```bash
java -jar target/book-api-1.0.0.jar
```

The application will start on `http://localhost:8080`

## 📚 API Endpoints

### Public Endpoints (No Authentication Required)

#### Get All Books
```bash
GET http://localhost:8080/api/books
```

#### Get Book by ID
```bash
GET http://localhost:8080/api/books/{id}
```

#### Get Books by Author
```bash
GET http://localhost:8080/api/books/author/{author}
```

#### Search Books by Title
```bash
GET http://localhost:8080/api/books/search?title=Spring
```

### Authentication Endpoints

#### Register a New User
```bash
POST http://localhost:8080/api/auth/register
Content-Type: application/json

{
  "username": "testuser",
  "password": "password123",
  "email": "test@example.com"
}
```

Response:
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "type": "Bearer",
  "username": "testuser",
  "email": "test@example.com"
}
```

#### Login
```bash
POST http://localhost:8080/api/auth/login
Content-Type: application/json

{
  "username": "testuser",
  "password": "password123"
}
```

### Protected Endpoints (Require Authentication)

#### Create a Book (Requires USER or ADMIN role)
```bash
POST http://localhost:8080/api/books
Content-Type: application/json
Authorization: Bearer YOUR_JWT_TOKEN_HERE

{
  "title": "Spring Boot in Action",
  "author": "Craig Walls",
  "isbn": "978-1617292545",
  "description": "A comprehensive guide to Spring Boot",
  "publicationYear": 2016
}
```

#### Update a Book (Requires USER or ADMIN role)
```bash
PUT http://localhost:8080/api/books/{id}
Content-Type: application/json
Authorization: Bearer YOUR_JWT_TOKEN_HERE

{
  "title": "Updated Title",
  "author": "Updated Author",
  "isbn": "978-1617292545",
  "description": "Updated description",
  "publicationYear": 2024
}
```

#### Delete a Book (Requires ADMIN role only)
```bash
DELETE http://localhost:8080/api/books/{id}
Authorization: Bearer YOUR_JWT_TOKEN_HERE
```

## 📖 Swagger UI

Access the interactive API documentation at:

**http://localhost:8080/swagger-ui.html**

Features:
- View all API endpoints
- See request/response schemas
- Test endpoints directly from the browser
- Authenticate using JWT token (click "Authorize" button)

## 🗄️ Database

The application uses PostgreSQL running in Docker. The database configuration is in `src/main/resources/application.properties`.

Database details:
- Host: localhost
- Port: 5433 (mapped from container port 5432)
- Database: demo
- Username: postgres
- Password: password (change in production!)

## 📁 Project Structure

```
src/
├── main/
│   ├── java/
│   │   └── com/microservices/bookapi/
│   │       ├── BookApiApplication.java
│   │       ├── config/
│   │       │   ├── SecurityConfig.java
│   │       │   └── OpenAPIConfiguration.java
│   │       ├── controller/
│   │       │   ├── BookController.java
│   │       │   └── AuthController.java
│   │       ├── dto/
│   │       │   ├── LoginRequest.java
│   │       │   ├── LoginResponse.java
│   │       │   └── RegisterRequest.java
│   │       ├── model/
│   │       │   ├── Book.java
│   │       │   ├── User.java
│   │       │   └── Role.java
│   │       ├── repository/
│   │       │   ├── BookRepository.java
│   │       │   └── UserRepository.java
│   │       ├── security/
│   │       │   └── JwtAuthenticationFilter.java
│   │       └── service/
│   │           ├── BookService.java
│   │           ├── JwtService.java
│   │           └── UserService.java
│   └── resources/
│       └── application.properties
└── test/
```

## 🛠️ Technologies Used

- **Spring Boot 3.2.0** - Framework
- **Spring Security** - Authentication & Authorization
- **Spring Data JPA** - Data persistence
- **PostgreSQL** - Database
- **JWT (JJWT)** - Token-based authentication
- **Swagger/OpenAPI** - API documentation
- **Docker** - Containerization
- **Maven** - Build tool

## 🐳 Docker Support

### Running with Docker Compose (Recommended)

```bash
# Build and start all services (database + application)
docker-compose up --build

# Or run in detached mode
docker-compose up -d --build

# View logs
docker-compose logs -f app

# Stop services
docker-compose down
```

The application will be available at `http://localhost:8080`

### Building Docker Image Manually

```bash
# Build the image
docker build -t book-api:latest .

# Run the container (requires database)
docker run -p 8080:8080 \
  -e SPRING_DATASOURCE_URL=jdbc:postgresql://host.docker.internal:5433/demo \
  book-api:latest
```

## 📝 Project Phases

- ✅ **Phase 1**: Install Tools
- ✅ **Phase 2**: Build Simple Spring Boot REST API
- ✅ **Phase 3**: Add Authentication & API Documentation (JWT, Swagger)
- ✅ **Phase 4**: Dockerize the Application
- ⏳ **Phase 5**: Deploy to AWS ECS
- ⏳ **Phase 6**: CI/CD with Jenkins
- ⏳ **Phase 7**: Kubernetes
- ⏳ **Phase 8**: Monitoring with Actuator

## 🔒 Security Notes

- **JWT Secret**: Change the default JWT secret in `application.properties` for production
- **Database Password**: Use strong passwords in production
- **HTTPS**: Always use HTTPS in production environments
- **Token Expiration**: Default is 24 hours (configurable)

## 📖 Documentation

- [PHASE3_GUIDE.md](PHASE3_GUIDE.md) - Complete Phase 3 implementation guide
- [PHASE4_GUIDE.md](PHASE4_GUIDE.md) - Complete Phase 4 Docker guide
- [QUICK_START.md](QUICK_START.md) - Quick start guide

## 🤝 Contributing

This is a learning project. Feel free to fork and experiment!

## 📄 License

This project is for educational purposes.

