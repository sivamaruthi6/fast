# Customer Management Application

A full-stack customer management application built with Spring Boot backend and Alpine.js + Tailwind CSS frontend.

## Project Structure

```
├── CustomerService/          # Spring Boot Backend (Port: 1234)
│   ├── src/
│   │   ├── main/java/
│   │   │   └── com/mytech/customer/
│   │   │       ├── entity/           # JPA Entities
│   │   │       ├── dto/              # Data Transfer Objects
│   │   │       ├── repository/       # JPA Repositories
│   │   │       ├── service/          # Business Logic
│   │   │       ├── controller/       # REST Endpoints
│   │   │       ├── exception/        # Exception Handling
│   │   │       ├── config/           # Configuration (Swagger)
│   │   │       └── CustomerServiceApplication.java
│   │   ├── resources/
│   │   │   └── application.properties
│   │   └── test/java/
│   │       └── com/mytech/customer/  # Unit Tests (80%+ Coverage)
│   └── pom.xml
│
└── CustomerPortal/           # Alpine.js + Tailwind Frontend
    ├── index.html            # HTML Template
    ├── app.js                # Alpine.js Application Logic
    └── README.md             # Frontend Setup Instructions
```

## Technologies

### Backend (CustomerService)
- **Java 17**
- **Spring Boot 3.2.4**
- **Spring Data JPA**
- **H2 Database**
- **Lombok**
- **Spring DevTools**
- **Springdoc OpenAPI (Swagger 3.0)**
- **JUnit 5** with **Mockito**
- **JaCoCo** (Code Coverage - 80%+)

### Frontend (CustomerPortal)
- **Alpine.js 3.x** - Reactive JavaScript framework
- **Tailwind CSS** - Utility-first CSS framework
- **Font Awesome 6.4** - Icon library

## Features

### Customer Management
- ✅ Create new customers
- ✅ Read/View all customers
- ✅ Update existing customers
- ✅ Delete customers
- ✅ Real-time validation

### Data Validation
- ✅ Age: 18-58 years
- ✅ Gender: male, female, others
- ✅ Mobile: 10 digits only
- ✅ Email: Valid email pattern
- ✅ Names: 2-50 characters

### Backend Features
- ✅ RESTful API with base URI `/api/v1`
- ✅ Comprehensive exception handling
- ✅ Input validation with custom messages
- ✅ Duplicate detection (email, mobile)
- ✅ Swagger/OpenAPI documentation
- ✅ Unit tests with 80%+ code coverage
- ✅ H2 in-memory database

### Frontend Features
- ✅ Professional gradient theme
- ✅ Responsive design
- ✅ Real-time form validation
- ✅ Modal-based CRUD operations
- ✅ Loading states and error handling
- ✅ Success/error messages
- ✅ Beautiful UI with Tailwind CSS

## Setup Instructions

### Backend (CustomerService) Setup

#### Prerequisites
- **Java 17** or higher
- **Maven 3.8+**

#### Steps

1. **Navigate to backend directory:**
   ```bash
   cd CustomerService
   ```

2. **Build the project:**
   ```bash
   mvn clean install
   ```

3. **Run tests with coverage:**
   ```bash
   mvn clean test
   ```

4. **Generate coverage report:**
   ```bash
   mvn jacoco:report
   ```
   Report location: `target/site/jacoco/index.html`

5. **Run the application:**
   ```bash
   mvn spring-boot:run
   ```

   Or:
   ```bash
   java -jar target/customer-service-1.0.0.jar
   ```

6. **Access the application:**
   - **API Base URL:** `http://localhost:1234/api/v1`
   - **Swagger UI:** `http://localhost:1234/swagger-ui.html`
   - **H2 Console:** `http://localhost:1234/h2-console`
     - JDBC URL: `jdbc:h2:mem:testdb`
     - Username: `sa`
     - Password: (leave empty)

### Frontend (CustomerPortal) Setup

#### Prerequisites
- Any modern web browser
- No build tools required (uses CDN links)

#### Steps

1. **Navigate to frontend directory:**
   ```bash
   cd CustomerPortal
   ```

2. **Start a local web server:**

   **Option 1: Using Python**
   ```bash
   # Python 3
   python -m http.server 3000
   
   # Python 2
   python -m SimpleHTTPServer 3000
   ```

   **Option 2: Using Node.js (with http-server)**
   ```bash
   npx http-server -p 3000
   ```

   **Option 3: Using PHP**
   ```bash
   php -S localhost:3000
   ```

3. **Open in browser:**
   ```
   http://localhost:3000
   ```

4. **Start using the application:**
   - The portal will automatically fetch customers from the backend
   - Click "Add Customer" to create a new customer
   - Edit or delete customers from the table

## API Endpoints

