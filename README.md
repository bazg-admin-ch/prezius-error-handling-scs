# prezius-error-handling-scs

Prezius Error Handling packages and configures the jEAP Error Handling Service for the Prezius system. It centralises message-processing failures and supports investigation, retries and manual resolution.

## Features

- Collect message-processing failure events from connected services.
- Resubmit failed messages using scheduled retries and retry backoff.
- Provide the jEAP service's interface for investigation and manual resolution.

## Build and usage

Use Java 25 and Maven. Run `mvn verify` from the repository root to build and test the service. The application entry point and user interface are supplied by the jEAP Error Handling Service dependency; there is no separate npm project in this repository.

Builds require access to the configured artifact repositories. Configure PostgreSQL, Kafka, authentication and the service environment before starting the executable JAR. The configuration under `src/main/resources` defines the Prezius-specific integration. The published source does not include a complete deployment environment.

## Contributions

This repository is published for transparency. We do not accept contributions from the public. See [CONTRIBUTING.md](CONTRIBUTING.md) for details.

## License

Licensed under the [Apache License 2.0](LICENSE).
See [third-party licenses](THIRD-PARTY-LICENSES.md) for dependency notices.
