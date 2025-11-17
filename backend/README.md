Task Manager – Backend

Spring Boot 3.3.4 • Java 17 

A modern and secure backend for a real-time task management application.
The goal of this project is to keep the code clean, easy to understand, and simple to maintain.

1. Overview

This backend is fully functional and ready for production.
It provides everything needed to manage personal tasks, including:

JWT authentication

Real-time updates using WebSocket

CSV export

Automatic email reminders

Unit and integration tests

The application follows clean architecture and good Spring Boot practices.

2. Features
   Feature	Status	Description
   User Registration & Login	Done	Stateless authentication using JWT
   Task CRUD	Done	Each task belongs to one user
   Pagination & Sorting	Done	Example: /api/tasks?page=0&size=20&sort=dueDate,desc
   Real-time updates	Done	WebSocket notifications for create/update/delete
   CSV Export	Done	Download all tasks in one click
   Daily Email Reminder	Done	Automatic email every day at 9 AM
   Secure Endpoints	Done	JWT + user ownership checks
   Tests	Done	Unit and integration tests
3. Tech Stack
   Layer	Technology
   Language	Java 17
   Framework	Spring Boot 3.3.4
   Security	Spring Security + JJWT
   Database	H2 (development), ready for PostgreSQL
   Real-time	WebSocket + STOMP
   Email	Spring Mail
   Build Tool	Maven
   Code Quality	Lombok, layered architecture
4. Project Structure
   src/main/java/com/taskManager/
   ├── TaskManagerApplication.java
   ├── config/
   │   ├── JwtUtil.java
   │   ├── JwtAuthenticationFilter.java
   │   ├── SecurityConfig.java
   │   └── WebSocketConfig.java
   ├── controller/       # REST endpoints
   ├── dto/              # Request/response objects
   ├── model/            # JPA entities
   ├── repository/       # Database access
   ├── service/          # Service interfaces
   ├── service/impl/     # Business logic
   ├── util/             # CSV export helper
   └── exception/        # Global exception handling

5. Security
   JWT Authentication

Token is generated at login

Valid for 10 hours

Verified on every request using a custom filter

User Ownership

A user can only access their own tasks.
If a task belongs to another user, the API returns 403 Forbidden.

Password Hashing

Passwords are stored using BCrypt.

CORS and CSRF

CORS is restricted in production

CSRF is disabled because the API is stateless

6. Real-Time Notifications

WebSocket endpoint:
ws://localhost:8080/ws

The frontend subscribes to:
/topic/tasks

Any task creation, update, or deletion is pushed instantly to the client.

7. Daily Email Reminder

A simple scheduler sends an email every morning at 9:00 AM:

@Scheduled(cron = "0 0 9 * * ?")
public void sendDueTaskReminders() { ... }

8. Tests

All important tests pass successfully:

mvn test
Tests run: 4, Failures: 0, Errors: 0

Test Class	Type	Description
TaskControllerTest	Integration	Tests full API flow with real JWT
TaskServiceImplTest	Unit	Tests business logic, WebSocket, and email
9. Running the Project
   Development
   mvn spring-boot:run


API: http://localhost:8080

H2 Console: http://localhost:8080/h2-console

10. API Examples
    Authentication

POST /api/auth/register

POST /api/auth/login

Tasks

GET /api/tasks

POST /api/tasks

PUT /api/tasks/{id}

DELETE /api/tasks/{id}

11. CSV Export
    GET /api/tasks/export


Downloads all user tasks as a CSV file.

12. Future Improvements

Task categories

Push notifications

Sub-tasks and project mode


Author

Eya Nouiri
Backend Developer – Java & Spring Boot
GitHub: @EyaNOUIRI