# Quick Reference - Database Setup & Configuration

## 🚀 Quick Start

### Step 1: Update Database Configuration
✅ **Already Done** - Updated in `application.properties`

```properties
spring.datasource.url=jdbc:mysql://172.16.51.88:3306/hms
spring.datasource.username=htctrnguser
```

### Step 2: First-Time Setup (Create Tables)

For **FIRST RUN ONLY**, modify `application.properties`:

```properties
# Change this line temporarily:
spring.jpa.hibernate.ddl-auto=create  # Use 'create' for first run
```

Then start the application:
```bash
cd HospitalManagementSystem
mvn clean spring-boot:run
```

Wait for the application to start (tables will be auto-created):
```
Started HospitalManagementApplication in X seconds
```

### Step 3: Production Configuration

After tables are created, change back:
```properties
spring.jpa.hibernate.ddl-auto=validate  # Use 'validate' in production
```

---

## 📊 Database Verification

### Check if tables exist:
```sql
USE hms;
SHOW TABLES;
```

Expected output:
```
+-----------------+
| Tables_in_hms   |
+-----------------+
| appointments    |
| doctors         |
| patients        |
| users           |
+-----------------+
```

### Check table structure:
```sql
DESC users;
DESC doctors;
DESC patients;
DESC appointments;
```

---

## 🔧 Manual Table Creation (If Needed)

If Hibernate doesn't create tables automatically, execute this SQL:

```sql
-- Create users table
CREATE TABLE users (
  user_id BIGINT PRIMARY KEY AUTO_INCREMENT,
  email VARCHAR(255) UNIQUE NOT NULL,
  password VARCHAR(255) NOT NULL,
  first_name VARCHAR(100) NOT NULL,
  last_name VARCHAR(100) NOT NULL,
  phone_number VARCHAR(20) UNIQUE,
  role VARCHAR(50) NOT NULL,
  status VARCHAR(50) NOT NULL DEFAULT 'ACTIVE',
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Create doctors table
CREATE TABLE doctors (
  doctor_id BIGINT PRIMARY KEY AUTO_INCREMENT,
  user_id BIGINT UNIQUE NOT NULL,
  specialization VARCHAR(100) NOT NULL,
  license_number VARCHAR(100) NOT NULL,
  years_of_experience INT NOT NULL,
  bio TEXT,
  is_available BOOLEAN DEFAULT TRUE,
  office_address VARCHAR(255),
  consultation_fee VARCHAR(50),
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  FOREIGN KEY (user_id) REFERENCES users(user_id)
);

-- Create patients table
CREATE TABLE patients (
  patient_id BIGINT PRIMARY KEY AUTO_INCREMENT,
  user_id BIGINT UNIQUE NOT NULL,
  date_of_birth DATE NOT NULL,
  gender VARCHAR(20) NOT NULL,
  medical_history TEXT,
  blood_type VARCHAR(10),
  allergies TEXT,
  emergency_contact_name VARCHAR(100),
  emergency_contact_phone VARCHAR(20),
  address VARCHAR(255),
  city VARCHAR(100),
  state VARCHAR(100),
  zip_code VARCHAR(10),
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  FOREIGN KEY (user_id) REFERENCES users(user_id)
);

-- Create appointments table
CREATE TABLE appointments (
  appointment_id BIGINT PRIMARY KEY AUTO_INCREMENT,
  doctor_id BIGINT NOT NULL,
  patient_id BIGINT NOT NULL,
  appointment_date DATETIME NOT NULL,
  status VARCHAR(50) NOT NULL,
  reason VARCHAR(255),
  notes TEXT,
  prescription TEXT,
  diagnosis TEXT,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  FOREIGN KEY (doctor_id) REFERENCES doctors(doctor_id),
  FOREIGN KEY (patient_id) REFERENCES patients(patient_id)
);
```

---

## 🔐 Security Configuration

### Current Security Settings:
- ✅ JWT-based authentication (24-hour expiration)
- ✅ BCrypt password encryption
- ✅ CORS enabled for frontend (http://localhost:3000, 3001, 5173)
- ✅ Public endpoints: Auth, Doctor search, Available appointments
- ✅ Protected endpoints: Patient/Doctor management, Appointment booking

### Change JWT Secret (Production):
In `application.properties`:
```properties
# CHANGE THIS IN PRODUCTION!
jwt.secret=YourNewVeryLongSecretKeyHere... (min 256-bit)
```

---

## 📝 Logging Configuration

### Current Log Levels:
```properties
logging.level.root=WARN              # Reduce noise
logging.level.com.htc.hospitalmanagement=INFO  # App logs
logging.level.org.springframework.security=DEBUG  # Security logs
```

### View Logs While Running:
The application will output logs to console with timestamp format:
```
2026-03-31 14:25:30 - User logged in successfully: doctor@hospital.com
2026-03-31 14:25:45 - Appointment booked successfully with ID: 1
```

---

## 🧪 Testing Database Connection

### Test with MySQL Client:
```bash
# Install MySQL client if not present
mysql -h 172.16.51.88 -u htctrnguser -p hms

# Then run:
SHOW TABLES;
SELECT * FROM users;
```

### Test with Application:
1. Start Spring Boot application
2. Try to register a new user:
   ```bash
   POST http://localhost:9090/api/v1/auth/register
   Content-Type: application/json
   
   {
     "email": "test@hospital.com",
     "password": "Test@123",
     "firstName": "John",
     "lastName": "Doe",
     "phoneNumber": "1234567890",
     "role": "DOCTOR"
   }
   ```

3. If successful, check database:
   ```sql
   SELECT * FROM users;
   ```

---

## 🚨 Troubleshooting

### Issue: Connection refused
```
Error: Communication link failure
```
**Solution:**
- Verify host: `172.16.51.88` is reachable
- Verify port: `3306` is open
- Check username: `htctrnguser` exists
- Check database: `hms` exists

### Issue: Tables not created
```
Error: Table 'hms.users' doesn't exist
```
**Solution:**
- Verify `spring.jpa.hibernate.ddl-auto=create` is set
- Restart application
- Check logs for Hibernate errors

### Issue: Authentication fails
```
Error: Access denied for user 'htctrnguser'@'localhost'
```
**Solution:**
- Verify password in database configuration
- Check MySQL user permissions:
  ```sql
  SHOW GRANTS FOR 'htctrnguser'@'%';
  ```

---

## 📋 Improvement Summary

### ✅ What's Been Fixed:
1. Database configuration updated to 172.16.51.88:3306/hms
2. Hibernate DDL set to 'validate' (production-safe)
3. Proper logging with SLF4J (no System.err.println)
4. @Transactional annotations added to services
5. Security authorization properly configured
6. Entity types improved (LocalDate, Integer instead of String)

### ⚠️ What Needs Manual Review:
1. Database password - verify it's correct
2. JWT secret key - change in production
3. CORS origins - update for your domain
4. Log levels - adjust based on needs

---

## 📞 Support

For specific issues, check:
- `CODE_REVIEW_AND_IMPROVEMENTS.md` for detailed analysis
- Application logs for error messages
- MySQL logs: `/var/log/mysql/error.log`
- Spring Boot startup messages

---

**Status:** ✅ Ready for Database Creation
