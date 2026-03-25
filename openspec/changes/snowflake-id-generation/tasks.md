## 1. Core Utilities

- [x] 1.1 Create `SnowflakeIdGenerator.java` configured for 41-bit logic (31-bit seconds timestamp, 4-bit node ID, 6-bit sequence)
- [x] 1.2 Create `Base62Encoder.java` to format the 41-bit long into an alphanumeric URL-safe string

## 2. Refactoring Existing Logic

- [x] 2.1 Refactor `UrlService.java` to instantiate and use `SnowflakeIdGenerator` + `Base62Encoder` instead of substrings of UUIDs

## 3. Testing Validation

- [x] 3.1 Update `UrlServiceTest.java` to assert Base62/Snowflake logic constraints rather than exact 7-char arbitrary length constraints
- [x] 3.2 Verify the backend compiles and tests pass via Gradle
- [x] 3.3 Write JUnit tests confirming Base62Encoder converts 41-bit ceiling limits correctly
- [x] 3.4 Write JUnit tests for SnowflakeIdGenerator to explicitly safeguard against backward clock skew
- [x] 3.5 Run `./gradlew test` and pipe outputs to an `evidence.log`
