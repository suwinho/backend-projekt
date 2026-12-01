# backend-projekt

Spring Boot, PostgreSQL, REST API, Thymeleaf, OpenAPI (Swagger UI).

## Uruchomienie

```bash
docker compose up --build
```

Adresy:
- API: `http://localhost:8080/user`, `http://localhost:8080/comments`
- Swagger UI: `http://localhost:8080/swagger-ui/index.html`
- Panel Thymeleaf: `http://localhost:8080/panel/users`

## Encje i reguły walidacji

### User (`users`)
- `username` — wymagane (`@NotBlank`), 3–50 znaków (`@Size`)
- `email` — wymagane (`@NotBlank`), poprawny e-mail (`@Email`)
- `age` — wymagane (`@NotNull`), 13–120 (`@Min`, `@Max`)
- `status` — `ACTIVE` lub `BLOCKED` (domyślnie `ACTIVE`)
- `createdAt` — ustawiane automatycznie (`@NotNull`)
- `comments` — relacja `@OneToMany(mappedBy = "author")`

### Comment (`comment`)
- `content` — wymagane (`@NotBlank`), maks. 1000 znaków (`@Size`)
- `author` — relacja `@ManyToOne` (`author_id`, wymagane)
- `postedAt` — ustawiane automatycznie (`@NotNull`)

## Reguła biznesowa (R1.5)

Użytkownika ze statusem `BLOCKED` nie można edytować — `PUT /user/{id}` zwraca `409 Conflict` (`application/problem+json`).

## Spełnione wymagania (70%)

- Poziom 1 (60%): `R1.1` (10%), `R1.2` (10%), `R1.3` (10%), `R1.4` (10%), `R1.5` (10%), `R1.6` (10%)
- Poziom 2 (+10%): `R2.1` (4%), `R2.2` (3%), `R2.3` (3%)
