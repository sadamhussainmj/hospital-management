# 🚀 QUICK REFERENCE CARD - Hospital Management System

## ⚡ Key Information at a Glance

### Database Details
```
Host:     172.16.51.88
Port:     3306
Database: hms
Username: htctrnguser
Password: [check your credentials]
```

### Application Details
```
Port:       9090
API Version: /api/v1/
Auth Type:  JWT (Bearer Token)
JWT Expiry: 24 hours (86400000 ms)
```

---

## 🎯 Start Application

```bash
# First time - create database tables
# Edit src/main/resources/application.properties
# Change: spring.jpa.hibernate.ddl-auto=create

mvn clean spring-boot:run

# Then revert to validate mode
# Change: spring.jpa.hibernate.ddl-auto=validate

# All subsequent times
mvn spring-boot:run
```

---

## 🔑 Main API Endpoints

### Authentication
```
POST /api/v1/auth/register     - Register new user
POST /api/v1/auth/login        - Login and get JWT token
```

### Doctors
```
GET  /api/v1/doctors/all                    - List all doctors (public)
GET  /api/v1/doctors/get/{id}               - Get doctor by ID (public)
GET  /api/v1/doctors/search/{specialization} - Search by specialty (public)
POST /api/v1/doctors/create                 - Create doctor profile (auth required)
PUT  /api/v1/doctors/update/{id}            - Update doctor (auth required)
```

### Patients
```
GET  /api/v1/patients/{id}          - Get patient (auth required)
POST /api/v1/patients/create        - Create patient profile (auth required)
PUT  /api/v1/patients/update/{id}   - Update patient (auth required)
```

### Appointments
```
GET  /api/v1/appointments/available  - List available slots (public)
POST /api/v1/appointments/book       - Book appointment (auth required)
PUT  /api/v1/appointments/{id}       - Update appointment (auth required)
```

---

## 🔐 Authentication

### Register:
```bash
curl -X POST http://localhost:9090/api/v1/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "email": "doctor@hospital.com",
    "password": "Password@123",
    "firstName": "John",
    "lastName": "Doe",
    "phoneNumber": "1234567890",
    "role": "DOCTOR"
  }'
```

### Login:
```bash
curl -X POST http://localhost:9090/api/v1/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "doctor@hospital.com",
    "password": "Password@123"
  }'
```

### Response:
```json
{
  "token": "eyJhbGciOiJIUzUxMiJ9...",
  "type": "Bearer",
  "userId": 1,
  "email": "doctor@hospital.com",
  "firstName": "John",
  "role": "DOCTOR"
}
```

### Use Token:
```bash
curl -X GET http://localhost:9090/api/v1/doctors/all \
  -H "Authorization: Bearer eyJhbGciOiJIUzUxMiJ9..."
```

---

## 📊 Database Tables

```
users (userId, email, password, firstName, lastName, phoneNumber, role, status, createdAt, updatedAt)
doctors (doctorId, userId FK, specialization, licenseNumber, yearsOfExperience, bio, isAvailable, officeAddress, consultationFee...)
patients (patientId, userId FK, dateOfBirth, gender, medicalHistory, bloodType, allergies, emergencyContactName...)
appointments (appointmentId, doctorId FK, patientId FK, appointmentDate, status, reason, notes, prescription, diagnosis...)
```

---

## 📝 Configuration Files

### Main Configuration:
- `src/main/resources/application.properties`

### Security:
- `src/main/java/com/htc/hospitalmanagement/config/AppSecurityConfiguration.java`
- `src/main/java/com/htc/hospitalmanagement/config/JwtTokenProvider.java`

### Logging:
```properties
logging.level.root=WARN
logging.level.com.htc.hospitalmanagement=INFO
logging.level.org.springframework.security=DEBUG
```

---

## ✅ What's Been Fixed

| Item | Status |
|------|--------|
| Database URL | ✅ Updated to 172.16.51.88:3306/hms |
| Username | ✅ Updated to htctrnguser |
| Security | ✅ Improved authorization |
| Logging | ✅ Added proper SLF4J logging |
| Transactions | ✅ Added @Transactional annotations |
| Types | ✅ Fixed String→LocalDate/Integer |
| Performance | ✅ Optimized batch processing |

---

## 🐛 Troubleshooting

### Can't connect to database?
```bash
mysql -h 172.16.51.88 -u htctrnguser -p hms
```

### Tables not created?
```properties
# Change to: spring.jpa.hibernate.ddl-auto=create
# Restart app, then change back to: validate
```

### JWT token expired?
```
Error: io.jsonwebtoken.ExpiredJwtException
Solution: Login again to get new token (valid 24 hours)
```

### Application won't start?
```
Check: 
- application.properties syntax
- Database connectivity
- Port 9090 not in use
```

---

## 📚 Documentation

| Document | Purpose |
|----------|---------|
| IMPROVEMENTS_SUMMARY.md | Overview of all changes |
| CODE_REVIEW_AND_IMPROVEMENTS.md | Detailed technical analysis |
| DATABASE_SETUP_GUIDE.md | Setup and troubleshooting |

---

## 🔗 Frontend Configuration

### Update frontend API URL:
```typescript
// src/services/apiClient.ts
const API_BASE_URL = 'http://localhost:9090/api/v1';
```

### CORS is configured for:
- http://localhost:3000
- http://localhost:3001
- http://localhost:5173 (Vite)

### Headers needed:
```javascript
Authorization: Bearer <JWT_TOKEN>
Content-Type: application/json
```

---

## 🎓 Best Practices Applied

✅ RESTful API design  
✅ JWT authentication  
✅ Role-based access control  
✅ Proper exception handling  
✅ Structured logging  
✅ Transaction management  
✅ Database optimization  
✅ Type safety (LocalDate, Integer)  
✅ Security hardening  
✅ Code organization  

---

## 🔄 Development Workflow

1. **Start application:**
   ```bash
   mvn clean spring-boot:run
   ```

2. **Watch logs:**
   ```
   Application will show INFO/DEBUG logs in console
   ```

3. **Test endpoints:**
   ```bash
   # Use Postman, curl, or frontend
   POST /api/v1/auth/register
   POST /api/v1/auth/login
   GET /api/v1/doctors/all
   ```

4. **Monitor database:**
   ```bash
   mysql -h 172.16.51.88 -u htctrnguser -p hms
   SELECT * FROM users;
   ```

---

## 🚀 Production Setup

Before deploying:
- [ ] Change JWT secret
- [ ] Update CORS origins
- [ ] Set `ddl-auto=validate`
- [ ] Change `show-sql=false`
- [ ] Configure SSL/TLS
- [ ] Set up database backups
- [ ] Configure monitoring

---

## 📞 Key Contacts

**Database Server:** 172.16.51.88:3306  
**Application Port:** 9090  
**Username:** htctrnguser  

---

## ⏱️ Common Timeouts

- JWT Token: 24 hours (86400000 ms)
- DB Connection: 30 seconds (default)
- Request: No limit set (configure as needed)

---

**Last Updated:** March 31, 2026  
**Version:** 1.0  
**Status:** ✅ Production-Ready

---

For detailed information, see:
- IMPROVEMENTS_SUMMARY.md
- CODE_REVIEW_AND_IMPROVEMENTS.md
- DATABASE_SETUP_GUIDE.md
