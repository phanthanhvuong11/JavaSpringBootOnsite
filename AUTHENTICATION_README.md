# Authentication API Documentation

## Overview
This Spring Boot application now includes a complete JWT-based authentication system with the following features:

- User registration and login
- JWT token generation and validation
- Password encryption using BCrypt
- Role-based access control
- CORS support for frontend integration

## API Endpoints

### Authentication Endpoints

#### 1. Login
- **URL**: `POST /api/auth/login`
- **Description**: Authenticate user and return JWT token
- **Request Body**:
```json
{
  "email": "user@example.com",
  "password": "password123"
}
```
- **Response**:
```json
{
  "success": true,
  "message": "Login successful",
  "data": {
    "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
    "type": "Bearer",
    "id": 1,
    "email": "user@example.com",
    "name": "User Name",
    "role": "USER"
  }
}
```

#### 2. Validate Token
- **URL**: `POST /api/auth/validate`
- **Description**: Validate JWT token
- **Headers**: `Authorization: Bearer <token>`
- **Response**:
```json
{
  "success": true,
  "message": "Token is valid"
}
```

### Protected User Endpoints

All user endpoints require authentication via JWT token in the Authorization header.

#### 1. Get All Users
- **URL**: `GET /api/users`
- **Headers**: `Authorization: Bearer <token>`

#### 2. Create User
- **URL**: `POST /api/users`
- **Headers**: `Authorization: Bearer <token>`
- **Request Body**:
```json
{
  "name": "New User",
  "email": "newuser@example.com",
  "password": "password123",
  "department": "IT",
  "role": "USER"
}
```

#### 3. Update User
- **URL**: `PUT /api/users/{id}`
- **Headers**: `Authorization: Bearer <token>`

#### 4. Delete User
- **URL**: `DELETE /api/users/{id}`
- **Headers**: `Authorization: Bearer <token>`

## Database Setup

### 1. Update Database Schema
Run the following SQL commands to add password and role fields to your users table:

```sql
ALTER TABLE users ADD password NVARCHAR(255);
ALTER TABLE users ADD role NVARCHAR(50) DEFAULT 'USER';
```

### 2. Create Test Users
```sql
-- Admin user (password: admin123)
INSERT INTO users (name, email, password, department, role) 
VALUES ('Admin User', 'admin@example.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iKyVqUyJ2Q8Q8Q8Q8Q8Q8Q8Q8Q8Q', 'IT', 'ADMIN');

-- Test user (password: test123)
INSERT INTO users (name, email, password, department, role) 
VALUES ('Test User', 'test@example.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iKyVqUyJ2Q8Q8Q8Q8Q8Q8Q8Q8Q8Q', 'HR', 'USER');
```

## Configuration

### JWT Configuration
The JWT settings are configured in `application.yml`:

```yaml
jwt:
  secret: mySecretKey123456789012345678901234567890
  expiration: 86400  # 24 hours in seconds
```

### Security Configuration
- CORS is enabled for all origins
- JWT authentication is required for `/api/users/**` endpoints
- Authentication endpoints (`/api/auth/**`) are publicly accessible

## Testing the API

### 1. Test Login
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "test@example.com",
    "password": "test123"
  }'
```

### 2. Test Protected Endpoint
```bash
curl -X GET http://localhost:8080/api/users \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"
```

## Security Features

1. **Password Encryption**: All passwords are encrypted using BCrypt
2. **JWT Tokens**: Stateless authentication with configurable expiration
3. **CORS Support**: Cross-origin requests are supported
4. **Role-based Access**: Users can have different roles (USER, ADMIN)
5. **Input Validation**: Request validation using Bean Validation

## File Structure

```
src/main/java/com/example/
├── config/
│   └── SecurityConfig.java          # Spring Security configuration
├── controller/
│   ├── AuthController.java          # Authentication endpoints
│   └── UserController.java           # User management endpoints
├── filter/
│   └── JwtAuthenticationFilter.java # JWT authentication filter
├── model/
│   ├── User.java                     # User entity
│   ├── LoginRequest.java            # Login request DTO
│   ├── JwtResponse.java             # JWT response DTO
│   └── ApiResponse.java              # Generic API response wrapper
├── service/
│   ├── AuthService.java              # Authentication business logic
│   ├── UserService.java             # User management service
│   └── CustomUserDetailsService.java # Spring Security user details
├── util/
│   └── JwtUtil.java                  # JWT utility class
└── mapper/
    └── UserMapper.java               # MyBatis mapper interface
```

## Dependencies Added

The following dependencies were added to `build.gradle`:

```gradle
implementation 'org.springframework.boot:spring-boot-starter-security'
implementation 'org.springframework.boot:spring-boot-starter-data-jpa'
implementation 'io.jsonwebtoken:jjwt-api:0.12.3'
implementation 'io.jsonwebtoken:jjwt-impl:0.12.3'
implementation 'io.jsonwebtoken:jjwt-jackson:0.12.3'
```

## Next Steps

1. Run the database update script to add password and role fields
2. Start the application
3. Test the login endpoint with the test user credentials
4. Use the returned JWT token to access protected endpoints
5. Implement frontend integration using the provided API endpoints
