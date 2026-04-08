# Hospital Management System - Complete API Documentation

## Base URL
```
http://localhost:9090/api/v1
```

## Authentication
All protected endpoints require JWT token in Authorization header:
```
Authorization: Bearer <token>
```

---

## 🔐 Authentication Endpoints

### 1. Register User
**Endpoint**: `POST /auth/register`

**Request Body**:
```json
{
  "email": "user@example.com",
  "password": "password123",
  "firstName": "John",
  "lastName": "Doe",
  "phoneNumber": "1234567890",
  "role": "PATIENT"  // DOCTOR or PATIENT
}
```

**Success Response (201 Created)**:
```json
{
  "token": "eyJhbGciOiJIUzUxMiJ9.eyJzdWIiOiI1IiwiZW1haWwiOiJqb2huQGV4YW1wbGUuY29tIiwicm9sZSI6IlBBVElFTlQiLCJpYXQiOjE2ODQ0MzIxNTgsImV4cCI6MTY4NDUxODE1OH0.4L5z8w9q...",
  "type": "Bearer",
  "userId": 5,
  "email": "user@example.com",
  "firstName": "John",
  "lastName": "Doe",
  "role": "PATIENT"
}
```

**Error Responses**:
- `400 Bad Request` - Validation errors
- `409 Conflict` - Email or phone already exists

---

### 2. Login User
**Endpoint**: `POST /auth/login`

**Request Body**:
```json
{
  "email": "user@example.com",
  "password": "password123"
}
```

**Success Response (200 OK)**:
```json
{
  "token": "eyJhbGciOiJIUzUxMiJ9.eyJzdWIiOiI1IiwiZW1haWwiOiJqb2huQGV4YW1wbGUuY29tIiwicm9sZSI6IlBBVElFTlQiLCJpYXQiOjE2ODQ0MzIxNTgsImV4cCI6MTY4NDUxODE1OH0.4L5z8w9q...",
  "type": "Bearer",
  "userId": 5,
  "email": "user@example.com",
  "firstName": "John",
  "lastName": "Doe",
  "role": "PATIENT"
}
```

**Error Responses**:
- `400 Bad Request` - Invalid credentials
- `404 Not Found` - User not found

---

## 👨‍⚕️ Doctor Endpoints

### 3. Create Doctor Profile
**Endpoint**: `POST /doctors/create/{userId}`

**Path Parameters**:
- `userId` - ID of the registered user

**Request Body**:
```json
{
  "email": "dr.smith@hospital.com",
  "firstName": "John",
  "lastName": "Smith",
  "phoneNumber": "9876543210",
  "specialization": "Cardiology",
  "licenseNumber": "LIC123456",
  "experience": "15",
  "bio": "Experienced cardiologist with 15 years of practice",
  "officeAddress": "123 Medical Center, City",
  "consultationFee": "500"
}
```

**Success Response (201 Created)**:
```json
{
  "doctorId": 1,
  "email": "dr.smith@hospital.com",
  "firstName": "John",
  "lastName": "Smith",
  "phoneNumber": "9876543210",
  "specialization": "Cardiology",
  "licenseNumber": "LIC123456",
  "experience": "15",
  "bio": "Experienced cardiologist with 15 years of practice",
  "isAvailable": true,
  "officeAddress": "123 Medical Center, City",
  "consultationFee": "500",
  "createdAt": "2026-03-31T10:00:00",
  "updatedAt": "2026-03-31T10:00:00"
}
```

**Error Responses**:
- `404 Not Found` - User not found
- `400 Bad Request` - Validation errors

---

### 4. Get All Doctors
**Endpoint**: `GET /doctors`

**Query Parameters**: None

**Success Response (200 OK)**:
```json
[
  {
    "doctorId": 1,
    "email": "dr.smith@hospital.com",
    "firstName": "John",
    "lastName": "Smith",
    "specialization": "Cardiology",
    "experience": "15",
    "isAvailable": true,
    "licenseNumber": "LIC123456"
  },
  {
    "doctorId": 2,
    "email": "dr.jones@hospital.com",
    "firstName": "Jane",
    "lastName": "Jones",
    "specialization": "Neurology",
    "experience": "12",
    "isAvailable": true,
    "licenseNumber": "LIC789012"
  }
]
```

---

### 5. Get Doctor by ID
**Endpoint**: `GET /doctors/{doctorId}`

**Path Parameters**:
- `doctorId` - Doctor ID

