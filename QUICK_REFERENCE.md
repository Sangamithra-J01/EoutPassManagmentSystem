# Quick Reference Guide

## Endpoints Reference

### Authentication
- `POST /auth/register` - User registration
- `POST /auth/login` - User login
- `GET /auth/current-user` - Get current user
- `POST /auth/update-fcm-token` - Update FCM token

### Outpass Management
- `POST /outpass/apply` - Apply for outpass
- `GET /outpass/my-requests` - Get student's requests
- `GET /outpass/pending` - Get pending requests (Warden)
- `GET /outpass/all` - Get all requests (Admin)
- `GET /outpass/:id` - Get request details
- `POST /outpass/:id/approve` - Approve request
- `POST /outpass/:id/reject` - Reject request

### Security & Verification
- `POST /security/verify-entry` - Verify entry QR
- `POST /security/verify-exit` - Verify exit QR

### Admin Functions
- `GET /admin/dashboard/stats` - Get dashboard statistics
- `GET /admin/users/wardens` - Get all wardens
- `GET /admin/users/students` - Get all students
- `GET /admin/users/security` - Get security personnel
- `POST /admin/users/:id/deactivate` - Deactivate user

### User Management
- `GET /user/profile` - Get user profile

---

## User Credentials (Testing)

| Role | Email | Password |
|------|-------|----------|
| Student | student1@eoutpass.com | password123 |
| Student | student2@eoutpass.com | password123 |
| Warden | warden1@eoutpass.com | password123 |
| Warden | warden2@eoutpass.com | password123 |
| Admin | admin@eoutpass.com | password123 |
| Security | security@eoutpass.com | password123 |

---

## Frontend Routes

```
/                    → Redirect to dashboard or login
/login              → Login page
/register           → Registration page

/student/dashboard  → Student home (Protected, STUDENT role)
/student/apply      → Apply for outpass (Protected, STUDENT role)
/student/history    → View history & QR (Protected, STUDENT role)

/warden/dashboard   → Pending requests (Protected, WARDEN role)

/admin/dashboard    → Admin dashboard (Protected, ADMIN role)

/security/verify    → QR scanner (Protected, SECURITY role)

/unauthorized       → 403 error page
/not-found          → 404 error page
```

---

## Database Quick Access

```sql
-- All users
SELECT * FROM users;

-- All outpass requests
SELECT * FROM outpass_requests;

-- Pending requests with student and warden names
SELECT 
  pr.id, 
  s.name as student, 
  w.name as warden, 
  pr.status, 
  pr.from_date_time 
FROM outpass_requests pr
JOIN users s ON pr.student_id = s.id
JOIN users w ON pr.warden_id = w.id
WHERE pr.status = 'PENDING';

-- Student's requests
SELECT * FROM outpass_requests 
WHERE student_id = 1 
ORDER BY created_at DESC;

-- Approved rate
SELECT 
  ROUND(100.0 * COUNT(*) FILTER (WHERE status = 'APPROVED') / COUNT(*), 2) as approval_rate 
FROM outpass_requests;

-- Count by status
SELECT status, COUNT(*) as count 
FROM outpass_requests 
GROUP BY status;
```

---

## Common Tasks

### Register New User
1. Navigate to /register
2. Fill in: Name, Email, Password, Hostel Block, Room Number
3. Click Register
4. Redirected to login
5. Login with credentials

### Apply for Outpass
1. Student logs in
2. Click "Apply for Outpass"
3. Fill: From Date/Time, To Date/Time, Reason
4. Optional: Add document URL
5. Click "Submit"
6. Get confirmation

### Approve Outpass
1. Warden logs in
2. View pending requests
3. Click on request to expand
4. Review student details
5. Enter remarks (optional)
6. Click "Approve" or "Reject"
7. Request status updates

### Verify at Gate
1. Security logs in
2. Go to Verify page
3. Select mode: Entry or Exit
4. Scan QR code with camera
5. Get confirmation
6. Status updates

### View Analytics
1. Admin logs in
2. Dashboard shows:
   - Total requests
   - Approved count
   - Rejected count
   - Pending count
   - Approval rate percentage
   - Line chart visualization

---

## Environment Variables

### Backend (.env)
```properties
# Database
DB_URL=jdbc:postgresql://localhost:5432/eoutpass_db
DB_USERNAME=postgres
DB_PASSWORD=postgres

# JWT
JWT_SECRET=your-secret-key-min-32-chars
JWT_EXPIRATION=86400000

# Server
SERVER_PORT=8080

# Firebase (Optional)
FIREBASE_CONFIG_PATH=path/to/firebase-config.json
```

### Frontend (.env.development)
```
VITE_API_URL=http://localhost:8080/api
VITE_APP_NAME=EOutpass
```

### Frontend (.env.production)
```
VITE_API_URL=https://api.eoutpass.com/api
VITE_APP_NAME=EOutpass
```

---

## Build & Run Commands

