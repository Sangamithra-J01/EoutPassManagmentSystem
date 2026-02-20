# Backend Installation & Setup

## Prerequisites
- Java 17 or higher
- Maven 3.9+
- PostgreSQL 15+
- Git

## Local Development Setup

### 1. Database Setup
```bash
# Create database
createdb eoutpass_db

# Run schema
psql -U postgres -d eoutpass_db -f database/schema.sql

# Load sample data
psql -U postgres -d eoutpass_db -f database/sample_data.sql
```

### 2. Backend Setup
```bash
cd backend

# Install dependencies
mvn clean install

# Run the application
mvn spring-boot:run

# Or build and run JAR
mvn clean package
java -jar target/eoutpass-backend-1.0.0.jar
```

### 3. API Access
- Swagger UI: http://localhost:8080/swagger-ui.html
- API Base: http://localhost:8080/api

## Docker Setup
```bash
docker-compose up -d postgres backend
```

## Configuration

### application.properties
```properties
# Database
spring.datasource.url=jdbc:postgresql://localhost:5432/eoutpass_db
spring.datasource.username=postgres
spring.datasource.password=postgres

# JWT
jwt.secret=your-secret-key
jwt.expiration=86400000

# Server
server.port=8080
```

## Build Artifacts
```bash
# Clean build
mvn clean build

# Skip tests
mvn clean package -DskipTests

# Run tests
mvn test
```

## Troubleshooting

### Port 8080 already in use
```bash
# Find process using port
lsof -i :8080

# Kill process
kill -9 <PID>
```

### Database connection failed
```bash
# Check PostgreSQL status
sudo systemctl status postgresql

# Verify connection
psql -h localhost -U postgres -d eoutpass_db
```
