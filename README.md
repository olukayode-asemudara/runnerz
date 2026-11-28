# runnerz

A backend REST API for tracking running sessions, built with Spring Boot and Java 21.

The project is structured using a **package-by-feature** approach (`com.olukayode.runnerz.run`) rather than traditional layered architecture, keeping all related domain code, data access, and endpoints together.

---

## Current Status

The API currently supports full in-memory CRUD operations for managing runs:

- **Domain Model:** Defined as a Java record (`Run`) capturing run `id`, `title`, start/completion timestamps, distance in `miles`, and `location` (`INDOOR` or `OUTDOOR`).
- **Data Layer:** An in-memory repository (`RunRepository`) pre-populated with sample runs on startup via `@PostConstruct`.
- **API Documentation & Testing:** Integrated Springdoc OpenAPI (`swagger-ui`) for testing endpoints directly in the browser.

---

## Tech Stack

- **Language:** Java 21
- **Framework:** Spring Boot
- **Web:** Spring MVC (`@RestController`)
- **Docs & Testing:** Springdoc OpenAPI / Swagger UI
- **Build Tool:** Maven (wrapper included)

---

## API Endpoints

Base path: `/api/runs`

| Method | Endpoint | Description | Status Code |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/runs` | Fetch all runs | `200 OK` |
| `GET` | `/api/runs/{id}` | Fetch a single run by ID | `200 OK` / `404 Not Found` |
| `POST` | `/api/runs` | Create a new run | `201 Created` |
| `PUT` | `/api/runs/{id}` | Update an existing run | `204 No Content` |
| `DELETE`| `/api/runs/{id}` | Delete a run by ID | `204 No Content` |

### Sample Payload

```json
{
  "id": 3,
  "title": "Sunday Long Run",
  "startedOn": "2026-11-28T07:00:00",
  "completedOn": "2026-11-28T08:15:00",
  "miles": 8,
  "location": "OUTDOOR"
}
```

> **Note:** `location` must be either `"INDOOR"` or `"OUTDOOR"`.

---

## Getting Started

### Prerequisites

- Java 21 SDK installed

### Running the App

Clone or open the project folder, then run:

```bash
./mvnw spring-boot:run
```

The application will start on port `8080` by default.

### Interactive API Docs (Swagger)

Once the application is running, open your browser and navigate to:

```text
http://localhost:8080/swagger-ui/index.html
```

---

## Next Steps / Roadmap

- [ ] Connect a persistent database (PostgreSQL / H2) replacing the in-memory `ArrayList`
- [ ] Add request validation (`@Valid`, ensuring `completedOn` is after `startedOn`, non-negative miles)
- [ ] Unit & integration tests for repository and controller layers
