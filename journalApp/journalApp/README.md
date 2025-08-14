# Journal App API

A Spring Boot application with Role-Based Access Control (RBAC) and JWT authentication.

## Features

- JWT-based authentication
- Role-based access control (USER, MODERATOR, ADMIN)
- Journal entry management
- Swagger UI documentation
- H2 in-memory database

## Getting Started

### Prerequisites

- Java 8 or higher (JDK required, not just JRE)
- Maven 3.6+

### Running the Application

1. **Clone and navigate to the project:**
   ```bash
   cd journalApp
   ```

2. **Run the application:**
   ```bash
   ./mvnw spring-boot:run
   ```

3. **Access the application:**
   - Main App: http://localhost:8080
   - H2 Console: http://localhost:8080/h2-console
   - Swagger UI: http://localhost:8080/swagger-ui/index.html

## API Usage

### 1. User Registration

```bash
POST /api/auth/signup
Content-Type: application/json

{
  "username": "testuser",
  "email": "test@example.com",
  "password": "password123"
}
```

### 2. User Login (Get JWT Token)

```bash
POST /api/auth/signin
Content-Type: application/json

{
  "username": "testuser",
  "password": "password123"
}
```

**Response:**
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "id": 1,
  "username": "testuser",
  "email": "test@example.com",
  "roles": ["ROLE_USER"]
}
```

### 3. Using JWT Token

Include the JWT token in the Authorization header for protected endpoints:

```bash
GET /api/journal/entries
Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...
```

## Swagger UI

The Swagger UI provides interactive API documentation:

1. **Open Swagger UI:** http://localhost:8080/swagger-ui/index.html
2. **Authorize:** Click the "Authorize" button (🔒) at the top
3. **Enter JWT Token:** Use format: `Bearer <your_jwt_token>`
4. **Test Endpoints:** All protected endpoints will now work

## API Endpoints

### Public Endpoints (No Authentication Required)
- `POST /api/auth/signup` - User registration
- `POST /api/auth/signin` - User login
- `GET /api/test/all` - Public test endpoint

### Protected Endpoints (Require JWT Token)

#### User Role Required
- `GET /api/test/user` - User content
- `GET /api/journal/entries` - Get user's journal entries
- `POST /api/journal/entries` - Create journal entry
- `PUT /api/journal/entries/{id}` - Update journal entry
- `DELETE /api/journal/entries/{id}` - Delete journal entry

#### Moderator Role Required
- `GET /api/test/mod` - Moderator content
- `GET /api/journal/entries/search/content` - Search by content

#### Admin Role Required
- `GET /api/test/admin` - Admin content
- `GET /api/journal/admin/all-entries` - Get all entries
- `DELETE /api/journal/admin/entries/{id}` - Delete any entry

## Database

- **Type:** H2 in-memory database
- **Console:** http://localhost:8080/h2-console
- **JDBC URL:** `jdbc:h2:mem:journaldb`
- **Username:** `sa`
- **Password:** `password`

## Security Configuration

- JWT secret: `journalAppSecretKey2024`
- JWT expiration: 24 hours (86400000 ms)
- CORS enabled for all origins
- CSRF disabled for API endpoints

## Troubleshooting

### Swagger UI Not Showing Authorization
- Ensure the application is running
- Check that `@EnableSwagger2` is present in SwaggerConfig
- Verify the path matching strategy is set to `ant_path_matcher`

### Access Denied Errors
- Ensure you have a valid JWT token
- Check that the token is included in the Authorization header
- Verify the user has the required role for the endpoint
- Token format should be: `Bearer <jwt_token>`

### Compilation Errors
- Ensure you have a JDK installed (not just JRE)
- Check Java version: `java -version` and `javac -version`
- Both commands should work and show the same version

## Development

### Project Structure
```
src/main/java/com/space/journalApp/
├── controller/          # REST controllers
├── entity/             # JPA entities
├── repository/         # Data repositories
├── security/           # Security configuration
├── dto/                # Data Transfer Objects
└── config/             # Configuration classes
```

### Adding New Endpoints
1. Create controller method with appropriate `@PreAuthorize` annotation
2. Add Swagger annotations (`@ApiOperation`, `@ApiResponses`)
3. Include `@ApiImplicitParam` for JWT authentication if required
4. Test with Swagger UI
