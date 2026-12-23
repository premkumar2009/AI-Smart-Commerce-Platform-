# ShopSense AI – Existing Project Audit

**Audit date:** 2026-12-23

## Executive Summary

ShopSense AI is an existing React + Spring Boot commerce application with a catalog, JWT authentication, carts, wishlist, checkout, orders, reviews, comparison, and a basic AI-assisted product search experience. The frontend and backend are organized clearly enough for incremental improvement, but the project is not yet an agentic commerce platform.

The Gemini integration makes real LLM calls when `GEMINI_API_KEY` is configured. However, it currently returns only search criteria. It does not use a tool registry, function calling, conversation state, product references, or authorized backend actions.

## Architecture

### Frontend

- React 19, TypeScript, Vite
- React Router 7
- Shared commerce state in `src/context/CommerceContext.tsx`
- Typed API calls in `src/services/productService.ts`
- Routes are defined in `src/main.tsx`
- The main product and AI routes are under `src/pages/StorePages.tsx` and `src/pages/AiPages.tsx`

### Backend

- Java 21 and Spring Boot 3.5.5
- Controller → Service → Repository → Entity layering
- Spring Security with JWT and role authorities
- Spring Data JPA with Hibernate
- PostgreSQL for normal execution
- H2 dependency is present for tests or alternate profiles
- Springdoc OpenAPI dependency is configured

### Infrastructure

- Docker and Docker Compose are provided
- PostgreSQL 16 is used in Compose
- Docker images exist for the frontend and backend
- No GitHub Actions workflow is present

## Frontend Audit

Implemented pages and flows include:

- Storefront
- Product catalog and category pages
- Product details
- Search
- Cart and wishlist
- Checkout and order history
- Reviews
- Product comparison
- Budget builder
- AI assistant
- Login and registration
- Admin dashboard

Main risks:

- The Vite proxy previously targeted port `8081`, while local Spring Boot uses `8080`; this has now been corrected.
- The production Docker API URL is configured for `127.0.0.1:8081` and does not describe a remote deployment correctly.
- The frontend has no test runner or test files.
- There is no explicit loading, retry, conversation, 3D, or WebXR component.
- API errors are partly handled locally and would benefit from a shared error boundary and toast system.

## Backend Audit

### Controllers

- `AuthController`
- `AIController`
- `CartController`
- `CategoryController`
- `OrderController`
- `ProductController`
- `ReviewController`
- `WishlistController`

### Core Services

- `AIProductSearchService`
- `GeminiService`
- `ProductService`
- `CartService`
- `WishlistService`
- `OrderService`
- `ReviewService`
- `CategoryService`
- `AuthService`

### REST API Surface

Public and authenticated routes cover authentication, catalog browsing, cart, wishlist, orders, reviews, AI search, recommendations, similar products, comparison, and budget bundles. Product/category mutations and admin order listing require the `ADMIN` role.

## Database Relationships

- User 1:1 Cart
- User 1:1 Wishlist
- User 1:N Orders
- User 1:N Reviews
- Cart 1:N CartItems
- Wishlist 1:N WishlistItems
- Order 1:N OrderItems
- Category 1:N Products
- Product 1:N CartItems, WishlistItems, OrderItems, and Reviews

Indexes exist for product, category, user, and review fields. There are no explicit database migrations; Hibernate `ddl-auto: update` manages the schema.

Missing entities or relationships:

- Conversation
- ChatMessage
- AgentExecution
- Notification
- Product3DModel
- ProductVariant

## Authentication and Authorization

The application uses stateless JWT authentication and BCrypt password hashing.

- Default JWT expiry is 120 minutes
- JWT subject is the user's email
- JWT contains a role claim
- Spring Security creates `ROLE_<role>` authorities
- Cart, wishlist, order, review, and mutating operations are protected
- Product/category mutations and admin order listing require `ADMIN`

Gaps:

- Logout is frontend-only; no server-side token revocation is implemented
- No refresh-token flow exists
- No password reset or email verification exists
- Demo admin credentials are environment-insecure if enabled outside development
- Demo credentials may be created during application startup

