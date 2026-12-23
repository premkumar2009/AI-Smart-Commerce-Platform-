# Testing

## Existing Backend Tests

```bash
cd backend
mvn test
```

The current suite covers AI search fallback, Gemini JSON sanitization, and Gemini criteria extraction behavior with Mockito mocks.

## Frontend

```bash
npm run lint
npm run build
```

Vitest and React Testing Library are not yet configured. Browser automation is not yet configured.

## Manual Verification

1. Start PostgreSQL.
2. Start the backend.
3. Start Vite.
4. Open `/shop?category=electronics` and verify live product cards.
5. Open `/assistant` and verify grounded search results.
6. Log in and run `Find laptops under 60000`.
7. Open a supported laptop product and verify the 3D button.
8. Verify the WebXR status button reports unsupported or unavailable support honestly.

## External AI Testing

Automated tests should mock Gemini HTTP responses and should not require a paid API key.
