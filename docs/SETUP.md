# Local Setup

## Prerequisites

- Node.js 20 or newer
- Java 21
- Maven
- PostgreSQL 16 or Docker Desktop

## Frontend

```bash
npm install
npm run dev
```

Open `http://localhost:5173`.

## Backend

```bash
cd backend
mvn spring-boot:run
```

The backend runs at `http://localhost:8080`.

## PostgreSQL with Docker

```bash
docker compose up -d postgres
```

Use the credentials from `docker-compose.yml` only for local development.

## Optional Gemini

Set `GEMINI_API_KEY` in the backend environment. If it is absent, keyword and database fallback remains available.

## Verification

```bash
npm run lint
npm run build
cd backend
mvn test
mvn -q -DskipTests package
```
