# runnerz

A backend REST API for tracking running sessions, built with Spring Boot and Java 21.

The project is structured using a **package-by-feature** approach (`com.olukayode.runnerz.run`) rather than traditional layered architecture, keeping all related domain code, data access, and endpoints together.

---

## Current Status

The API supports full CRUD operations for managing runs, now backed by a real database via Spring Data JPA. The user domain has also been introduced, pulling live user data from an external API.

- **Domain Model:** `Run` is a JPA entity capturing run `id`, `title`, start/completion timestamps, distance in `miles`, and `location` (`INDOOR` or `OUTDOOR`).
- **Data Layer:** `RunRepository` extends `JpaRepository` — no manual CRUD code, Hibernate handles everything including table creation.
- **Database:** Connected to MySQL. Hibernate auto-manages the schema via `ddl-auto=update`, so no SQL is written or maintained manually.
- **User Integration:** A `UserHttpClient` declarative HTTP interface fetches user data from the [JSONPlaceholder API](https://jsonplaceholder.typicode.com/users) using Spring 6's `@GetExchange`.
- **Validation:** Fields are validated on incoming requests — `@NotEmpty` on `title`, `@NotNull` on date fields, `@Positive` on `miles`. Invalid requests return `400 Bad Request` automatically.
- **API Documentation & Testing:** Integrated Springdoc OpenAPI (`swagger-ui`) for testing endpoints directly in the browser.

---

## Tech Stack

- **Language:** Java 21
- **Framework:** Spring Boot
- **Web:** Spring MVC (`@RestController`)
- **Data:** Spring Data JPA + Hibernate
- **Database:** MySQL
- **HTTP Client:** Spring 6 declarative HTTP interface (`@GetExchange`)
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
  "title": "Sunday Long Run",
  "startedOn": "2026-11-28T07:00:00",
  "completedOn": "2026-11-28T08:15:00",
  "miles": 8,
  "location": "OUTDOOR"
}
```

> **Note:** `location` must be either `"INDOOR"` or `"OUTDOOR"`. Dates must follow ISO 8601 format (`yyyy-MM-ddTHH:mm:ss`). `completedOn` must be after `startedOn`.

---

## Getting Started

### Prerequisites

- Java 21 SDK installed
- MySQL running locally with a database created for the app

### Configuration

Update the following in `src/main/resources/application.properties` before running:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/your_database_name
spring.datasource.username=your_username
spring.datasource.password=your_password
```

### Running the App

Clone or open the project folder, then run:

```bash
./mvnw spring-boot:run
```

The application will start on port `8080` by default. Hibernate will automatically create the required tables on first run.

### Interactive API Docs (Swagger)

Once the application is running, open your browser and navigate to:

```text
http://localhost:8080/swagger-ui/index.html
```

---

## Next Steps / Roadmap

- [ ] Expose user endpoints via a `UserController`
- [ ] Add a global exception handler for cleaner error responses
- [ ] Unit & integration tests for repository and controller layers
