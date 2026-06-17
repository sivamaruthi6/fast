# Project Files Index

## Project Overview

Complete Customer Management Application with Spring Boot backend and Alpine.js frontend.

---

## 📂 Directory Structure

```
Bsm/
├── CustomerService/                          # Spring Boot Backend
│   ├── pom.xml                               # Maven configuration
│   ├── postman_collection.json               # Postman API tests
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/mytech/customer/
│   │   │   │   ├── CustomerServiceApplication.java     # Main application class
│   │   │   │   ├── entity/
│   │   │   │   │   └── Customer.java                   # JPA entity
│   │   │   │   ├── dto/
│   │   │   │   │   └── CustomerDTO.java                # Data transfer object with validation
│   │   │   │   ├── repository/
│   │   │   │   │   └── CustomerRepository.java         # JPA repository
│   │   │   │   ├── service/
│   │   │   │   │   └── CustomerService.java            # Business logic
│   │   │   │   ├── controller/
│   │   │   │   │   └── CustomerController.java         # REST endpoints (Swagger documented)
│   │   │   │   └── exception/
│   │   │   │       ├── ResourceNotFoundException.java   # 404 exception
│   │   │   │       ├── DuplicateResourceException.java  # 409 exception
│   │   │   │       ├── ErrorResponse.java              # Error response DTO
│   │   │   │       └── GlobalExceptionHandler.java     # Central exception handling
│   │   │   ├── config/
│   │   │   │   ├── SwaggerConfig.java                  # OpenAPI/Swagger configuration
│   │   │   │   └── CorsConfig.java                     # CORS configuration for frontend
│   │   │   └── resources/
│   │   │       └── application.properties              # Spring Boot configuration
│   │   └── test/
│   │       └── java/com/mytech/customer/
│   │           ├── CustomerServiceTest.java           # Service layer tests (12 tests)
│   │           └── CustomerControllerTest.java        # Controller tests (14 tests)
│   └── target/                                # Compiled files (after mvn build)
│
├── CustomerPortal/                            # Alpine.js Frontend
│   ├── index.html                             # Main HTML template
│   ├── app.js                                 # Alpine.js application logic
│   ├── README.md                              # Frontend documentation
│   └── (No build step needed - uses CDN)
│
├── README.md                                  # Main documentation (complete guide)
├── QUICKSTART.md                              # Quick start guide (5-minute setup)
├── ARCHITECTURE.md                            # Architecture and design patterns
├── PROJECT_FILES.md                           # This file - index of all files
│
├── start-backend.bat                          # Windows: Start backend with Maven
├── start-backend.sh                           # Unix/Linux/macOS: Start backend
├── start-frontend.bat                         # Windows: Start frontend server
├── start-frontend.sh                          # Unix/Linux/macOS: Start frontend
│
└── .gitignore                                 # Git ignore rules
```

---

## 📝 File Descriptions

### Backend (Spring Boot)

#### Core Application
| File | Purpose | Key Content |
|------|---------|-------------|
| `CustomerServiceApplication.java` | Application entry point | @SpringBootApplication annotation |
| `pom.xml` | Maven project configuration | Dependencies, plugins, build configuration |
| `application.properties` | Spring Boot configuration | Port 1234, H2 database, logging, Swagger |

#### Domain Layer
| File | Purpose | Key Content |
|------|---------|-------------|
| `Customer.java` | JPA entity | @Entity, columns, relationships |
| `CustomerDTO.java` | Data transfer object | @Valid annotations, validation rules |

#### Data Access Layer
| File | Purpose | Key Content |
|------|---------|-------------|
| `CustomerRepository.java` | JPA repository | findById, findAll, findByEmail, findByMobile |

#### Business Logic Layer
| File | Purpose | Key Content |
|------|---------|-------------|
| `CustomerService.java` | Service layer | CRUD operations, duplicate detection, mapping |

#### Presentation Layer
| File | Purpose | Key Content |
|------|---------|-------------|
| `CustomerController.java` | REST controller | @RestController, endpoints with Swagger docs |

#### Exception Handling
| File | Purpose | Key Content |
|------|---------|-------------|
| `ResourceNotFoundException.java` | 404 exception | Custom exception for missing resources |
| `DuplicateResourceException.java` | 409 exception | Custom exception for duplicate constraints |
| `ErrorResponse.java` | Error DTO | Standard error response format |
| `GlobalExceptionHandler.java` | Exception handler | @RestControllerAdvice, error mapping |

