# Quick Start Guide

## 🚀 Start Backend (CustomerService)

### Using Maven
```bash
cd CustomerService
mvn clean install
mvn spring-boot:run
```

The backend will start on **http://localhost:1234**

### Access Swagger API Documentation
```
http://localhost:1234/swagger-ui.html
```

### Run Tests
```bash
mvn clean test
```

### Generate Code Coverage Report
```bash
mvn jacoco:report
# Open: target/site/jacoco/index.html
```

---

## 🎨 Start Frontend (CustomerPortal)

### Option 1: Using Python
```bash
cd CustomerPortal
python -m http.server 3000
```

### Option 2: Using Node.js
```bash
cd CustomerPortal
npx http-server -p 3000
```

### Option 3: Using PHP
```bash
cd CustomerPortal
php -S localhost:3000
```

The frontend will be available at **http://localhost:3000**

---

## ✅ Testing the Application

### 1. Start Backend
```bash
cd CustomerService
mvn spring-boot:run
```

### 2. Start Frontend (in another terminal)
```bash
cd CustomerPortal
python -m http.server 3000
```

### 3. Open Browser
```
http://localhost:3000
```

### 4. Create a Sample Customer
- Click "Add Customer" button
- Fill the form:
  - First Name: John
  - Last Name: Doe
  - Age: 30
  - Gender: Male
  - Mobile: 9876543210
  - Email: john@example.com
- Click Save

---

## 📊 API Examples

### Create Customer
```bash
curl -X POST http://localhost:1234/api/v1/customers \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "Jane",
    "lastName": "Smith",
    "age": 28,
    "gender": "female",
    "mobileNumber": "9876543211",
    "email": "jane@example.com"
  }'
```

### Get All Customers
```bash
curl http://localhost:1234/api/v1/customers
```

### Get Customer by ID
```bash
curl http://localhost:1234/api/v1/customers/1
```

### Update Customer
```bash
curl -X PUT http://localhost:1234/api/v1/customers/1 \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "Janet",
    "lastName": "Smith",
    "age": 29,
    "gender": "female",
    "mobileNumber": "9876543211",
    "email": "janet@example.com"
  }'
```

### Delete Customer
```bash
curl -X DELETE http://localhost:1234/api/v1/customers/1
```

---

## 🗂️ Project Structure

```
Bsm/
├── CustomerService/          # Spring Boot Backend
│   ├── pom.xml
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/mytech/customer/
│   │   │   │   ├── entity/
│   │   │   │   ├── dto/
│   │   │   │   ├── repository/
│   │   │   │   ├── service/
│   │   │   │   ├── controller/
│   │   │   │   ├── exception/
│   │   │   │   └── config/
│   │   │   └── resources/
│   │   │       └── application.properties
│   │   └── test/
│   │       └── java/com/mytech/customer/
│   │           ├── CustomerServiceTest.java
│   │           └── CustomerControllerTest.java
│   └── target/
│
├── CustomerPortal/           # Alpine.js Frontend
│   ├── index.html
│   ├── app.js
│   └── README.md
│
├── README.md
├── QUICKSTART.md
└── .gitignore
```

---

## 🔧 Technologies

| Component | Technology |
|-----------|-----------|
| Backend | Spring Boot 3.2.4, Java 17, JPA, H2 |
| Frontend | Alpine.js 3.x, Tailwind CSS |
| Testing | JUnit 5, Mockito, JaCoCo (80%+ coverage) |
| API Docs | Swagger 3.0 |

---

## ⚠️ Troubleshooting

### Port 1234 Already in Use
```bash
# Find process using port
netstat -ano | findstr :1234

# Kill process (Windows)
taskkill /PID <PID> /F
```

### Backend Connection Error
- Verify backend is running: `http://localhost:1234/api/v1/customers`
- Check browser console (F12) for CORS errors
- Ensure both services are on correct ports

### Tests Failing
```bash
# Clean and rebuild
mvn clean install -DskipTests

# Run tests with verbose output
mvn test -X
```

---

## 📝 Validation Rules

| Field | Rules |
|-------|-------|
| First Name | 2-50 characters |
| Last Name | 2-50 characters |
| Age | 18-58 years |
| Gender | male, female, others |
| Mobile | Exactly 10 digits |
| Email | Valid email format |

---

## 📖 Documentation

- **Backend API Docs:** http://localhost:1234/swagger-ui.html
- **H2 Console:** http://localhost:1234/h2-console
- **Full README:** See `README.md` in project root

---

## 🎯 Key Features

✅ Full CRUD Operations
✅ Form Validation (Client & Server)
✅ Error Handling with Custom Messages
✅ Duplicate Detection (Email, Mobile)
✅ Responsive UI with Tailwind CSS
✅ Professional Gradient Theme
✅ 80%+ Code Coverage
✅ Swagger API Documentation
✅ H2 In-Memory Database

---

**Ready to start? Run both services and navigate to http://localhost:3000** 🎉
