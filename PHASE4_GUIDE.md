# Phase 4: Dockerize the Application - Complete Guide

## ✅ What Has Been Implemented

### 1. Dockerfile
- **Multi-stage build** for optimized image size
- **Stage 1**: Build the application using Maven
- **Stage 2**: Run the application using JRE (smaller than JDK)
- **Health check** configured for container orchestration
- **Non-root user** for security

### 2. Docker Compose
- **Database service**: PostgreSQL container
- **Application service**: Spring Boot app container
- **Networking**: Both services on same network
- **Dependencies**: App waits for database to be healthy
- **Environment variables**: Database connection configured

### 3. Configuration
- **Environment variable support**: Application properties can be overridden
- **Docker networking**: Services communicate via service names
- **Health checks**: Both services have health checks

## 🚀 How to Use

### Option 1: Run Everything with Docker Compose (Recommended)

```bash
# Build and start all services
docker-compose up --build

# Or run in detached mode (background)
docker-compose up -d --build

# View logs
docker-compose logs -f app

# Stop services
docker-compose down

# Stop and remove volumes (data will be lost)
docker-compose down -v
```

### Option 2: Build Docker Image Manually

```bash
# Build the Docker image
docker build -t book-api:latest .

# Run the container (requires database to be running)
docker run -p 8080:8080 \
  -e SPRING_DATASOURCE_URL=jdbc:postgresql://host.docker.internal:5433/demo \
  -e SPRING_DATASOURCE_USERNAME=postgres \
  -e SPRING_DATASOURCE_PASSWORD=password \
  book-api:latest
```

### Option 3: Run Database Only (for local development)

```bash
# Start only the database
docker-compose up -d db

# Run the application locally
mvn spring-boot:run
```

## 📋 Docker Compose Services

### Database Service (`db`)
- **Image**: `postgres:15-alpine`
- **Port**: `5433:5432` (host:container)
- **Volume**: Persistent data storage
- **Health Check**: Checks if PostgreSQL is ready

### Application Service (`app`)
- **Build**: From Dockerfile in current directory
- **Port**: `8080:8080` (host:container)
- **Environment**: Database connection via service name `db`
- **Depends On**: Waits for database to be healthy
- **Restart Policy**: Restarts unless stopped

## 🔧 Configuration Details

### Environment Variables (Docker Compose)

The application service uses these environment variables:
- `SPRING_DATASOURCE_URL`: Database connection URL (uses service name `db`)
- `SPRING_DATASOURCE_USERNAME`: Database username
- `SPRING_DATASOURCE_PASSWORD`: Database password
- `SPRING_JPA_HIBERNATE_DDL_AUTO`: Hibernate DDL mode

### Network Configuration

Both services are on the `app-network` bridge network, allowing them to communicate using service names:
- App connects to database using: `jdbc:postgresql://db:5432/demo`
- Service name `db` resolves to the database container

## 🧪 Testing the Dockerized Application

### 1. Start the Services

```bash
docker-compose up -d --build
```

### 2. Check Status

```bash
# View running containers
docker-compose ps

# Check logs
docker-compose logs app
docker-compose logs db
```

### 3. Test the API

```bash
# Test health (if actuator is enabled)
curl http://localhost:8080/actuator/health

# Get all books
curl http://localhost:8080/api/books

# Access Swagger UI
open http://localhost:8080/swagger-ui.html
```

### 4. Test Authentication

```bash
# Register a user
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{"username":"testuser","password":"password123","email":"test@example.com"}'

# Create a book (use token from registration)
curl -X POST http://localhost:8080/api/books \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer YOUR_TOKEN_HERE" \
  -d '{"title":"Docker Guide","author":"John Doe","isbn":"978-1234567890","description":"Docker guide","publicationYear":2024}'
```

## 📊 Docker Image Details

### Build Process
1. **Stage 1 (Build)**:
   - Uses `maven:3.9-eclipse-temurin-17` image
   - Downloads Maven dependencies (cached layer)
   - Compiles and packages the application
   - Creates `book-api-1.0.0.jar`

2. **Stage 2 (Runtime)**:
   - Uses `eclipse-temurin:17-jre-alpine` (smaller image)
   - Copies JAR from build stage
   - Runs as non-root user
   - Exposes port 8080

### Image Size Optimization
- **Multi-stage build**: Only final artifacts in runtime image
- **Alpine base**: Smaller JRE image
- **No build tools**: Maven not included in final image

## 🔍 Troubleshooting

### Application Won't Start

```bash
# Check logs
docker-compose logs app

# Check if database is healthy
docker-compose ps

# Restart services
docker-compose restart
```

### Database Connection Issues

```bash
# Verify database is running
docker-compose ps db

# Check database logs
docker-compose logs db

# Test database connection from app container
docker-compose exec app ping db
```

### Port Already in Use

```bash
# Change port in docker-compose.yml
ports:
  - "8081:8080"  # Use different host port

# Or stop conflicting service
lsof -ti:8080 | xargs kill -9
```

### Rebuild After Code Changes

```bash
# Force rebuild
docker-compose up --build --force-recreate

# Or rebuild specific service
docker-compose up --build app
```

## 📁 Files Added/Modified

### New Files
- `Dockerfile` - Multi-stage build configuration
- `.dockerignore` - Files to exclude from Docker build
- `PHASE4_GUIDE.md` - This guide

### Modified Files
- `docker-compose.yml` - Added application service
- `application.properties` - Added environment variable support

## 🎯 Key Benefits

1. **Consistency**: Same environment for all developers
2. **Isolation**: No conflicts with local installations
3. **Portability**: Works on any machine with Docker
4. **Production-like**: Similar to deployment environment
5. **Easy setup**: One command to start everything

## 🚀 Next Steps

Phase 4 is complete! You can now:
- Run the entire application stack with one command
- Deploy to any Docker-compatible platform
- Test in isolated environments
- Scale services independently

Ready for Phase 5: Deploy to AWS ECS!

