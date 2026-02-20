# 🚀 Complete Connection Guide - PostgreSQL + Postman

**Status: READY TO CONNECT** ✅

---

## 📋 What Has Been Done

### ✅ Backend Updates (Automated)
- [x] Updated `pom.xml` → PostgreSQL dependency included
- [x] Updated `application.properties` → PostgreSQL configuration
- [x] Rebuilt backend → New JAR created (101.13 MB)

### ✅ Files Created for You
- [x] `Postman_EOutpass_Collection.json` → Import this to Postman
- [x] `POSTGRESQL_SETUP.md` → PostgreSQL step-by-step
- [x] `POSTMAN_SETUP.md` → Postman step-by-step
- [x] `COMPLETE_SETUP_GUIDE.md` → Full reference guide

---

## 🎯 YOUR TO-DO LIST (3 Steps)

### **STEP 1: Setup PostgreSQL Database** (5 minutes)
📂 **File**: `POSTGRESQL_SETUP.md`

**What to do:**
1. Open SQL Shell (psql)
2. Login with postgres password
3. Copy-paste 4 SQL commands from the guide
4. Verify connection

**Creates:**
- Database: `eoutpass_db`
- User: `eoutpass_user`
- Password: `eoutpass@123`

**Check if done:**
```bash
psql -U eoutpass_user -d eoutpass_db -h localhost
```
Should show: `eoutpass_db=>`

---

### **STEP 2: Import Postman Collection** (2 minutes)
📂 **File**: `Postman_EOutpass_Collection.json`

**What to do:**
1. Open Postman
2. Click Collections → Import
3. Choose `Postman_EOutpass_Collection.json`
4. Click Import
5. Select environment `EOutpass Dev`

**Creates:**
- 15+ API requests ready to use
- Environment variables (baseUrl, authToken, etc.)

**Check if done:**
Look for "EOutpass API" collection in Postman

---

### **STEP 3: Start Backend with PostgreSQL** (1 minute)
📂 **Terminal Command**

**What to do:**
Open PowerShell/Terminal and run:
```bash
cd e:\Eoutpass_HostelOutpassManagmentSystem\backend
java -jar target/eoutpass-backend-1.0.0.jar
```

**Expected output:**
```
...
Hibernate: create table users (...)
Hibernate: create table outpass_request (...)
...
Started EOutpassApplication in X.XXX seconds
```

**Check if done:**
When you see "Started EOutpassApplication" → ✅ Backend is running!

---

## 🧪 Quick Test After Setup

**In Postman:**

1. Select **EOutpass Dev** environment (top-right dropdown)
2. Go to **Authentication** → **Login**
3. Click **Send**
4. You should get 200 OK with a token

**If you get 200 OK:**
```json
{
  "success": true,
  "message": "Login successful",
  "data": { "token": "...", "user": {...} }
}
```

✅ **YOU'RE CONNECTED!** Everything works!

---

## 📊 PostgreSQL Connection Details

**From application.properties (already configured):**
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/eoutpass_db
spring.datasource.username=eoutpass_user
spring.datasource.password=eoutpass@123
```

**Backend automatically:**
- Creates all tables
- Initializes test data (7 users)
- Ready for API calls

---

## 🔗 All API Endpoints Available

After setup, you can test:

**Authentication**
- POST /auth/login
- POST /auth/register
- GET /auth/me

**Student**
- POST /outpass/apply
- GET /outpass/my-requests
- GET /outpass/{id}

**Warden**
- GET /outpass/pending/all
- POST /outpass/{id}/approve
- POST /outpass/{id}/reject

**Security**
- POST /security/verify-entry
- POST /security/verify-exit

**Admin**
- GET /admin/dashboard/stats
- GET /admin/users/students
- GET /admin/users/wardens
- GET /admin/users/security
- DELETE /admin/users/{id}/deactivate

**Documentation:**
- http://localhost:8080/swagger-ui.html (automatic)

---

## ⏱️ Total Time Required

| Step | Time | Status |
|------|------|--------|
| PostgreSQL Setup | 5 min | 📋 Next |
| Postman Import | 2 min | ⏳ After Step 1 |
| Start Backend | 1 min | ⏳ After Step 2 |
| Test Connection | 2 min | ⏳ Final |
| **TOTAL** | **10 min** | 🚀 Ready! |

---

## ✨ What Happens When Connected

### In PostgreSQL
- Tables created automatically in `eoutpass_db`
- Student data persists between restarts
- History of all outp

asses stored

### In Postman
- Can test all 15+ API endpoints
- Token auto-saves after login
- Share collection with team members
- Test different user roles

### In Frontend (http://localhost:5173)
- Login works
- Can apply for outpass
- Can approve/reject (as warden)
- Can verify entry/exit (as security)
- Real data from PostgreSQL

---

## 🆘 If Something Goes Wrong

### "Connection refused" error
**Check:**
- PostgreSQL running? (Services menu)
- Database created? (psql command works?)
- Username/password correct?

### "Cannot find variable {{authToken}}"
**Check:**
- Environment "EOutpass Dev" selected?
- Did you run Login request first?

### "Cannot connect to localhost:8080"
**Check:**
- Backend running? (See "Started EOutpassApplication"?)
- JAR file exists? (target/eoutpass-backend-1.0.0.jar)

**All guides available in:**
- `POSTGRESQL_SETUP.md` → Database help
- `POSTMAN_SETUP.md` → API testing help
- `COMPLETE_SETUP_GUIDE.md` → Full reference

---

## ✅ Completion Checklist

**Before saying "Done":**

- [ ] PostgreSQL database created (eoutpass_db)
- [ ] PostgreSQL user created (eoutpass_user)
- [ ] Postman collection imported
- [ ] Backend JAR running (java -jar ...)
- [ ] Can login in Postman (status 200)
- [ ] Edit user roles tested (student, warden, admin, security)
- [ ] Frontend working (http://localhost:5173)
- [ ] Can apply for outpass (student)
- [ ] Can approve/reject (warden)
- [ ] Can verify entry/exit (security)

---

## 🎉 Your System is Ready!

**You now have:**
✅ PostgreSQL (persistent database)
✅ Spring Boot Backend (8080)
✅ React Frontend (5173)
✅ Postman Collection (15+ endpoints)
✅ Test Data (7 pre-loaded users)
✅ Production-Ready Code

**Next Steps (Optional):**
- Add more users to PostgreSQL
- Deploy to production server
- Setup SSL/HTTPS
- Configure email notifications
- Add mobile app
- Monitor with New Relic

---

**READ:** `POSTGRESQL_SETUP.md` first
**THEN:** `POSTMAN_SETUP.md`
**FINALLY:** Start backend

**Questions? Check `COMPLETE_SETUP_GUIDE.md`** 📚

---

**Good luck! You've got this! 🚀**
