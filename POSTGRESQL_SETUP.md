# 🗄️ PostgreSQL Setup Instructions

## Step 1: Open PostgreSQL Command Prompt

**Windows:**
1. Open Start Menu
2. Search for **"SQL Shell (psql)"** 
3. Click to open it
4. When prompted:
   ```
   Server [localhost]:  [Press ENTER]
   Database [postgres]:  [Press ENTER]
   Port [5432]:  [Press ENTER]
   Username [postgres]:  postgres
   Password:  [Enter your postgres password]
   ```

---

## Step 2: Copy-Paste These Commands ONE BY ONE

Once you see the `postgres=#` prompt, run these commands:

### Command 1: Create Database
```sql
CREATE DATABASE eoutpass_db;
```
**Expected Output:** `CREATE DATABASE`

---

### Command 2: Create User
```sql
CREATE USER eoutpass_user WITH PASSWORD 'eoutpass@123';
```
**Expected Output:** `CREATE ROLE`

---

### Command 3: Grant Privileges
```sql
ALTER ROLE eoutpass_user SET client_encoding TO 'utf8';
```
**Expected Output:** `ALTER ROLE`

```sql
ALTER ROLE eoutpass_user SET default_transaction_isolation TO 'read committed';
```
**Expected Output:** `ALTER ROLE`

```sql
ALTER ROLE eoutpass_user SET default_transaction_deferrable TO on;
```
**Expected Output:** `ALTER ROLE`

```sql
ALTER ROLE eoutpass_user SET default_transaction_read_only TO off;
```
**Expected Output:** `ALTER ROLE`

---

### Command 4: Grant Database Privileges
```sql
GRANT ALL PRIVILEGES ON DATABASE eoutpass_db TO eoutpass_user;
```
**Expected Output:** `GRANT`

---

### Step 3: Exit psql
```sql
\q
```

---

## ✅ Verification

Open psql again and connect to your new database:

```bash
psql -U eoutpass_user -d eoutpass_db -h localhost
```

You should see:
```
eoutpass_db=>
```

If you see this, PostgreSQL is ready! ✅

Type `\q` to exit.

---

## 📝 Summary of What Was Created

| Item | Value |
|------|-------|
| **Database Name** | eoutpass_db |
| **User** | eoutpass_user |
| **Password** | eoutpass@123 |
| **Host** | localhost |
| **Port** | 5432 |

---

## ⚠️ Important Notes

- **Database grows as you use the app** (SQL queries create tables automatically)
- **Password is stored in application.properties** (change in production!)
- **Data persists** even after restarting the app (unlike H2)
- **Can view data with pgAdmin** if you installed it

---

**Done with PostgreSQL setup? Continue to the next step!** ➡️


