# EOutpass - Complete API Documentation

## Base Configuration

**Base URL**: `http://localhost:8080/api`
**API Version**: 1.0.0
**Swagger UI**: `http://localhost:8080/swagger-ui.html`

## Authentication

All endpoints (except `/auth/register` and `/auth/login`) require JWT token in header:

```
Authorization: Bearer <jwt_token>
```

Tokens expire after: 24 hours (86400000 ms)

## Response Format

All API responses follow this format:

```json
{
  "success": true,
  "message": "Success message",
  "data": {},
  "statusCode": 200
}
```

## Error Responses

```json
{
  "success": false,
  "message": "Error message",
  "statusCode": 400
}
```

---

## 🔓 Authentication Endpoints

### 1. Register User

**Endpoint**: `POST /auth/register`
**Authentication**: Not Required
**Permission**: Public

**Request Body**:
```json
{
  "name": "string (required)",
  "email": "string (required, unique)",
  "password": "string (required, min 6 chars)",
  "hostelBlock": "string (required)",
  "roomNumber": "string (required)"
}
```

**Response**:
```json
{
  "success": true,
  "message": "User registered successfully",
  "data": {
    "token": "eyJhbGc...",
    "user": {
      "id": 1,
      "name": "John Doe",
      "email": "john@example.com",
      "role": "STUDENT",
      "hostelBlock": "A",
      "roomNumber": "101",
      "createdAt": "2024-02-17T10:00:00"
    }
  },
  "statusCode": 201
}
```

**Status Codes**:
- `201`: User created successfully
- `400`: Email already registered or invalid data

---

### 2. Login

**Endpoint**: `POST /auth/login`
**Authentication**: Not Required
**Permission**: Public

**Request Body**:
```json
{
  "email": "string (required)",
  "password": "string (required)"
}
```

**Response**:
```json
{
  "success": true,
  "message": "Login successful",
  "data": {
    "token": "eyJhbGc...",
    "user": {
      "id": 1,
      "name": "John Doe",
      "email": "john@example.com",
      "role": "WARDEN",
      "hostelBlock": "A",
      "roomNumber": "Admin",
      "createdAt": "2024-02-17T10:00:00"
    }
  },
  "statusCode": 200
}
```

**Status Codes**:
- `200`: Login successful
- `401`: Invalid credentials
- `404`: User not found

---

### 3. Get Current User

**Endpoint**: `GET /auth/me`
**Authentication**: Required
**Permission**: All authenticated users

**Response**:
```json
{
  "success": true,
  "message": "User details retrieved",
  "data": "user@example.com",
  "statusCode": 200
}
```

---

## 📋 Outpass Endpoints

### 4. Apply for Outpass (Student)

**Endpoint**: `POST /outpass/apply`
**Authentication**: Required
**Permission**: STUDENT

**Request Body**:
```json
{
  "fromDateTime": "2024-02-20T10:00:00 (required, ISO 8601)",
  "toDateTime": "2024-02-20T18:00:00 (required, ISO 8601)",
  "reason": "string (required, max 500 chars)",
  "documentUrl": "string (optional, URL format)"
}
```

**Response**:
```json
{
  "success": true,
  "message": "Outpass request created successfully",
  "data": {
    "id": 1,
    "studentId": 10,
    "studentName": "John Doe",
    "studentEmail": "john@example.com",
    "hostelBlock": "A",
    "roomNumber": "101",
    "fromDateTime": "2024-02-20T10:00:00",
    "toDateTime": "2024-02-20T18:00:00",
    "reason": "Family visit",
    "status": "PENDING",
    "wardenRemarks": null,
    "qrCode": null,
    "entryTime": null,
    "exitTime": null,
    "createdAt": "2024-02-17T10:00:00",
    "updatedAt": "2024-02-17T10:00:00",
    "entryVerified": false,
    "documentUrl": "https://example.com/doc.pdf"
  },
  "statusCode": 201
}
```

**Status Codes**:
- `201`: Created successfully
- `400`: Invalid date range or missing required fields
- `401`: Unauthorized

---

### 5. Get My Outpass Requests (Student)

**Endpoint**: `GET /outpass/my-requests?page=0&size=10`
**Authentication**: Required
**Permission**: STUDENT

**Query Parameters**:
- `page`: int (default: 0)
- `size`: int (default: 10)

**Response**:
```json
{
  "success": true,
  "message": "Outpass requests retrieved",
  "data": {
    "content": [
      {
        "id": 1,
        "studentId": 10,
        "studentName": "John Doe",
        "status": "APPROVED",
        "fromDateTime": "2024-02-20T10:00:00",
        "toDateTime": "2024-02-20T18:00:00",
        "reason": "Family visit",
        "createdAt": "2024-02-17T10:00:00"
      }
    ],
    "pageNumber": 0,
    "pageSize": 10,
    "totalElements": 15,
    "totalPages": 2,
    "last": false
  },
  "statusCode": 200
}
```

---

### 6. Get Outpass Details

**Endpoint**: `GET /outpass/{outpassId}`
**Authentication**: Required
**Permission**: All (owner or admin)

**Path Parameters**:
- `outpassId`: Long (required)

**Response**: Same as Apply Outpass response

---

### 7. Get Pending Requests (Warden)

**Endpoint**: `GET /outpass/pending/all?page=0&size=10`
**Authentication**: Required
**Permission**: WARDEN

**Query Parameters**:
- `page`: int (default: 0)
- `size`: int (default: 10)

**Response**: Same as My Requests response

---

### 8. Approve Outpass (Warden)

