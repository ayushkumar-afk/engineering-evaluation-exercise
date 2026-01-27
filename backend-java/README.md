# Backend (Java)

Spring Boot 3.x, Java 17, Maven. In-memory storage only.

## Build and run

**Windows (PowerShell or CMD):**
```bash
.\mvnw.cmd test
.\mvnw.cmd spring-boot:run
```

**macOS / Linux:**
```bash
./mvnw test
./mvnw spring-boot:run
```

## API

| Method | Path | Description |
|--------|------|-------------|
| POST | `/questions` | Create question. Body: `{ "text": "...", "city": "..." }` |
| GET | `/questions?city={city}` | List questions, optionally filtered by `city` |
| POST | `/questions/{questionId}/responses` | Create response. Body: `{ "text": "..." }` |
| GET | `/questions/{questionId}/responses` | List responses for a question |

Error responses: 400 `VALIDATION_ERROR`, 404 `NOT_FOUND`.
