# Architecture & Design Documentation

## System Architecture

```
┌─────────────────────────────────────────────────────────────┐
│                     Client Browser                          │
│  ┌──────────────────────────────────────────────────────┐  │
│  │  Customer Portal (Alpine.js + Tailwind CSS)          │  │
│  │  - UI Components                                      │  │
│  │  - Form Validation                                    │  │
│  │  - State Management (Alpine.js)                       │  │
│  │  - HTTP Client (Fetch API)                            │  │
│  └──────────────────────────────────────────────────────┘  │
└─────────────────────────────────────────────────────────────┘
                           │
                    HTTP / REST API
                    (Fetch Request)
                           │
                           ▼
┌─────────────────────────────────────────────────────────────┐
│              Backend Service (Spring Boot)                  │
│  ┌──────────────────────────────────────────────────────┐  │
│  │  Presentation Layer (Controller)                      │  │
│  │  ├── CustomerController                               │  │
│  │  └── REST Endpoints (/api/v1/customers/*)             │  │
│  └──────────────────────────────────────────────────────┘  │
│                           │                                  │
│  ┌──────────────────────────────────────────────────────┐  │
│  │  Business Logic Layer (Service)                       │  │
│  │  ├── CustomerService                                  │  │
│  │  ├── Validation Logic                                 │  │
│  │  ├── Exception Handling                               │  │
│  │  └── Duplicate Detection                              │  │
│  └──────────────────────────────────────────────────────┘  │
│                           │                                  │
│  ┌──────────────────────────────────────────────────────┐  │
│  │  Data Access Layer (Repository)                       │  │
│  │  ├── CustomerRepository (JPA)                         │  │
│  │  └── Database Queries                                 │  │
│  └──────────────────────────────────────────────────────┘  │
│                           │                                  │
│  ┌──────────────────────────────────────────────────────┐  │
│  │  Data Layer (H2 Database)                             │  │
│  │  └── Customers Table                                  │  │
│  └──────────────────────────────────────────────────────┘  │
└─────────────────────────────────────────────────────────────┘
```

## Design Patterns Used

### 1. MVC Architecture
- **Model**: `Customer` entity and `CustomerDTO`
- **View**: Alpine.js templates and HTML forms
- **Controller**: `CustomerController` with REST endpoints

### 2. Service Layer Pattern
- Business logic separated in `CustomerService`
- Repository pattern for data access
- Loose coupling between layers

### 3. DTO Pattern
- Data Transfer Objects for API communication
- Separate internal entity from external representation
- Validation applied at DTO level

### 4. Exception Handling Pattern
- Custom exceptions: `ResourceNotFoundException`, `DuplicateResourceException`
- Global exception handler with `@RestControllerAdvice`
- Structured error responses

### 5. Validation Strategy
- **Server-side**: Bean Validation (JSR-380) annotations
- **Client-side**: JavaScript validation for UX
- **Business Rules**: Duplicate detection in service layer

## Layered Architecture Explanation

### Frontend Layer (CustomerPortal)

**Responsibilities:**
- User interface rendering
- User input collection
- Client-side form validation
- Real-time feedback (loading, success, error states)
- HTTP communication with backend

**Key Files:**
- `index.html` - UI structure and components
- `app.js` - Application logic and API calls
- Tailwind CSS - Styling
- Alpine.js - Reactivity

### API Layer (REST)

**Endpoints:**
```
POST   /api/v1/customers           - Create
GET    /api/v1/customers           - List All
GET    /api/v1/customers/{id}      - Get One
PUT    /api/v1/customers/{id}      - Update
DELETE /api/v1/customers/{id}      - Delete
```

**Request/Response Format:** JSON

### Controller Layer (CustomerController)

**Responsibilities:**
- Receive HTTP requests
- Validate input parameters
- Call service methods
- Return HTTP responses with appropriate status codes
- Document API with Swagger annotations

**Key Annotations:**
- `@RestController` - Marks as REST endpoint
- `@RequestMapping("/api/v1/customers")` - Base path
- `@PostMapping`, `@GetMapping`, `@PutMapping`, `@DeleteMapping` - HTTP methods
- `@Valid` - Trigger bean validation
- `@Operation`, `@ApiResponse` - Swagger documentation

