# Hospital Management System - Quick Start Guide

## 🚀 Get Started in 5 Minutes

### Prerequisites Check
- ✅ Java 17+ installed
- ✅ MySQL 8.0+ running
- ✅ Node.js 16+ installed
- ✅ npm installed

### Step 1: Database Setup (2 minutes)

Open MySQL and run:
```sql
CREATE DATABASE hospital_management;
```

Update credentials in: `src/main/resources/application.properties`
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/hospital_management
spring.datasource.username=root
spring.datasource.password=root
```

### Step 2: Start Backend (2 minutes)

```bash
cd HospitalManagementSystem
mvn clean install
mvn spring-boot:run
```

Backend runs on: `http://localhost:9090`

### Step 3: Start Frontend (1 minute)

```bash
cd frontend
npm install
npm start
```

Frontend runs on: `http://localhost:3000`

## 📝 Test the Application

### Doctor Registration & Login
1. Go to `http://localhost:3000/register`
2. Fill form with role = "Doctor"
3. Complete doctor profile with specialization
4. View appointments in Doctor Dashboard

### Patient Registration & Login
1. Go to `http://localhost:3000/register`
2. Fill form with role = "Patient"
3. Complete patient medical info
4. Browse doctors and book appointments

## 🔑 Default Admin Credentials
(If needed - currently not implemented)

## 📱 API Testing

Use Postman or curl to test endpoints:

```bash
# Register
curl -X POST http://localhost:9090/api/v1/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "email": "doctor@example.com",
    "password": "password123",
    "firstName": "John",
    "lastName": "Doe",
    "phoneNumber": "1234567890",
    "role": "DOCTOR"
  }'

# Login
curl -X POST http://localhost:9090/api/v1/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "doctor@example.com",
    "password": "password123"
  }'
```

## 🐛 Troubleshooting

### Port 9090 already in use
```bash
# Change port in application.properties
server.port=9091
```

### Port 3000 already in use
```bash
npm start -- --port 3001
```

### MySQL Connection Error
- Verify MySQL is running
- Check credentials in `application.properties`
- Database name must be `hospital_management`

### CORS Error
- Check CORS configuration in `AppSecurityConfiguration.java`
- Ensure frontend URL matches allowed origins

## 📚 Documentation
- See `README.md` for full documentation
- API endpoints in `ARCHITECTURE.md`
- Database schema details in `DATABASE.md`

## ✅ Verify Setup

1. Backend health check: `http://localhost:9090/api/v1/doctors`
2. Frontend loads: `http://localhost:3000`
3. Register a new user
4. Login and access dashboard

Everything working? You're all set! 🎉
