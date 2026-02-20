# Troubleshooting Guide

## Common Issues and Solutions

### Backend Issues

#### 1. Port 8080 Already in Use

**Error**: 
```
Web server failed to start. Port 8080 was already in use.
```

**Solution**:
```bash
# Find process using port 8080
netstat -ano | findstr :8080  (Windows)
lsof -i :8080                 (Mac/Linux)

# Kill the process
taskkill /PID <PID> /F        (Windows)
kill -9 <PID>                 (Mac/Linux)

# Or change the port in application.properties
server.port=8081
```

#### 2. Database Connection Error

**Error**:
```
Unable to connect to datasource (localhost:5432): Connection refused
```

**Solution**:
```bash
# Check if PostgreSQL is running
psql -U postgres

# If not running, start PostgreSQL
# Windows: Open PostgreSQL in Services
# Mac: brew services start postgresql
# Linux: sudo systemctl start postgresql

# Verify connection string in application.properties
spring.datasource.url=jdbc:postgresql://localhost:5432/eoutpass_db
spring.datasource.username=postgres
spring.datasource.password=postgres
```

#### 3. JWT Token Validation Error

**Error**:
```
Invalid token or token expired
```

**Solution**:
- Check JWT_SECRET in .env file matches application.properties
- Verify token expiration: 24 hours (86400000 ms)
- Clear browser localStorage and re-login
- Ensure Bearer prefix in Authorization header: `Bearer <token>`

#### 4. Maven Build Failure

**Error**:
```
[ERROR] COMPILATION ERROR
```

**Solution**:
```bash
# Clean build
mvn clean install

# Check Java version (requires 17)
java -version

# Force download dependencies
mvn clean install -U

# Skip tests if needed
mvn clean install -DskipTests
```

#### 5. SecurityConfig Issues

**Error**:
```
No bean of type 'AuthenticationManager'
```

**Solution**:
- Ensure SecurityConfig has @Configuration annotation
- Verify @Bean methods are public
- Check Spring Security version in pom.xml
- Ensure JwtAuthenticationFilter is registered

#### 6. JPA Entity Issues

**Error**:
```
Caused by: javax.persistence.EntityNotFoundException
```

**Solution**:
- Verify foreign key relationships
- Check cascading rules in @OneToMany/@ManyToOne
- Ensure referenced entities exist in database
- Clear EntityManager cache: `entityManager.clear()`

---

### Frontend Issues

#### 1. Port 5173 Already in Use

**Error**:
```
EADDRINUSE: Address already in use :::5173
```

**Solution**:
```bash
# Kill process on port 5173
netstat -ano | findstr :5173    (Windows)
taskkill /PID <PID> /F

# Or change port in vite.config.js
export default {
  server: {
    port: 5174
  }
}
```

#### 2. API Connection Error

**Error**:
```
Failed to fetch or CORS error
```

**Solution**:
```bash
# Verify backend is running on 8080
curl http://localhost:8080/api/auth/current-user

# Check .env.development
VITE_API_URL=http://localhost:8080/api

# Check vite.config.js proxy settings
proxy: {
  '/api': {
    target: 'http://localhost:8080',
    changeOrigin: true,
    rewrite: (path) => path.replace(/^\/api/, '/api')
  }
}

# Clear browser cache and cookies
# Try incognito/private window
```

#### 3. Module Not Found Error

**Error**:
```
Module not found: Can't resolve 'react-router-dom'
```

**Solution**:
```bash
# Reinstall dependencies
rm -rf node_modules
npm install

# or
npm ci

# Check package.json has all dependencies
```

#### 4. Tailwind CSS Not Applied

**Error**:
```
Styles not visible in component
```

**Solution**:
```bash
# Check tailwind.config.js content paths
content: [
  "./index.html",
  "./src/**/*.{js,jsx,ts,tsx}",
]

# Check postcss.config.js has tailwind plugin
module.exports = {
  plugins: {
    tailwindcss: {},
    autoprefixer: {},
  },
}

# Clear cache
npm run build

# Check CSS is imported in index.css
@tailwind base;
@tailwind components;
@tailwind utilities;
```

#### 5. State Management Issues

**Error**:
```
State not persisting or updating
```

**Solution**:
```bash
# Check localStorage.getItem('eoutpass_store')
# Verify Zustand store is initialized correctly
# Clear localStorage: localStorage.clear()
# Check browser console for state errors

# Test store directly in console
import { useAuthStore } from '@/context/store'
useAuthStore.getState()
```

#### 6. QR Scanner Not Working

**Error**:
```
Camera permission denied or scanner not recognized
```

**Solution**:
- Ensure HTTPS in production (QR reader requires secure context)
- Grant camera permissions when prompted
- Check browser compatibility (Chrome, Firefox, Safari)
- Verify @react-qr-reader version
- Test in incognito mode (sometimes helps)

---

### Database Issues

#### 1. Connection Failed

**Error**:
```
FATAL: Ident authentication failed for user "postgres"
```

**Solution**:
```bash
# Update pg_hba.conf to allow local connections
# Windows: C:\Program Files\PostgreSQL\data\pg_hba.conf
# Change ident to md5 or trust

# Restart PostgreSQL
sudo systemctl restart postgresql

# Try connecting
psql -U postgres -h localhost
```

#### 2. Database Not Found

**Error**:
```
FATAL: database "eoutpass_db" does not exist
```