### Service Layer (CustomerService)

**Responsibilities:**
- Implement business logic
- Validate business rules
- Handle duplicate detection
- Manage transactions
- Call repository methods

**Key Methods:**
- `createCustomer()` - Validates and saves new customer
- `updateCustomer()` - Updates existing customer with duplicate check
- `getCustomerById()` - Retrieves single customer
- `getAllCustomers()` - Retrieves all customers
- `deleteCustomer()` - Deletes customer
- Helper methods for DTO/Entity mapping

### Data Access Layer (CustomerRepository)

**Responsibilities:**
- Database queries
- CRUD operations
- Custom query methods

**Methods:**
- `findById()` - Get by ID
- `findAll()` - Get all
- `save()` - Insert/Update
- `delete()` - Delete
- `findByEmail()` - Find by email
- `findByMobileNumber()` - Find by mobile
- `existsByEmail()` - Check email exists
- `existsByMobileNumber()` - Check mobile exists

### Model Layer

**Entities:**
- `Customer` - JPA entity mapped to database table

**DTOs:**
- `CustomerDTO` - Data transfer object with validations

**Exception Classes:**
- `ResourceNotFoundException` - 404 Not Found
- `DuplicateResourceException` - 409 Conflict
- `ErrorResponse` - Standardized error format

## Data Flow

### Create Customer Flow

```
1. User fills form in Portal UI
2. Alpine.js validates input (client-side)
3. POST /api/v1/customers with CustomerDTO
4. Spring receives and validates with @Valid
5. CustomValidation rules checked
6. Service checks for duplicates
7. Repository saves to database
8. Returns 201 Created with customer data
9. Frontend shows success message
10. Table refreshes with new customer
```

### Update Customer Flow

```
1. User clicks edit, modal opens with current data
2. User modifies fields and validates
3. PUT /api/v1/customers/{id} with updated data
4. Service finds customer or throws 404
5. Duplicate check excludes current customer
6. Repository updates customer
7. Returns 200 OK with updated data
8. Frontend shows success message
9. Table updates with new values
```

### Delete Customer Flow

```
1. User clicks delete button
2. Confirmation dialog appears
3. User confirms deletion
4. DELETE /api/v1/customers/{id}
5. Service finds customer or throws 404
6. Repository deletes customer
7. Returns 204 No Content
8. Frontend shows success message
9. Customer removed from table
```

## Database Schema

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

-- Indexes for better query performance
CREATE INDEX idx_email ON customers(email);
CREATE INDEX idx_mobile ON customers(mobile_number);
```

## Validation Strategy

### Client-Side Validation (Frontend)
- Real-time as user types
- Immediate feedback
- Prevents unnecessary API calls

### Server-Side Validation (Backend)
- Bean Validation annotations on DTO
- Business rule validation in service
- Security: Don't trust client validation

### Validation Rules

```javascript
// Age validation
MIN: 18, MAX: 58

// Gender validation
PATTERN: /^(male|female|others)$/

// Mobile validation
PATTERN: /^[0-9]{10}$/

// Email validation
PATTERN: /^[^\s@]+@[^\s@]+\.[^\s@]+$/

// Name validation
MIN_LENGTH: 2, MAX_LENGTH: 50

// Uniqueness
EMAIL: Unique constraint
MOBILE: Unique constraint
```

## Error Handling

### Exception Hierarchy

```
Exception
├── ResourceNotFoundException
│   └── Used for 404 Not Found
└── DuplicateResourceException
    └── Used for 409 Conflict
