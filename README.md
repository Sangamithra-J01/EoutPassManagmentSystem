# EOutpass - Hostel Outpass Management System

A production-ready full-stack application for managing hostel outpass requests with role-based access control, QR code verification, and real-time notifications.

## 🚀 Features

### Authentication & Authorization
- JWT-based authentication
- Role-based access control (STUDENT, WARDEN, ADMIN, SECURITY)
- Secure password encryption with BCrypt
- Token refresh mechanism

### Student Features
- Apply for outpass with date/time selection
- Upload supporting documents
- Track outpass status (Pending/Approved/Rejected)
- View approval history
- Receive push notifications
- Generate QR code after approval

### Warden Features
- View pending outpass requests
- Approve/Reject with remarks
- View student details
- Quick statistics dashboard

### Admin Features
- User management (students, wardens, security)
- System-wide analytics
- Monthly reports
- Export reports as CSV
- User deactivation

### Security (Gate Verification)
- QR code scanning for entry/exit
- Real-time verification
- Prevent duplicate entries
- Mark entry/exit timestamps

## 🛠️ Tech Stack

### Backend
- **Framework**: Spring Boot 3.2.0
- **Language**: Java 17
- **Database**: PostgreSQL
- **Security**: Spring Security + JWT
- **API Documentation**: Swagger/OpenAPI 3.0
- **Build Tool**: Maven
- **Firebase**: Cloud Messaging for notifications

### Frontend
- **Framework**: React 18
- **Build Tool**: Vite 5
- **Routing**: React Router v6
- **State Management**: Zustand
- **API Client**: Axios
- **QR Code**: qrcode.react + react-qr-reader
- **UI Framework**: Tailwind CSS
- **Notifications**: React Hot Toast
- **Charts**: Chart.js

### Infrastructure
- **Containerization**: Docker & Docker Compose
- **Database**: PostgreSQL 15

## 📋 Project Structure

```
EOutpass_HostelOutpassManagmentSystem/
├── backend/
│   ├── src/main/java/com/eoutpass/
│   │   ├── controller/       # REST Controllers
│   │   ├── service/          # Business Logic
│   │   ├── repository/       # Data Access
│   │   ├── model/            # Entity Classes
│   │   ├── dto/              # Data Transfer Objects
│   │   ├── security/         # JWT & Security
│   │   ├── config/           # Configuration Classes
│   │   ├── exception/        # Exception Handling
│   │   ├── util/             # Utility Classes
│   │   └── EOutpassApplication.java
│   ├── src/main/resources/
│   │   └── application.properties
│   ├── pom.xml
│   └── Dockerfile
├── frontend/
│   ├── src/
│   │   ├── components/       # Reusable Components
│   │   ├── pages/            # Page Components
│   │   ├── services/         # API Services
│   │   ├── hooks/            # Custom Hooks
│   │   ├── context/          # State Management
│   │   ├── utils/            # Utility Functions
│   │   ├── routes/           # Routing Configuration
│   │   ├── assets/           # Static Assets
│   │   ├── App.jsx
│   │   └── main.jsx
│   ├── package.json
│   ├── vite.config.js
│   └── Dockerfile
├── database/
│   ├── schema.sql           # Database Schema
│   └── sample_data.sql      # Sample Data
├── docs/
│   ├── Postman_Collection.json
│   ├── ER_Diagram.md
│   └── API_Documentation.md
├── docker-compose.yml
└── README.md
```

## 🚀 Installation & Setup

### Prerequisites
- Docker & Docker Compose
- Java 17 (if running without Docker)
- Node.js 18+ (if running without Docker)
- PostgreSQL 15 (if running without Docker)

### Quick Start with Docker

1. **Clone the repository**
```bash
cd EOutpass_HostelOutpassManagmentSystem
```

2. **Create environment file**
```bash
cp .env.example .env
```

3. **Start all services**
```bash
docker-compose up -d
```

4. **Access the application**
- Frontend: http://localhost:5173
- Backend API: http://localhost:8080
- API Documentation: http://localhost:8080/swagger-ui.html
- Database: localhost:5432

### Manual Setup

#### Backend Setup
```bash
# Navigate to backend directory
cd backend

# Build the project
mvn clean install

# Run the application
mvn spring-boot:run
```

#### Frontend Setup
```bash
# Navigate to frontend directory
cd frontend

# Install dependencies
npm install

# Start development server
npm run dev

# Build for production
npm run build
```

#### Database Setup
```bash
# Create PostgreSQL database
createdb eoutpass_db

# Run schema and sample data
psql -U postgres -d eoutpass_db -f database/schema.sql
psql -U postgres -d eoutpass_db -f database/sample_data.sql
```

## 📚 API Documentation

### Base URL
```
http://localhost:8080/api
```

### Authentication Endpoints

#### Register
```
POST /auth/register
Content-Type: application/json

{
  "name": "John Doe",
  "email": "john@example.com",
  "password": "password123",
  "hostelBlock": "A",
  "roomNumber": "101"
}
```

#### Login
```
POST /auth/login
Content-Type: application/json

{
  "email": "john@example.com",
  "password": "password123"
}

Response:
{
  "success": true,
  "message": "Login successful",
  "data": {
    "token": "eyJhbGc...",
    "user": {
      "id": 1,
      "name": "John Doe",
      "email": "john@example.com",
      "role": "STUDENT"
    }
  }
}
```

### Outpass Endpoints

