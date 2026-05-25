# Task Tracker Practice API

A basic REST API built as a Spring Boot practice project for managing tasks. It supports creating, viewing, updating, deleting, and filtering tasks by status.

## Project URLs

- Project challenge: [roadmap.sh/projects/task-tracker](https://roadmap.sh/projects/task-tracker)
- Repository: [github.com/hemanthjangam/tasktracker-prac-](https://github.com/hemanthjangam/tasktracker-prac-)
- Local API base URL: [http://localhost:8080/api/tasks](http://localhost:8080/api/tasks)

## Tech Stack

- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- H2 Database
- Maven
- Lombok

## Task Model

Each task contains:

- `id`: generated task identifier
- `description`: task details
- `status`: `TODO`, `IN_PROGRESS`, or `DONE`
- `createdAt`: creation timestamp
- `updatedAt`: last update timestamp

## Endpoints

| Method | Endpoint | Description |
| --- | --- | --- |
| `GET` | `/api/tasks/` | Get all tasks |
| `GET` | `/api/tasks/?status=TODO` | Filter tasks by status |
| `GET` | `/api/tasks/{id}` | Get a task by ID |
| `POST` | `/api/tasks` | Create a task |
| `PUT` | `/api/tasks/{id}` | Update a task |
| `DELETE` | `/api/tasks/{id}` | Delete a task |

## Example Request

Create a task:

```http
POST /api/tasks
Content-Type: application/json

{
  "description": "Practice Spring Boot CRUD",
  "status": "TODO"
}
```

## Run Locally

```bash
./mvnw spring-boot:run
```

The API is available at `http://localhost:8080/api/tasks`.
