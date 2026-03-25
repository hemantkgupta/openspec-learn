## ADDED Requirements

### Requirement: Redirect to Original URL
The system SHALL accept an HTTP GET request to `/{alias}` and respond with an HTTP 302 redirect to the original stored URL.

#### Scenario: Successful redirection
- **WHEN** the user navigates to `http://localhost:8080/{alias}` and the alias exists in the store
- **THEN** the system returns a 302 Found status with the `Location` header set to the original URL

#### Scenario: Alias not found
- **WHEN** the user navigates to `http://localhost:8080/{alias}` and the alias does NOT exist
- **THEN** the system returns a 404 Not Found status
