# DevConnect Group C — Developer & Project API

## Setup
- Java 17+
- PostgreSQL
- Create database `devconnectc` and a database user with privileges.
- Configure environment variables before running (credentials are deliberately not committed):
  - `DB_URL=jdbc:postgresql://localhost:5432/devconnectc` (optional; this is the default)
  - `DB_USERNAME=<your local database username>`
  - `DB_PASSWORD=<your local database password>`
- Run with `./mvnw spring-boot:run` (or import the project as a Maven project in IntelliJ).
- The application listens on port 8080. Hibernate schema mode is `update` for local development.

## Developer endpoints
Base: `/api/v1/developers`
- `POST /` — create: `name,email,phoneNumber,bio,yearsOfExperience,githubUrl,linkedInUrl,city,skills[]`
- `GET /` — list all
- `GET /{id}` — retrieve one
- `PUT /{id}` — full update: `name,email,phoneNumber,bio` required; optional `city,linkedInURL,githubInURL,yearsOfExperience,skills[]`
- `PATCH /{id}` — partial update; same fields, only non-null supplied values applied
- `GET /search?skill=Java` — case-insensitive skill search

## Project endpoints
Base: `/api/v1/projects`
- `POST /` — create: `projectTitle,projectDescription,developerId` required; optional `gitHubUrl,skills[]`
- `GET /` — list all
- `GET /{id}` — retrieve one
- `PUT /{id}` — full update: `projectTitle,projectDescription,developerId` required; optional `gitHubUrl,skills[]`
- `PATCH /{id}` — partial update; only non-null supplied values applied
- `GET /search?skill=Spring` — case-insensitive skill search
- `GET /developer/{developerId}` — projects owned by developer

## Response DTOs
Developer response includes `id,name,email,phoneNumber,bio,city,linkedInURL,githubInURL,yearsOfExperience,createdAt,updatedAt,skills`.
Project response includes `projectId,projectTitle,projectDescription,gitHubUrl,skills,projectCreatedAt,developerId,memberIds`.
IDs and creation timestamps are server-controlled. Related developers are represented by ID.

## PATCH semantics
Null or omitted properties are ignored; PATCH cannot clear a field to SQL NULL. PUT requires the core fields documented above. IDs and creation timestamps cannot be changed through requests.

## Verification checklist
- [ ] Start application against local PostgreSQL
- [ ] Create developer; GET by ID; list developers
- [ ] PUT and PATCH developer; verify untouched fields persist
- [ ] Search matching and nonmatching developer skills
- [ ] Create project with an existing developer ID; GET by ID; list projects
- [ ] PUT and PATCH project; verify untouched fields persist
- [ ] Search matching and nonmatching project skills
- [ ] Get projects by developer ID
- [ ] Verify unknown IDs return 404 and duplicate developer email/phone returns 409
- [ ] Restart application and confirm records remain in PostgreSQL

## Notes
Automated API/Postman verification was not run in this environment. Maven dependency download was unavailable, so compilation and database-backed runtime behavior still need local verification. Add/export a Postman collection before final submission if required by the instructor.
# SpringbootClass