#### Configuration
| File | Purpose | Key Content |
|------|---------|-------------|
| `SwaggerConfig.java` | OpenAPI/Swagger | @OpenAPIDefinition, API documentation |
| `CorsConfig.java` | CORS configuration | CORS mapping for frontend communication |

#### Testing
| File | Purpose | Key Content |
|------|---------|-------------|
| `CustomerServiceTest.java` | Service tests | 12 unit tests, mocked repository |
| `CustomerControllerTest.java` | Controller tests | 14 tests, MockMvc, validation tests |

#### API Testing
| File | Purpose | Key Content |
|------|---------|-------------|
| `postman_collection.json` | Postman collection | Pre-configured API requests for testing |

### Frontend (Alpine.js)

| File | Purpose | Key Content |
|------|---------|-------------|
| `index.html` | Main template | Header, table, modal, forms, Tailwind CSS |
| `app.js` | Application logic | Alpine.js app(), API calls, validation |
| `README.md` | Frontend docs | Setup, features, API integration |

### Documentation

| File | Purpose | Key Content |
|------|---------|-------------|
| `README.md` | Main documentation | Complete setup, API docs, features, troubleshooting |
| `QUICKSTART.md` | Quick start guide | 5-minute setup, common commands, examples |
| `ARCHITECTURE.md` | Design documentation | Patterns, layers, data flow, database schema |
| `PROJECT_FILES.md` | File index | This file - description of all files |

### Configuration & Scripts

| File | Purpose | Key Content |
|------|---------|-------------|
| `.gitignore` | Git ignore rules | Compiled files, IDE, OS, database files |
| `start-backend.bat` | Windows backend startup | Maven clean install and spring-boot:run |
| `start-backend.sh` | Unix backend startup | Maven clean install and spring-boot:run |
| `start-frontend.bat` | Windows frontend startup | Python HTTP server on port 3000 |
| `start-frontend.sh` | Unix frontend startup | Python HTTP server on port 3000 |

---

## 🔧 Technologies & Dependencies

### Backend
- **Java 17** - Programming language
- **Spring Boot 3.2.4** - Framework
- **Spring Data JPA** - ORM
- **H2 Database** - In-memory database
- **Lombok** - Boilerplate reduction
- **Springdoc OpenAPI 2.0.4** - Swagger/API docs
- **JUnit 5** - Testing framework
- **Mockito** - Mocking framework
- **JaCoCo** - Code coverage

### Frontend
- **Alpine.js 3.x** - Reactive JavaScript
- **Tailwind CSS** - Styling
- **Font Awesome 6.4** - Icons
- **Fetch API** - HTTP client

---

## 📊 Code Metrics

### Backend
- **Total Java Classes**: 13
  - Controllers: 1
  - Services: 1
  - Repositories: 1
  - Entities: 1
  - DTOs: 1
  - Exceptions: 3
  - Configurations: 2
  - Test Classes: 2
  - Application: 1

- **Test Coverage**: 80%+
  - Service Tests: 12 test cases
  - Controller Tests: 14 test cases
  - Validation Tests: 5 dedicated tests

- **Lines of Code**:
  - Production Code: ~1,200 LOC
  - Test Code: ~850 LOC

### Frontend
- **Files**: 2 (HTML, JavaScript)
- **Lines of Code**: ~600 LOC
- **No build step required** (CDN-based)

---

## 🚀 Quick Start Commands

### Backend
```bash
# Build
cd CustomerService
mvn clean install

# Run
mvn spring-boot:run

# Test
mvn clean test

# Coverage Report
mvn jacoco:report
```

### Frontend
```bash
# Python
cd CustomerPortal
python -m http.server 3000

# Or Node.js
npx http-server -p 3000
```

---

## 📋 API Endpoints

```
Base URL: http://localhost:1234/api/v1

POST   /customers           Create customer
GET    /customers           Get all customers
GET    /customers/{id}      Get customer by ID
PUT    /customers/{id}      Update customer
DELETE /customers/{id}      Delete customer
```

---

## ✅ Features Implemented

