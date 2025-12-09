# Fitness Tracker Backend API

Spring Boot backend server for Fitness Tracker Android application.

## 🚀 Tech Stack
- **Spring Boot 3.2.0** - Java framework
- **Kotlin 1.9.21** - Programming language
- **Spring Security + JWT** - Authentication
- **Spring Data JPA** - Database operations
- **H2 Database** - In-memory database
- **Gradle** - Build tool

## 📋 Prerequisites
- Java 17 or higher (Android Studio JDK works)
- No database installation needed (uses H2 in-memory)

## 🏃 Running the Server

```bash
# Windows
cd FitnessTrackerBackend
.\gradlew.bat bootRun

# The server will start on http://localhost:8080
```

## 📡 API Endpoints

### Health Check
```
GET /api/health
```

### Authentication
```
POST /api/auth/register
Body: {
  "email": "user@example.com",
  "password": "password123",
  "firstName": "John",
  "lastName": "Doe"
}

POST /api/auth/login
Body: {
  "email": "user@example.com",
  "password": "password123"
}
```

### Workouts
```
GET /api/workouts?userId={userId}
POST /api/workouts?userId={userId}
Body: {
  "name": "Morning Workout",
  "description": "Full body workout",
  "exercises": "[]",
  "isTemplate": false
}

GET /api/workouts/{id}
DELETE /api/workouts/{id}
```

## 🧪 Testing with curl

### Register a new user:
```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d "{\"email\":\"test@example.com\",\"password\":\"test123\",\"firstName\":\"Test\",\"lastName\":\"User\"}"
```

### Login:
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d "{\"email\":\"test@example.com\",\"password\":\"test123\"}"
```

### Create workout:
```bash
curl -X POST "http://localhost:8080/api/workouts?userId=USER_ID" \
  -H "Content-Type: application/json" \
  -d "{\"name\":\"Test Workout\",\"description\":\"Test\",\"exercises\":\"[]\"}"
```

## 🗄️ Database
- H2 in-memory database (data clears on restart)
- H2 Console available at: http://localhost:8080/h2-console
  - JDBC URL: `jdbc:h2:mem:testdb`
  - Username: `sa`
  - Password: (empty)

## 📁 Project Structure
```
src/main/kotlin/lt/viko/eif/fitnesstracker/
├── FitnessTrackerApplication.kt
├── config/
│   └── SecurityConfig.kt
├── controller/
│   ├── AuthController.kt
│   ├── HealthController.kt
│   └── WorkoutController.kt
├── dto/
│   ├── AuthDto.kt
│   └── WorkoutDto.kt
├── entity/
│   ├── User.kt
│   └── Workout.kt
├── repository/
│   ├── UserRepository.kt
│   └── WorkoutRepository.kt
└── security/
    └── JwtTokenProvider.kt
```

## ✅ Features
- ✅ JWT Authentication
- ✅ User Registration & Login
- ✅ Workout CRUD operations
- ✅ Password encryption (BCrypt)
- ✅ In-memory H2 database
- ✅ CORS enabled
- ✅ RESTful API design

## 🔧 Configuration
Edit `src/main/resources/application.yml` to change:
- Server port (default: 8080)
- JWT secret and expiration
- Database settings
- Logging levels
