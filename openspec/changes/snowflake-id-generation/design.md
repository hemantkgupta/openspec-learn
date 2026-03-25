## Context
The application MVP used `UUID.randomUUID().substring(0, 7)`. While simple, UUID substrings are not guaranteed to be unique and scale poorly. A standard Twitter Snowflake is 64 bits, which requires up to 11 characters in Base62. To strictly guarantee our string never exceeds 7 characters, our mathematical maximum is `62^7 - 1`, which is effectively ~41.6 bits. We will design a custom 41-bit generator.

## Goals / Non-Goals

**Goals:**
- Implement a 41-bit ID generator consisting of a 31-bit timestamp (in SECONDS), a 4-bit machine/worker ID, and a 6-bit sequence.
- Convert the 41-bit integers into perfectly compressed Base62 aliases (max length 7).
- Fit naturally into the existing `UrlService` without breaking the core Map mechanics.

**Non-Goals:**
- Implementing a full ZooKeeper/Redis coordination system for the 10-bit worker ID (we will arbitrarily assign `workerId=1` for this standalone application demo).

## Decisions
- **Custom Java Class over Library**: We will write a lightweight `SnowflakeIdGenerator` class directly into our project rather than importing an external heavyweight library. It avoids licensing hurdles and keeps our dependencies clean.
- **Base62 Translation**: Base62 (`[0-9A-Za-z]`) provides maximum alphanumeric packing. We will use a dedicated `Base62Encoder` utility class to convert the numeric ID into the string alias.

## Risks / Trade-offs
- **Clock Backwards Extrapolation** → Snowflake generators crash if the system clock runs backward. 
  - *Mitigation*: The generator logic will throw an explicit `IllegalStateException` preventing duplicate ID generation if `System.currentTimeMillis()` reports an earlier time than the last generation point.
