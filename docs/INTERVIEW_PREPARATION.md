# Interview Preparation

## 30-Second Explanation

ShopSense AI is a full-stack commerce platform built with React, Spring Boot, PostgreSQL, and JWT. It uses a real Gemini API integration only for search criteria and agent planning, while PostgreSQL catalog records remain the source of truth. I added conversation persistence and fixed agent tools for search, comparison, cart, wishlist, and order status.

## 60-Second Explanation

The frontend uses React Router and a shared commerce context. The backend follows controller, service, repository, entity, and DTO boundaries. Spring Security uses JWT and roles. Gemini is called through `GeminiService` for structured search/agent planning, and failures fall back to database filtering. The agent can create user-owned conversations and execute only allowlisted backend tools. Three.js is lazy-loaded for procedural laptop, phone, sofa, chair, and headphone demos; WebXR support is detected honestly rather than simulated.

## Frontend-to-Backend Flow

A React component calls `src/services/productService.ts`. Vite proxies `/api` to Spring Boot during development. `AIController` or `AgentController` validates input and calls a service. JPA repositories read or write PostgreSQL. DTOs are returned as JSON.

## JWT Flow

Login or registration calls `AuthController`. `AuthService` validates credentials, and `JwtService` creates a signed token. `JwtAuthenticationFilter` reads Bearer credentials and creates a Spring Security principal. Cart, wishlist, order, and agent conversation ownership checks use the authenticated email.

## Agent Tool Flow

`GeminiService.planAgentAction` can choose an allowlisted tool. `AgentService` validates the request and calls existing services. It records `AgentExecution` status and duration. It never gives the model arbitrary SQL or Java execution.

## RAG and Grounding Status

The current implementation is retrieval-grounded database search, not pgvector RAG. Relevant products are retrieved from PostgreSQL and returned only as mapped DTOs. It does not invent product facts. Embeddings and semantic vector retrieval are not claimed until implemented and verified.

## 3D and WebGL

`Product3DViewer.tsx` uses React Three Fiber and Drei. React Three Fiber creates the scene and renderer; Drei provides orbit controls and contact shadows. Procedural meshes represent supported demo categories. WebGL support is detected by creating a canvas context.

## Key Technical Challenges

- Keeping Gemini output grounded in database records
- Preventing unrestricted AI actions
- Isolating conversations by authenticated user
- Making the 3D chunk lazy and providing image fallback
- Avoiding false claims about WebXR capabilities

## Questions and Answers

### 50 Project Questions

1. **What is the frontend stack?** React 19, TypeScript, Vite, and React Router.
2. **What is the backend stack?** Java 21, Spring Boot 3, Spring Security, and Spring Data JPA.
3. **Which database is used?** PostgreSQL.
4. **How is authentication implemented?** JWT with BCrypt password hashing.
5. **How is a JWT validated?** `JwtAuthenticationFilter` verifies it and sets the Spring Security principal.
6. **Where is the JWT secret?** An environment-backed `shopsense.jwt.secret` property.
7. **How is authorization implemented?** Role authorities and endpoint protections.
8. **What roles exist?** Customer and admin roles.
9. **What is the source of product truth?** PostgreSQL product records.
10. **Does Gemini invent products?** No. Gemini is used for criteria/planning and products come from repositories.
11. **What happens if Gemini fails?** Local criteria parsing and database search remain available.
12. **What is the timeout for Gemini?** 5 seconds for connection and 10 seconds for reading.
13. **What is a tool?** A fixed server-side domain operation.
14. **Can the model run SQL?** No.
15. **Can the model run shell commands?** No.
16. **Can the agent add to cart?** Yes only for an authenticated user and a resolved catalog product ID.
17. **Can the agent purchase automatically?** No.
18. **How are conversations stored?** `Conversation`, `ChatMessage`, and `AgentExecution` entities.
19. **How is memory isolated?** Repository queries include the authenticated email.
20. **How many messages are loaded?** A maximum of 20 recent messages.
21. **Does the app implement pgvector?** No.
22. **Is there an embedding model?** No.
23. **What is the catalog search fallback?** JPA specifications and keyword/category filtering.
24. **How are products compared?** Existing product and rating/price/stock scoring logic.
25. **How is a cart created?** `CartService` creates a cart when a user is found.
26. **How is stock checked?** Product stock is read from PostgreSQL.
27. **Is stock decrement transactional?** The order creation is transactional, but stronger concurrency locking is still planned.
28. **How are orders owned?** `OrderService` compares the order user's email with the JWT subject.
29. **How are admin APIs protected?** Spring Security role checks.
30. **What is R3F?** React Three Fiber is a React renderer for Three.js.
31. **What does Drei provide?** Orbit controls and other reusable 3D helpers.
32. **How are 3D chunks loaded?** With React lazy loading.
33. **How is WebGL detected?** A canvas attempts WebGL/WebGL2 contexts.
34. **Does WebXR place real objects?** No real placement session is implemented yet.
35. **How are unsupported devices handled?** A clear 3D fallback or image fallback is shown.
36. **What is WebSocket used for?** Planned notification and agent progress channels.
37. **Are WebSocket channels user-specific?** The backend uses `/user/queue` destinations; principal authentication still needs final hardening.
38. **What is OpenAPI used for?** Springdoc exposes the REST API specification.
39. **How are DTOs protected?** Records limit the fields returned to clients.
40. **How are validation errors handled?** Jakarta validation and a global exception handler.
41. **How is Docker database startup handled?** Docker Compose starts PostgreSQL on port 5432.
42. **What build tool is used?** Maven for Java and npm/Vite for frontend.
43. **How is the frontend deployed?** A production static build can be served by Nginx.
44. **How is CORS configured?** `SecurityConfig` reads allowed origins.
45. **Which external images are used?** Seed and demo product images currently use Unsplash URLs.
46. **What test runner exists?** JUnit 5 and Mockito for backend tests.
47. **Are frontend tests configured?** No, not yet.
48. **Are real Gemini calls tested?** External calls are not unit-tested; Gemini responses are mocked.
49. **What should be improved next?** Refresh tokens, stronger inventory locking, migrations, and real browser tests.
50. **What is the main system limitation?** A complete WebXR placement session and production streaming infrastructure are not yet implemented.