### Backend
```bash
# Development
mvn clean install
mvn spring-boot:run

# Production build
mvn clean package -DskipTests
java -jar target/eoutpass-1.0.0.jar

# Tests
mvn test
```

### Frontend
```bash
# Installation
npm install

# Development
npm run dev

# Production build
npm run build

# Preview
npm run preview

# Lint
npm run lint
```

### Docker
```bash
# Start all services
docker-compose up -d

# View logs
docker-compose logs -f

# Stop services
docker-compose down

# Rebuild and start
docker-compose up -d --build

# Access services
# Frontend: http://localhost:5173
# Backend: http://localhost:8080
# Swagger: http://localhost:8080/swagger-ui.html
```

---

## Database Setup

```bash
# Create database
createdb -U postgres eoutpass_db

# Run schema
psql -U postgres -d eoutpass_db < database/schema.sql

# Load sample data
psql -U postgres -d eoutpass_db < database/sample_data.sql

# Verify
psql -U postgres -d eoutpass_db
\dt  -- List tables
SELECT * FROM users;  -- Verify data
```

---

## API Response Format

### Success Response
```json
{
  "success": true,
  "message": "Operation successful",
  "data": { /* actual data */ },
  "statusCode": 200
}
```

### Error Response
```json
{
  "success": false,
  "message": "Error description",
  "data": null,
  "statusCode": 400
}
```

### Paginated Response
```json
{
  "success": true,
  "data": [ /* items */ ],
  "pagination": {
    "page": 1,
    "pageSize": 20,
    "totalElements": 100,
    "totalPages": 5
  },
  "statusCode": 200
}
```

---

## JWT Token Structure

```
Header:
{
  "alg": "HS512",
  "typ": "JWT"
}

Payload:
{
  "sub": "user@email.com",
  "id": "1",
  "role": "STUDENT",
  "iat": 1234567890,
  "exp": 1234654290
}

Signature: HMACSHA512(base64(header) + "." + base64(payload), secret)
```

---

## Status Codes

| Code | Meaning | Example |
|------|---------|---------|
| 200 | OK | Request successful |
| 201 | Created | Resource created |
| 400 | Bad Request | Invalid input |
| 401 | Unauthorized | Missing/invalid token |
| 403 | Forbidden | Insufficient permissions |
| 404 | Not Found | Resource not found |
| 409 | Conflict | Duplicate entry |
| 500 | Server Error | Internal error |

---

## Common HTTP Headers

```
Authorization: Bearer <jwt-token>
Content-Type: application/json
Accept: application/json
CORS: Enabled for localhost:3000, localhost:5173
```

---

## Debugging Tips

### Frontend
```javascript
// Check authentication
console.log(localStorage.getItem('eoutpass_store'))

// Decode JWT
import jwtDecode from 'jwt-decode'
const token = localStorage.getItem('token')
console.log(jwtDecode(token))

// Check API calls
// Open DevTools → Network tab → XHR
```

### Backend
```bash
# Check logs
tail -f logs/application.log

# View queries
# Enable in application.properties:
logging.level.org.hibernate.SQL=DEBUG

# Database verification
psql -U postgres eoutpass_db
SELECT * FROM users;
```

---

## Important Files

| Path | Purpose |
|------|---------|
| backend/pom.xml | Backend dependencies |
| frontend/package.json | Frontend dependencies |
| database/schema.sql | Database schema |
| database/sample_data.sql | Test data |
| .env.example | Environment template |
| docker-compose.yml | Docker config |
| docs/API_DOCUMENTATION.md | API specs |
| docs/ER_DIAGRAM.md | Database design |
| DEPLOYMENT.md | Production guide |

---

## Quick Links

- **API Docs**: http://localhost:8080/swagger-ui.html
- **Frontend**: http://localhost:5173
- **Backend API**: http://localhost:8080/api
- **Database**: localhost:5432
- **Postman Collection**: See `docs/Postman_Collection.json`

---

## Role Permissions

| Feature | Student | Warden | Admin | Security |
|---------|---------|--------|-------|----------|
| Apply Outpass | ✓ | ✗ | ✗ | ✗ |
| View My Requests | ✓ | ✗ | ✗ | ✗ |
| Review Requests | ✗ | ✓ | ✗ | ✗ |
| Approve/Reject | ✗ | ✓ | ✗ | ✗ |
| Verify QR Code | ✗ | ✗ | ✗ | ✓ |
| View Analytics | ✗ | ✗ | ✓ | ✗ |
| Manage Users | ✗ | ✗ | ✓ | ✗ |

---

## Useful Dev Tools

- **Postman**: API testing
- **pgAdmin**: Database management
- **VS Code**: Code editor
- **Git**: Version control
- **Docker**: Containerization
- **Chrome DevTools**: Browser debugging
- **Swagger UI**: API documentation

---

**Last Updated**: February 2024
**Version**: 1.0.0

For more detailed information, see the full documentation files.
