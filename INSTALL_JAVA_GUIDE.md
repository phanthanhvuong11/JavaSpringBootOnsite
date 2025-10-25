# Hướng dẫn cài đặt Java 17 cho Windows

## Phương pháp 1: Tải trực tiếp từ Adoptium (Khuyến nghị)

### Bước 1: Tải Java 17
1. Truy cập: https://adoptium.net/
2. Chọn:
   - Version: 17 (LTS)
   - Operating System: Windows
   - Architecture: x64
   - Package Type: JDK
3. Tải file `.msi`

### Bước 2: Cài đặt
1. Chạy file `.msi` vừa tải
2. Chọn "Set JAVA_HOME variable" và "Add to PATH"
3. Cài đặt với default settings

### Bước 3: Kiểm tra
Mở Command Prompt hoặc PowerShell:
```cmd
java -version
javac -version
```

## Phương pháp 2: Sử dụng Chocolatey

### Bước 1: Cài đặt Chocolatey
Chạy PowerShell as Administrator:
```powershell
Set-ExecutionPolicy Bypass -Scope Process -Force; [System.Net.ServicePointManager]::SecurityProtocol = [System.Net.ServicePointManager]::SecurityProtocol -bor 3072; iex ((New-Object System.Net.WebClient).DownloadString('https://community.chocolatey.org/install.ps1'))
```

### Bước 2: Cài đặt Java
```powershell
choco install openjdk17 -y
```

### Bước 3: Kiểm tra
```powershell
java -version
```

## Phương pháp 3: Sử dụng SDKMAN (Advanced)

### Bước 1: Cài đặt SDKMAN
```powershell
# Tải và chạy SDKMAN installer
Invoke-WebRequest -Uri "https://get.sdkman.io" -OutFile "sdkman-install.ps1"
.\sdkman-install.ps1
```

### Bước 2: Cài đặt Java
```bash
sdk install java 17.0.9-tem
sdk use java 17.0.9-tem
```

## Sau khi cài đặt Java

### Kiểm tra cài đặt
```cmd
java -version
javac -version
echo %JAVA_HOME%
```

### Chạy ứng dụng Spring Boot
```cmd
# Build application
gradlew build

# Run tests
gradlew test

# Start application
gradlew bootRun
```

## Troubleshooting

### Lỗi: 'java' is not recognized
**Nguyên nhân:** Java chưa được thêm vào PATH
**Giải pháp:**
1. Tìm đường dẫn Java (thường là `C:\Program Files\Eclipse Adoptium\jdk-17.x.x.x-hotspot\bin`)
2. Thêm vào System PATH:
   - Mở System Properties → Environment Variables
   - Thêm vào PATH: `C:\Program Files\Eclipse Adoptium\jdk-17.x.x.x-hotspot\bin`

### Lỗi: JAVA_HOME is not set
**Giải pháp:**
```cmd
set JAVA_HOME=C:\Program Files\Eclipse Adoptium\jdk-17.x.x.x-hotspot
set PATH=%JAVA_HOME%\bin;%PATH%
```

### Lỗi: Port 8080 already in use
**Giải pháp:**
```yaml
# Thay đổi port trong application.yml
server:
  port: 8081
```

## Quick Test Script

Tạo file `test_java.bat`:
```batch
@echo off
echo Testing Java installation...
java -version
if %errorlevel% neq 0 (
    echo Java not found! Please install Java 17 first.
    pause
    exit /b 1
)

echo Java is working!
echo.
echo Testing Gradle...
gradlew --version
if %errorlevel% neq 0 (
    echo Gradle not working! Please check JAVA_HOME.
    pause
    exit /b 1
)

echo Gradle is working!
echo.
echo Building application...
gradlew build
if %errorlevel% neq 0 (
    echo Build failed!
    pause
    exit /b 1
)

echo Build successful!
echo.
echo Starting application...
gradlew bootRun
```

## Alternative: Sử dụng Docker

Nếu không muốn cài Java trên máy:
```dockerfile
FROM openjdk:17-jdk-slim
WORKDIR /app
COPY . .
RUN ./gradlew build
EXPOSE 8080
CMD ["java", "-jar", "build/libs/full-spring-project-1.0.0.jar"]
```

```bash
docker build -t spring-app .
docker run -p 8080:8080 spring-app
```
