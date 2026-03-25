## Why
The user wants to build a basic URL shortener that handles creation of short aliases for long URLs and redirection. This serves to demonstrate the OpenSpec feature workflow.

## What Changes
- Set up a Java, Spring Boot, and Gradle project.
- Implement an in-memory data store for URL mapping.
- Implement a POST endpoint to create a 7-character alias.
- Implement a GET endpoint to redirect an alias to the original URL.
- Implement error handling for non-existent aliases (404 Not Found).

## Capabilities

### New Capabilities
- `shorten-url`: Specifies the creation endpoint and alias generation logic.
- `redirect-url`: Specifies the lookup and redirection endpoint.

### Modified Capabilities
None

## Impact
- New Java Spring Boot project files.
- New Controller, Service, and Data Transfer Object components.