**Solution**:
```bash
# Create database
createdb -U postgres eoutpass_db

# Run schema
psql -U postgres -d eoutpass_db -f database/schema.sql

# Load sample data
psql -U postgres -d eoutpass_db -f database/sample_data.sql

# Verify
psql -U postgres -l
```

#### 3. Schema Migration Issues

**Error**:
```
Liquibase validation failed
```

**Solution**:
```bash
# Manually run SQL files
psql -U postgres eoutpass_db < database/schema.sql

# Reset database
dropdb -U postgres eoutpass_db
createdb -U postgres eoutpass_db
psql -U postgres -d eoutpass_db -f database/schema.sql
```

---

### Docker Issues

#### 1. Container Won't Start

**Error**:
```
docker: Error response from daemon
```

**Solution**:
```bash
# View logs
docker-compose logs -f postgres
docker-compose logs -f backend
docker-compose logs -f frontend

# Rebuild images
docker-compose up -d --build

# Check Docker daemon
docker ps -a
```

#### 2. Port Already in Use

**Error**:
```
bind: address already in use
```

**Solution**:
```bash
# Stop all containers
docker-compose down

# Or specify different port in docker-compose.yml
ports:
  - "8081:8080"
  - "5174:5173"
```

#### 3. Volume Mount Issues

**Error**:
```
Error response from daemon: is already in use by container
```

**Solution**:
```bash
# Remove unused volumes
docker volume prune

# Remove specific volume
docker volume rm eoutpass_postgres_data

# Force remove containers
docker-compose down -v
```

---

### Authentication Issues

#### 1. Login Fails

**Error**:
```
Invalid credentials or user not found
```

**Solution**:
- Verify sample data is loaded: `SELECT * FROM users;`
- Check BCrypt hash format
- Reset password in database
- Try default credentials: `student1@eoutpass.com / password123`

#### 2. Token Expiration Issues

**Error**:
```
Token has expired
```

**Solution**:
- Login again to get fresh token
- Check JWT_EXPIRATION in environment: `86400000` ms = 24 hours
- Clear localStorage: `localStorage.clear()`
- Check server time synchronization

#### 3. Role-Based Access Denied

**Error**:
```
Access Denied: User does not have required role
```

**Solution**:
- Verify user role in database: `SELECT role FROM users WHERE email='...';`
- Check @PreAuthorize annotation on controller method
- Ensure JWT contains correct role
- Decode JWT: https://jwt.io/

---

### Performance Issues

#### 1. Slow API Responses

**Solution**:
```bash
# Check database indexes
SELECT * FROM pg_indexes WHERE tablename='users';

# Monitor database connections
ps aux | grep postgres

# Enable query logging in application.properties
spring.jpa.show-sql=true
logging.level.org.hibernate.SQL=DEBUG
```

#### 2. High Memory Usage

**Solution**:
```bash
# Adjust JVM parameters
JAVA_OPTS="-Xmx512m -Xms256m" java -jar app.jar

# Or in application.properties
spring.jpa.properties.hibernate.jdbc.batch_size=20
spring.jpa.properties.hibernate.order_inserts=true
spring.jpa.properties.hibernate.order_updates=true
```

#### 3. Slow Frontend Build

**Solution**:
```bash
# Clear cache
npm cache clean --force

# Use npm ci instead of npm install
npm ci

# Check bundle size
npm run build -- --analysis
```

---

### Network/Connectivity

#### 1. CORS Error

**Error**:
```
Access to XMLHttpRequest has been blocked by CORS policy
```

**Solution**:
- Verify CorsConfig in backend
- Check frontend URL is in allowedOrigins
- Ensure credentials are enabled if needed
- Check Access-Control headers in response

#### 2. Cannot Reach Backend from Frontend

**Solution**:
```bash
# Verify backend is running
curl http://localhost:8080/api/auth/current-user

# Check vite proxy configuration
# Test connection from browser console
fetch('http://localhost:8080/api/auth/current-user')

# Check firewall settings
```

---

## Debug Mode

### Enable More Logging

**Backend (application.properties)**:
```properties
logging.level.root=INFO
logging.level.com.eoutpass=DEBUG
logging.level.org.springframework.security=DEBUG
logging.level.org.hibernate.SQL=DEBUG
spring.jpa.show-sql=true
```

**Frontend (main.jsx)**:
```javascript
// Add during development
window.__DEBUG__ = true;
```

### Browser DevTools

1. **Network Tab**: Check API requests/responses
2. **Application Tab**: Check localStorage tokens
3. **Console**: Check JavaScript errors
4. **Sources**: Debug JavaScript code

### Backend Debugging

```bash
# Enable remote debugging
java -Xdebug -Xrunjdwp:transport=dt_socket,address=5005,server=y,suspend=n -jar app.jar

# Connect IDE debugger to port 5005
```

---

## Getting Help

1. Check logs first: `docker-compose logs -f`
2. Review error message carefully
3. Check this troubleshooting guide
4. Review API documentation
5. Check GitHub issues/discussions
6. Contact: support@eoutpass.com

---

## Useful Commands

```bash
# View database
psql -U postgres -d eoutpass_db

# Restart all services
docker-compose restart

# View logs in real-time
docker-compose logs -f

# Access backend logs
docker-compose logs -f backend

# Clear everything and start fresh
docker-compose down -v
docker-compose up -d --build

# Backend commands
mvn clean install
mvn spring-boot:run
mvn test

# Frontend commands
npm install
npm run dev
npm run build
npm run lint
```

---

**Last Updated**: February 2024
**Version**: 1.0.0