### Base URL
```
http://localhost:1234/api/v1
```

### Endpoints

#### 1. Create Customer
```http
POST /customers
Content-Type: application/json

{
  "firstName": "John",
  "lastName": "Doe",
  "age": 30,
  "gender": "male",
  "mobileNumber": "9876543210",
  "email": "john@example.com"
}
```
**Response:** `201 Created`

#### 2. Get All Customers
```http
GET /customers
```
**Response:** `200 OK`

#### 3. Get Customer by ID
```http
GET /customers/{id}
```
**Response:** `200 OK`

#### 4. Update Customer
```http
PUT /customers/{id}
Content-Type: application/json

{
  "firstName": "John",
  "lastName": "Doe",
  "age": 31,
  "gender": "male",
  "mobileNumber": "9876543210",
  "email": "john@example.com"
}
```
**Response:** `200 OK`

#### 5. Delete Customer
```http
DELETE /customers/{id}
```
**Response:** `204 No Content`

## Validation Rules

### Field Validations

| Field | Rules | Example |
|-------|-------|---------|
| firstName | Required, 2-50 characters | "John" |
| lastName | Required, 2-50 characters | "Doe" |
| age | Required, 18-58 | 30 |
| gender | Required, male/female/others | "male" |
| mobileNumber | Required, exactly 10 digits | "9876543210" |
| email | Required, valid email format | "john@example.com" |

### Unique Constraints
- **Email:** Must be unique across all customers
- **Mobile Number:** Must be unique across all customers

## Error Responses

### Example: Duplicate Email
```json
{
  "message": "Customer already exists with email : 'john@example.com'",
  "status": 409,
  "timestamp": 1718612345000,
  "path": "/api/v1/customers",
  "error": "Conflict"
}
```

### Example: Validation Error
```json
{
  "message": "Validation failed",
  "status": 400,
  "timestamp": 1718612345000,
  "path": "/api/v1/customers",
  "errors": {
    "age": "Age must be at least 18",
    "mobileNumber": "Mobile number must be exactly 10 digits"
  }
}
```

### Example: Customer Not Found
```json
{
  "message": "Customer not found with id : '999'",
  "status": 404,
  "timestamp": 1718612345000,
  "path": "/api/v1/customers/999",
  "error": "Not Found"
}
```

## Testing

### Run All Tests
```bash
cd CustomerService
mvn clean test
```

### Run Specific Test Class
```bash
mvn test -Dtest=CustomerServiceTest
mvn test -Dtest=CustomerControllerTest
```

### Test Coverage
The project includes comprehensive unit tests:
- **CustomerServiceTest:** 12 test cases covering all service methods
- **CustomerControllerTest:** 14 test cases covering all endpoints and validations

### Coverage Report
```bash
mvn jacoco:report
# Report is generated at: target/site/jacoco/index.html
```

## Database

The application uses **H2 Database** (in-memory) for easy development and testing.

### H2 Console Access
- URL: `http://localhost:1234/h2-console`
- JDBC URL: `jdbc:h2:mem:testdb`
- Username: `sa`
- Password: (leave empty)

### Tables Created
```sql
CREATE TABLE customers (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    first_name VARCHAR(255) NOT NULL,
    last_name VARCHAR(255) NOT NULL,
    age INT NOT NULL,
    gender VARCHAR(255) NOT NULL,
    mobile_number VARCHAR(10) NOT NULL UNIQUE,
    email VARCHAR(255) NOT NULL UNIQUE
);
```

## Development

### Backend Development
- **Hot Reload:** Spring DevTools is enabled. Changes to classes will trigger auto-restart
- **Database:** H2 automatically creates tables on startup (see `spring.jpa.hibernate.ddl-auto=create-drop`)

### Frontend Development
- **No Build Required:** Uses CDN for all dependencies
- **Real-time Updates:** Simply refresh the browser to see changes
- **Console Debugging:** Open browser DevTools (F12) to see logs and errors

## Troubleshooting

### Backend won't start
- Check if port 1234 is available: `netstat -ano | findstr :1234` (Windows)
- Ensure Java 17 is installed: `java -version`
- Check Maven installation: `mvn -version`

### Frontend not loading data
- Ensure backend is running on http://localhost:1234
- Check browser console (F12) for CORS or network errors
- Verify API endpoints are correct in `app.js`

### Tests failing
- Run `mvn clean install` first
- Check Java version: `java -version` (should be 17+)
- Look at test output for specific errors

## Notes

- The application uses **no authentication/authorization** as per requirements
- H2 database is **in-memory**, so data is cleared on application restart
- **CORS** is enabled to allow frontend communication from different origins
- The frontend is optimized for **modern browsers** (Chrome, Firefox, Safari, Edge)

## License

Copyright 2026 MyTech - All Rights Reserved
