# Deployment

## Docker Compose

The repository includes PostgreSQL, backend, and frontend services. Use `docker compose up --build` only after configuring real environment variables.

## Required Secrets

- `JWT_SECRET`: at least 32 characters
- `DATABASE_URL`
- `DATABASE_USERNAME`
- `DATABASE_PASSWORD`
- `GEMINI_API_KEY`: optional but needed for Gemini planning
- `FRONTEND_URL`: exact allowed frontend origins
- `VITE_API_BASE_URL`: backend URL built into the frontend

## Hosting Approach

Deploy PostgreSQL to a managed database, the Spring Boot JAR as a container or Java service, and the Vite build as static content behind Nginx or a static host. Set HTTPS and exact CORS origins.

## Health and Verification

- Frontend: serve `/` and test `/shop`
- Backend: `/actuator/health` if Actuator is enabled
- Database: run migrations/schema validation
- API: verify `/api/products` and `/api/categories`

## Not Performed

No public deployment or paid cloud resources were created. AR hardware verification and Gemini live usage require user-provided credentials and supported browser hardware.
