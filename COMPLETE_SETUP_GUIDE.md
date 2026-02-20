# 🚀 Complete Full-Stack Setup Guide - EOutpass

**Date**: February 17, 2026
**Status**: Converting from H2 to PostgreSQL + Postman Integration

---

## 📋 Table of Contents

1. [PostgreSQL Installation & Setup](#1-postgresql-installation--setup)
2. [Update Backend for PostgreSQL](#2-update-backend-for-postgresql)
3. [Postman Collection Setup](#3-postman-collection-setup)
4. [Full-Stack Testing](#4-full-stack-testing)
5. [Production Deployment](#5-production-deployment)

---

## 1️⃣ PostgreSQL Installation & Setup

### Step 1.1: Install PostgreSQL

**On Windows:**
1. Download from: https://www.postgresql.org/download/windows/
2. Run the installer (Latest version recommended)
3. During installation:
   - Keep default port: **5432**
   - Set password for `postgres` user (remember this!)
   - Check "Add PostgreSQL binaries to PATH"

**Verify Installation:**
```bash
psql --version
```

### Step 1.2: Create Database and User

Open **pgAdmin 4** (comes with PostgreSQL) or use command line:

**Option A: Using pgAdmin 4 (GUI - Easiest)**
1. Open pgAdmin 4 (search in Start menu)
2. Right-click "Databases" → Create → Database
3. Name: `eoutpass_db`
4. Click Save
5. Done!

**Option B: Using Command Line (Terminal)**
```bash
psql -U postgres
```

Then run these commands:
```sql
-- Create database
CREATE DATABASE eoutpass_db;

-- Create user
CREATE USER eoutpass_user WITH PASSWORD 'eoutpass@123';

-- Grant privileges
ALTER ROLE eoutpass_user SET client_encoding TO 'utf8';
ALTER ROLE eoutpass_user SET default_transaction_isolation TO 'read committed';
ALTER ROLE eoutpass_user SET default_transaction_deferrable TO on;
ALTER ROLE eoutpass_user SET default_transaction_read_only TO off;
GRANT ALL PRIVILEGES ON DATABASE eoutpass_db TO eoutpass_user;

-- Exit
\q
```

**Verify Connection:**
```bash
psql -U eoutpass_user -d eoutpass_db -h localhost
```

---

## 2️⃣ Update Backend for PostgreSQL

### Step 2.1: Update pom.xml Dependencies

Replace H2 dependency with PostgreSQL:

**File**: `backend/pom.xml`

Find this section (around line 50-60):
```xml
<!-- H2 Database (Development) -->
<dependency>
    <groupId>com.h2database</groupId>
    <artifactId>h2</artifactId>
    <scope>runtime</scope>
</dependency>
```

Replace with:
```xml
<!-- PostgreSQL Database -->
<dependency>
    <groupId>org.postgresql</groupId>
    <artifactId>postgresql</artifactId>
    <version>42.7.1</version>
    <scope>runtime</scope>
</dependency>
```

### Step 2.2: Update application.properties

**File**: `backend/src/main/resources/application.properties`

Replace the entire database section:

**OLD (H2):**
```properties
# Database Configuration (H2 for development)
spring.datasource.url=jdbc:h2:mem:eoutpass_db
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=

# H2 Console
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console

# JPA Configuration
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
spring.jpa.hibernate.ddl-auto=create-drop
```

**NEW (PostgreSQL):**
```properties
# Database Configuration (PostgreSQL)
spring.datasource.url=jdbc:postgresql://localhost:5432/eoutpass_db
spring.datasource.driverClassName=org.postgresql.Driver
spring.datasource.username=eoutpass_user
spring.datasource.password=eoutpass@123

# Connection Pool Settings (HikariCP)
spring.datasource.hikari.maximum-pool-size=10
spring.datasource.hikari.minimum-idle=5
spring.datasource.hikari.connection-timeout=20000

# JPA Configuration
spring.jpa.database-platform=org.hibernate.dialect.PostgreSQL10Dialect
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=false
spring.jpa.properties.hibernate.format_sql=true
spring.jpa.properties.hibernate.jdbc.batch_size=20
spring.jpa.properties.hibernate.order_inserts=true
spring.jpa.properties.hibernate.order_updates=true
```

### Step 2.3: Rebuild Backend

Open terminal in backend folder:
```bash
cd backend
mvn clean install -DskipTests
```

Expected output:
```
[INFO] BUILD SUCCESS
```

### Step 2.4: Start Backend with PostgreSQL

```bash
cd backend
java -jar target/eoutpass-backend-1.0.0.jar
```

Watch for messages like:
```
...
Hibernate: create table users (...)
...
2026-02-17 HH:MM:SS - org.springframework.boot.StartupInfoLogger : Started EOutpassApplication
```

✅ Backend is now using PostgreSQL!

---

## 3️⃣ Postman Collection Setup

### Step 3.1: Install Postman

Download from: https://www.postman.com/downloads/

### Step 3.2: Import EOutpass API Collection

**Option A: Create Collection Manually**

1. **Open Postman**
2. **Click "Collections"** (left sidebar)
3. **Click "+"** to create new collection
4. Name: `EOutpass API`
5. Add requests below

**Option B: Import JSON File** (Skip to this section)

### Step 3.3: Add API Requests

Create these requests in **EOutpass API** collection:

#### 3.3.1: Authentication Requests

**Request 1: Register**
```
Name: Register User
Method: POST
URL: http://localhost:8080/api/auth/register

Body (JSON):
{
  "name": "Test Student",
  "email": "teststudent@eoutpass.com",
  "password": "Test@123",
  "hostelBlock": "B",
  "roomNumber": "202",
  "role": "STUDENT"
}
```

**Request 2: Login**
```
Name: Login
Method: POST
URL: http://localhost:8080/api/auth/login

Body (JSON):
{
  "email": "student1@eoutpass.com",
  "password": "password123"
}
```

Save response as environment variable:
- Go to **Tests** tab
- Add:
```javascript
pm.environment.set("authToken", pm.response.json().data.token);
```

**Request 3: Get Current User**
```
Name: Get Current User
Method: GET
URL: http://localhost:8080/api/auth/me

Headers:
Authorization: Bearer {{authToken}}
```

---

#### 3.3.2: Outpass Requests

**Request 4: Apply Outpass**
```
Name: Apply Outpass
Method: POST
URL: http://localhost:8080/api/outpass/apply

Headers:
Authorization: Bearer {{authToken}}

Body (JSON):
{
  "startDate": "2026-02-20",
  "endDate": "2026-02-22",
  "startTime": "10:00",
  "endTime": "18:00",
  "reason": "Family visit",
  "destinationPlace": "Home"
}
```

**Request 5: Get My Requests**
```
Name: Get My Outpass Requests
Method: GET
URL: http://localhost:8080/api/outpass/my-requests

Headers:
Authorization: Bearer {{authToken}}

Params:
page: 0
size: 10
```

**Request 6: Get Request Details**
```
Name: Get Outpass Details
Method: GET
URL: http://localhost:8080/api/outpass/1

Headers:
Authorization: Bearer {{authToken}}
```

---

#### 3.3.3: Warden Requests (Approval)

**Request 7: Get Pending Requests**
```
Name: Get Pending Requests (Warden)
Method: GET
URL: http://localhost:8080/api/outpass/pending/all

Headers:
Authorization: Bearer {{authToken}}
(Use warden account token)

Params:
page: 0
size: 10
```

**Request 8: Approve Outpass**
```
Name: Approve Outpass (Warden)
Method: POST
URL: http://localhost:8080/api/outpass/1/approve

Headers:
Authorization: Bearer {{authToken}}

Body (JSON):
{
  "remarks": "Approved - Safe travel"
}
```

**Request 9: Reject Outpass**
```
Name: Reject Outpass (Warden)
Method: POST
URL: http://localhost:8080/api/outpass/1/reject

Headers:
Authorization: Bearer {{authToken}}

Body (JSON):
{
  "remarks": "Please reapply with proper documents"
}
```

---

#### 3.3.4: Security Requests (Gate)

**Request 10: Verify Entry**
```
Name: Verify Entry (Security)
Method: POST
URL: http://localhost:8080/api/security/verify-entry

Headers:
Authorization: Bearer {{authToken}}

Params:
qrCode: abc123def456
```

**Request 11: Verify Exit**
```
Name: Verify Exit (Security)
Method: POST
URL: http://localhost:8080/api/security/verify-exit

Headers:
Authorization: Bearer {{authToken}}

Params:
qrCode: abc123def456
```

---

#### 3.3.5: Admin Requests

**Request 12: Get Dashboard Stats**
```
Name: Get Dashboard Stats (Admin)
Method: GET
URL: http://localhost:8080/api/admin/dashboard/stats

Headers:
Authorization: Bearer {{authToken}}
(Use admin account token)
```

**Request 13: Get All Users**
```
Name: Get All Students
Method: GET
URL: http://localhost:8080/api/admin/users/students

Headers:
Authorization: Bearer {{authToken}}
```

**Request 14: Deactivate User**
```
Name: Deactivate User (Admin)
Method: DELETE
URL: http://localhost:8080/api/admin/users/5/deactivate

Headers:
Authorization: Bearer {{authToken}}
```

---

### Step 3.4: Setup Environment Variables in Postman

1. Click **Environments** (left sidebar)
2. Click **"+"** to create new environment
3. Name: `EOutpass Dev`
4. Add these variables:

```
Variable Name: baseUrl
Value: http://localhost:8080/api

Variable Name: authToken
Value: (will be set automatically after login)

Variable Name: userId
Value: 1

Variable Name: outpassId
Value: 1
```

5. Save environment
6. **Select** this environment from dropdown (top right)

---

## 4️⃣ Full-Stack Testing

### Step 4.1: Start All Services

**Terminal 1 - Start Backend:**
```bash
cd backend
java -jar target/eoutpass-backend-1.0.0.jar
```

**Terminal 2 - Start Frontend:**
```bash
cd frontend
npm run dev
```

Wait for output:
```
VITE ready in 644 ms
Local: http://localhost:5173/
```

### Step 4.2: Verify PostgreSQL Connection

Backend console should show:
```
Hibernate: create table users ...
Hibernate: create table outpass_request ...
...
Started EOutpassApplication in 8.XXX seconds
```

### Step 4.3: Test Full Workflow

#### Scenario 1: Student Applies for Outpass
1. **Open Postman**
2. **Select** `EOutpass Dev` environment
3. **Run**: Login request with student credentials
4. Copy token → Response tab
5. **Run**: Apply Outpass request
6. **Expected**: Returns outpass request with ID and status PENDING

#### Scenario 2: Warden Approves
1. **Login** as warden (use different credentials)
2. **Run**: Get Pending Requests
3. **Copy** the request ID from response
4. **Run**: Approve Outpass (update URL with ID)
5. **Expected**: Status changes to APPROVED

#### Scenario 3: Security Verifies Entry
1. **Login** as security personnel
2. **Copy** QR code from approved outpass
3. **Run**: Verify Entry with QR code
4. **Expected**: Entry marked and timestamp recorded

#### Scenario 4: Browser Test
1. **Open**: http://localhost:5173
2. **Login** with student1@eoutpass.com / password123
3. **Apply** for outpass through UI
4. **Logout** and login as warden
5. **Approve** the request
6. **Verify** QR code appears for student

### Step 4.4: Check Database

Open pgAdmin or command line:
```bash
psql -U eoutpass_user -d eoutpass_db

-- View all tables
\dt

-- Check users
SELECT * FROM users;

-- Check outpass requests
SELECT * FROM outpass_request;

-- Exit
\q
```

---

## 5️⃣ Production Deployment Checklist

### 5.1: Update Configuration for Production

**File**: `backend/src/main/resources/application-prod.properties`

Create new file:
```properties
# Production Configuration
spring.application.name=eoutpass-backend

# Server
server.port=8080
server.servlet.context-path=/api

# Database (Production PostgreSQL)
spring.datasource.url=jdbc:postgresql://prod-db-host:5432/eoutpass_db
spring.datasource.username=eoutpass_prod_user
spring.datasource.password=${DB_PASSWORD}
spring.datasource.hikari.maximum-pool-size=30

# JPA
spring.jpa.hibernate.ddl-auto=validate
spring.jpa.show-sql=false

# JWT
jwt.expiration=604800000

# Logging
logging.level.root=WARN
logging.level.com.eoutpass=INFO
```

### 5.2: Security Updates

**Update CORS for production:**

**File**: `backend/src/main/java/com/eoutpass/config/CorsConfig.java`

```java
@Override
public void addCorsMappings(CorsRegistry registry) {
    registry.addMapping("/api/**")
            .allowedOrigins("https://yourdomain.com")
            .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
            .allowedHeaders("*")
            .allowCredentials(true)
            .maxAge(3600);
}
```

### 5.3: Build for Production

```bash
cd backend
mvn clean package -DskipTests -Pprod
```

### 5.4: Deploy JAR

Option A - Linux Server:
```bash
scp target/eoutpass-backend-1.0.0.jar user@server:/app/
ssh user@server
cd /app
java -jar eoutpass-backend-1.0.0.jar --spring.profiles.active=prod
```

Option B - Docker:
```bash
docker build -t eoutpass-backend .
docker run -e DB_PASSWORD=xxx -p 8080:8080 eoutpass-backend
```

---

## 📝 Test Accounts for Full Testing

| Email | Password | Role |
|-------|----------|------|
| student1@eoutpass.com | password123 | STUDENT |
| student2@eoutpass.com | password123 | STUDENT |
| student3@eoutpass.com | password123 | STUDENT |
| warden1@eoutpass.com | password123 | WARDEN |
| warden2@eoutpass.com | password123 | WARDEN |
| admin@eoutpass.com | password123 | ADMIN |
| security@eoutpass.com | password123 | SECURITY |

---

## 🔗 API Documentation

After backend starts, visit:
```
http://localhost:8080/swagger-ui.html
```

All 18+ endpoints documented with:
- Request/Response examples
- Parameter descriptions
- Try-it-out feature (test in browser)

---

## ✅ Completion Checklist

- [ ] PostgreSQL installed and database created
- [ ] Backend pom.xml updated with PostgreSQL dependency
- [ ] application.properties configured with PostgreSQL credentials
- [ ] Backend rebuilt and started successfully
- [ ] Postman installed
- [ ] EOutpass API collection created in Postman
- [ ] Environment variables set in Postman
- [ ] Login tested and token captured
- [ ] All 14+ API requests working
- [ ] Frontend tested at http://localhost:5173
- [ ] Full workflow tested (Student → Warden → Security)
- [ ] Database verified in pgAdmin/psql
- [ ] Swagger API documentation accessible

---

## 🆘 Troubleshooting

### PostgreSQL Connection Issues

**Error**: `Connection refused`
```
Solution:
1. Check PostgreSQL is running: pg_isready -U eoutpass_user
2. Verify port 5432 is open
3. Check credentials in application.properties
```

### Postman Token Expiration

**Issue**: 401 Unauthorized after some time
```
Solution:
1. Run Login request again
2. Copy new token from response
3. Manually update {{authToken}} in Tests tab
OR use this in Login test:
pm.environment.set("authToken", pm.response.json().data.token);
```

### Frontend API Errors

**Issue**: 404 or CORS errors
```
Solution:
1. Ensure backend is running on 8080
2. Check vite.config.js proxy settings
3. Verify CORS is enabled in CorsConfig.java
```

---

## 📞 Next Steps

1. **Follow all steps above in order**
2. **Test each section as you go**
3. **Keep Postman collection for API testing**
4. **Document any custom changes**
5. **Set up CI/CD pipeline** (GitHub Actions, Jenkins)
6. **Configure SSL/TLS** for production
7. **Set up monitoring** (New Relic, DataDog)
8. **Configure backup strategy** for PostgreSQL

---

**Your EOutpass application will be a complete full-stack solution! 🚀**

For support: Check SECURITY.md, API_DOCUMENTATION.md, and ARCHITECTURE.md
