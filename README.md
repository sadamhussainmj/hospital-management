# Hospital Management System

A comprehensive, production-ready hospital management system built with Spring Boot (Backend) and React TypeScript (Frontend). This application allows users to register as either doctors or patients, and facilitates appointment booking and management.

## 🏗️ Project Architecture

The project follows a **layered microservices architecture** with clear separation of concerns:

### Backend Structure
```
com/htc/hospitalmanagement/
├── model/                 # JPA Entities (User, Doctor, Patient, Appointment)
├── dto/                   # Data Transfer Objects
├── repository/            # Spring Data JPA Repositories
├── Service/              # Service Interfaces
├── ServiceImpl/           # Service Implementations
├── Controller/           # REST Controllers
├── Exception/            # Custom Exceptions & Global Exception Handler
├── config/               # Security, JWT, CORS Configuration
├── filter/               # JWT Authentication Filter
└── AOP/                  # Aspect-Oriented Programming (Future enhancements)
```

### Frontend Structure
```
frontend/src/
├── pages/                 # Page Components (Login, Register, Dashboards)
├── components/            # Reusable Components
├── services/              # API Service Clients
├── contexts/              # React Context (Authentication)
├── App.tsx               # Main App Component
└── main.tsx              # React Entry Point
```

## 🗄️ Database Schema

### Tables
1. **users** - Base user table with role-based access
   - userId (PK)
   - email (UNIQUE)
   - password (hashed)
   - firstName, lastName
   - phoneNumber (UNIQUE)
   - role (DOCTOR/PATIENT)
   - status, createdAt, updatedAt

2. **doctors** - Doctor-specific information
   - doctorId (PK)
   - userId (FK to users)
   - specialization
   - licenseNumber (UNIQUE)
   - experience
   - bio
   - isAvailable
   - officeAddress
   - consultationFee
   - createdAt, updatedAt

3. **patients** - Patient-specific information
   - patientId (PK)
   - userId (FK to users)
   - dateOfBirth
   - gender
   - medicalHistory
   - bloodType
   - allergies
   - emergencyContactName, emergencyContactPhone
   - address, city, state, zipCode
   - createdAt, updatedAt

4. **appointments** - Appointment bookings
   - appointmentId (PK)
   - doctorId (FK to doctors)
   - patientId (FK to patients)
   - appointmentDate
   - status (SCHEDULED/COMPLETED/CANCELLED/NO_SHOW)
   - reason, notes
   - prescription, diagnosis
   - createdAt, updatedAt

## 🔒 Security Features

- **JWT Authentication**: Secure token-based authentication
- **Password Hashing**: BCrypt password encryption
- **CORS Configuration**: Restricted cross-origin requests
- **Role-Based Access Control**: Doctor and Patient roles
- **Protected Routes**: Frontend route protection based on user roles
- **Stateless Sessions**: Token-based stateless authentication

## 🚀 Tech Stack

### Backend
- **Framework**: Spring Boot 4.0.1
- **Language**: Java 17
- **Database**: MySQL 8.0
- **Authentication**: JWT (jjwt-0.11.5)
- **ORM**: JPA/Hibernate
- **Security**: Spring Security 6.x

### Frontend
- **Framework**: React 18.2
- **Language**: TypeScript 5.2
- **Styling**: Tailwind CSS
- **HTTP Client**: Axios
- **Routing**: React Router v6
- **Build Tool**: Vite

## 📋 Prerequisites

- **JDK 17** or higher
- **MySQL 8.0** or higher
- **Node.js 16+** and npm
- **Git**

## 🛠️ Installation & Setup

### 1. Database Setup

```sql
CREATE DATABASE hospital_management;
```

Update the database credentials in `application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/hospital_management
spring.datasource.username=root
spring.datasource.password=root
```

### 2. Backend Setup

```bash
# Navigate to backend directory
cd HospitalManagementSystem

# Build the project
mvn clean install

# Run the application
mvn spring-boot:run
```

The backend will start on `http://localhost:9090`

### 3. Frontend Setup

```bash
# Navigate to frontend directory
cd frontend

# Install dependencies
npm install

# Start development server
npm start
```

The frontend will run on `http://localhost:3000`

## 📡 API Endpoints

### Authentication
- `POST /api/v1/auth/register` - User registration
- `POST /api/v1/auth/login` - User login

