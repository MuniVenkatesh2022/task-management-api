# Task Management REST API — In-memory collection

Java 17 + Spring Boot + Gradle. Tasks are stored in an `ArrayList`; no database, JPA, or PostgreSQL is used.

## Run
Open this directory in IntelliJ as a Gradle project and run `TaskManagementApplication`, or run `gradle bootRun`.
The API starts at http://localhost:8080.

**Important:** all tasks are lost when the application stops or restarts. This is for learning, not production use.

## Endpoints

| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/api/tasks` | Create |
| GET | `/api/tasks` | Get all |
| GET | `/api/tasks/{id}` | Get by ID |
| PUT | `/api/tasks/{id}` | Update task details |
| PATCH | `/api/tasks/{id}/status` | Update status |
| DELETE | `/api/tasks/{id}` | Delete |

Allowed statuses: `PENDING`, `IN_PROGRESS`, `COMPLETED`.

Create: `POST /api/tasks`
```json
{"title":"Learn Spring Boot","description":"Build a Task API","dueDate":"2027-01-15"}
```

Update: `PUT /api/tasks/1`
```json
{"title":"Finish API","description":"Test CRUD endpoints","dueDate":"2027-01-20"}
```

Change status: `PATCH /api/tasks/1/status`
```json
{"status":"IN_PROGRESS"}
```

The repository uses an `ArrayList` and `AtomicLong` for in-process storage and ID generation. The list is not designed for concurrent production traffic.
