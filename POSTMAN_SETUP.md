# 📮 Postman Setup Instructions

## Step 1: Import the Collection

1. **Open Postman** (already on your laptop)
2. Click **Collections** (left sidebar)
3. Click **Import** button
4. Select **Upload Files**
5. Choose this file: `Postman_EOutpass_Collection.json`
6. Click **Import**

You'll see "EOutpass API" collection appears! ✅

---

## Step 2: Create Environment Variables

1. Click **Environments** (left sidebar, below Collections)
2. Click **"+"** to create new environment
3. Name it: **EOutpass Dev**
4. Add these variables:

| Variable | Value | Type |
|----------|-------|------|
| baseUrl | http://localhost:8080/api | string |
| authToken | (leave empty - filled after login) | string |
| userId | 1 | string |
| outpassId | 1 | string |

5. Click **Save**

---

## Step 3: Select Your Environment

1. Look at **top-right** dropdown
2. Select **"EOutpass Dev"** environment
3. You'll see it active with blue checkmark

✅ Environment ready!

---

## Step 4: Test the Connection

### First Request: Login

1. Expand **EOutpass API** → **Authentication** → **Login**
2. Click **Login** request
3. See the body:
   ```json
   {
     "email": "student1@eoutpass.com",
     "password": "password123"
   }
   ```
4. Click **Send** button
5. Wait for response

**Expected Response (200 OK):**
```json
{
  "success": true,
  "message": "Login successful",
  "data": {
    "token": "eyJhbGciOiJIUzUxMiJ9...",
    "user": {
      "id": 1,
      "email": "student1@eoutpass.com",
      "role": "STUDENT"
    }
  }
}
```

✅ If you see this, PostgreSQL and backend are working!

---

## Step 5: Use the Token Automatically

The **Login** request has a script that automatically saves the token.

After you send Login request:
- Token is saved to `{{authToken}}`
- All other requests use it automatically!
- No copy-paste needed

---

## Step 6: Test Other Requests

After logging in, you can test:

### Student Requests
- ✅ **Apply Outpass** - Create new outpass
- ✅ **Get My Requests** - View all your requess
- ✅ **Get Details** - View single outpass

### Warden Requests (Login as warden first!)
- Login with: **warden1@eoutpass.com** / **password123**
- ✅ **Get Pending** - View pending requests
- ✅ **Approve** - Approve request (change {{outpassId}} to real ID)
- ✅ **Reject** - Reject request

### Admin Requests (Login as admin first!)
- Login with: **admin@eoutpass.com** / **password123**
- ✅ **Dashboard Stats** - View system stats
- ✅ **Get Students** - List all students
- ✅ **Get Wardens** - List all wardens
- ✅ **Deactivate User** - Remove user

### Security Requests
- Login with: **security@eoutpass.com** / **password123**
- ✅ **Verify Entry** - Mark student entry
- ✅ **Verify Exit** - Mark student exit

---

## 📝 Tips for Using Postman

### How to Update Variables
- Click on **EOutpass Dev** environment
- Edit any variable value
- Save with **Save** button

### How to Copy Response Data
1. After getting response (e.g., outpass ID)
2. Copy the ID from response JSON
3. Paste it in the {{outpassId}} variable

### How to Add New Requests
1. Click arrow next to collection name
2. Click **Add request**
3. Fill in Method, URL, Headers, Body
4. Save with Ctrl+S

### How to View Request History
- Click **History** tab
- See all previous requests
- Click to re-run

---

## ✅ Common Issues

### "Cannot connect to http://localhost:8080/api"
**Solution:**
1. Check backend is running
2. Run: `java -jar target/eoutpass-backend-1.0.0.jar`
3. Retry request

### "401 Unauthorized"
**Solution:**
1. Click **Login** request first
2. Click **Send**
3. Then try other requests
4. Token is stored in {{authToken}}

### "Cannot find variable {{authToken}}"
**Solution:**
1. Make sure **EOutpass Dev** environment is selected
2. Run Login request to populate the token
3. Postman will show green/blue environment indicator

---

## 🎯 Full Test Workflow

**Follow this to test everything:**

1. ✅ Login as Student → Save Token
2. ✅ Apply Outpass → Save Outpass ID
3. ✅ Get My Requests → See your request
4. ✅ Logout (clear {{authToken}})
5. ✅ Login as Warden → New Token
6. ✅ Get Pending → Find your student's request
7. ✅ Approve Request → Change status
8. ✅ Logout
9. ✅ Login as Student → See approved status
10. ✅ Login as Security → Verify Entry with QR code

**All working = Full-stack complete!** 🚀

---

## 📊 Expected Test Accounts

Use these to test different roles:

```
STUDENT:  student1@eoutpass.com / password123
STUDENT:  student2@eoutpass.com / password123
WARDEN:   warden1@eoutpass.com / password123
ADMIN:    admin@eoutpass.com / password123
SECURITY: security@eoutpass.com / password123
```

---

**Ready to test? Follow sections 1-6 above!** ✅
