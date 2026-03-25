## 1. Project Initialization

- [x] 1.1 Scaffold the Spring Boot Gradle project in `src/` directory
- [x] 1.2 Update application properties natively if required

## 2. Core Logic

- [x] 2.1 Create the `UrlDto` class for JSON mapping (url, shortUrl)
- [x] 2.2 Create `UrlService` with `ConcurrentHashMap` data store and 7-char random shortUrl generator
- [x] 2.3 Create `UrlController` exposing `POST /api/v1/shorten`
- [x] 2.4 Add `GET /{shortUrl}` redirection logic to `UrlController`

## 3. Verification

- [x] 3.1 Verify the backend compiles successfully via Gradle

## 4. Testing (Added Iteratively)

- [x] 4.1 Write JUnit 5 unit tests verifying `UrlService` alias generation
- [x] 4.2 Write Spring `MockMvc` integration tests for `UrlController` based on the Scenarios in `specs/shorten-url/spec.md`
- [x] 4.3 Run Gradle test and output the logs to 'evidence.log'
