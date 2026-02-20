# Architecture Overview

## System Architecture

```
┌─────────────────────────────────────────────────────────────┐
│                     Client Layer                             │
│  ┌──────────────────────────────────────────────────────┐  │
│  │  React.js Frontend (Vite)                            │  │
│  │  - Components: Navbar, Cards, Buttons               │  │
│  │  - Pages: Dashboard, Apply, History                 │  │
│  │  - State: Zustand Store                             │  │
│  │  - API: Axios Client with Interceptors              │  │
│  └──────────────────────────────────────────────────────┘  │
└─────────────────────────────────────────────────────────────┘
                           │
                    HTTP/CORS/JWT
                           │
┌─────────────────────────────────────────────────────────────┐
│                     API Layer                                │
│  ┌──────────────────────────────────────────────────────┐  │
│  │  Spring Boot REST API                                │  │
│  │  ┌────────────────────────────────────────────────┐  │  │
│  │  │ Controllers (5 REST endpoints)                 │  │  │
│  │  │ - AuthController                              │  │  │
│  │  │ - OutpassController                           │  │  │
│  │  │ - SecurityController                          │  │  │
│  │  │ - AdminController                             │  │  │
│  │  │ - UserController                              │  │  │
│  │  └────────────────────────────────────────────────┘  │  │
│  └──────────────────────────────────────────────────────┘  │
└─────────────────────────────────────────────────────────────┘
                           │
                        JDBC
                           │
┌─────────────────────────────────────────────────────────────┐
│                  Business Logic Layer                        │
│  ┌──────────────────────────────────────────────────────┐  │
│  │  Spring Service Layer                                │  │
│  │  ┌────────────────────────────────────────────────┐  │  │
│  │  │ Services                                       │  │  │
│  │  │ - AuthService: Login/Register/JWT             │  │  │
│  │  │ - OutpassService: CRUD + Business Logic       │  │  │
│  │  │ - UserService: User Management                │  │  │
│  │  │ - DashboardService: Analytics                 │  │  │
│  │  │ - NotificationService: FCM Integration        │  │  │
│  │  └────────────────────────────────────────────────┘  │  │
│  │                                                        │  │
│  │  ┌────────────────────────────────────────────────┐  │  │
│  │  │ Utilities & Helpers                            │  │  │
│  │  │ - JwtTokenProvider: Token Generation           │  │  │
│  │  │ - QrCodeGenerator: QR Code Logic              │  │  │
│  │  │ - Mappers: DTO Conversion                     │  │  │
│  │  └────────────────────────────────────────────────┘  │  │
│  └──────────────────────────────────────────────────────┘  │
└─────────────────────────────────────────────────────────────┘
                           │
                        JDBC
                           │
┌─────────────────────────────────────────────────────────────┐
│                  Data Access Layer                           │
│  ┌──────────────────────────────────────────────────────┐  │
│  │  Spring Data JPA Repositories                        │  │
│  │  - UserRepository                                    │  │
│  │  - OutpassRequestRepository                          │  │
│  └──────────────────────────────────────────────────────┘  │
└─────────────────────────────────────────────────────────────┘
                           │
                        SQL
                           │
┌─────────────────────────────────────────────────────────────┐
│                  Database Layer                              │
│  ┌──────────────────────────────────────────────────────┐  │
│  │  PostgreSQL 15                                        │  │
│  │  - users table                                        │  │
│  │  - outpass_requests table                             │  │
│  └──────────────────────────────────────────────────────┘  │
└─────────────────────────────────────────────────────────────┘
```

## Component Architecture

### Frontend Components Hierarchy

```
App
├── AppRouter
│   ├── Navbar
│   └── Routes
│       ├── LoginPage
│       ├── RegisterPage
│       ├── StudentDashboardPage
│       │   └── Card, Button, Badge
│       ├── ApplyOutpassPage
│       │   └── Form, Card
│       ├── StudentHistoryPage
│       │   ├── QRCode
│       │   └── Card
│       ├── WardenDashboardPage
│       │   └── List, Card
│       ├── AdminDashboardPage
│       │   ├── Chart (Chart.js)
│       │   └── Stats
│       ├── SecurityDashboardPage
│       │   └── QrReader
│       └── ErrorPages
```

## Data Flow

### Student Applying for Outpass

```
1. Student fills form (ApplyOutpassPage)
   ↓
2. Form submitted to OutpassController.applyOutpass()
   ↓
3. OutpassService.createOutpassRequest()
   ↓
4. Create OutpassRequest entity with PENDING status
   ↓
5. Save to database via OutpassRepository
   ↓
6. Return OutpassRequestDto to frontend
   ↓
7. Display confirmation and redirect to history
```

### Warden Approving Request

```
1. Warden views PendingRequests (WardenDashboardPage)
   ↓
2. Warden clicks Approve
   ↓
3. POST to OutpassController.approveOutpass()
   ↓
4. OutpassService.approveOutpass()
   ↓
5. Generate QR Code using QrCodeGenerator
   ↓
6. Update status to APPROVED, save warden reference
   ↓
7. Call NotificationService.sendApprovedNotification()
   ↓
8. Return updated request with QR code
   ↓
9. Update frontend UI with success message
```

### Security Gate Verification

```
1. Student arrives at gate, presents QR code
   ↓
2. Security scans QR (SecurityDashboardPage)
   ↓
3. QR Reader extracts code
   ↓
4. POST to SecurityController.verifyEntry()
   ↓
5. SecurityController calls OutpassService.markEntryTime()
   ↓
6. Validate QR code, check approval status
   ↓
7. Set entryTime, entryVerified = true
   ↓
8. Return success response
   ↓
9. Gate barrier opens, student exits
```

