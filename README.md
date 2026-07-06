# ApplyTrack - Job Application Tracker REST API

ApplyTrack is a Spring Boot REST API for managing and tracking job applications during the placement and recruitment process.

It allows users to create, view, update, delete, and filter job applications based on their current status.

## Features

- Create a new job application
- View all job applications
- View a job application by ID
- Update an existing application
- Delete an application
- Filter applications by status
- Input validation
- Centralized exception handling
- MySQL database persistence

## Technologies Used

- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate
- Jakarta Validation
- MySQL
- Maven

## Project Structure

```text
src/main/java/com/applytrack
├── controller
│   └── JobApplicationController.java
├── entity
│   └── JobApplication.java
├── exception
│   ├── GlobalExceptionHandler.java
│   └── ResourceNotFoundException.java
├── repository
│   └── JobApplicationRepository.java
├── service
│   └── JobApplicationService.java
└── ApplytrackApplication.java
```

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/applications` | Get all applications |
| GET | `/api/applications/{id}` | Get application by ID |
| POST | `/api/applications` | Create a new application |
| PUT | `/api/applications/{id}` | Update an application |
| DELETE | `/api/applications/{id}` | Delete an application |
| GET | `/api/applications/status/{status}` | Filter applications by status |

## Sample Request

### Create a Job Application

```json
{
  "companyName": "JPMorgan Chase",
  "role": "Software Engineer Intern",
  "status": "APPLIED",
  "location": "Mumbai",
  "appliedDate": "2026-07-06"
}
```

## Validation

The API validates required fields:

- `companyName`
- `role`
- `status`
- `appliedDate`

Invalid requests return HTTP `400 Bad Request` with validation messages.

## Exception Handling

If a requested job application does not exist, the API returns HTTP `404 Not Found` with a structured error response.

Example:

```json
{
  "timestamp": "2026-07-06T16:50:00",
  "status": 404,
  "error": "Not Found",
  "message": "Job application not found with id: 99"
}
```

## Database Setup

Create a MySQL database:

```sql
CREATE DATABASE applytrack_db;
```

Set the database password using the `DB_PASSWORD` environment variable.

The application uses the following configuration:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/applytrack_db
spring.datasource.username=root
spring.datasource.password=${DB_PASSWORD}
```

Hibernate automatically creates and updates the required database table.

## Running the Application

1. Clone the repository.
2. Create the MySQL database `applytrack_db`.
3. Set the `DB_PASSWORD` environment variable.
4. Run `ApplytrackApplication.java`.
5. Access the API at `http://localhost:8080/api/applications`.

## Future Enhancements

- User authentication with Spring Security
- Dashboard frontend using React
- Search by company or role
- Pagination and sorting
- Application statistics
- Docker support

## Author

Developed as a Spring Boot REST API project for learning backend development, RESTful services, validation, exception handling, and database integration.