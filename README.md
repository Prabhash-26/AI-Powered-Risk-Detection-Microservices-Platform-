# AI-Powered Risk Detection Microservices Platform

This project reconstructs an event-driven risk analysis platform with separate services for ingestion and analysis.

## Architecture

- `shared`: common event contracts and domain classes
- `ingestion-service`: receives risk signals, stores outbox records, and emits events
- `analysis-service`: consumes events, evaluates strategies, and returns decisions

## Patterns Included

- Transactional outbox
- Retry-friendly event publishing contract
- Strategy pattern for risk scoring
- Repository abstraction
- Test-first friendly service design

