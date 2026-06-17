@echo off
REM Customer Management Application Startup Script for Windows

echo =====================================
echo Customer Management Application
echo =====================================
echo.

REM Check if Java is installed
java -version >nul 2>&1
if errorlevel 1 (
    echo ERROR: Java is not installed or not in PATH
    echo Please install Java 17 or higher
    pause
    exit /b 1
)

REM Check if Maven is installed
mvn -version >nul 2>&1
if errorlevel 1 (
    echo ERROR: Maven is not installed or not in PATH
    echo Please install Maven 3.8 or higher
    pause
    exit /b 1
)

echo.
echo Starting Customer Service (Backend)...
echo Port: 1234
echo Swagger: http://localhost:1234/swagger-ui.html
echo.

REM Build and run backend
cd CustomerService

echo Building backend with Maven...
call mvn clean install -q

if errorlevel 1 (
    echo ERROR: Failed to build backend
    pause
    exit /b 1
)

echo Starting backend server...
call mvn spring-boot:run

cd ..

pause
