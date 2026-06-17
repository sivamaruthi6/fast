@echo off
REM Customer Portal Frontend Startup Script for Windows

echo =====================================
echo Customer Portal Frontend
echo =====================================
echo.

REM Check if Python is installed
python --version >nul 2>&1
if errorlevel 1 (
    echo Python not found, trying Python 3...
    py --version >nul 2>&1
    if errorlevel 1 (
        echo.
        echo ERROR: Python is not installed or not in PATH
        echo Please install Python 3 from https://www.python.org/
        echo.
        echo Alternatively, you can use Node.js to run the frontend:
        echo   npx http-server CustomerPortal -p 3000
        echo.
        pause
        exit /b 1
    )
    set PYTHON=py
) else (
    set PYTHON=python
)

echo.
echo Starting Customer Portal...
echo Frontend URL: http://localhost:3000
echo.
echo Press Ctrl+C to stop the server
echo.

REM Navigate to frontend directory
cd CustomerPortal

REM Start HTTP server on port 3000
%PYTHON% -m http.server 3000

cd ..

pause
