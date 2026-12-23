# Agentic AI Workflow

## Current Implementation

The assistant exposes a fixed allowlist of backend tools. Gemini may choose a tool name, but the server validates and executes only an implemented method. The model cannot execute SQL, shell commands, arbitrary Java methods, or unrestricted HTTP requests.

## Request Flow

1. The React assistant sends `POST /api/ai/agent` with a query and optional conversation ID.
2. `AgentController` obtains the authenticated JWT subject.
3. `AgentService` creates or loads a user-owned conversation.
4. `GeminiService` can select an allowlisted function for the query.
5. `AgentService` resolves the action using existing product, cart, wishlist, and order services.
6. Tool executions are logged with status and duration.
7. The response contains the answer, verified product DTOs, tool summaries, and suggested queries.

## Implemented Tools

- `searchProducts`
- `compareProducts`
- `checkStock` through product lookup
- `filterByBudget` through the budget workflow
- `getRecommendations`
- `addToCart`
- `addToWishlist`
- `getCartSummary`
- `getOrderStatus`
- `getSimilarProducts`

## Authorization and Limits

- Add-cart and add-wishlist actions require JWT authentication.
- Conversation records are isolated by user email.
- A maximum of 20 recent messages is loaded for memory context.
- Tool methods are fixed server-side methods.
- Purchases and payment actions are not automatic.
- Gemini calls have a 5-second connection and 10-second read timeout.

## Fallback

If Gemini or its API key is unavailable, `AIProductSearchService` uses local parsing and PostgreSQL catalog filtering. The frontend can also call the existing `/api/ai/search` fallback if the agent endpoint is unavailable.
