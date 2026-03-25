## ADDED Requirements

### Requirement: Generate Short Alias
The system SHALL accept a valid HTTP POST request containing a `url` and return a randomly generated 7-character string alias.

#### Scenario: Successful URL submission
- **WHEN** the user submits a POST request to `/api/v1/shorten` with a valid JSON body `{"url": "https://example.com"}`
- **THEN** the system returns a 200 OK status containing `{"shortUrl": "http://localhost:8080/{alias}"}`