**Endpoint**: `POST /outpass/{outpassId}/approve`
**Authentication**: Required
**Permission**: WARDEN

**Path Parameters**:
- `outpassId`: Long (required)

**Request Body**:
```json
{
  "action": "APPROVE (required)",
  "remarks": "string (optional, max 500 chars)"
}
```

**Response**:
```json
{
  "success": true,
  "message": "Outpass approved successfully",
  "data": {
    "id": 1,
    "status": "APPROVED",
    "wardenRemarks": "Approved. Have a good day!",
    "qrCode": "base64_encoded_qr_data",
    "updatedAt": "2024-02-17T11:00:00"
  },
  "statusCode": 200
}
```

**Status Codes**:
- `200`: Approved successfully
- `404`: Outpass not found
- `400`: Invalid status or already processed

---

### 9. Reject Outpass (Warden)

**Endpoint**: `POST /outpass/{outpassId}/reject`
**Authentication**: Required
**Permission**: WARDEN

**Request Body**:
```json
{
  "action": "REJECT (required)",
  "remarks": "string (required, reason for rejection)"
}
```

**Response**: Similar to approval but with REJECTED status

---

### 10. Get All Requests (Admin)

**Endpoint**: `GET /outpass/all?page=0&size=10`
**Authentication**: Required
**Permission**: ADMIN

**Query Parameters**:
- `page`: int (default: 0)
- `size`: int (default: 10)

**Response**: Same as My Requests response

---

## 🔒 Security Endpoints

### 11. Verify Entry (Security)

**Endpoint**: `POST /security/verify-entry?qrCode=<qr_code>`
**Authentication**: Required
**Permission**: SECURITY

**Query Parameters**:
- `qrCode`: string (required, base64 encoded)

**Response**:
```json
{
  "success": true,
  "message": "Entry verified successfully",
  "data": "Entry time recorded",
  "statusCode": 200
}
```

**Status Codes**:
- `200`: Entry verified
- `400`: Invalid QR code or entry already verified
- `404`: Outpass not found

---

### 12. Verify Exit (Security)

**Endpoint**: `POST /security/verify-exit?qrCode=<qr_code>`
**Authentication**: Required
**Permission**: SECURITY

**Query Parameters**:
- `qrCode`: string (required, base64 encoded)

**Response**:
```json
{
  "success": true,
  "message": "Exit verified successfully",
  "data": "Exit time recorded",
  "statusCode": 200
}
```

---

## 👨‍💼 Admin Endpoints

### 13. Get Dashboard Statistics

**Endpoint**: `GET /admin/dashboard/stats`
**Authentication**: Required
**Permission**: ADMIN

**Response**:
```json
{
  "success": true,
  "message": "Dashboard stats retrieved",
  "data": {
    "totalRequests": 150,
    "approvedRequests": 120,
    "rejectedRequests": 20,
    "pendingRequests": 10,
    "approvalRate": 80.0,
    "averageApprovalTime": 240
  },
  "statusCode": 200
}
```

---

### 14. Get All Wardens

**Endpoint**: `GET /admin/users/wardens`
**Authentication**: Required
**Permission**: ADMIN

**Response**:
```json
{
  "success": true,
  "message": "Wardens retrieved",
  "data": [
    {
      "id": 2,
      "name": "Warden One",
      "email": "warden1@eoutpass.com",
      "role": "WARDEN",
      "hostelBlock": "A",
      "roomNumber": "Office1",
      "createdAt": "2024-02-17T10:00:00"
    }
  ],
  "statusCode": 200
}
```

---

### 15. Get All Students

**Endpoint**: `GET /admin/users/students`
**Authentication**: Required
**Permission**: ADMIN

**Response**: Array of user objects with STUDENT role

---

### 16. Get Security Personnel

**Endpoint**: `GET /admin/users/security`
**Authentication**: Required
**Permission**: ADMIN

**Response**: Array of user objects with SECURITY role

---

### 17. Deactivate User

**Endpoint**: `DELETE /admin/users/{userId}/deactivate`
**Authentication**: Required
**Permission**: ADMIN

**Path Parameters**:
- `userId`: Long (required)

**Response**:
```json
{
  "success": true,
  "message": "User deactivated successfully",
  "data": "User is now inactive",
  "statusCode": 200
}
```

---

## 👤 User Endpoints

### 18. Get User Profile

**Endpoint**: `GET /user/{userId}`
**Authentication**: Required
**Permission**: All

**Path Parameters**:
- `userId`: Long (required)

**Response**:
```json
{
  "success": true,
  "message": "User profile retrieved",
  "data": {
    "id": 10,
    "name": "John Doe",
    "email": "john@example.com",
    "role": "STUDENT",
    "hostelBlock": "A",
    "roomNumber": "101",
    "createdAt": "2024-02-17T10:00:00"
  },
  "statusCode": 200
}
```

---

## 🔄 Status Lifecycle

```
PENDING → APPROVED → COMPLETED
   ↓
REJECTED
```

## Pagination

All paginated endpoints support:
- `page`: Page number (0-indexed)
- `size`: Items per page (max 100)

Response includes:
```json
{
  "pageNumber": 0,
  "pageSize": 10,
  "totalElements": 100,
  "totalPages": 10,
  "last": false
}
```

## Rate Limiting

Not implemented in v1.0. Consider adding for production:
- 100 requests per minute per user
- 10,000 requests per hour per API key

## Versioning

API versioning not required for v1.0. For future versions:
- `/api/v1/auth/login`
- `/api/v2/auth/login`

## Deprecation Policy

- Deprecation notice: 2 releases
- Sunset period: 6 months
- Documentation updated before deprecation