## Gemini AI Audit

Gemini integration is real, not a simulated response:

- `GeminiService` calls Google's Gemini REST API through `RestClient`
- The current model identifier is `gemini-2.0-flash`
- The call is active only when `GEMINI_API_KEY` is non-empty
- Gemini receives a prompt and extracts search criteria JSON
- Returned product records still come from PostgreSQL
- Gemini failures fall back to local keyword parsing

This is search assistance, not an agentic workflow:

- No function/tool declarations
- No tool execution loop
- No structured action authorization
- No conversation ID or persistent memory
- No model-visible cart, order, wishlist, or stock tool
- No timeout, retry limit, circuit breaker, or execution log
- No LLM comparison summary generated from verified product rows

## Recommendation and Search Algorithms

- Database search filters category, budget, brand, rating, stock, and keywords
- Similar-product scoring combines category, brand, material, color, tags, name, and rating
- Comparison scoring combines price, rating, review count, and stock
- Budget bundling selects catalog products and sums real prices
- Gemini only converts a natural-language request into filtering criteria

## Existing Test Coverage

Only one backend test class is present, with tests for:

- Null AI query handling
- Gemini criteria extraction and database filtering
- Gemini JSON code-fence and quote sanitization

Missing:

- Frontend tests
- Controller integration tests
- MockMvc security tests
- Cart, wishlist, checkout, and order tests
- Conversation and agent-tool tests
- WebSocket tests
- 3D and WebXR browser tests

## Security and Configuration Findings

- API keys must remain in backend environment variables
- `.env` is excluded by `.gitignore` and no committed secret should be added
- A development JWT secret is configured by default
- Docker Compose does not pass `GEMINI_API_KEY` into the backend
- Demo seeding and credentials should be restricted to a development profile
- CORS is configurable but should be restricted to explicit production origins
- Uploaded-image support is not implemented

## Performance and Maintainability Findings

- Product type lookup scans category product lists
- Search filtering is flexible but lacks dedicated PostgreSQL full-text indexes
- Demo seeding is startup-driven and needs stronger idempotency controls
- There is frontend duplication around assistant and search fallback behavior
- Unsplash seed URLs introduce external runtime dependencies
- AI, catalog, and demonstration search logic are concentrated in large services

## Missing or Incomplete Features

- Persistent AI conversations
- Agent tools and tool authorization
- RAG grounding beyond direct database search
- pgvector or embeddings
- Three.js and React Three Fiber
- WebXR/AR
- WebSocket notifications
- Voice and image search
- Conversation history UI
- Server-side logout/revocation
- Refresh tokens
- Database migrations
- Inventory reservation and concurrent stock protection
- Payment provider integration
- Profile management
- GitHub Actions CI
- Frontend tests
- Production environment documentation
- Complete API and database documentation

## Dependency Compatibility

- Frontend is based on React 19 and Vite 8
- Backend is Java 21 and Spring Boot 3.5.5
- React Three Fiber must be selected in versions compatible with React 19
- Spring WebSocket support can be added as a native Spring dependency
- Gemini can remain RestClient-based; a framework migration is not required
- OpenAPI support is already available

## Implementation Plan

1. Add a real agent tool registry and structured tool contracts.
2. Add Gemini unavailable fallback and configurable Gemini call settings.
3. Add conversation, message, agent execution, and 3D model entities and repositories.
4. Implement persistent conversation context and user-specific authorization.
5. Implement a grounded product retrieval and recommendation workflow.
6. Improve the frontend assistant into a conversation with action summaries.
7. Add a procedural Three.js viewer with lazy loading and image fallback.
8. Add honest WebXR capability detection and AR fallback guidance.
9. Add WebSocket notifications and authenticated user channels.
10. Add voice/image search when browser/provider prerequisites are available.
11. Add transactional stock protection and unique constraints.
12. Add JUnit, MockMvc, Vitest, and browser smoke coverage where practical.
13. Add CI, deployment, and environment documentation.
14. Run the complete verification suite and document only verified capabilities.