### Doctor Endpoints
- `POST /api/v1/doctors/create/{userId}` - Create doctor profile
- `GET /api/v1/doctors` - Get all doctors
- `GET /api/v1/doctors/{doctorId}` - Get doctor by ID
- `GET /api/v1/doctors/specialization/{specialization}` - Filter by specialization
- `GET /api/v1/doctors/available/all` - Get available doctors
- `PUT /api/v1/doctors/{doctorId}` - Update doctor profile
- `DELETE /api/v1/doctors/{doctorId}` - Delete doctor

### Patient Endpoints
- `POST /api/v1/patients/create/{userId}` - Create patient profile
- `GET /api/v1/patients` - Get all patients
- `GET /api/v1/patients/{patientId}` - Get patient by ID
- `PUT /api/v1/patients/{patientId}` - Update patient profile
- `DELETE /api/v1/patients/{patientId}` - Delete patient

### Appointment Endpoints
- `POST /api/v1/appointments/book` - Book appointment
- `GET /api/v1/appointments` - Get all appointments
- `GET /api/v1/appointments/{appointmentId}` - Get specific appointment
- `GET /api/v1/appointments/doctor/{doctorId}` - Get doctor's appointments
- `GET /api/v1/appointments/patient/{patientId}` - Get patient's appointments
- `PUT /api/v1/appointments/{appointmentId}` - Update appointment
- `PUT /api/v1/appointments/{appointmentId}/cancel` - Cancel appointment
- `PUT /api/v1/appointments/{appointmentId}/complete` - Complete appointment with diagnosis

## 🔄 Request/Response Examples

### Register
**Request:**
```json
POST /api/v1/auth/register
{
  "email": "doctor@example.com",
  "password": "password123",
  "firstName": "John",
  "lastName": "Doe",
  "phoneNumber": "1234567890",
  "role": "DOCTOR"
}
```

**Response:**
```json
{
  "token": "eyJhbGciOiJIUzUxMiJ9...",
  "type": "Bearer",
  "userId": 1,
  "email": "doctor@example.com",
  "firstName": "John",
  "lastName": "Doe",
  "role": "DOCTOR"
}
```

### Book Appointment
**Request:**
```json
POST /api/v1/appointments/book
{
  "doctorId": 1,
  "patientId": 2,
  "appointmentDate": "2026-04-15T10:00:00",
  "reason": "Regular checkup",
  "notes": "Bring previous medical records"
}
```

## 🎯 Features

### Doctor Features
- ✅ Register as Doctor with specialization
- ✅ Manage availability status
- ✅ View all appointments
- ✅ Complete appointments and add diagnosis/prescription
- ✅ Edit profile information

### Patient Features
- ✅ Register as Patient
- ✅ Browse all available doctors
- ✅ Filter doctors by specialization
- ✅ Book appointments with doctors
- ✅ View appointment history
- ✅ Cancel appointments
- ✅ Manage medical profile

### Admin Features (Expandable)
- User management
- System statistics
- Doctor verification

## 🔐 Authentication Flow

1. User registers with email, password, and role
2. Password is hashed with BCrypt
3. User logs in with credentials
4. Server validates and generates JWT token
5. Token is stored in localStorage (frontend)
6. Token is sent in Authorization header for protected requests
7. Backend validates token using JwtTokenProvider
8. Access granted to protected routes

## 📊 Error Handling

The application uses global exception handling with custom exceptions:

- `UserNotFoundException` - User not found (404)
- `DoctorNotFoundException` - Doctor not found (404)
- `PatientNotFoundException` - Patient not found (404)
- `AppointmentNotFoundException` - Appointment not found (404)
- `UnauthorizedException` - Unauthorized access (401)
- `MethodArgumentNotValidException` - Validation errors (400)
- `Exception` - Generic server error (500)

## 🧪 Testing

### Backend Testing
```bash
# Run unit tests
mvn test

# Run with coverage
mvn clean test jacoco:report
```

### Frontend Testing
```bash
# Run tests
npm test

# Run with coverage
npm run test -- --coverage
```

## 📈 Future Enhancements

- [ ] Medical records and test results management
- [ ] Prescription management system
- [ ] Payment gateway integration
- [ ] Video consultation feature
- [ ] SMS/Email notifications
- [ ] Mobile app (React Native)
- [ ] Analytics dashboard
- [ ] Appointment reminders
- [ ] Rating and review system
- [ ] Insurance integration

## 🤝 Contributing

Contributions are welcome! Follow the existing code structure and naming conventions.

## 📝 License

This project is licensed under the MIT License.

## 📞 Support

For issues and questions, please create an issue in the repository.

---

**Project Created**: March 2026  
**Last Updated**: March 2026  
**Version**: 1.0.0
