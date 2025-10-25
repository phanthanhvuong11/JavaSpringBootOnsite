# Hướng dẫn chạy ứng dụng Spring Boot

## Yêu cầu hệ thống

### 1. Java
- Java 17 hoặc cao hơn
- Kiểm tra: `java -version`

### 2. Database
- SQL Server (production)
- H2 (testing)

## Các bước chạy ứng dụng

### 1. Cài đặt Java (nếu chưa có)
```bash
# Kiểm tra Java
java -version

# Nếu chưa có Java, tải về từ:
# https://adoptium.net/
```

### 2. Cài đặt Database

#### SQL Server (Production)
```sql
-- Chạy script database_update.sql
sqlcmd -S localhost -d demo -i database_update.sql
```

#### H2 (Testing)
- Tự động tạo khi chạy tests
- Không cần cài đặt thêm

### 3. Cấu hình Application

#### application.yml
```yaml
spring:
  datasource:
    url: jdbc:sqlserver://localhost:1433;databaseName=demo
    username: sa
    password: yourStrong(!)Password
    driver-class-name: com.microsoft.sqlserver.jdbc.SQLServerDriver

jwt:
  secret: mySecretKey123456789012345678901234567890
  expiration: 86400
```

### 4. Chạy ứng dụng

#### Cách 1: Sử dụng Gradle
```bash
# Build application
./gradlew build

# Chạy application
./gradlew bootRun
```

#### Cách 2: Sử dụng JAR file
```bash
# Build JAR
./gradlew build

# Chạy JAR
java -jar build/libs/full-spring-project-1.0.0.jar
```

#### Cách 3: Sử dụng IDE
- Mở project trong IDE (IntelliJ IDEA, Eclipse, VS Code)
- Run `Application.java`

### 5. Kiểm tra ứng dụng

#### Health Check
```bash
curl http://localhost:8080/actuator/health
```

#### Test Authentication
```bash
# Login
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email": "test@example.com", "password": "test123"}'

# Response sẽ chứa JWT token
```

#### Test Protected Endpoint
```bash
# Sử dụng token từ login response
curl -X GET http://localhost:8080/api/users \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"
```

## Troubleshooting

### 1. Lỗi Java
```
ERROR: JAVA_HOME is not set
```
**Giải pháp:**
```bash
# Windows
set JAVA_HOME=C:\Program Files\Java\jdk-17
set PATH=%JAVA_HOME%\bin;%PATH%

# Linux/Mac
export JAVA_HOME=/usr/lib/jvm/java-17-openjdk
export PATH=$JAVA_HOME/bin:$PATH
```

### 2. Lỗi Database Connection
```
Connection refused
```
**Giải pháp:**
- Kiểm tra SQL Server đang chạy
- Kiểm tra connection string trong application.yml
- Kiểm tra username/password

### 3. Lỗi Port đã được sử dụng
```
Port 8080 was already in use
```
**Giải pháp:**
```bash
# Thay đổi port trong application.yml
server:
  port: 8081
```

### 4. Lỗi JWT
```
JWT token is invalid
```
**Giải pháp:**
- Kiểm tra JWT secret trong application.yml
- Kiểm tra token format (Bearer prefix)
- Kiểm tra token expiration

## API Endpoints

### Authentication
- `POST /api/auth/login` - Login user
- `POST /api/auth/validate` - Validate token

### Users (Protected)
- `GET /api/users` - Get all users
- `POST /api/users` - Create user
- `PUT /api/users/{id}` - Update user
- `DELETE /api/users/{id}` - Delete user

## Test Data

### Default Users
```sql
-- Admin user
Email: admin@example.com
Password: admin123
Role: ADMIN

-- Test user
Email: test@example.com
Password: test123
Role: USER
```

## Monitoring

### Application Logs
```bash
# Xem logs
tail -f logs/application.log
```

### Database Logs
```bash
# SQL Server logs
# Kiểm tra SQL Server Management Studio
```

## Production Deployment

### 1. Environment Variables
```bash
export SPRING_PROFILES_ACTIVE=prod
export DATABASE_URL=jdbc:sqlserver://prod-server:1433;databaseName=prod
export JWT_SECRET=your-production-secret-key
```

### 2. Security
- Thay đổi JWT secret
- Sử dụng HTTPS
- Cấu hình CORS properly
- Enable security headers

### 3. Performance
- Cấu hình connection pool
- Enable caching
- Monitor memory usage
- Set up logging

## Support

Nếu gặp vấn đề, kiểm tra:
1. Java version
2. Database connection
3. Application logs
4. Network connectivity
5. Firewall settings