**Success Response (200 OK)**: [Same as #4 single object]

**Error Responses**:
- `404 Not Found` - Doctor not found

---

### 6. Get Doctors by Specialization
**Endpoint**: `GET /doctors/specialization/{specialization}`

**Path Parameters**:
- `specialization` - Specialization name (e.g., "Cardiology")

**Success Response (200 OK)**: [Array of doctors in that specialization]

---

### 7. Get Available Doctors
**Endpoint**: `GET /doctors/available/all`

**Success Response (200 OK)**: [Array of available doctors]

---

### 8. Get Doctor by User ID
**Endpoint**: `GET /doctors/user/{userId}`

**Path Parameters**:
- `userId` - User ID

**Success Response (200 OK)**: [Doctor details]

**Error Responses**:
- `404 Not Found` - Doctor profile not found for user

---

### 9. Update Doctor Profile
**Endpoint**: `PUT /doctors/{doctorId}`

**Path Parameters**:
- `doctorId` - Doctor ID

**Request Body** (partial update):
```json
{
  "bio": "Updated bio",
  "isAvailable": false,
  "consultationFee": "600"
}
```

**Success Response (200 OK)**: [Updated doctor object]

**Error Responses**:
- `404 Not Found` - Doctor not found

---

### 10. Delete Doctor
**Endpoint**: `DELETE /doctors/{doctorId}`

**Path Parameters**:
- `doctorId` - Doctor ID

**Success Response (200 OK)**:
```json
{
  "message": "Doctor deleted successfully"
}
```

**Error Responses**:
- `404 Not Found` - Doctor not found

---

## 👨‍🔬 Patient Endpoints

### 11. Create Patient Profile
**Endpoint**: `POST /patients/create/{userId}`

**Path Parameters**:
- `userId` - ID of the registered user

**Request Body**:
```json
{
  "email": "patient@example.com",
  "firstName": "Jane",
  "lastName": "Doe",
  "phoneNumber": "5555555555",
  "dateOfBirth": "1990-05-15",
  "gender": "Female",
  "medicalHistory": "No previous surgeries",
  "bloodType": "O+",
  "allergies": "Penicillin",
  "emergencyContactName": "John Doe",
  "emergencyContactPhone": "1111111111",
  "address": "456 Patient St",
  "city": "New York",
  "state": "NY",
  "zipCode": "10001"
}
```

**Success Response (201 Created)**:
```json
{
  "patientId": 5,
  "email": "patient@example.com",
  "firstName": "Jane",
  "lastName": "Doe",
  "phoneNumber": "5555555555",
  "dateOfBirth": "1990-05-15",
  "gender": "Female",
  "medicalHistory": "No previous surgeries",
  "bloodType": "O+",
  "allergies": "Penicillin",
  "emergencyContactName": "John Doe",
  "emergencyContactPhone": "1111111111",
  "createdAt": "2026-03-31T11:00:00",
  "updatedAt": "2026-03-31T11:00:00"
}
```

---

### 12. Get All Patients
**Endpoint**: `GET /patients`

**Success Response (200 OK)**: [Array of patient objects]

---

### 13. Get Patient by ID
**Endpoint**: `GET /patients/{patientId}`

**Path Parameters**:
- `patientId` - Patient ID

**Success Response (200 OK)**: [Patient details]

---

### 14. Get Patient by User ID
**Endpoint**: `GET /patients/user/{userId}`

**Path Parameters**:
- `userId` - User ID

**Success Response (200 OK)**: [Patient details]

---

### 15. Update Patient Profile
**Endpoint**: `PUT /patients/{patientId}`

**Path Parameters**:
- `patientId` - Patient ID

**Request Body** (partial update):
```json
{
  "medicalHistory": "Recent appendix surgery",
  "allergies": "Updated allergies"
}
```

**Success Response (200 OK)**: [Updated patient object]

---

### 16. Delete Patient
**Endpoint**: `DELETE /patients/{patientId}`

**Path Parameters**:
- `patientId` - Patient ID

**Success Response (200 OK)**:
```json
{
  "message": "Patient deleted successfully"
}
```

---

## 📅 Appointment Endpoints

### 17. Book Appointment
**Endpoint**: `POST /appointments/book`

**Request Body**:
```json
{
  "doctorId": 1,
  "patientId": 5,
  "appointmentDate": "2026-04-20T14:30:00",
  "reason": "Regular checkup",
  "notes": "Bring medical records"
}
```

**Success Response (201 Created)**:
```json
{
  "appointmentId": 10,
  "doctorId": 1,
  "patientId": 5,
  "appointmentDate": "2026-04-20T14:30:00",
  "status": "SCHEDULED",
  "reason": "Regular checkup",
  "notes": "Bring medical records",
  "prescription": null,
  "diagnosis": null,
  "doctorName": "John Smith",
  "doctorSpecialization": "Cardiology",
  "patientName": "Jane Doe",
  "createdAt": "2026-03-31T12:00:00",
  "updatedAt": "2026-03-31T12:00:00"
}
```

**Error Responses**:
- `404 Not Found` - Doctor or Patient not found
- `400 Bad Request` - Validation errors

---

### 18. Get All Appointments
**Endpoint**: `GET /appointments`

**Success Response (200 OK)**: [Array of appointment objects]

---

### 19. Get Appointment by ID
**Endpoint**: `GET /appointments/{appointmentId}`

**Path Parameters**:
- `appointmentId` - Appointment ID

**Success Response (200 OK)**: [Appointment details]

---

### 20. Get Appointments by Doctor
**Endpoint**: `GET /appointments/doctor/{doctorId}`

**Path Parameters**:
- `doctorId` - Doctor ID

**Success Response (200 OK)**: [Array of doctor's appointments]

---

### 21. Get Appointments by Patient
**Endpoint**: `GET /appointments/patient/{patientId}`

**Path Parameters**:
- `patientId` - Patient ID

**Success Response (200 OK)**: [Array of patient's appointments]

---

### 22. Update Appointment
**Endpoint**: `PUT /appointments/{appointmentId}`

**Path Parameters**:
- `appointmentId` - Appointment ID

**Request Body** (partial update):
```json
{
  "appointmentDate": "2026-04-22T15:00:00",
  "reason": "Updated reason"
}
```

**Success Response (200 OK)**: [Updated appointment object]

---

### 23. Cancel Appointment
**Endpoint**: `PUT /appointments/{appointmentId}/cancel`

**Path Parameters**:
- `appointmentId` - Appointment ID

**Success Response (200 OK)**:
```json
{
  "message": "Appointment cancelled successfully"
}
```

**Error Responses**:
- `404 Not Found` - Appointment not found

---

### 24. Complete Appointment
**Endpoint**: `PUT /appointments/{appointmentId}/complete`

**Path Parameters**:
- `appointmentId` - Appointment ID

**Query Parameters**:
- `diagnosis` - Diagnosis given by doctor
- `prescription` - Prescription given by doctor

**Example**:
```
PUT /appointments/10/complete?diagnosis=Hypertension&prescription=Aspirin 500mg daily
```

**Success Response (200 OK)**:
```json
{
  "message": "Appointment completed successfully"
}
```

**Error Responses**:
- `404 Not Found` - Appointment not found

---

## 🔴 Error Response Format

All error responses follow this format:

```json
{
  "message": "Error description",
  "status": "ERROR_CODE",
  "statusCode": 400,
  "timestamp": 1684432200000,
  "path": "/api/v1/endpoint"
}
```

### Common Status Codes

| Code | Meaning |
|------|---------|
| 200 | OK |
| 201 | Created |
| 400 | Bad Request (Validation Error) |
| 401 | Unauthorized |
| 404 | Not Found |
| 409 | Conflict (Duplicate) |
| 500 | Internal Server Error |

---

## 📋 Validation Rules

### Register Request
- `email`: Required, valid email format
- `password`: Required, minimum 6 characters
- `firstName`: Required, non-blank
- `lastName`: Required, non-blank
- `phoneNumber`: Required, 10 digits
- `role`: Required, DOCTOR or PATIENT

### Doctor DTO
- `specialization`: Required
- `licenseNumber`: Required, unique
- `experience`: Required

### Patient DTO
- `dateOfBirth`: Required
- `gender`: Required

### Appointment
- `doctorId`: Required, must exist
- `patientId`: Required, must exist
- `appointmentDate`: Required, future date

---

## 🔑 Token Format

JWT tokens are valid for **24 hours** (86400000 ms).

Token contains:
```json
{
  "sub": "userId",
  "email": "user@example.com",
  "role": "DOCTOR or PATIENT",
  "iat": 1684432200,
  "exp": 1684518600
}
```

---

## 📝 Example Workflow

### 1. Register as Doctor
```bash
curl -X POST http://localhost:9090/api/v1/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "email": "dr.smith@hospital.com",
    "password": "secure123",
    "firstName": "John",
    "lastName": "Smith",
    "phoneNumber": "9876543210",
    "role": "DOCTOR"
  }'
```

### 2. Create Doctor Profile
```bash
curl -X POST http://localhost:9090/api/v1/doctors/create/1 \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer <token>" \
  -d '{
    "email": "dr.smith@hospital.com",
    "firstName": "John",
    "lastName": "Smith",
    "phoneNumber": "9876543210",
    "specialization": "Cardiology",
    "licenseNumber": "LIC123456",
    "experience": "15"
  }'
```

### 3. Register as Patient
```bash
curl -X POST http://localhost:9090/api/v1/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "email": "patient@example.com",
    "password": "secure123",
    "firstName": "Jane",
    "lastName": "Doe",
    "phoneNumber": "5555555555",
    "role": "PATIENT"
  }'
```

### 4. Book Appointment
```bash
curl -X POST http://localhost:9090/api/v1/appointments/book \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer <token>" \
  -d '{
    "doctorId": 1,
    "patientId": 2,
    "appointmentDate": "2026-04-20T14:30:00",
    "reason": "Regular checkup"
  }'
```

---

**API Documentation Version**: 1.0  
**Last Updated**: March 31, 2026
