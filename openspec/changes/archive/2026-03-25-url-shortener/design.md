## Context
We are implementing a URL Shortener MVP to demonstrate the Fission-AI OpenSpec Agent workflow on a greenfield Java 21 Spring Boot project.

## Goals / Non-Goals

**Goals:**
- Provide a programmatic way to shorten URLs and redirect them.
- Store mapping data reliably for the duration of the application lifecycle.

**Non-Goals:**
- Persistent database storage (PostgreSQL/MySQL).
- User authentication and authorization.
- Custom vanity URL aliases.

## Decisions
- **Framework**: Spring Boot 3.x with Java 21 because it provides built-in Tomcat and rapid REST scaffolding.
- **Data Store**: `ConcurrentHashMap` inside a `@Service` singleton because it provides thread-safe in-memory operations with zero setup latency.
- **Alias Generation**: Substring of `UUID.randomUUID()` because it guarantees sufficient randomness for an MVP without needing a complex base62 encoding algorithm.

## Risks / Trade-offs
- **Data Loss on Restart** → The in-memory map will clear when the server restarts. This is acceptable for an MVP demonstration.
- **Alias Collision** → Substring UUIDs can theoretically collide. We are accepting this risk for the MVP scope due to the low volume of expected requests.
