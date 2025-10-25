@echo off
echo ========================================
echo Spring Boot Application Setup and Run
echo ========================================

echo.
echo Step 1: Checking Java installation...
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo Java not found! Please install Java 17 first.
    echo.
    echo Download from: https://adoptium.net/
    echo Or use Chocolatey: choco install openjdk17
    echo.
    pause
    exit /b 1
)

echo Java found!
java -version

echo.
echo Step 2: Setting up environment...
set JAVA_HOME=C:\Program Files\Java\jdk-17
if not exist "%JAVA_HOME%" (
    set JAVA_HOME=C:\Program Files\Eclipse Adoptium\jdk-17.0.9.9-hotspot
)
if not exist "%JAVA_HOME%" (
    echo JAVA_HOME not found. Please set JAVA_HOME manually.
    echo Example: set JAVA_HOME=C:\Program Files\Java\jdk-17
    pause
    exit /b 1
)

set PATH=%JAVA_HOME%\bin;%PATH%
echo JAVA_HOME set to: %JAVA_HOME%

echo.
echo Step 3: Building application...
call gradlew clean build
if %errorlevel% neq 0 (
    echo Build failed! Please check the errors above.
    pause
    exit /b 1
)

echo.
echo Step 4: Running tests...
call gradlew test
if %errorlevel% neq 0 (
    echo Tests failed! Please check the errors above.
    pause
    exit /b 1
)

echo.
echo Step 5: Starting application...
echo Application will start on http://localhost:8080
echo Press Ctrl+C to stop the application
echo.
call gradlew bootRun

pause
