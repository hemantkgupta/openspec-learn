## Context
The application MVP used `UUID.randomUUID().substring(0, 7)`. While simple, UUID substrings are not guaranteed to be unique and scale poorly. We are introducing a Twitter-Snowflake-inspired 64-bit integer ID generator.

## Goals / Non-Goals

**Goals:**
- Implement a 64-bit ID generator consisting of a 41-bit timestamp, 10-bit machine/worker ID, and a 12-bit sequence.
- Convert the 64-bit IDs into heavily compressed Base62 alphanumeric strings to keep URLs short.
- Fit naturally into the existing `UrlService` without breaking the core Map mechanics.

**Non-Goals:**
- Implementing a full ZooKeeper/Redis coordination system for the 10-bit worker ID (we will arbitrarily assign `workerId=1` for this standalone application demo).

## Decisions
- **Custom Java Class over Library**: We will write a lightweight `SnowflakeIdGenerator` class directly into our project rather than importing an external heavyweight library. It avoids licensing hurdles and keeps our dependencies clean.
- **Base62 Translation**: Base62 (`[0-9A-Za-z]`) provides maximum alphanumeric packing. We will use a dedicated `Base62Encoder` utility class to convert the numeric ID into the string alias.

## Risks / Trade-offs
- **Clock Backwards Extrapolation** → Snowflake generators crash if the system clock runs backward. 
  - *Mitigation*: The generator logic will throw an explicit `IllegalStateException` preventing duplicate ID generation if `System.currentTimeMillis()` reports an earlier time than the last generation point.
