# CredX Smart Job Matching Dashboard

Angular + Spring Boot implementation for PS 1: students create a profile, receive explainable job matches, filter listings, and track applications.

## Project Layout

- `backend` - Spring Boot REST API, H2 database, seeded listings, match scoring
- `frontend` - Angular dashboard with profile form, filters, ranked matches, and application tracking

## Backend Stack

- Java 21
- Spring Boot 3
- Spring Security
- JWT authentication
- Spring Data JPA
- Hibernate
- Maven

## Run The Backend

```powershell
cd backend
mvn spring-boot:run
```

API: `http://localhost:8080/api`

Demo login:

- Username: `student`
- Password: `credx123`

H2 console: `http://localhost:8080/h2-console`

- JDBC URL: `jdbc:h2:mem:credx`
- User: `sa`
- Password: blank

## Run The Frontend

```powershell
cd frontend
npm install
npm start
```

App: `http://localhost:4200`

## Main API Endpoints

- `GET /api/profile`
- `POST /api/auth/login`
- `PUT /api/profile`
- `GET /api/matches?role=&location=&remote=&visaSponsorship=`
- `GET /api/applications`
- `POST /api/applications`

## Matching Score

The score is weighted across required skill overlap, GPA threshold, work authorization / visa compatibility, and role or location preference. Each match includes a short explanation so students can see why the listing ranked where it did.