```

### Error Response Format

```json
{
  "message": "Descriptive error message",
  "status": 400,
  "timestamp": 1718612345000,
  "path": "/api/v1/customers",
  "error": "Bad Request"
}
```

## Security Considerations

### Current Implementation
- ✅ No sensitive data in logs
- ✅ Input validation prevents injection
- ✅ HTTPS-ready (use in production)
- ✅ CORS configured for development

### Production Recommendations
- Add Spring Security for authentication/authorization
- Implement HTTPS/TLS
- Add rate limiting
- Implement API versioning
- Add request/response logging
- Use database encryption for sensitive fields
- Implement audit logging
- Add API key management

## Testing Strategy

### Unit Tests
- **Service Tests**: Test business logic, mocked repositories
- **Controller Tests**: Test endpoints, mocked services
- **Coverage Goal**: 80%+

### Test Categories
1. **Happy Path Tests**: Valid inputs, successful operations
2. **Validation Tests**: Invalid inputs, constraint violations
3. **Edge Cases**: Boundary values (age 18, 58, mobile digits)
4. **Error Handling**: Exception scenarios
5. **Duplicate Detection**: Email/mobile conflicts

### Test Coverage

```
CustomerServiceTest (12 tests)
├── CreateCustomer
│   ├── Success
│   ├── Duplicate Email
│   └── Duplicate Mobile
├── GetCustomer
│   ├── Success
│   └── Not Found
├── GetAll
│   ├── With Data
│   └── Empty
├── Update
│   ├── Success
│   ├── Not Found
│   └── Duplicate Email
└── Delete
    ├── Success
    └── Not Found

CustomerControllerTest (14 tests)
├── Create
│   ├── Success
│   └── Validation Error
├── Get
│   ├── Success
│   └── Not Found
├── GetAll
│   └── Success
├── Update
│   ├── Success
│   ├── Not Found
│   └── Validation Error
├── Delete
│   ├── Success
│   └── Not Found
└── Validation Tests
    ├── Age Validation
    ├── Gender Validation
    ├── Mobile Validation
    └── Email Validation
```

## Performance Considerations

### Frontend Optimization
- CDN-based dependencies (fast loading)
- Minimal JavaScript (Alpine.js < 15KB)
- Lazy loading (no heavy imports)
- Efficient DOM updates (Alpine.js reactivity)

### Backend Optimization
- H2 in-memory database (fast for dev/test)
- JPA query optimization (eager/lazy loading)
- Index on frequently queried fields (email, mobile)
- Connection pooling (Hikari default in Spring Boot)

### Scalability
- Stateless REST API
- Can be load balanced
- Database indexing ready
- Caching ready (Spring Cache)

## Deployment Architecture

### Development
```
Local Machine
├── Backend (localhost:1234)
└── Frontend (localhost:3000)
```

### Production
```
Load Balancer
├── Backend Instance 1 (Spring Boot)
├── Backend Instance 2 (Spring Boot)
└── ...
    └── Database (PostgreSQL/MySQL)

Static Server
└── Frontend (Nginx/Apache)
```

## Configuration Management

### Backend Configuration
- `application.properties` for Spring Boot settings
- Environment-specific profiles (application-prod.properties)
- Database connection pooling settings
- Logging configuration

### Frontend Configuration
- API_BASE_URL in app.js
- Form validation rules in validateForm()
- UI constants (colors, timeouts)

## Dependencies

### Backend
- Spring Boot 3.2.4 (Framework)
- Spring Data JPA (ORM)
- H2 (Database)
- Lombok (Boilerplate)
- Validation API (Input validation)
- Springdoc OpenAPI (Swagger)
- JUnit 5 (Testing)
- Mockito (Mocking)
- JaCoCo (Coverage)

### Frontend
- Alpine.js 3.x (Reactivity)
- Tailwind CSS (Styling)
- Font Awesome (Icons)

## Documentation

### API Documentation
- Swagger UI available at `/swagger-ui.html`
- OpenAPI 3.0 format
- Annotations on controller methods

### Code Documentation
- JavaDoc on public methods
- README files in each module
- QUICKSTART guide
- Architecture documentation (this file)

## Future Enhancements

### Phase 2
- User authentication and authorization
- Advanced search and filtering
- Pagination and sorting
- Audit logging
- Soft deletes

### Phase 3
- Multi-tenant support
- Bulk operations
- Import/Export (CSV, Excel)
- Reporting and analytics
- Dashboard

### Phase 4
- Mobile app (React Native/Flutter)
- Real-time updates (WebSocket)
- Full-text search (Elasticsearch)
- Caching (Redis)
- Message queue (RabbitMQ)

---

**Document Version**: 1.0  
**Last Updated**: June 2026  
**Author**: MyTech Development Team
