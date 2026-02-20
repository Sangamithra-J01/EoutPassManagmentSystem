# 📊 PostgreSQL Setup - Choose Your Method

## Method 1: Using pgAdmin 4 GUI (Easiest - Recommended!)

### Step 1: Open pgAdmin 4
1. Click **Start Menu**
2. Search for **"pgAdmin 4"**
3. Click to open (it opens in browser)

### Step 2: Connect to PostgreSQL
1. In left panel, expand **Servers**
2. Right-click **PostgreSQL 16** (or your version)
3. Click **Properties**
4. Enter your **postgres password** (set during installation)
5. Click **OK**

### Step 3: Create Database
1. Right-click on **PostgreSQL 16**
2. Hover over **Create** 
3. Click **Database**
4. Name: `eoutpass_db`
5. Click **Save**

### Step 4: Create User
1. Right-click on **PostgreSQL 16**
2. Hover over **Create**
3. Click **Login/Group Role**
4. Name: `eoutpass_user`
5. Go to **Definition** tab
6. Password: `eoutpass@123`
7. Click **Save**

### Step 5: Grant Privileges
1. Select your `eoutpass_db` database
2. Right-click → **Properties**
3. Go to **Security** tab
4. Under "Privileges", click **+**
5. Grantee: `eoutpass_user`
6. Check all permissions boxes
7. Click **Save**

✅ **Database is ready!**

---

## Method 2: Using Command Line (Windows)

### Step 1: Find PostgreSQL Connection
1. Press **Windows Key + R**
2. Type: `cmd` and press Enter
3. Run this command:
```bash
"C:\Program Files\PostgreSQL\16\bin\psql.exe" -U postgres
```
*(Replace 16 with your PostgreSQL version if different)*

You'll see prompt asking for password - enter your **postgres password**

### Step 2: Copy-Paste These Commands One by One

```sql
CREATE DATABASE eoutpass_db;
```
Press Enter.

```sql
CREATE USER eoutpass_user WITH PASSWORD 'eoutpass@123';
```
Press Enter.

```sql
ALTER ROLE eoutpass_user SET client_encoding TO 'utf8';
```
Press Enter.

```sql
ALTER ROLE eoutpass_user SET default_transaction_isolation TO 'read committed';
```
Press Enter.

```sql
ALTER ROLE eoutpass_user SET default_transaction_deferrable TO on;
```
Press Enter.

```sql
ALTER ROLE eoutpass_user SET default_transaction_read_only TO off;
```
Press Enter.

```sql
GRANT ALL PRIVILEGES ON DATABASE eoutpass_db TO eoutpass_user;
```
Press Enter.

### Step 3: Exit
Type: `\q` and press Enter

✅ **Database is ready!**

---

## Method 3: Using SQL Query Editor in pgAdmin

1. Open pgAdmin 4
2. Click on **PostgreSQL 16**
3. Click on **Tools** → **Query Tool**
4. Paste all these commands:

```sql
CREATE DATABASE eoutpass_db;
CREATE USER eoutpass_user WITH PASSWORD 'eoutpass@123';
ALTER ROLE eoutpass_user SET client_encoding TO 'utf8';
ALTER ROLE eoutpass_user SET default_transaction_isolation TO 'read committed';
ALTER ROLE eoutpass_user SET default_transaction_deferrable TO on;
ALTER ROLE eoutpass_user SET default_transaction_read_only TO off;
GRANT ALL PRIVILEGES ON DATABASE eoutpass_db TO eoutpass_user;
```

5. Press **F5** to execute
6. You should see: "Query returned successfully"

✅ **Database is ready!**

---

## ✅ Verification

After using any method above, verify it worked:

**In pgAdmin 4:**
1. Expand **PostgreSQL 16** → **Databases**
2. You should see `eoutpass_db`
3. Expand **Login/Group Roles**
4. You should see `eoutpass_user`

**Via Command Line:**
```bash
"C:\Program Files\PostgreSQL\16\bin\psql.exe" -U eoutpass_user -d eoutpass_db -h localhost
```

Should show: `eoutpass_db=>`

---

## 🎯 Database Details

After setup:
- **Database**: eoutpass_db
- **User**: eoutpass_user
- **Password**: eoutpass@123
- **Host**: localhost
- **Port**: 5432

---

**CHOOSE ONE METHOD ABOVE AND LET ME KNOW WHEN DONE!**

I'll then start all your servers immediately! 🚀
