# Security Policy

## Security Overview

EOutpass implements industry-standard security practices to protect student data and system integrity. This document outlines security measures, best practices, and vulnerability reporting procedures.

## Security Features Implemented

### 1. Authentication & Authorization

**JWT-Based Authentication**
- HS512 algorithm for token signing
- 24-hour token expiration
- Token includes user email and role
- Bearer token in Authorization header
- Automatic logout on token expiration

**Password Security**
- BCrypt password hashing with random salt
- Minimum password validation (can be enhanced)
- Password not transmitted or stored in logs
- Passwords never exposed in API responses

**Role-Based Access Control (RBAC)**
- 4 user roles: STUDENT, WARDEN, ADMIN, SECURITY
- Method-level authorization with @PreAuthorize
- Endpoint-level route protection
- Role-based dashboard routing

### 2. Data Protection

**Database Security**
- PostgreSQL with strong default configurations
- Foreign key constraints prevent orphaned data
- NOT NULL constraints on critical fields
- Unique constraints on emails
- Password field is required and hashed

**HTTP Security**
- CORS configured for specific origins
- HTTPS ready (set up in production)
- HSTS headers recommended for production
- Content-Security-Policy headers recommended

**Data Encryption**
- Passwords encrypted with BCrypt (can't be decrypted)
- JWT tokens cryptographically signed
- HTTPS encryption for all data in transit
- Sensitive data not logged

### 3. Input Validation & Sanitization

**Backend Validation**
- DTO validation with @Valid annotations
- DateTimeFormat validation
- Email format validation
- Enum validation for status/role
- @NotNull, @NotBlank validators
- Method parameter validation

**Frontend Validation**
- Input type constraints
- Format validation before submission
- Error messages for invalid input
- Client-side validation provided

### 4. Threat Prevention

**SQL Injection Prevention**
- JPA parameterized queries
- No string concatenation in queries
- @Query with named parameters
- Prepared statements used

**Cross-Site Scripting (XSS) Prevention**
- React automatically escapes JSX content
- User input sanitized in templates
- No innerHTML used with user data
- Content type set to application/json

**Cross-Site Request Forgery (CSRF) Prevention**
- CSRF protection disabled for stateless API
- JWT tokens prevent CSRF attacks
- Single-Origin Policy via CORS
- SameSite cookie attributes recommended

**Session Fixation Prevention**
- Stateless JWT authentication
- No session objects maintained
- Each request includes fresh token
- Token must be presented for each request

### 5. Access Control

**Endpoint Authorization**
```java
@PreAuthorize("hasRole('STUDENT')")
public Response applyOutpass() { ... }

@PreAuthorize("hasRole('WARDEN')")
public Response approveOutpass() { ... }

@PreAuthorize("hasRole('ADMIN')")
public Response getDashboardStats() { ... }
```

**Database-Level Access**
- Users table doesn't expose password hashes
- Only email+hashed_password stored
- User IDs used for relationships
- Soft deletes via is_active flag

### 6. Error Handling & Logging

**Secure Error Messages**
- Generic error messages to users
- Detailed error logs for developers
- Stack traces not exposed to clients
- SQL errors not displayed

**Audit Logging**
- Created/Updated timestamps on all entities
- User actions can be tracked
- Failed login attempts can be logged
- Audit table schema provided in documentation

---

## Security Best Practices

### For Developers

1. **Never commit secrets**
   - Use .env files
   - Add .env to .gitignore
   - Use environment variables in production

2. **Validate all inputs**
   - Frontend validation for UX
   - Backend validation for security
   - Don't trust client data

3. **Use HTTPS always**
   - Enforce in production
   - Set HSTS headers
   - Use SSL/TLS certificates

4. **Keep dependencies updated**
   - Regular security patches
   - Use `mvn dependency:check-updates`
   - Check for CVE vulnerabilities

5. **Follow principle of least privilege**
   - Grant minimum required permissions
   - Separate admin accounts
   - Use specific role constraints

### For Administrators

1. **Database Backup**
   - Regular automated backups
   - Test backup restoration
   - Encrypt backup files

2. **Access Control**
   - Limit database access
   - Change default passwords
   - Use strong credentials

3. **Monitoring**
   - Monitor API usage patterns
   - Alert on unusual activity
   - Review logs regularly

4. **Updates**
   - Apply security patches
   - Update operating system
   - Update all dependencies

### For Users

1. **Account Security**
   - Use strong, unique passwords
   - Don't share credentials
   - Log out after use
   - Clear browser cache on shared devices

2. **Password Management**
   - Change password periodically
   - Never share login credentials
   - Use password manager
   - Report suspicious activity

---

## Deployment Security Checklist

- [ ] Change all default passwords
- [ ] Generate strong JWT_SECRET (min 32 chars)
- [ ] Set HTTPS with valid SSL certificate
- [ ] Enable HSTS headers
- [ ] Configure CORS for specific domains
- [ ] Set database backups schedule
- [ ] Enable database audit logging
- [ ] Configure firewall rules
- [ ] Set up monitoring and alerts
- [ ] Enable request rate limiting
- [ ] Review and restrict file permissions
- [ ] Disable debug mode in production
- [ ] Set up log aggregation
- [ ] Enable CSRF protection if needed
- [ ] Use strong database passwords
- [ ] Configure fail2ban for brute force
- [ ] Set up SSL certificate renewal
- [ ] Enable database connection encryption
- [ ] Implement WAF rules
- [ ] Set up disaster recovery plan

---

## Third-Party Dependency Security

### Critical Dependencies

| Dependency | Version | Security |
|------------|---------|----------|
| Spring Boot | 3.2.0 | Regular security updates |
| Spring Security | 6.2.0 | Long-term support |
| PostgreSQL Driver | 42.x | Maintained by PostgreSQL |
| JWT (JJWT) | 0.12.x | Actively maintained |
| React | 18 | Security updates provided |
| Axios | 1.x | Security patches |

### Dependency Management

```bash
# Check for vulnerabilities
mvn clean install -DskipTests
mvn dependency:analyze
mvn dependency:check            # With Maven dependency plugin

# Frontend
npm audit
npm audit fix
```

---

## Incident Response

### In Case of Security Breach

1. **Immediate Actions**
   - Isolate affected systems
   - Stop malicious activity
   - Preserve evidence/logs
   - Notify security team

2. **Investigation**
   - Analyze logs
   - Determine scope of breach
   - Identify compromised data
   - Document findings

3. **Remediation**
   - Apply security patches
   - Reset passwords
   - Update access controls
   - Strengthen security

4. **Post-Incident**
   - Notify affected users
   - Transparent communication
   - Root cause analysis
   - Prevention measures

### Security Hotline

For security vulnerabilities:
- Email: security@eoutpass.com
- Do not create public issues
- Include: Description, steps to reproduce, impact
- Response within 24-48 hours

---

## Compliance & Standards

### OWASP Top 10 Mitigation

| OWASP Risk | Mitigation |
|-----------|-----------|
| Injection | Parameterized queries, input validation |
| Broken Auth | JWT, BCrypt, RBAC, session management |
| Sensitive Data | HTTPS, encryption, no logging secrets |
| XML External | Not applicable (JSON used) |
| Broken Access | @PreAuthorize, role checks, RBAC |
| Security Misconfiguration | Secure defaults, documentation |
| XSS | React escaping, CSP headers |
| Insecure Deserialization | No custom serialization |
| Components with Vulnerabilities | Regular updates, dependency checks |
| Insufficient Logging | Audit logging, error tracking |

### Data Protection

- Follows GDPR principles for data handling
- User consent for FCM notifications
- Data retention policies recommended
- Right to be forgotten implementation recommended

---

## Regular Security Tasks

| Task | Frequency |
|------|-----------|
| Dependency vulnerability check | Weekly |
| Security patch installation | Immediately |
| Password policy review | Quarterly |
| Access control audit | Quarterly |
| Database backup verification | Monthly |
| Log review and analysis | Monthly |
| Security training | Annually |
| Penetration testing | Annually |

---

## Secure Configuration Guide

### Backend (application.properties)

```properties
# Security
spring.security.user.password-encoder=bcrypt
server.servlet.session.tracking-modes=none

# Disable debug info
debug=false
spring.devtools.restart.enabled=false

# Error handling
server.error.include-message=never
server.error.include-binding-errors=never
server.error.include-stacktrace=never

# Logging
logging.level.org.springframework.security=WARN
logging.level.org.springframework.web=WARN
```

### Frontend (vite.config.js)

```javascript
export default {
  define: {
    __DEV__: false,  // Disable debug in production
  },
  server: {
    // No debug server in production
  }
}
```

### HTTP Headers (Nginx)

```nginx
# Security headers
add_header Strict-Transport-Security "max-age=31536000; includeSubDomains" always;
add_header X-Content-Type-Options "nosniff" always;
add_header X-Frame-Options "DENY" always;
add_header X-XSS-Protection "1; mode=block" always;
add_header Referrer-Policy "strict-origin-when-cross-origin" always;
add_header Content-Security-Policy "default-src 'self';" always;
```

---

## Password Policy

Recommended implementation:

```java
// Example: Enhanced password validation
public static boolean isPasswordStrong(String password) {
    return password.length() >= 12 &&
           password.matches(".*[A-Z].*") &&  // Has uppercase
           password.matches(".*[a-z].*") &&  // Has lowercase
           password.matches(".*\\d.*") &&     // Has digit
           password.matches(".*[!@#$%^&*].*"); // Has special char
}
```

---

## Two-Factor Authentication (Future)

```java
// Scaffolding for 2FA
@Service
public class TwoFactorAuthService {
    // Send OTP via email or SMS
    public void sendOTP(String email) { }
    
    // Verify OTP
    public boolean verifyOTP(String email, String otp) { }
}
```

---

## API Rate Limiting (Future)

```properties
# Recommended configuration
api.ratelimit.enabled=true
api.ratelimit.requests-per-minute=60
api.ratelimit.requests-per-hour=1000
```

---

## Security Testing

### Manual Testing

1. **Authentication Testing**
   - Invalid credentials
   - Missing tokens
   - Expired tokens
   - Tampered tokens

2. **Authorization Testing**
   - Access other user's data
   - Privilege escalation
   - Role-based access

3. **Input Validation**
   - SQL injection attempts
   - XSS payloads
   - Invalid data types

### Automated Testing

```bash
# OWASP Dependency Check
mvn org.owasp:dependency-check-maven:check

# SonarQube
mvn sonar:sonar

# Spring Security Test
mvn test
```

---

## Security Contacts & Resources

### Internal Resources
- Security Lead: security@eoutpass.com
- Incident Response: incident@eoutpass.com

### External Resources
- OWASP: https://owasp.org
- Spring Security: https://spring.io/projects/spring-security
- PostgreSQL Security: https://www.postgresql.org/docs/current/sql-syntax.html

---

## Version History

| Version | Date | Changes |
|---------|------|---------|
| 1.0 | Feb 2024 | Initial security policy |

---

## Disclaimer

This security policy provides guidelines but does not guarantee complete protection against all threats. Regular security audits and penetration testing are recommended for production systems.

**Last Updated**: February 2024
**Next Review**: August 2024
