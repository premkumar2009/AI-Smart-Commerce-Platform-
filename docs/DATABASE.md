# Database

## Main Tables

- `users`
- `categories`
- `products`
- `carts`
- `cart_items`
- `wishlists`
- `wishlist_items`
- `orders`
- `order_items`
- `reviews`
- `conversations`
- `chat_messages`
- `agent_executions`

## Relationships

- One user owns one cart and one wishlist.
- One user has many orders and reviews.
- One cart or wishlist has many items.
- An order has many order items.
- A category owns many products.
- A conversation belongs to one user and has many messages and agent executions.

## Schema Management

The project currently uses Hibernate `ddl-auto: update`. Production deployments should add versioned migrations before relying on production data.

## Uniqueness

Existing entities include unique constraints for user email and other catalog keys. Cart, wishlist, and review duplicate constraints should be strengthened with database constraints in a later migration.
