# Hướng dẫn cài đặt Java và chạy ứng dụng

## Bước 1: Cài đặt Java 17

### Cách 1: Tải từ Oracle
1. Truy cập: https://www.oracle.com/java/technologies/javase/jdk17-archive-downloads.html
2. Tải JDK 17 cho Windows
3. Cài đặt và ghi nhớ đường dẫn (thường là `C:\Program Files\Java\jdk-17`)

### Cách 2: Sử dụng Adoptium (Khuyến nghị)
1. Truy cập: https://adoptium.net/
2. Chọn Java 17 LTS
3. Tải và cài đặt

### Cách 3: Sử dụng Chocolatey (nếu đã cài)
```powershell
choco install openjdk17
```

## Bước 2: Cấu hình JAVA_HOME

### Windows (PowerShell)
```powershell
# Tìm đường dẫn Java
Get-ChildItem "C:\Program Files\Java" -Directory

# Set JAVA_HOME (thay đổi đường dẫn phù hợp)
$env:JAVA_HOME = "C:\Program Files\Java\jdk-17"
$env:PATH = "$env:JAVA_HOME\bin;$env:PATH"

# Kiểm tra
java -version
```

### Windows (Command Prompt)
```cmd
set JAVA_HOME=C:\Program Files\Java\jdk-17
set PATH=%JAVA_HOME%\bin;%PATH%
java -version
```

### Windows (Permanent - System Environment)
1. Mở "System Properties" → "Environment Variables"
2. Thêm JAVA_HOME = `C:\Program Files\Java\jdk-17`
3. Thêm vào PATH = `%JAVA_HOME%\bin`

## Bước 3: Kiểm tra cài đặt

```powershell
java -version
javac -version
echo $env:JAVA_HOME
```

## Bước 4: Chạy ứng dụng

### Sử dụng Gradle Wrapper
```powershell
# Build application
.\gradlew build

# Run tests
.\gradlew test

# Start application
.\gradlew bootRun
```

### Sử dụng JAR file
```powershell
# Build JAR
.\gradlew build

# Run JAR
java -jar build\libs\full-spring-project-1.0.0.jar
```

## Troubleshooting

### Lỗi: JAVA_HOME is not set
**Giải pháp:**
```powershell
# Kiểm tra Java đã cài chưa
Get-Command java -ErrorAction SilentlyContinue

# Nếu chưa có, cài đặt Java 17
# Sau đó set JAVA_HOME
$env:JAVA_HOME = "C:\Program Files\Java\jdk-17"
```

### Lỗi: Port 8080 already in use
**Giải pháp:**
```yaml
# Thay đổi port trong application.yml
server:
  port: 8081
```

### Lỗi: Database connection failed
**Giải pháp:**
1. Kiểm tra SQL Server đang chạy
2. Hoặc sử dụng H2 database cho testing:
```yaml
spring:
  datasource:
    url: jdbc:h2:mem:testdb
    username: sa
    password: 
    driver-class-name: org.h2.Driver
```

## Quick Start Script

Tạo file `start.bat`:
```batch
@echo off
echo Setting JAVA_HOME...
set JAVA_HOME=C:\Program Files\Java\jdk-17
set PATH=%JAVA_HOME%\bin;%PATH%

echo Checking Java...
java -version

echo Building application...
gradlew build

echo Starting application...
gradlew bootRun
```

## Alternative: Sử dụng Docker

Nếu không muốn cài Java:
```dockerfile
FROM openjdk:17-jdk-slim
COPY . /app
WORKDIR /app
RUN ./gradlew build
EXPOSE 8080
CMD ["java", "-jar", "build/libs/full-spring-project-1.0.0.jar"]
```

```bash
docker build -t spring-app .
docker run -p 8080:8080 spring-app
```
