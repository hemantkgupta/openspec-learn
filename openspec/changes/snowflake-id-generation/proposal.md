## Why
The current URL shortener relies on taking a 7-character substring of `UUID.randomUUID()`. While this allowed rapid MVP development, it is mathematically collision-prone at scale. Replacing this with a Snowflake-style ID generator guarantees uniqueness in distributed systems, and encoding it correctly into Base62 ensures it fits within a short 7-character visual constraint.

## What Changes
- Implement a lightweight Snowflake ID generator configured with a recent custom epoch to keep IDs small.
- Implement a Base62 encoder to convert the 64-bit Snowflake long into a short string path.
- Update the URL mapping logic to use this new Base62 Snowflake ID instead of UUID substrings.

## Capabilities

### New Capabilities
None

### Modified Capabilities
- `shorten-url`: The alias generation mechanism will be fundamentally updated from random UUID substrings to deterministically unique Base62-encoded Snowflake IDs.

## Impact
- `UrlService.java`: Generation logic heavily modified.
- `UrlServiceTest.java`: Testing logic modified to expect Base62 logic rather than UUID behaviors.
