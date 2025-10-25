@echo off
echo Testing Spring Boot Application...
echo =================================

echo 1. Checking Java version...
java -version
echo.

echo 2. Checking Gradle version...
gradle --version
echo.

echo 3. Building application...
gradle build --no-daemon
echo.

echo 4. Running application...
echo Starting Spring Boot application...
echo Press Ctrl+C to stop the application
echo.

gradle bootRun --no-daemon
