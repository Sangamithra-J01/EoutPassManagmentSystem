# ⚠️ IMPORTANT: PostgreSQL Database Not Created Yet

## 🚨 Error: "password authentication failed for user eoutpass_user"

This means the PostgreSQL database and user haven't been created._

---

## ✅ QUICK FIX: Run These Commands

### Open Command Prompt (SQL Shell - psql)

**Windows:**
1. Press **Windows Key + R**
2. Type: `cmd`
3. Enter this command:
```
psql -U postgres
```
4. When asked for password, enter your **PostgreSQL password** (set during installation)

You should see: `postgres=#`

---

### Now Copy-Paste These Commands:

**Command 1:**
```sql
CREATE DATABASE eoutpass_db;
```

**Command 2:**
```sql
CREATE USER eoutpass_user WITH PASSWORD 'eoutpass@123';
```

**Command 3:**
```sql
ALTER ROLE eoutpass_user SET client_encoding TO 'utf8';
ALTER ROLE eoutpass_user SET default_transaction_isolation TO 'read committed';
ALTER ROLE eoutpass_user SET default_transaction_deferrable TO on;
ALTER ROLE eoutpass_user SET default_transaction_read_only TO off;
```

**Command 4:**
```sql
GRANT ALL PRIVILEGES ON DATABASE eoutpass_db TO eoutpass_user;
```

**Command 5:**
```sql
\q
```

---

## ✅ Verification

Test connection:
```bash
psql -U eoutpass_user -d eoutpass_db -h localhost
```

Should show: `eoutpass_db=>`

---

## 🎯 After This:

Tell me when done, and I'll start the servers! 🚀
