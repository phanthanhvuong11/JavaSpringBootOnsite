# Quick Start Guide - Spring Boot Application

## 🚀 Cách chạy nhanh nhất

### Bước 1: Cài đặt Java 17
```bash
# Chạy script tự động cài đặt (cần quyền admin)
powershell -ExecutionPolicy Bypass -File auto_install_java.ps1

# Hoặc cài đặt thủ công:
# 1. Tải từ: https://adoptium.net/
# 2. Cài đặt Java 17 LTS
# 3. Thêm vào PATH
```

### Bước 2: Chạy ứng dụng
```bash
# Test Java và build
test_java.bat

# Hoặc chạy từng bước:
gradlew build
gradlew test
gradlew bootRun
```

## 📋 Các file quan trọng

### Scripts tự động:
- `test_java.bat` - Test Java và chạy ứng dụng
- `auto_install_java.ps1` - Tự động cài đặt Java
- `setup_and_run.bat` - Setup và chạy toàn bộ

### Hướng dẫn chi tiết:
- `INSTALL_JAVA_GUIDE.md` - Hướng dẫn cài đặt Java
- `RUN_APPLICATION.md` - Hướng dẫn chạy ứng dụng
- `AUTHENTICATION_README.md` - Hướng dẫn API authentication

## 🔧 Troubleshooting

### Lỗi: Java not found
```bash
# Kiểm tra Java
java -version

# Nếu không có, cài đặt Java 17
# Xem INSTALL_JAVA_GUIDE.md
```

### Lỗi: JAVA_HOME not set
```bash
# Windows
set JAVA_HOME=C:\Program Files\Eclipse Adoptium\jdk-17.x.x.x-hotspot
set PATH=%JAVA_HOME%\bin;%PATH%

# PowerShell
$env:JAVA_HOME = "C:\Program Files\Eclipse Adoptium\jdk-17.x.x.x-hotspot"
$env:PATH = "$env:JAVA_HOME\bin;$env:PATH"
```

### Lỗi: Port 8080 already in use
```yaml
# Thay đổi port trong application.yml
server:
  port: 8081
```

## 🌐 Test API

### 1. Login
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email": "test@example.com", "password": "test123"}'
```

### 2. Get Users (cần token)
```bash
curl -X GET http://localhost:8080/api/users \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"
```

## 📊 Database

### SQL Server (Production)
```sql
-- Chạy script database_update.sql
sqlcmd -S localhost -d demo -i database_update.sql
```

### H2 (Testing)
- Tự động tạo khi chạy tests
- Không cần cài đặt thêm

## 🎯 Features

### ✅ Đã hoàn thành:
- JWT Authentication
- MyBatis Dynamic SQL
- Spring Security Configuration
- User Management API
- Database Integration
- Unit Tests

### 🔗 API Endpoints:
- `POST /api/auth/login` - User login
- `POST /api/auth/validate` - Token validation
- `GET /api/users` - Get all users (protected)
- `POST /api/users` - Create user (protected)
- `PUT /api/users/{id}` - Update user (protected)
- `DELETE /api/users/{id}` - Delete user (protected)

## 🚀 Next Steps

1. **Cài đặt Java 17** (nếu chưa có)
2. **Chạy `test_java.bat`** để test và start ứng dụng
3. **Test API** bằng curl hoặc Postman
4. **Kiểm tra logs** để debug nếu có lỗi

## 📞 Support

Nếu gặp vấn đề:
1. Kiểm tra Java version: `java -version`
2. Kiểm tra logs trong console
3. Xem các file README chi tiết
4. Kiểm tra database connection
