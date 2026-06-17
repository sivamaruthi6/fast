#!/bin/bash

# Customer Portal Frontend Startup Script for Unix/Linux/macOS

echo "====================================="
echo "Customer Portal Frontend"
echo "====================================="
echo ""

# Check if Python 3 is installed
if command -v python3 &> /dev/null; then
    PYTHON=python3
elif command -v python &> /dev/null; then
    PYTHON=python
else
    echo "ERROR: Python is not installed or not in PATH"
    echo "Please install Python 3 from https://www.python.org/"
    echo ""
    echo "Alternatively, you can use Node.js to run the frontend:"
    echo "  npx http-server CustomerPortal -p 3000"
    echo ""
    exit 1
fi

echo ""
echo "Starting Customer Portal..."
echo "Frontend URL: http://localhost:3000"
echo ""
echo "Press Ctrl+C to stop the server"
echo ""

# Navigate to frontend directory
cd CustomerPortal

# Start HTTP server on port 3000
$PYTHON -m http.server 3000

cd ..