### 20 Scenario Questions

1. Gemini times out: use local database search and return a clear fallback.
2. Gemini calls: never trust a product ID and validate it against PostgreSQL.
3. User has two carts: preserve ownership by JWT subject.
4. Two users compare the same product: records are shared but result access is not sensitive.
5. User asks for a cart action: require authentication.
6. User asks to buy: do not execute checkout; request explicit checkout confirmation.
7. Stock changes: recheck inventory during order creation.
8. Product is deleted: catalog lookup returns not found and agent handles it safely.
9. Conversation ID belongs to another user: return not found.
10. Browser has no WebGL: show catalog image.
11. Browser has WebXR: report capability only, then use the implemented 3D fallback until real AR is integrated.
12. API key is missing: disable Gemini and use fallback.
13. Database is unavailable: return a service error instead of fake products.
14. A malformed product ID appears: validate UUID and catalog existence.
15. Product quantity is invalid: use validation and stock checks.
16. Search returns no products: explain no exact match and suggest broader filters.
17. User wants an HP laptop only: preserve category and use brand filtering.
18. User compares three products: use existing comparison logic and four-product limit.
19. Duplicate wishlist action: service prevents duplicate items.
20. Duplicate cart action: quantity is updated rather than creating duplicate cart item logic.

### 15 Technical Thinking Questions

1. Stateless JWT tradeoff: simple scaling, logout complexity.
2. Server-side tool allowlist: prevents unrestricted model behavior.
3. Database grounding: avoids hallucinated product facts.
4. Conversation record: supports persistence and auditability.
5. Lazy 3D: improves initial page loading.
6. WebXR: requires HTTPS and compatible hardware.
7. Postgres: relational integrity and filtering.
8. JPA update schema: convenient locally but production migrations are preferable.
9. DTOs: protect entity internals.
10. Hikari: connection pooling.
11. CORS: permits selected origins.
12. BCrypt: password verification with adaptive cost.
13. Spring Security: centralized authorization.
14. RestClient: bounded external HTTP calls.
15. STOMP broker: user and topic subscriptions.

### 10 Coding Questions

1. Add a new search filter by extending `SearchCriteria` and `AIProductSearchService`.
2. Add a new tool to `GeminiService` declarations and `AgentService` routing only.
3. Add a product DTO field by updating `ProductDtos` and `mapProduct`.
4. Protect an endpoint with `@PreAuthorize`.
5. Validate a UUID request with `@NotNull`.
6. Add a JPA uniqueness constraint with `@UniqueConstraint`.
7. Create a React lazy component with `lazy` and `Suspense`.
8. Detect WebGL by checking canvas contexts.
9. Add a user WebSocket destination with `/user/queue/...`.
10. Mock Gemini in a JUnit test instead of calling the external API.
