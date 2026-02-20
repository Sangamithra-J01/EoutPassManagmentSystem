# DEPLOYMENT GUIDE

## Prerequisites
- Docker & Docker Compose
- Server with 4GB+ RAM
- 20GB+ storage
- SSL certificate (for HTTPS)

## Production Setup with Docker

### 1. Prepare Environment
```bash
cp .env.example .env

# Edit .env with production values
POSTGRES_USER=prod_user
POSTGRES_PASSWORD=strong_password_here
JWT_SECRET=your_production_secret_key
```

### 2. Build Images
```bash
docker-compose build
```

### 3. Start Services
```bash
docker-compose up -d
```

### 4. Verify Deployment
```bash
# Check logs
docker-compose logs -f

# Test API
curl http://localhost:8080/api/auth/me
```

## Nginx Reverse Proxy Configuration

```nginx
upstream backend {
    server backend:8080;
}

upstream frontend {
    server frontend:5173;
}

server {
    listen 80;
    server_name eoutpass.com www.eoutpass.com;

    # Redirect to HTTPS
    return 301 https://$server_name$request_uri;
}

server {
    listen 443 ssl http2;
    server_name eoutpass.com www.eoutpass.com;

    ssl_certificate /etc/letsencrypt/live/eoutpass.com/fullchain.pem;
    ssl_certificate_key /etc/letsencrypt/live/eoutpass.com/privkey.pem;

    # Frontend
    location / {
        proxy_pass http://frontend;
        proxy_http_version 1.1;
        proxy_set_header Upgrade $http_upgrade;
        proxy_set_header Connection 'upgrade';
    }

    # API
    location /api {
        proxy_pass http://backend;
        proxy_set_header Host $host;
        proxy_set_header X-Real-IP $remote_addr;
        proxy_set_header X-Forwarded-For $proxy_add_x_forwarded_for;
    }
}
```

## Database Backup

```bash
# Backup
docker exec eoutpass_postgres pg_dump -U postgres eoutpass_db > backup.sql

# Restore
docker exec -i eoutpass_postgres psql -U postgres eoutpass_db < backup.sql
```

## Monitoring

```bash
# Container stats
docker stats

# View logs
docker-compose logs -f backend
docker-compose logs -f postgres

# Connect to container
docker exec -it eoutpass_postgres psql -U postgres -d eoutpass_db
```

## Scaling Considerations

### Database
- Regular backups
- Connection pooling
- Query optimization
- Index tuning

### Backend
- Load balancer (Nginx, HAProxy)
- Multiple instances with Docker Swarm or Kubernetes
- Caching layer (Redis)
- Message queue (RabbitMQ, Kafka)

### Frontend
- CDN for static assets
- Pre-rendering for static pages
- Service worker for offline support

## Security Checklist

- [ ] Change default passwords
- [ ] Enable SSL/TLS
- [ ] Configure firewall
- [ ] Regular security updates
- [ ] Database encryption
- [ ] Audit logging enabled
- [ ] Rate limiting configured
- [ ] CORS properly configured
- [ ] SQL injection prevention
- [ ] XSS protection enabled

## Performance Optimization

1. **Database**:
   - Indexes on frequently queried columns
   - Connection pooling
   - Query optimization

2. **Backend**:
   - Implement caching
   - Async processing for heavy operations
   - Database query optimization
   - Gzip compression

3. **Frontend**:
   - Code splitting
   - Lazy loading
   - Image optimization
   - Minification

4. **Infrastructure**:
   - CDN for static files
   - Load balancing across multiple instances
   - Database replication
   - Monitoring & alerts
