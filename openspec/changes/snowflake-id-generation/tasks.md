## 1. Core Utilities

- [ ] 1.1 Create `SnowflakeIdGenerator.java` configuring a custom modern epoch, 10-bit node ID, and bit-shifting logic
- [ ] 1.2 Create `Base62Encoder.java` to format the 64-bit long into an alphanumeric URL-safe string

## 2. Refactoring Existing Logic

- [ ] 2.1 Refactor `UrlService.java` to instantiate and use `SnowflakeIdGenerator` + `Base62Encoder` instead of substrings of UUIDs

## 3. Testing Validation

- [ ] 3.1 Update `UrlServiceTest.java` to assert Base62/Snowflake logic constraints rather than exact 7-char arbitrary length constraints
- [ ] 3.2 Verify the backend compiles and tests pass via Gradle