## Security Flow

```
┌─────────────────┐
│  Login request  │
└────────┬────────┘
         │
         ▼
┌──────────────────────────┐
│ AuthController.login()   │
└────────┬─────────────────┘
         │
         ▼
┌──────────────────────────┐
│ Validate credentials     │
└────────┬─────────────────┘
         │
         ▼
┌──────────────────────────┐
│ Find User in Database    │
└────────┬─────────────────┘
         │
         ▼
┌──────────────────────────┐
│ Compare BCrypt passwords │
└────────┬─────────────────┘
         │
         ▼
┌──────────────────────────┐
│Generate JWT Token        │
└────────┬─────────────────┘
         │
         ▼
┌──────────────────────────┐
│ Return token to client   │
└────────┬─────────────────┘
         │
         ▼
┌──────────────────────────┐
│Client stores in storage  │
└──────────────────────────┘

┌─────────────────────────────────────────┐
│ Subsequent API Requests                 │
├─────────────────────────────────────────┤
│ 1. Include token in Authorization header│
│ 2. JwtAuthenticationFilter validates    │
│ 3. Extract email from token            │
│ 4. Load UserDetails from database      │
│ 5. Create SecurityContext with roles   │
│ 6. @PreAuthorize checks role            │
│ 7. Process if authorized                │
└─────────────────────────────────────────┘
```

## Database Transaction Flow

```
┌────────────────────────┐
│ Service Method Called  │
└───────────┬────────────┘
            │
            ▼
┌────────────────────────────────┐
│ @Transactional annotation      │
│ - Begin transaction             │
└───────────┬────────────────────┘
            │
            ▼
┌────────────────────────────────┐
│ Data operations:               │
│ - Read from database           │
│ - Update entities              │
│ - Save changes                 │
└───────────┬────────────────────┘
            │
            ▼
┌────────────────────────────────┐
│ Method returns successfully    │
│ - Transaction commits          │
└────────────────────────────────┘

            OR

            ▼
┌────────────────────────────────┐
│ Exception thrown               │
│ - Transaction rolls back       │
│ - Changes discarded            │
└────────────────────────────────┘
```

## Error Handling Flow

```
┌──────────────────────┐
│ API Endpoint Called  │
└──────────┬───────────┘
           │
           ▼
┌─────────────────────────────────┐
│ Try to execute service method   │
└──────────┬──────────────────────┘
           │
     ______├______
    |             |
    ▼             ▼
Success      Exception
    │             │
    │             ▼
    │    ┌─────────────────┐
    │    │ Catch exception │
    │    └────────┬────────┘
    │             │
    │             ▼
    │    ┌────────────────────┐
    │    │ GlobalExceptionHdlr│
    │    └────────┬───────────┘
    │             │
    │             ▼
    │    ┌────────────────────┐
    │    │ Log error          │
    │    │ Build response     │
    │    └────────┬───────────┘
    │             │
    └─────┬───────┘
          │
          ▼
    ┌──────────────┐
    │Return to user│
    │with error msg│
    └──────────────┘
```

## State Management (Frontend)

### Zustand Store Structure

```
useAuthStore
├── user: User | null
├── token: String | null
├── isAuthenticated: Boolean
├── setAuth(user, token)
├── logout()
└── updateUser(user)

useOutpassStore
├── outpasses: Outpass[]
├── selectedOutpass: Outpass | null
├── setOutpasses(outpasses)
└── setSelectedOutpass(outpass)
```

## API Request/Response Cycle

```
Client Request
    │
    ├─ URL: /api/outpass/apply
    ├─ Method: POST
    ├─ Headers: { Authorization: Bearer <token>, Content-Type: application/json }
    └─ Body: { fromDateTime, toDateTime, reason, documentUrl }
    │
    ▼
Server Processing
    │
    ├─ JwtAuthenticationFilter validates token
    ├─ Extract user email from token
    ├─ AuthController routes to applyOutpass
    ├─ @PreAuthorize checks STUDENT role
    ├─ OutpassService processes business logic
    ├─ OutpassMapper converts to DTO
    └─ Response wrapped in ApiResponse
    │
    ▼
Client Response
    │
    └─ { success: true, message: "...", data: {...}, statusCode: 201 }
    │
    ▼
Client Handling
    │
    ├─ If success: Show notification, navigate
    └─ If error: Parse error, show message
```

## Deployment Architecture

```
┌──────────────────────────────────┐
│    Docker Container Network      │
├──────────────────────────────────┤
│                                  │
│  ┌──────────┐  ┌───────────┐   │
│  │ Frontend │  │  Backend  │   │
│  │ :5173    │  │  :8080    │   │
│  └──────────┘  └───────────┘   │
│      │               │           │
│      └───────┬───────┘           │
│              │                   │
│          ┌─────────┐             │
│          │PostgreSQL            │
│          │ :5432   │             │
│          └─────────┘             │
│                                  │
└──────────────────────────────────┘
        │
        │(External Network)
        │
    ┌───────────────┐
    │    Nginx      │
    │ :80 / :443    │
    └───────────────┘
```

## Performance Considerations

1. **Database**:
   - Indexes on frequently queried columns
   - Connection pooling (HikariCP)
   - Query optimization

2. **Backend**:
   - Spring Cache for repeated queries
   - Async processing for notifications
   - Lazy loading of relationships
   - Pagination for large datasets

3. **Frontend**:
   - Code splitting per route
   - Lazy loading components
   - Memoization of heavy components
   - Local storage for token caching
   - Service worker for offline support

4. **Network**:
   - JWT tokens cached locally
   - Axios request/response interceptors
   - GZIP compression
   - CDN for static assets
