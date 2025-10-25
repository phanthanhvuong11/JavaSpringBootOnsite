@echo off
echo ========================================
echo Java and Application Test
echo ========================================

echo.
echo Step 1: Testing Java...
java -version
if %errorlevel% neq 0 (
    echo ERROR: Java not found!
    echo Please install Java 17 first.
    echo See INSTALL_JAVA_GUIDE.md for instructions.
    pause
    exit /b 1
)

echo Java is working!
echo.

echo Step 2: Testing Gradle...
gradlew --version
if %errorlevel% neq 0 (
    echo ERROR: Gradle not working!
    echo Please check JAVA_HOME environment variable.
    pause
    exit /b 1
)

echo Gradle is working!
echo.

echo Step 3: Building application...
gradlew clean build
if %errorlevel% neq 0 (
    echo ERROR: Build failed!
    echo Please check the errors above.
    pause
    exit /b 1
)

echo Build successful!
echo.

echo Step 4: Running tests...
gradlew test
if %errorlevel% neq 0 (
    echo WARNING: Some tests failed!
    echo But application might still work.
    echo.
)

echo.
echo Step 5: Starting application...
echo Application will start on http://localhost:8080
echo Press Ctrl+C to stop the application
echo.
gradlew bootRun

pause