#### Apply for Outpass (Student)
```
POST /outpass/apply
Authorization: Bearer {token}
Content-Type: application/json

{
  "fromDateTime": "2024-02-20T10:00:00",
  "toDateTime": "2024-02-20T18:00:00",
  "reason": "Family visit",
  "documentUrl": "https://example.com/doc.pdf"
}
```

#### Get My Requests (Student)
```
GET /outpass/my-requests?page=0&size=10
Authorization: Bearer {token}
```

#### Get Pending Requests (Warden)
```
GET /outpass/pending/all?page=0&size=10
Authorization: Bearer {warden_token}
```

#### Approve Outpass (Warden)
```
POST /outpass/{outpassId}/approve
Authorization: Bearer {warden_token}
Content-Type: application/json

{
  "action": "APPROVE",
  "remarks": "Approved"
}
```

#### Reject Outpass (Warden)
```
POST /outpass/{outpassId}/reject
Authorization: Bearer {warden_token}
Content-Type: application/json

{
  "action": "REJECT",
  "remarks": "Invalid request"
}
```

### Security Endpoints

#### Verify Entry
```
POST /security/verify-entry?qrCode={qrCode}
Authorization: Bearer {security_token}
```

#### Verify Exit
```
POST /security/verify-exit?qrCode={qrCode}
Authorization: Bearer {security_token}
```

### Admin Endpoints

#### Get Dashboard Statistics
```
GET /admin/dashboard/stats
Authorization: Bearer {admin_token}
```

#### Get All Wardens
```
GET /admin/users/wardens
Authorization: Bearer {admin_token}
```

#### Get All Students
```
GET /admin/users/students
Authorization: Bearer {admin_token}
```

## 🔐 Security

- **JWT Authentication**: Secure token-based authentication with configurable expiration
- **Password Encryption**: BCrypt with salt for secure password storage
- **CORS Configuration**: Properly configured for allowed origins
- **Role-Based Authorization**: Method-level security with @PreAuthorize
- **SQL Injection Prevention**: Using JPA queries and parameterized queries
- **XSS Protection**: Proper input validation and sanitization
- **HTTPS Ready**: Can be deployed with SSL/TLS

## 📊 Database Schema

### Users Table
- `id`: Primary Key
- `name`: User Full Name
- `email`: Unique Email Address
- `password`: Encrypted Password
- `role`: ENUM (STUDENT, WARDEN, ADMIN, SECURITY)
- `hostelBlock`: Hostel Block Assignment
- `roomNumber`: Room Assignment
- `isActive`: Account Status
- `fcmToken`: Firebase Cloud Messaging Token
- `createdAt`: Account Creation Timestamp
- `updatedAt`: Last Update Timestamp

### OutpassRequests Table
- `id`: Primary Key
- `studentId`: FK to Users
- `wardenId`: FK to Users (approver)
- `fromDateTime`: Outpass Start
- `toDateTime`: Outpass End
- `reason`: Reason for Outpass
- `status`: ENUM (PENDING, APPROVED, REJECTED, COMPLETED)
- `wardenRemarks`: Approval/Rejection Remarks
- `qrCode`: Generated QR Code
- `entryTime`: Gate Entry Time
- `exitTime`: Gate Exit Time
- `entryVerified`: Entry Verification Flag
- `documentUrl`: Supporting Document URL
- `createdAt`: Request Creation Time
- `updatedAt`: Last Update Time

## 🧪 Sample Test Data

### Credentials for Testing
```
Admin:
Email: admin@eoutpass.com
Password: password123

Warden:
Email: warden1@eoutpass.com
Password: password123

Student:
Email: student1@eoutpass.com
Password: password123

Security:
Email: security@eoutpass.com
Password: password123
```

## 🐳 Docker Deployment

### Build Images
```bash
docker-compose build
```

### Start Services
```bash
docker-compose up -d
```

### Stop Services
```bash
docker-compose down
```

### View Logs
```bash
docker-compose logs -f backend
docker-compose logs -f frontend
```

## 📈 Performance Optimization

- Database indexing on frequently queried fields
- Pagination support for large datasets
- JWT token caching
- React component memoization
- Lazy loading for routes
- Image optimization

## 🔄 CI/CD Pipeline (Ready for Jenkins/GitHub Actions)

Create `.github/workflows/ci.yml` for automated testing and deployment

## 📝 Postman Collection

A complete Postman collection is provided in `docs/Postman_Collection.json`

Import steps:
1. Open Postman
2. Click "Import"
3. Select the JSON file
4. Replace `YOUR_TOKEN_HERE` with actual JWT tokens

## 🆘 Troubleshooting

### Database Connection Issues
```bash
# Check PostgreSQL status
docker-compose logs postgres

# Verify connection
psql -h localhost -U postgres -d eoutpass_db
```

### Backend Won't Start
```bash
# Check logs
docker-compose logs -f backend

# Rebuild
docker-compose down
docker-compose up --build backend
```

### Frontend Not Loading
```bash
# Clear cache and rebuild
cd frontend
npm cache clean --force
npm install
npm run dev
```

## 📄 License

This project is licensed under the MIT License.

## 👥 Support

For support, email: support@eoutpass.com

## 🎯 Future Enhancements

- [ ] WhatsApp integration for notifications
- [ ] Mobile app (React Native)
- [ ] Biometric authentication
- [ ] GPS tracking for outpass
- [ ] Late return penalties
- [ ] Parent notification system
- [ ] Analytics dashboard for parents
- [ ] Multi-language support
- [ ] SMS notifications
- [ ] Voice-based QR verification

## 📞 Contact

For questions or contributions, please contact the development team.

---

**Created**: February 2024
**Version**: 1.0.0
**Status**: Production Ready ✅
