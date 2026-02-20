# ER Diagram - EOutpass Database

## Entity Relationship Diagram

```
┌─────────────────────────────┐
│          Users              │
├─────────────────────────────┤
│ id (PK)                     │
│ name                        │
│ email (UNIQUE)              │
│ password                    │
│ role (ENUM)                 │
│ hostel_block                │
│ room_number                 │
│ is_active                   │
│ fcm_token                   │
│ created_at                  │
│ updated_at                  │
└─────────────────────────────┘
         ▲          ▲
         │          │ (1:N)
         │ (N:1)    │
         │          │
         │    ┌─────────────────────────────────────┐
         │    │    OutpassRequests                  │
         └────┤ id (PK)                             │
              │ student_id (FK) ──→ Users.id        │
              │ warden_id (FK) ──→ Users.id         │
              │ from_date_time                      │
              │ to_date_time                        │
              │ reason                              │
              │ status (ENUM)                       │
              │ warden_remarks                      │
              │ qr_code                             │
              │ entry_time                          │
              │ exit_time                           │
              │ entry_verified                      │
              │ document_url                        │
              │ created_at                          │
              │ updated_at                          │
              └─────────────────────────────────────┘
```

## Entity Descriptions

### Users Entity
**Purpose**: Store all user information across different roles

**Relationships**:
- One User can have many OutpassRequests (as student)
- One User can have many OutpassRequests (as warden/approver)
- User role determines access level and permissions

**Key Attributes**:
- `role`: Determines user type and access permissions
  - STUDENT: Can apply for outpass
  - WARDEN: Can approve/reject outpass
  - ADMIN: Full system access
  - SECURITY: Can verify entry/exit
- `fcm_token`: For push notifications

### OutpassRequests Entity
**Purpose**: Store outpass application and tracking information

**Relationships**:
- ManyToOne with Users (student_id)
- ManyToOne with Users (warden_id - approver)
- Status transitions: PENDING → APPROVED/REJECTED → COMPLETED

**Key Attributes**:
- `status`: Tracks request lifecycle
  - PENDING: Initial state
  - APPROVED: Warden approved
  - REJECTED: Warden rejected
  - COMPLETED: Student returned on time
- `qr_code`: Generated after approval for gate verification
- `entry_verified`: Boolean flag for gate entry confirmation

## Database Indexes

```sql
-- Performance optimization indexes
CREATE INDEX idx_users_email ON users(email);
CREATE INDEX idx_users_role ON users(role);
CREATE INDEX idx_outpass_student ON outpass_requests(student_id);
CREATE INDEX idx_outpass_warden ON outpass_requests(warden_id);
CREATE INDEX idx_outpass_status ON outpass_requests(status);
CREATE INDEX idx_outpass_qr ON outpass_requests(qr_code);
```

## Data Flow

### Outpass Lifecycle

```
1. Student applies for outpass
   ├─ Creates OutpassRequest (status: PENDING)
   └─ Notifies assigned warden

2. Warden reviews request
   ├─ Views student details
   ├─ Checks hostel block assignment
   └─ Reviews outpass reason

3. Warden approval decision
   ├─ APPROVE: Generates QR code
   │   └─ Sends push notification to student
   └─ REJECT: Adds remarks
       └─ Sends rejection notification

4. Student receives approval
   ├─ Views QR code
   └─ Takes QR to gate

5. Security verification at gate
   ├─ Scans QR code
   ├─ Records entry_time
   ├─ Sets entry_verified = true
   └─ Allows student to exit

6. Return verification
   ├─ Student returns and scans QR
   ├─ System records exit_time
   ├─ Updates status to COMPLETED
   └─ Logs return time
```

## Query Patterns

### Students
```sql
-- Get all pending requests for a warden
SELECT * FROM outpass_requests 
WHERE status = 'PENDING' 
ORDER BY created_at DESC;

-- Get outpass history for a student
SELECT * FROM outpass_requests 
WHERE student_id = ? 
ORDER BY created_at DESC;

-- Get approval statistics
SELECT 
    COUNT(*) as total,
    SUM(CASE WHEN status = 'APPROVED' THEN 1 ELSE 0 END) as approved,
    SUM(CASE WHEN status = 'REJECTED' THEN 1 ELSE 0 END) as rejected
FROM outpass_requests;
```

### Analytics Queries
```sql
-- Monthly outpass trends
SELECT 
    DATE_TRUNC('month', created_at) as month,
    COUNT(*) as requests,
    SUM(CASE WHEN status = 'APPROVED' THEN 1 ELSE 0 END) as approved
FROM outpass_requests
GROUP BY DATE_TRUNC('month', created_at)
ORDER BY month DESC;

-- Student with most outpasses
SELECT 
    u.id, u.name, 
    COUNT(o.id) as outpass_count
FROM users u
LEFT JOIN outpass_requests o ON u.id = o.student_id
WHERE u.role = 'STUDENT'
GROUP BY u.id, u.name
ORDER BY outpass_count DESC;
```

## Normalization

- **Database Normal Form**: 3NF (Third Normal Form)
- **No data redundancy**: Each piece of information stored once
- **Referential integrity**: Foreign keys enforced
- **Atomic values**: All fields contain single values

## Growth Considerations

For 500+ students, the system handles:
- Efficient pagination for large datasets
- Indexed queries for quick lookups
- Denormalization options for analytics
- Archival strategy for old records

### Scaling Strategy
```sql
-- Optional: Partitioning for large tables
-- Partition outpass_requests by year/month
CREATE TABLE outpass_requests_2024_01 
  PARTITION OF outpass_requests
  FOR VALUES FROM ('2024-01-01') TO ('2024-02-01');
```

## Audit Trail

Consider adding audit table for compliance:
```sql
CREATE TABLE audit_logs (
    id BIGSERIAL PRIMARY KEY,
    entity_type VARCHAR(50),
    entity_id BIGINT,
    action VARCHAR(50),
    old_values JSONB,
    new_values JSONB,
    performed_by BIGINT,
    timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```