### Backend Features
- ✅ RESTful API with 5 endpoints
- ✅ CRUD operations
- ✅ Input validation (age, gender, mobile, email)
- ✅ Duplicate detection (email, mobile)
- ✅ Exception handling with custom messages
- ✅ 80%+ code coverage with unit tests
- ✅ Swagger/OpenAPI documentation
- ✅ H2 in-memory database
- ✅ CORS configuration
- ✅ Spring DevTools for hot reload

### Frontend Features
- ✅ Professional gradient UI
- ✅ Responsive design
- ✅ Alpine.js reactivity
- ✅ Client-side validation
- ✅ Modal-based CRUD forms
- ✅ Real-time error messages
- ✅ Loading states
- ✅ Success/error notifications
- ✅ Beautiful animations

### Data Validation
- ✅ Age: 18-58
- ✅ Gender: male, female, others
- ✅ Mobile: 10 digits
- ✅ Email: valid email pattern
- ✅ Names: 2-50 characters
- ✅ Unique email constraint
- ✅ Unique mobile constraint

---

## 📚 Documentation Overview

### For Quick Setup
→ Read: **QUICKSTART.md** (5 minutes)

### For Complete Guide
→ Read: **README.md** (20 minutes)

### For Architecture Understanding
→ Read: **ARCHITECTURE.md** (30 minutes)

### For Development
→ Check: Individual README files in each module

---

## 🔍 How to Navigate the Project

### If you want to...

**Start the application**
- → Run `./start-backend.bat` and `./start-frontend.bat` (Windows)
- → Run `./start-backend.sh` and `./start-frontend.sh` (Unix)

**Understand the architecture**
- → Read `ARCHITECTURE.md`

**Learn the API**
- → Visit `http://localhost:1234/swagger-ui.html` (when backend running)
- → Or check `README.md` API section

**Run tests**
- → `cd CustomerService && mvn clean test`

**Test API endpoints**
- → Import `postman_collection.json` into Postman

**Deploy to production**
- → See recommendations in `ARCHITECTURE.md` > Security section

**Add new fields**
- → Modify `Customer.java`, `CustomerDTO.java`
- → Update controller, service, tests
- → Update frontend form

**Change validation rules**
- → Modify annotations in `CustomerDTO.java`
- → Update frontend validation in `app.js`
- → Update tests with new scenarios

---

## 🎯 Project Statistics

| Metric | Count |
|--------|-------|
| Java Files | 13 |
| HTML/JS Files | 2 |
| Test Classes | 2 |
| Test Cases | 26 |
| API Endpoints | 5 |
| Validation Rules | 6 |
| Documentation Files | 4 |
| Configuration Files | 2 |
| Scripts | 4 |

---

## 📞 Support & Troubleshooting

### Common Issues

1. **Port 1234 in use**
   - Solution: Change port in `application.properties`

2. **CORS errors**
   - Solution: Backend CORS is configured in `CorsConfig.java`

3. **Database errors**
   - Solution: H2 auto-creates tables on startup

4. **Tests failing**
   - Solution: Run `mvn clean install` first

---

## 📖 File Dependencies

```
index.html
└── app.js
    └── API: localhost:1234

app.js
└── Tailwind CSS (CDN)
└── Alpine.js (CDN)
└── Font Awesome (CDN)

CustomerServiceApplication.java
├── CustomerController.java
│   └── CustomerService.java
│       ├── CustomerRepository.java
│       │   └── Customer.java
│       ├── CustomerDTO.java
│       └── Exception Handlers
├── CorsConfig.java
└── SwaggerConfig.java
```

---

## 🎓 Learning Resources

### Understanding the Code

1. **Start with**: `Customer.java` (Entity)
2. **Then read**: `CustomerDTO.java` (Validation)
3. **Then read**: `CustomerService.java` (Business logic)
4. **Then read**: `CustomerController.java` (API)
5. **Then read**: Test classes (Usage examples)
6. **Finally**: `app.js` (Frontend integration)

### Understanding Architecture

- Read: `ARCHITECTURE.md`
- Diagram: ASCII diagrams in ARCHITECTURE.md
- Patterns: Design patterns section

---

## 📝 Version History

| Version | Date | Changes |
|---------|------|---------|
| 1.0.0 | June 2026 | Initial release |

---

**Project Created**: June 2026  
**Copyright**: MyTech - All Rights Reserved

For more information, see the main [README.md](README.md).
