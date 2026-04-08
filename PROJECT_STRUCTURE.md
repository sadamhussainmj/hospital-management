# Project Structure Guide

## Backend Structure

### `/src/main/java/com/htc/hospitalmanagement/`

#### Core Layers

```
model/                          # JPA Entities - Database Models
├── User.java                   # Base user entity with roles
├── UserRole.java               # Enum: DOCTOR, PATIENT
├── Doctor.java                 # Doctor profile extending User
├── Patient.java                # Patient profile extending User
├── Appointment.java            # Appointment entity
└── AppointmentStatus.java      # Enum: SCHEDULED, COMPLETED, etc.

dto/                            # Data Transfer Objects
├── UserDTO.java                # DTO for generic user info
├── RegisterRequestDTO.java      # Register request validation
├── LoginRequestDTO.java         # Login request validation
├── AuthResponseDTO.java         # Authentication response
├── DoctorDTO.java               # Doctor transfer object
├── PatientDTO.java              # Patient transfer object
├── AppointmentDTO.java          # Appointment transfer object
└── APIErrorResponse.java        # Standardized error responses

repository/                     # Spring Data JPA Repositories
├── UserRepository.java          # User CRUD + custom queries
├── DoctorRepository.java        # Doctor CRUD + specialization queries
├── PatientRepository.java       # Patient CRUD operations
└── AppointmentRepository.java   # Appointment CRUD + date range queries

Service/                        # Service Interfaces
├── AuthService.java             # Authentication interface
├── DoctorService.java           # Doctor service interface
├── PatientService.java          # Patient service interface
├── AppointmentService.java      # Appointment service interface
└── UserService.java             # User service interface

ServiceImpl/                     # Service Implementations
├── AuthServiceImpl.java          # Authentication logic
├── DoctorServiceImpl.java        # Doctor operations
├── PatientServiceImpl.java       # Patient operations
└── AppointmentServiceImpl.java   # Appointment operations

Controller/                     # REST Controllers
├── AuthController.java          # Auth endpoints (/api/v1/auth)
├── DoctorController.java        # Doctor endpoints (/api/v1/doctors)
├── PatientController.java       # Patient endpoints (/api/v1/patients)
└── AppointmentController.java   # Appointment endpoints (/api/v1/appointments)

Exception/                      # Exception Handling
├── UserNotFoundException.java
├── DoctorNotFoundException.java
├── PatientNotFoundException.java
├── AppointmentNotFoundException.java
├── UnauthorizedException.java
└── GlobalException.java         # @RestControllerAdvice for all exceptions

config/                         # Configuration Classes
├── AppSecurityConfiguration.java  # Spring Security setup
└── JwtTokenProvider.java          # JWT token generation & validation

filter/                         # Request Filters
└── JwtAuthenticationFilter.java   # JWT token authentication filter

AOP/                           # Aspect-Oriented Programming (Future)
└── EventAspect.java            # Logging, auditing aspects
```

### Configuration Files

```
/src/main/resources/
├── application.properties       # Main configuration
│   ├── Database: MySQL connection
│   ├── JPA: Hibernate settings
│   ├── JWT: Token secret & expiration
│   ├── Server: Port 9090
│   └── Logging: Log levels

/src/test/java/
└── HospitalManagementApplicationTests.java  # Test class
```

## Frontend Structure

### `/frontend/src/`

```
pages/                          # Full Page Components
├── Login.tsx                    # Login page with form validation
├── Register.tsx                 # Registration page with role selection
├── DoctorDashboard.tsx          # Doctor's main dashboard
└── PatientDashboard.tsx         # Patient's main dashboard

components/                     # Reusable Components
├── ProtectedRoute.tsx           # Route guard for authenticated users
├── Header.tsx (Future)          # Navigation header
├── Footer.tsx (Future)          # Footer component
└── Modal.tsx (Future)           # Reusable modal

services/                       # API Service Clients (Axios)
├── apiClient.ts                 # Base axios instance with interceptors
├── authService.ts               # Authentication API calls
├── doctorService.ts             # Doctor API calls
├── patientService.ts            # Patient API calls
└── appointmentService.ts        # Appointment API calls

contexts/                       # React Context (State Management)
└── AuthContext.tsx              # Authentication context provider
    ├── User state
    ├── Token state
    ├── Login/logout methods
    └── useAuth hook

App.tsx                         # Main application component
├── Router setup
├── Route protection
├── AuthProvider wrapper
└── Route definitions

main.tsx                        # React application entry point
index.css                       # Global styles + Tailwind imports
```

