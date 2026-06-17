#!/bin/bash

# Customer Management Application Startup Script for Unix/Linux/macOS

echo "====================================="
echo "Customer Management Application"
echo "====================================="
echo ""

# Check if Java is installed
if ! command -v java &> /dev/null; then
    echo "ERROR: Java is not installed or not in PATH"
    echo "Please install Java 17 or higher"
    exit 1
fi

# Check if Maven is installed
if ! command -v mvn &> /dev/null; then
    echo "ERROR: Maven is not installed or not in PATH"
    echo "Please install Maven 3.8 or higher"
    exit 1
fi

echo ""
echo "Starting Customer Service (Backend)..."
echo "Port: 1234"
echo "Swagger: http://localhost:1234/swagger-ui.html"
echo ""

# Navigate to backend directory
cd CustomerService

echo "Building backend with Maven..."
mvn clean install -q

if [ $? -ne 0 ]; then
    echo "ERROR: Failed to build backend"
    exit 1
fi

echo "Starting backend server..."
mvn spring-boot:run

cd ..
