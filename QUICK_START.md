# Quick Start Guide

## Prerequisites ✅
- Java 17+ (You have Java 22)
- Maven 3.6+ (You have Maven 3.9.9)
- Docker Desktop (Installed and running)

## Starting the Application

### 1. Start PostgreSQL Database
```bash
docker-compose up -d
```

Verify it's running:
```bash
docker ps | grep postgres
```

### 2. Build and Run the Application

**Option A: Using Maven**
```bash
mvn spring-boot:run
```

**Option B: Using the JAR file**
```bash
mvn clean package
java -jar target/book-api-1.0.0.jar
```

The application will start on `http://localhost:8080`

## Testing the API

### Get All Books
```bash
curl http://localhost:8080/api/books
```

### Create a Book
```bash
curl -X POST http://localhost:8080/api/books \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Spring Boot in Action",
    "author": "Craig Walls",
    "isbn": "978-1617292545",
    "description": "A comprehensive guide to Spring Boot",
    "publicationYear": 2016
  }'
```

### Get Book by ID
```bash
curl http://localhost:8080/api/books/1
```

### Update a Book
```bash
curl -X PUT http://localhost:8080/api/books/1 \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Updated Title",
    "author": "Updated Author",
    "isbn": "978-1617292545",
    "description": "Updated description",
    "publicationYear": 2024
  }'
```

### Delete a Book
```bash
curl -X DELETE http://localhost:8080/api/books/1
```

### Get Books by Author
```bash
curl http://localhost:8080/api/books/author/Craig%20Walls
```

### Search Books by Title
```bash
curl "http://localhost:8080/api/books/search?title=Spring"
```

## Database Connection

The application connects to PostgreSQL running in Docker:
- **Host:** localhost
- **Port:** 5432
- **Database:** demo
- **Username:** postgres
- **Password:** password

## Stopping Services

```bash
# Stop PostgreSQL
docker-compose down

# To remove volumes (data will be lost)
docker-compose down -v
```

## Next Steps

You've completed Phase 2! Next up:
- **Phase 3:** Add JWT Authentication & API Documentation (Swagger/OpenAPI)
- **Phase 4:** Dockerize the Application
- **Phase 5:** Deploy to AWS ECS