### Configuration Files

```
/frontend/
├── package.json                 # Dependencies & scripts
├── tsconfig.json                # TypeScript configuration
├── vite.config.ts               # Vite bundler configuration
│   ├── Path aliases (@services, @contexts, etc.)
│   ├── Dev server (port 3000)
│   └── API proxy setup
├── tailwind.config.js           # Tailwind CSS configuration
├── postcss.config.js            # PostCSS with Tailwind
└── index.html                   # HTML entry point

/frontend/src/
└── index.css                    # Tailwind & global styles
```

## Data Flow

### Registration Flow
1. **Frontend**: User fills registration form
2. **Component**: Register.tsx validates and calls authService.register()
3. **Service**: authService calls POST /api/v1/auth/register
4. **Backend**: AuthController receives request
5. **Service**: AuthServiceImpl creates User, hashes password
6. **Database**: User saved to `users` table
7. **Response**: JWT token returned
8. **Context**: Token & user saved in AuthContext and localStorage

### Appointment Booking Flow
1. **Frontend**: Patient selects doctor and date
2. **Component**: PatientDashboard calls appointmentService.bookAppointment()
3. **Service**: Makes POST request to /api/v1/appointments/book
4. **Backend**: AppointmentController receives request
5. **Service**: AppointmentServiceImpl creates Appointment
6. **Database**: Appointment saved with SCHEDULED status
7. **Response**: Created appointment returned with IDs
8. **Component**: UI updates with confirmation

## Authentication Architecture

### JWT Token Flow
```
┌─────────────────────────────────────────────────────┐
│ Frontend (React)                                    │
│ ┌─────────────────────────────────────────────────┐ │
│ │ Login Form → authService.login()                │ │
│ │   ↓                                              │ │
│ │ POST /api/v1/auth/login (axios)                 │ │
│ └─────────────────────────────────────────────────┘ │
└────────────────┬──────────────────────────────────┘
                 │
        ┌────────▼────────┐
        │ JwtAuthenticationFilter
        │ Validates token in header
        └────────┬────────┘
                 │
        ┌────────▼────────────────┐
        │ AuthController           │
        │ POST /auth/login         │
        │   AuthService.login()    │
        └────────┬────────────────┘
                 │
        ┌────────▼──────────────────────┐
        │ JwtTokenProvider               │
        │ .generateToken()               │
        │ Creates JWT with user info     │
        └────────┬──────────────────────┘
                 │
        ┌────────▼──────────────────┐
        │ Response with JWT token    │
        │ Token stored in localStorage
        └────────────────────────────┘
```

## Key Design Patterns Used

1. **Layered Architecture**: Clear separation between layers
2. **DTO Pattern**: Data transfer objects for API contracts
3. **Service Pattern**: Business logic separated from controllers
4. **Repository Pattern**: Data access abstraction
5. **Exception Handling**: Centralized exception handling
6. **Context Pattern**: React Context for state management
7. **Protected Routes**: Frontend route guards based on roles

## Database Relationships

```
users (1) ──────── (1) doctors
                      (0 or 1)
                      
users (1) ──────── (1) patients
                      (0 or 1)

doctors (1) ──────── (N) appointments
           
patients (1) ──────── (N) appointments
```

## Security Layers

1. **Password Security**: BCrypt hashing
2. **Token Security**: JWT with HS512 algorithm
3. **Request Security**: CORS validation
4. **Route Security**: Protected routes with role checks
5. **Validation**: Input validation at DTO level
