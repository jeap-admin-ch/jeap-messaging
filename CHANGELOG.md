# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.0.0/), and this project adheres
to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [19.63.0] - 2026-12-31

### Changed
- Update parent from 15.9.0 to 15.9.1
- update jeap-spring-boot-roles-anywhere-starter from 3.93.0 to 3.94.0
- update jeap-crypto from 11.57.0 to 11.58.0
- update jeap-spring-boot-vault-starter from 25.57.0 to 25.58.0

## [19.62.0] - 2026-12-30

### Changed
- Update parent from 15.8.0 to 15.9.0
- update jeap-spring-boot-roles-anywhere-starter from 3.92.0 to 3.93.0
- update jeap-crypto from 11.56.0 to 11.57.0
- update jeap-spring-boot-vault-starter from 25.56.0 to 25.57.0

## [19.61.0] - 2026-12-29

### Changed
- Update parent from 15.7.0 to 15.8.0
- update jeap-spring-boot-roles-anywhere-starter from 3.91.0 to 3.92.0
- update jeap-crypto from 11.55.0 to 11.56.0
- update jeap-spring-boot-vault-starter from 25.55.0 to 25.56.0

## [19.60.0] - 2026-12-29

### Changed
- Update parent from 15.6.0 to 15.7.0
- update jeap-spring-boot-roles-anywhere-starter from 3.90.0 to 3.91.0
- update jeap-crypto from 11.54.0 to 11.55.0
- update jeap-spring-boot-vault-starter from 25.54.0 to 25.55.0

## [19.59.0] - 2026-12-26

### Changed
- Update parent from 15.5.0 to 15.6.0
- update jeap-spring-boot-roles-anywhere-starter from 3.89.0 to 3.90.0
- update jeap-crypto from 11.53.1 to 11.54.0
- update jeap-spring-boot-vault-starter from 25.53.1 to 25.54.0

## [19.58.0] - 2026-12-22

### Changed
- Update parent from 15.4.1 to 15.5.0
- update jeap-spring-boot-roles-anywhere-starter from 3.88.0 to 3.89.0
- update jeap-crypto from 11.52.0 to 11.53.1
- No changes. Republished to fix a missing artifact in the previous release.

## [19.57.0] - 2026-12-21

### Changed
- Update parent from 15.3.0 to 15.4.1
- update jeap-spring-boot-roles-anywhere-starter from 3.87.0 to 3.88.0
- update jeap-crypto from 11.51.0 to 11.52.0
- update jeap-spring-boot-vault-starter from 25.51.0 to 25.52.0

## [19.56.0] - 2026-12-19

### Changed
- Update parent from 15.2.0 to 15.3.0
- update jeap-spring-boot-roles-anywhere-starter from 3.86.0 to 3.87.0
- update jeap-crypto from 11.50.0 to 11.51.0
- update jeap-spring-boot-vault-starter from 25.50.0 to 25.51.0

## [19.55.1] - 2026-12-18
### Fixed
- Fixed flaky encryption integration tests in `jeap-messaging-confluent-schema-registry`: poll until records arrive instead of a single short poll

## [19.55.0] - 2026-12-18

### Changed
- Update parent from 15.1.1 to 15.2.0
- update jeap-spring-boot-roles-anywhere-starter from 3.85.0 to 3.86.0
- update jeap-crypto from 11.49.0 to 11.50.0
- update jeap-spring-boot-vault-starter from 25.49.0 to 25.50.0

## [19.54.0] - 2026-12-17
### Changed
- update jeap-crypto from 11.48.0 to 11.49.0
- Improved the validation of Vault key references: the secret engine path and the key name may contain letters, digits, `_`, `-` and `.`, with path segments separated by a single `/`. The path and the key name are each limited to 512 characters. Other secret engine paths and key names are no longer supported, neither in the configuration nor when decrypting existing data.
- Vault key references are now validated when they are created, e.g. from the configuration at application startup.
- Key references and key provider ids that are not valid are no longer included in exception messages.

## [19.53.0] - 2026-12-16

### Changed
- Update parent from 15.1.0 to 15.1.1
- update jeap-spring-boot-roles-anywhere-starter from 3.84.0 to 3.85.0
- update jeap-crypto from 11.47.0 to 11.48.0
- update jeap-spring-boot-vault-starter from 25.48.0 to 25.49.0

## [19.52.0] - 2026-12-16

### Changed
- The Glue serializer fails with an explanatory `IllegalStateException` instead of a `NullPointerException` if a value of
  an encrypted message type is serialized without record headers.
- Documented the rotation of the publisher certificate and that encryption requires record headers.

## [19.51.0] - 2026-12-15

### Changed
- Update parent from 15.0.0 to 15.1.0
- update jeap-spring-boot-roles-anywhere-starter from 3.83.0 to 3.84.0
- update jeap-crypto from 11.46.1 to 11.47.0
- update jeap-spring-boot-vault-starter from 25.47.1 to 25.48.0

## [19.50.1] - 2026-12-15
### Changed
- update jeap-crypto from 11.46.0 to 11.46.1
- update jeap-spring-boot-vault-starter from 25.47.0 to 25.47.1
- security-starter: read the client id of access tokens from the claims `client_id`, `azp` and `clientId` (in this order) instead of from `clientId` only. `JeapAuthenticationToken.getClientId()` and the log messages about tokens without an audience now also provide the client id for user tokens issued by Keycloak.
- security-starter: the log message about a token with a non-matching audience now identifies the token (issuer, subject, client id, context, audience).

## [19.50.0] - 2026-12-12

### Changed
- Update parent from 14.1.0 to 15.0.0
- update jeap-crypto from 11.45.0 to 11.46.0
- update jeap-spring-boot-vault-starter from 25.46.0 to 25.47.0
- update jeap-spring-boot-roles-anywhere-starter from 3.82.0 to 3.83.0

## [19.49.0] - 2026-12-11
### Changed
- update jeap-crypto from 11.44.0 to 11.45.0
- update jeap-spring-boot-vault-starter from 25.45.0 to 25.46.0
- security-starter: suppress Bearer authentication error descriptions by default (`suppress-error-description: false` opts out); retain suppressed diagnostics at DEBUG when INFO failure logging is disabled (ALVA-486).

## [19.48.0] - 2026-12-11

### Changed
- Update parent from 14.0.0 to 14.1.0
- update jeap-spring-boot-roles-anywhere-starter from 3.81.0 to 3.82.0
- update jeap-crypto from 11.43.0 to 11.44.0
- update jeap-spring-boot-vault-starter from 25.44.0 to 25.45.0

## [19.47.0] - 2026-12-10

### Changed
- Update parent from 13.5.0 to 14.0.0
- update jeap-spring-boot-roles-anywhere-starter from 3.80.0 to 3.81.0
- update jeap-crypto from 11.42.1 to 11.43.0
- update jeap-spring-boot-vault-starter from 25.43.2 to 25.44.0

## [19.46.2] - 2026-12-10
### Changed
- update jeap-crypto from 11.42.0 to 11.42.1
- update jeap-spring-boot-vault-starter from 25.43.0 to 25.43.1
- postgresql-aws-starter: avoid an additional DB roundtrip per NULL parameter without SQL type (JEAP-7981) by
  setting `spring.jdbc.getParameterType.ignore=true` (Spring does not detect the PostgreSQL driver behind the
  AWS JDBC Wrapper)
- update jeap-spring-boot-vault-starter from 25.43.1 to 25.43.2
- postgresql-aws-starter: fix Sonar code smell (empty methods) in the NullParameterRoundtripProbe test helper

## [19.46.1] - 2026-12-09

### Changed
- Refactor `CertificateHelperTest` so that the lambdas passed to `assertThrows` contain a single invocation

## [19.46.0] - 2026-12-09

### Changed
- Update parent from 13.4.0 to 13.5.0
- update jeap-spring-boot-roles-anywhere-starter from 3.79.0 to 3.80.0
- update jeap-crypto from 11.41.0 to 11.42.0
- update jeap-spring-boot-vault-starter from 25.42.0 to 25.43.0

## [19.45.0] - 2026-12-09

### Changed
- Message signing: the certificates of a subscriber certificate chain can now be configured in any order, the chain is
  ordered by issuer/subject relationship before validation
- Message signing: an entry of a subscriber certificate chain can contain several certificates, e.g. a PEM bundle of
  the intermediate and the root certificate

## [19.44.0] - 2026-12-08

### Changed
- Update parent from 13.3.0 to 13.4.0
- update jeap-crypto from 11.40.0 to 11.41.0
- update jeap-spring-boot-vault-starter from 25.41.0 to 25.42.0
- update jeap-spring-boot-roles-anywhere-starter from 3.78.0 to 3.79.0

## [19.43.1] - 2026-12-07

### Fixed
- jeap-messaging-avro-maven-plugin: when deploying message type artifacts, also treat Nexus rejecting the upload with a
  bare "HTTP Status: 409" as an already deployed artifact instead of failing the build

## [19.43.0] - 2026-12-07

### Changed
- Update parent from 13.2.0 to 13.3.0
- update jeap-spring-boot-roles-anywhere-starter from 3.77.0 to 3.78.0
- 
- update jeap-crypto from 11.39.0 to 11.40.0
- update jeap-spring-boot-vault-starter from 25.40.0 to 25.41.0

## [19.42.0] - 2026-12-05

### Changed
- Update parent from 13.1.0 to 13.2.0
- update jeap-spring-boot-roles-anywhere-starter from 3.76.0 to 3.77.0
- update jeap-crypto from 11.38.0 to 11.39.0
- update jeap-spring-boot-vault-starter from 25.39.0 to 25.40.0

## [19.41.0] - 2026-12-04

### Changed
- Update parent from 13.0.0 to 13.1.0
- update jeap-spring-boot-roles-anywhere-starter from 3.75.0 to 3.76.0
- update jeap-crypto from 11.37.0 to 11.38.0
- update jeap-spring-boot-vault-starter from 25.38.0 to 25.39.0

## [19.40.0] - 2026-12-03

### Changed
- Update parent from 12.0.1 to 13.0.0
- update jeap-spring-boot-roles-anywhere-starter from 3.74.0 to 3.75.0
- update jeap-crypto from 11.36.0 to 11.37.0
- update jeap-spring-boot-vault-starter from 25.37.0 to 25.38.0
- Security starter IT support (`jeap-spring-boot-security-starter-it`): depend on `io.rest-assured:json-path-gpath`
  explicitly, as REST Assured 7 no longer brings a JSON path engine along with `rest-assured`.

### Fixed
- jeap-messaging-avro-maven-plugin: when deploying message type artifacts, treat Nexus rejecting the upload with a bare
  "HTTP Status: 400" as an already deployed artifact instead of failing the build, so the remaining types still get
  published

## [19.39.0] - 2026-12-02

### Added
- The `jeap_messaging_total` metric has a new `encrypted` (`0`/`1`) tag, so it shows per message type whether
  messages are sent and received encrypted

### Changed
- `KafkaMessagingMetrics.incrementSend` and `incrementConsume` take an additional `encrypted` parameter

## [19.38.0] - 2026-12-01

### Changed
- Update parent from 12.0.0 to 12.0.1
- Publish releases to Maven Central again
- update jeap-spring-boot-roles-anywhere-starter from 3.73.0 to 3.74.0
- update jeap-crypto from 11.35.0 to 11.36.0
- update jeap-spring-boot-vault-starter from 25.35.0 to 25.37.0

## [19.37.0] - 2026-11-25

### Changed
- Update parent from 11.17.0 to 12.0.0
- update jeap-spring-boot-roles-anywhere-starter from 3.72.0 to 3.73.0
- update jeap-crypto from 11.34.0 to 11.35.0
- update jeap-spring-boot-vault-starter from 25.34.0 to 25.35.0
- Application starter: adapt the reverse proxy defaults to Spring Boot 4.2. The forwarded header strategy now
  defaults to `server.request.header.forwarded.strategy=web-server` (replacing the deprecated
  `server.forward-headers-strategy=NATIVE`), and only if the application sets neither of the two properties itself,
  so an application's own setting of either property is respected (Spring Boot refuses to start if both are set).
  The `server.tomcat.use-relative-redirects=true` default was dropped, as Spring Boot defaults to relative redirects.

## [19.36.0] - 2026-11-21

### Changed
- Update parent from 11.16.0 to 11.17.0
- update jeap-spring-boot-roles-anywhere-starter from 3.71.0 to 3.72.0
- update jeap-crypto from 11.33.0 to 11.34.0
- update jeap-spring-boot-vault-starter from 25.33.0 to 25.34.0

## [19.35.0] - 2026-11-19

### Changed
- Update parent from 11.15.0 to 11.16.0
- update jeap-spring-boot-roles-anywhere-starter from 3.70.0 to 3.71.0
- update jeap-crypto from 11.32.0 to 11.33.0
- update jeap-spring-boot-vault-starter from 25.32.0 to 25.33.0

## [19.34.0] - 2026-11-17

### Changed
- Update parent from 11.14.0 to 11.15.0
- update jeap-spring-boot-roles-anywhere-starter from 3.69.0 to 3.70.0
- update jeap-crypto from 11.31.0 to 11.32.0
- update jeap-spring-boot-vault-starter from 25.31.0 to 25.32.0

## [19.33.1] - 2026-11-16

### Added
- How-to guides under `docs/how-tos/` for integrating Kafka into a service, declaring message contracts,
  using the idempotent message handler, configuring error handling, updating the message type registry,
  enabling message signing, switching from Confluent to AWS Glue + MSK IAM authentication, and evolving
  a self-consumed message type

## [19.33.0] - 2026-11-14

### Changed
- Update parent from 11.13.0 to 11.14.0
- update jeap-spring-boot-roles-anywhere-starter from 3.68.0 to 3.69.0
- update jeap-crypto from 11.30.0 to 11.31.0
- update jeap-spring-boot-vault-starter from 25.30.0 to 25.31.0

## [19.32.0] - 2026-11-10

### Changed
- Update parent from 11.12.0 to 11.13.0
- update jeap-spring-boot-roles-anywhere-starter from 3.67.0 to 3.68.0
- update jeap-crypto from 11.29.0 to 11.30.0
- update jeap-spring-boot-vault-starter from 25.29.0 to 25.30.0

## [19.31.0] - 2026-11-09

### Changed
- Update parent from 11.11.0 to 11.12.0
- update jeap-spring-boot-roles-anywhere-starter from 3.66.0 to 3.67.0
- update jeap-crypto from 11.28.0 to 11.29.0
- update jeap-spring-boot-vault-starter from 25.28.0 to 25.29.0

## [19.30.0] - 2026-11-04

### Changed
- Message type registry verifier compares existing schema files by the schema they define: comments,
  documentation and formatting may change, schema changes are still rejected
- Unused-import check of the message type registry verifier no longer depends on comments or formatting
- Message type registry verifier reports changed common files and changed message type schemas in one run

### Fixed
- Lexical errors in Avro IDL files (e.g. an unterminated comment or an invalid unicode escape such as a Windows path
  in a comment) are reported as parse errors instead of aborting the build

## [19.29.0] - 2026-11-03

### Changed
- Update parent from 11.10.0 to 11.11.0
- update jeap-spring-boot-roles-anywhere-starter from 3.65.0 to 3.66.0
- update jeap-crypto from 11.27.0 to 11.28.0
- update jeap-spring-boot-vault-starter from 25.27.0 to 25.28.0

## [19.28.0] - 2026-11-03

### Changed
- Update parent from 11.9.2 to 11.10.0
- update jeap-spring-boot-roles-anywhere-starter from 3.64.0 to 3.65.0
- update jeap-crypto from 11.26.0 to 11.27.0
- update jeap-spring-boot-vault-starter from 25.26.0 to 25.27.0

## [19.27.0] - 2026-10-31

### Changed
- Update parent from 11.9.1 to 11.9.2
- update jeap-spring-boot-roles-anywhere-starter from 3.63.0 to 3.64.0
- update jeap-crypto from 11.25.0 to 11.26.0
- update jeap-spring-boot-vault-starter from 25.25.0 to 25.26.0

## [19.26.0] - 2026-10-28

### Changed
- Update parent from 11.9.0 to 11.9.1
- update jeap-spring-boot-roles-anywhere-starter from 3.62.0 to 3.63.0
- update jeap-crypto from 11.24.0 to 11.25.0
- update jeap-spring-boot-vault-starter from 25.24.0 to 25.25.0

## [19.25.0] - 2026-10-27

### Changed
- Update parent from 11.8.1 to 11.9.0
- update jeap-spring-boot-roles-anywhere-starter from 3.61.0 to 3.62.0
- update jeap-crypto from 11.23.0 to 11.24.0
- update jeap-spring-boot-vault-starter from 25.23.0 to 25.24.0

## [19.24.0] - 2026-10-27

### Changed
- Update parent from 11.8.0 to 11.8.1
- update jeap-spring-boot-roles-anywhere-starter from 3.60.0 to 3.61.0
- update jeap-crypto from 11.22.0 to 11.23.0
- update jeap-spring-boot-vault-starter from 25.22.0 to 25.23.0

## [19.23.0] - 2026-10-27

### Changed
- Classify a database failover with the AWS Advanced JDBC Wrapper (`SQLException` with SQLState `08S02`) as
  `TEMPORARY`, also when it is wrapped, e.g. in a `DataAccessResourceFailureException`.

## [19.22.0] - 2026-10-26

### Changed
- Update parent from 11.7.0 to 11.8.0
- update jeap-spring-boot-roles-anywhere-starter from 3.59.0 to 3.60.0
- update jeap-crypto from 11.21.0 to 11.22.0
- update jeap-spring-boot-vault-starter from 25.21.0 to 25.22.0

## [19.21.0] - 2026-10-24

### Changed
- Update parent from 11.6.0 to 11.7.0
- update jeap-crypto from 11.20.0 to 11.21.0
- update jeap-spring-boot-vault-starter from 25.20.0 to 25.21.0
- update jeap-spring-boot-roles-anywhere-starter from 3.58.0 to 3.59.0

## [19.20.0] - 2026-10-20

### Changed
- Update parent from 11.5.0 to 11.6.0
- update jeap-spring-boot-roles-anywhere-starter from 3.57.0 to 3.58.0
- update jeap-crypto from 11.19.0 to 11.20.0
- update jeap-spring-boot-vault-starter from 25.19.0 to 25.20.0

## [19.19.0] - 2026-10-17

### Changed
- Update parent from 11.4.1 to 11.5.0
- update jeap-spring-boot-roles-anywhere-starter from 3.56.0 to 3.57.0
- update jeap-crypto from 11.18.0 to 11.19.0
- update jeap-spring-boot-vault-starter from 25.18.0 to 25.19.0

## [19.18.0] - 2026-10-15
### Changed
- update jeap-crypto from 11.17.0 to 11.18.0
- update jeap-spring-boot-vault-starter from 25.17.0 to 25.18.0
- Add the platform-independent `@RetryOnDatabaseFailover` annotation. Retryable failures remain
  limited to the supported AWS JDBC failover case.
- Deprecate `@RetryOnAwsJdbcFailover` in favor of `@RetryOnDatabaseFailover`; retain it as a
  compatibility alias with the same retry settings.

## [19.17.2] - 2026-10-15

### Changed
- Log failed subscriber certificate chain validation in `SubscriberCertificatesContainer` at debug instead of warn level, as these entries were noise rather than helpful.
- Log only the number of certificates at info level on `SubscriberCertificatesContainer` initialization; the certificate serial numbers are now logged at debug level.

## [19.17.1] - 2026-10-13

### Changed
- Consolidate error-handling documentation and configuration, preserve consumer safety guidance, and link service setup to the EHS documentation.

## [19.17.0] - 2026-10-13

### Changed
- Update parent from 11.4.0 to 11.4.1
- update jeap-spring-boot-roles-anywhere-starter from 3.55.0 to 3.56.0
- update jeap-crypto from 11.16.0 to 11.17.0
- update jeap-spring-boot-vault-starter from 25.16.0 to 25.17.0

## [19.16.0] - 2026-10-10

### Changed
- Update parent from 11.2.0 to 11.4.0
- update jeap-spring-boot-roles-anywhere-starter from 3.54.0 to 3.55.0
- update jeap-crypto from 11.15.0 to 11.16.0
- update jeap-spring-boot-vault-starter from 25.15.0 to 25.16.0

## [19.15.2] - 2026-10-08

### Fixed
- Removed the duplicated processing round cleanup in the contract annotation processors without changing their behaviour.

## [19.15.1] - 2026-10-07

### Fixed
- Clean up the contract annotation processors and the schema extraction without changing their behaviour: no longer catch `Error`, and reduce the complexity of the schema classfile and source readers.

## [19.15.0] - 2026-10-07

### Added
- Generate and upload Avro schemas with message contracts without executing message classes, avoiding registry access in the Message Contract Service. Schema generation and upload can be disabled independently.

## [19.14.0] - 2026-10-05

### Added
- Automatically classify known transient framework and jEAP exceptions as `TEMPORARY` for the Error Handling
  Service, with an `ExceptionTemporalityResolver` hook for application-specific classification.

## [19.13.0] - 2026-10-05

### Changed
- Update parent from 11.1.3 to 11.2.0
- update jeap-spring-boot-roles-anywhere-starter from 3.53.0 to 3.54.0
- update jeap-crypto from 11.14.0 to 11.15.0
- update jeap-spring-boot-vault-starter from 25.14.0 to 25.15.0

## [19.12.0] - 2026-10-01

### Changed
- Update parent from 11.1.2 to 11.1.3
- update jeap-spring-boot-roles-anywhere-starter from 3.52.0 to 3.53.0
- update jeap-crypto from 11.13.0 to 11.14.0
- update jeap-spring-boot-vault-starter from 25.13.0 to 25.14.0

## [19.11.0] - 2026-10-01

### Changed
- Update parent from 11.1.1 to 11.1.2
- update jeap-spring-boot-roles-anywhere-starter from 3.51.0 to 3.52.0
- update jeap-crypto from 11.12.0 to 11.13.0
- update jeap-spring-boot-vault-starter from 25.12.0 to 25.13.0

## [19.10.0] - 2026-09-29

### Changed
- Update parent from 11.1.0 to 11.1.1
- update jeap-spring-boot-roles-anywhere-starter from 3.50.0 to 3.51.0
- update jeap-crypto from 11.11.0 to 11.12.0
- update jeap-spring-boot-vault-starter from 25.11.0 to 25.12.0

## [19.9.0] - 2026-09-26

### Changed
- Update parent from 11.0.0 to 11.1.0
- update jeap-spring-boot-roles-anywhere-starter from 3.49.0 to 3.50.0
- update jeap-crypto from 11.10.0 to 11.11.0
- update jeap-spring-boot-vault-starter from 25.10.0 to 25.11.0

## [19.8.0] - 2026-09-24
### Changed
- update jeap-crypto from 11.9.0 to 11.10.0
- update jeap-spring-boot-vault-starter from 25.9.0 to 25.10.0
- Add configurable transaction retries for AWS JDBC Wrapper `FailoverSuccessSQLException` errors with SQL state
  `08S02`. Applications can opt in individual methods with `@RetryOnAwsJdbcFailover` or enable retries globally;
  every retryable top-level invocation gets a new transaction per attempt, existing `REQUIRED` transactions retain
  their atomicity, and unknown transaction outcomes are not retried.
- Retry failover errors only after observed rollback or transaction-begin failure; exclude committed attempts
  and uncertain completion outcomes, preserving checked-exception and `noRollbackFor` semantics.
- Preserve the original database failure when failover retry backoff is interrupted, attaching the interruption
  as a suppressed exception and retaining the thread's interrupt flag.
- Use the transaction context stack instead of a redundant nesting-depth counter.

## [19.7.0] - 2026-09-22

### Changed
- Update parent from 10.0.1 to 11.0.0
- update jeap-spring-boot-roles-anywhere-starter from 3.48.0 to 3.49.0
- update jeap-crypto from 11.8.0 to 11.9.0
- update jeap-spring-boot-vault-starter from 25.8.0 to 25.9.0

## [19.6.0] - 2026-09-22

### Changed
- Update parent from 9.7.1 to 10.0.1
- update jeap-spring-boot-roles-anywhere-starter from 3.46.0 to 3.48.0
- update jeap-crypto from 11.6.0 to 11.8.0
- Update parent from 10.0.0 to 10.0.1
- update jeap-spring-boot-vault-starter from 25.7.0 to 25.8.0

## [19.5.0] - 2026-09-17

### Changed
- Update parent from 9.6.2 to 9.7.1
- Update parent from 9.6.2 to 9.7.0
- update jeap-spring-boot-roles-anywhere-starter from 3.44.0 to 3.46.0
- update jeap-crypto from 11.4.0 to 11.6.0
- Update parent from 9.7.0 to 9.7.1
- update jeap-spring-boot-vault-starter from 25.5.0 to 25.6.0
- Configure the AWS JDBC Wrapper's HikariCP exception override so recoverable failover connections are not evicted.

## [19.4.0] - 2026-09-15

### Changed
- Update parent from 9.6.1 to 9.6.2
- update jeap-spring-boot-roles-anywhere-starter from 3.43.0 to 3.44.0
- update jeap-crypto from 11.3.0 to 11.4.0
- update jeap-spring-boot-vault-starter from 25.3.0 to 25.4.0

## [19.3.0] - 2026-09-15

### Changed
- Update parent from 9.6.0 to 9.6.1
- update jeap-spring-boot-roles-anywhere-starter from 3.42.0 to 3.43.0
- update jeap-crypto from 11.2.0 to 11.3.0
- update jeap-spring-boot-vault-starter from 25.2.0 to 25.3.0

## [19.2.0] - 2026-09-12

### Changed
- Update parent from 9.5.0 to 9.6.0
- update jeap-crypto from 11.1.0 to 11.2.0
- update jeap-spring-boot-vault-starter from 25.1.0 to 25.2.0
- update jeap-spring-boot-roles-anywhere-starter from 3.41.0 to 3.42.0

## [19.1.0] - 2026-09-11

### Changed
- Update parent from 9.4.2 to 9.5.0
- update jeap-spring-boot-roles-anywhere-starter from 3.40.0 to 3.41.0
- update jeap-crypto from 11.0.0 to 11.1.0
- update jeap-spring-boot-vault-starter from 25.0.0 to 25.1.0

## [19.0.0] - 2026-09-11
### Changed
- update jeap-crypto from 10.31.0 to 11.0.0
- update jeap-spring-boot-vault-starter from 24.33.0 to 25.0.0
- Default the AWS Advanced JDBC Wrapper dialect to `aurora-pg`, avoiding database-dialect auto-detection for Aurora
  PostgreSQL. Applications using standard RDS PostgreSQL must override
  `jeap.datasource.aws.wrapper.target-data-source-properties.wrapperDialect=rds-pg`.

## [18.14.0] - 2026-09-10

### Changed
- Update parent from 9.4.1 to 9.4.2
- update jeap-spring-boot-roles-anywhere-starter from 3.39.0 to 3.40.0
- update jeap-crypto from 10.30.0 to 10.31.0
- update jeap-spring-boot-vault-starter from 24.32.0 to 24.33.0

## [18.13.0] - 2026-09-09

### Changed
- Update parent from 9.4.0 to 9.4.1
- update jeap-spring-boot-roles-anywhere-starter from 3.38.0 to 3.39.0
- update jeap-crypto from 10.29.0 to 10.30.0
- update jeap-spring-boot-vault-starter from 24.31.0 to 24.32.0

## [18.12.0] - 2026-09-09
### Changed
- update jeap-crypto from 10.28.0 to 10.29.0
- update jeap-spring-boot-vault-starter from 24.30.0 to 24.31.0
- Optional local caching of token introspection responses, configurable per authorization server and independently
  of the introspection mode (`...introspection.cache.enabled`, `.maximum-size`, `.time-to-live`; disabled by default)
  and backed by Caffeine. Whether the introspection responses may be cached is up to the application: only the
  transparent introspection enriching a token is served from the cache, explicit validity checks
  (`JeapJwtIntrospection.isValid`) always query the introspection endpoint and update the cache with the result.
  Cached responses are unmodifiable, never outlive the token or the response's own `exp`, and are keyed by issuer,
  `jti` and a SHA-256 hash of the token value; tokens without `jti` are not cached. Applications can replace the
  default cache by providing a `JeapTokenIntrospectionCacheFactory` bean. Added a new metric for cache lookups:
  `jeap.security.token.introspection.cache.lookups` (tags `issuer`, `result`). For analyzing the caching behavior,
  cache lookups and changes of the cache content are logged on level `trace` of the logger
  `ch.admin.bit.jeap.security.resource.introspection`. Note that Caffeine on the classpath makes Spring Boot's cache
  auto-configuration select Caffeine for applications using `@EnableCaching` without an explicit `spring.cache.type`
  advising otherwise.

## [18.11.0] - 2026-09-09

### Changed
- Update parent from 9.3.0 to 9.4.0
- update jeap-spring-boot-roles-anywhere-starter from 3.37.0 to 3.38.0
- update jeap-crypto from 10.27.0 to 10.28.0
- update jeap-spring-boot-vault-starter from 24.29.0 to 24.30.0

## [18.10.1] - 2026-09-07

### Changed
- Exempt the framework-owned `ModulithPublicationProcessingFailedEvent` from producer contract validation.
- Clarify that source microservices still require retry/discard consumer contracts, checked by the enabled starter
  at startup.

## [18.10.0] - 2026-09-05

### Changed
- Update parent from 9.2.2 to 9.3.0
- update jeap-spring-boot-roles-anywhere-starter from 3.36.0 to 3.37.0
- update jeap-crypto from 10.26.0 to 10.27.0
- update jeap-spring-boot-vault-starter from 24.28.0 to 24.29.0

## [18.9.0] - 2026-09-03
### Changed
- update jeap-crypto from 10.25.0 to 10.26.0
- update jeap-spring-boot-vault-starter from 24.27.0 to 24.28.0
- Error responses from paths handled by `jeap-spring-boot-web-config-starter` now use
  `Cache-Control: no-store` instead of inheriting long-lived caching based on the request suffix.
  Cacheable responses now also emit standards-compliant HTTP dates in the `Expires` header.
- Resolve the built-in introspection conditions' fallback with `BindResult.orElseGet` instead of `orElse` so that the
  unboxed result is non-null by contract, addressing a SonarQube null-pointer finding. No behavior change.

## [18.8.0] - 2026-09-03

### Changed
- Update parent from 9.2.1 to 9.2.2
- update jeap-spring-boot-roles-anywhere-starter from 3.35.0 to 3.36.0
- update jeap-crypto from 10.24.0 to 10.25.0
- update jeap-spring-boot-vault-starter from 24.26.0 to 24.27.0

## [18.7.0] - 2026-09-02
### Changed
- update jeap-crypto from 10.23.0 to 10.24.0
- update jeap-spring-boot-vault-starter from 24.25.0 to 24.26.0
- `jeap.security.oauth2.resourceserver.strict-audience-validation` (`off`/`on`/`warn`, default `off`): with `on`,
  access tokens in the USER and SYS contexts without an `aud` claim are rejected instead of being treated as valid for
  every resource; `warn` keeps accepting them but logs a warning identifying the token as a migration aid. Tokens in the
  B2B context remain unchecked. `on` will become the default in a future release.
- `JwsBuilder.withEmptyAudience()` (security test support): mints a token with an explicitly empty `aud` claim
  (`"aud": []`), which Nimbus' `JWTClaimsSet` cannot express, to test how a resource server treats such tokens.
- Introspection mode `CUSTOM` now actually uses the `JeapJwtIntrospectionCondition` bean provided by the application:
  the built-in condition previously did not back off because it checked a wrong property key. A custom condition bean
  combined with any other introspection mode now fails the application startup with a descriptive error, as such a bean
  would not be used.
- `jeap.security.oauth2.resourceserver.b2b-gateway.jwks-connect-timeout-in-millis` and
  `...b2b-gateway.jwks-read-timeout-in-millis` are now applied when fetching the B2B gateway's JWKS. They were
  accepted but silently ignored, the defaults of 15000 ms being used instead.
- The token introspection client id (`...introspection.client-id`) is now optional: if not configured, the resource id
  (`resource-id`, defaulting to `spring.application.name`) is used, as Keycloak requires the introspection client id to
  be identical to the resource id.

## [18.6.0] - 2026-09-02

### Changed
- Update parent from 9.2.0 to 9.2.1
- update jeap-spring-boot-roles-anywhere-starter from 3.34.0 to 3.35.0
- update jeap-crypto from 10.22.0 to 10.23.0
- update jeap-spring-boot-vault-starter from 24.24.0 to 24.25.0

## [18.5.0] - 2026-08-29

### Changed
- Update parent from 9.1.0 to 9.2.0
- update jeap-spring-boot-roles-anywhere-starter from 3.33.1 to 3.34.0
- update jeap-crypto from 10.21.2 to 10.22.0
- update jeap-spring-boot-vault-starter from 24.23.1 to 24.24.0

## [18.4.3] - 2026-08-28
### Changed
- update jeap-crypto from 10.21.1 to 10.21.2
- Exclude both AWS SDK Apache HTTP clients when using the URL connection client.

## [18.4.2] - 2026-08-28
### Changed
- update jeap-crypto from 10.21.0 to 10.21.1
- update jeap-spring-boot-vault-starter from 24.23.0 to 24.23.1
- Exclude both AWS SDK Apache HTTP clients when using the URL connection client.

## [18.4.1] - 2026-08-28
### Changed
- update jeap-spring-boot-roles-anywhere-starter from 3.33.0 to 3.33.1

## [18.4.0] - 2026-08-27

### Changed
- Update parent from 9.0.3 to 9.1.0
- update jeap-spring-boot-roles-anywhere-starter from 3.32.0 to 3.33.0
- update jeap-crypto from 10.20.0 to 10.21.0
- update jeap-spring-boot-vault-starter from 24.22.0 to 24.23.0

## [18.3.0] - 2026-08-27

### Changed
- Update parent from 9.0.1 to 9.0.3
- update jeap-spring-boot-roles-anywhere-starter from 3.30.1 to 3.32.0
- update jeap-crypto from 10.19.2 to 10.20.0
- update jeap-spring-boot-vault-starter from 24.20.1 to 24.22.0
- Update parent from 9.0.2 to 9.0.3

## [18.2.2] - 2026-08-27
### Changed
- update jeap-spring-boot-roles-anywhere-starter from 3.30.0 to 3.30.1

## [18.2.1] - 2026-08-26

### Changed
- update jeap-crypto from 10.19.0 to 10.19.2

### Fixed
- Exclude the AWS SDK Apache 5 HTTP client when using the URL connection client.

## [18.2.0] - 2026-08-24

### Changed
- Migrate jEAP-owned JSON databinding to Jackson 3 and remove the unused AWS SDK v1 Glue dependency.

## [18.1.0] - 2026-08-22

### Changed
- Update parent from 9.0.0 to 9.0.1
- update jeap-spring-boot-roles-anywhere-starter from 3.29.0 to 3.30.0
- update jeap-crypto from 10.18.0 to 10.19.0
- update jeap-spring-boot-vault-starter from 24.19.0 to 24.20.0

## [18.0.0] - 2026-08-20

### Changed
- Update parent from 8.13.0 to 9.0.0, which updates Avro from 1.12.1 to 1.12.2
- Fix failing token introspection when a client id contains colons by URL-encoding the client id and secret before
  using them as basic auth credentials (see RFC 6749).
- Avro 1.12.2 only resolves classes from a schema when they are trusted, so jEAP Messaging installs an Avro
  `ClassSecurityValidator` whitelist. Trusted are the Avro generated types in `ch.admin.bit.jeap` and - as long as
  nothing is configured - in `ch.admin`, the common JDK collection and value types (`UUID`, `java.time`, the legacy
  `java.util.Date` / `java.sql` date types) that a schema can reference via `java-class` / `java-key-class`, and
  whatever `jeap.messaging.avro.trusted-packages` / `jeap.messaging.avro.trusted-classes` name - those regardless of
  whether the class is Avro generated. Being an Avro generated type narrows the built-in packages, it never trusts a
  class on its own. A rejected class is reported with a message naming the two properties, see
  [Avro class whitelist](docs/avro-class-security.md)

### Breaking Test Change
- **Tests without a Spring context have to install the avro class whitelist themselves.** A plain unit test that builds,
  serializes or deserializes a generated Avro message now fails with `SecurityException: Forbidden ...` unless it
  installs the whitelist first:
  ```java
  @BeforeAll
  static void installAvroClassWhitelist() {
      AvroClassSecurity.installDefaultIfMissing();
  }
  ```

## [17.16.0] - 2026-08-19

### Changed
- Update parent from 8.12.1 to 8.13.0
- update jeap-spring-boot-roles-anywhere-starter from 3.27.0 to 3.28.0
- update jeap-crypto from 10.16.0 to 10.17.0
- update jeap-spring-boot-vault-starter from 24.17.0 to 24.18.0

## [17.15.0] - 2026-08-19

### Changed
- Update parent from 8.12.0 to 8.12.1
- update jeap-spring-boot-roles-anywhere-starter from 3.26.0 to 3.27.0
- update jeap-crypto from 10.15.0 to 10.16.0
- update jeap-spring-boot-vault-starter from 24.16.0 to 24.17.0

## [17.14.0] - 2026-08-18

### Changed
- Update parent from 8.11.0 to 8.12.0
- update jeap-spring-boot-roles-anywhere-starter from 3.25.0 to 3.26.0
- update jeap-crypto from 10.14.0 to 10.15.0
- update jeap-spring-boot-vault-starter from 24.15.0 to 24.16.0

## [17.13.0] - 2026-08-17

### Changed
- Update parent from 8.10.0 to 8.11.0
- update jeap-spring-boot-roles-anywhere-starter from 3.24.0 to 3.25.0
- update jeap-crypto from 10.13.0 to 10.14.0
- update jeap-spring-boot-vault-starter from 24.14.0 to 24.15.0

## [17.12.0] - 2026-08-13

### Changed
- Update parent from 8.9.1 to 8.10.0
- update jeap-spring-boot-roles-anywhere-starter from 3.23.0 to 3.24.0
- update jeap-crypto from 10.12.0 to 10.13.0
- update jeap-spring-boot-vault-starter from 24.12.0 to 24.14.0

## [17.11.0] - 2026-08-12

### Changed
- Update parent from 8.8.0 to 8.9.1
- update jeap-spring-boot-roles-anywhere-starter from 3.22.0 to 3.23.0
- update jeap-crypto from 10.11.0 to 10.12.0
- update jeap-spring-boot-vault-starter from 24.11.0 to 24.12.0

## [17.10.0] - 2026-08-11

### Changed
- Update parent from 8.7.1 to 8.8.0
- update jeap-spring-boot-roles-anywhere-starter from 3.21.0 to 3.22.0
- update jeap-crypto from 10.10.0 to 10.11.0
- update jeap-spring-boot-vault-starter from 24.10.0 to 24.11.0

## [17.9.0] - 2026-08-10

### Changed
- Update parent from 8.7.0 to 8.7.1
- update jeap-spring-boot-roles-anywhere-starter from 3.20.0 to 3.21.0
- update avro-serializer from 8.2.1 to 8.3.1
- update org.eclipse.jgit from 7.6.0.202603022253-r to 7.7.1.202607240634-r
- update jeap-crypto from 10.9.0 to 10.10.0
- update testcontainers-floci from 2.11.0 to 2.13.0
- update jeap-spring-boot-vault-starter from 24.9.0 to 24.10.0
- update aws-advanced-jdbc-wrapper from 4.0.1 to 4.3.0
- update springdoc-openapi from 3.0.3 to 3.1.0

## [17.8.0] - 2026-08-08

### Changed
- Update parent from 8.6.1 to 8.7.0
- update jeap-spring-boot-roles-anywhere-starter from 3.19.0 to 3.20.0
- update jeap-crypto from 10.8.0 to 10.9.0
- update jeap-spring-boot-vault-starter from 24.8.0 to 24.9.0

## [17.7.0] - 2026-08-04

### Changed
- Update parent from 8.6.0 to 8.6.1
- update jeap-crypto from 10.7.0 to 10.8.0
- update jeap-spring-boot-vault-starter from 24.7.0 to 24.8.0
- update jeap-spring-boot-roles-anywhere-starter from 3.18.0 to 3.19.0

## [17.6.0] - 2026-08-01

### Changed
- Update parent from 8.5.6 to 8.6.0
- update jeap-spring-boot-roles-anywhere-starter from 3.17.0 to 3.18.0
- update jeap-crypto from 10.6.1 to 10.7.0
- update jeap-spring-boot-vault-starter from 24.6.1 to 24.7.0

## [17.5.0] - 2026-07-31
### Changed
- update jeap-spring-boot-roles-anywhere-starter from 3.16.0 to 3.17.0

## [17.4.1] - 2026-07-30
### Changed
- update jeap-crypto from 10.6.0 to 10.6.1
- update jeap-spring-boot-vault-starter from 24.6.0 to 24.6.1
- `ReadReplicaAwareTransactionManager`: Fixed a race condition in the lazy creation of the transaction counters.
  Transactions started concurrently while the counters were being created could observe a partially initialized
  state and fail with a `NullPointerException`, e.g. when kafka messages are consumed right after startup. Both
  counters are now published together. In addition, a failure to resolve the `MeterRegistry` no longer fails the
  transaction: it is logged once, and the counters are created on a subsequent transaction.

## [17.4.0] - 2026-07-28

### Changed
- Update parent from 8.5.5 to 8.5.6
- update jeap-crypto from 10.5.0 to 10.6.0
- update jeap-spring-boot-vault-starter from 24.5.0 to 24.6.0
- update jeap-spring-boot-roles-anywhere-starter from 3.15.0 to 3.16.0

## [17.3.0] - 2026-07-28
### Changed
- update jeap-crypto from 10.4.0 to 10.5.0
- update jeap-spring-boot-vault-starter from 24.4.0 to 24.5.0
- Load the existing monitoring and Actuator defaults early through
  `SpringBootActuatorEndpointActivator`, while retaining lower precedence than application
  configuration. Our working assumption is that loading these defaults later via
  `@PropertySource` allowed Spring Boot 4 to evaluate the Prometheus auto-configuration before the
  endpoint was enabled, so `/actuator/prometheus` was not registered and requests fell through to
  the application's OAuth security chain. The existing `management.endpoint.<id>.enabled`
  properties remain unchanged for backwards compatibility.

## [17.2.0] - 2026-07-25

### Changed
- Update parent from 8.5.4 to 8.5.5
- update jeap-spring-boot-roles-anywhere-starter from 3.14.0 to 3.15.0
- update jeap-crypto from 10.3.0 to 10.4.0
- update jeap-spring-boot-vault-starter from 24.3.0 to 24.4.0

## [17.1.0] - 2026-07-23

### Changed
- Update parent from 8.5.3 to 8.5.4
- update jeap-spring-boot-roles-anywhere-starter from 3.13.0 to 3.14.0
- update jeap-crypto from 10.2.0 to 10.3.0
- update jeap-spring-boot-vault-starter from 24.2.0 to 24.3.0

## [17.0.0] - 2026-07-23

### Fixed
- `silentIgnoreWithoutContract` again only suppresses the no-contract log statement: contract enforcement now always
  runs, i.e. messages without a contract are again filtered out on consumption (unless `consumeWithoutContractAllowed`
  is set) and rejected on publication (unless `publishWithoutContractAllowed` is set). The integration test exemption
  from consumer contract checks is now handled by a dedicated internal flag.

### Added
- New switch `silentIgnoreWithoutContract` on the `jeap.messaging.contract` metric

## [16.3.0] - 2026-07-23

### Changed
- Update parent from 8.5.2 to 8.5.3
- update jeap-spring-boot-roles-anywhere-starter from 3.12.0 to 3.13.0
- update jeap-crypto from 10.1.0 to 10.2.0
- update jeap-spring-boot-vault-starter from 24.1.0 to 24.2.0

## [16.2.0] - 2026-07-22

### Changed
- Update parent from 8.5.0 to 8.5.2
- update jeap-spring-boot-roles-anywhere-starter from 3.11.0 to 3.12.0
- update jeap-crypto from 10.0.0 to 10.1.0
- update jeap-spring-boot-vault-starter from 24.0.0 to 24.1.0

## [16.1.0] - 2026-07-21

### Changed
- Complete the migration to the standalone WireMock Spring Boot integration.

## [16.0.1] - 2026-07-20

### Changed
- Remove arbitrary PostgreSQL length limits from the idempotent-processing and test example schema.

## [16.0.0] - 2026-07-17
### Changed
- update jeap-crypto from 9.16.0 to 10.0.0
- update jeap-spring-boot-vault-starter from 23.15.0 to 24.0.0
- Provide the official WireMock Spring Boot integration without exposing WireMock's Jetty dependencies, replacing direct WireMock standalone dependencies across all modules.

## [15.20.0] - 2026-07-16

### Changed
- `jeap-messaging-glue-schema-registry`: exclude okio, okio-fakefilesystem, wire-schema and kotlin-scripting-compiler(-impl)-embeddable
  from `schema-registry-serde`. These transitives only serve the serde's protobuf data format support, which is not functional in jEAP
  (wire-runtime already excluded, Avro only). The serde's stale okio 3.4.0 broke okhttp 5.x consumers at runtime, notably the
  OpenTelemetry OTLP trace exporter of the Spring Boot 4 based jeap monitoring starter (`NoSuchMethodError: okio.Okio.socket`).

## [15.19.0] - 2026-07-15

### Changed
- Update parent from 8.4.0 to 8.5.0
- update jeap-spring-boot-roles-anywhere-starter from 3.10.0 to 3.11.0
- update jeap-crypto from 9.15.0 to 9.16.0
- update jeap-spring-boot-vault-starter from 23.14.0 to 23.15.0

## [15.18.0] - 2026-07-13

### Changed
- Update parent from 8.3.4 to 8.4.0
- update jeap-spring-boot-roles-anywhere-starter from 3.9.0 to 3.10.0
- update jeap-crypto from 9.14.0 to 9.15.0
- update jeap-spring-boot-vault-starter from 23.13.0 to 23.14.0

## [15.17.0] - 2026-07-09
### Changed
- update jeap-crypto from 9.13.0 to 9.14.0
- update jeap-spring-boot-vault-starter from 23.12.0 to 23.13.0
- `jeap-spring-boot-security-starter-test`: add named role profiles in `OidcAuthorizationMockServer` via `withRoleProfile(...)`, plus profile switching via `setActiveProfile(...)`.
- `jeap-spring-boot-security-starter-test`: add convenience identity-claim setters in `OidcAuthorizationMockServer` (`withGivenName(...)`, `withFamilyName(...)`, `withName(...)`, `withLocale(...)`) for access token, ID token and userinfo responses.
- `jeap-spring-boot-security-starter-test`: `OidcAuthorizationMockServer.reset()` now restores the default profile and clears runtime OAuth state without rotating the JWKS key.

## [15.16.0] - 2026-07-09
### Changed
- update jeap-crypto from 9.12.0 to 9.13.0
- update jeap-spring-boot-vault-starter from 23.11.0 to 23.12.0
- Add OIDC Authorization mock server.

## [15.15.0] - 2026-07-09
### Changed
- update jeap-crypto from 9.11.2 to 9.12.0
- update jeap-spring-boot-vault-starter from 23.10.2 to 23.11.0
- `jeap-spring-boot-swagger`: translate the actuator OpenAPI group's title and description from German to English ("Monitoring Endpunkte" → "Monitoring Endpoints")
- Update documentation 

## [15.14.0] - 2026-07-07

### Changed
- Idempotent message handler: on PostgreSQL, idempotent processing records are now created with `INSERT ... ON CONFLICT DO NOTHING`,
  so handling the same message concurrently no longer fails the second handler with a duplicate key violation.
  The insert strategy is auto-detected and can be overridden with the new property `jeap.messaging.idempotent-processing.insert-mode`.
- Idempotent message handler: `IdempotentMessageHandlerExecutionSkippedException` now provides `MessageHandlerExceptionInformation`
  with temporality `TEMPORARY` and specific error codes, letting the jEAP error handling service resend skipped messages
  automatically instead of creating a manual task.

## [15.13.2] - 2026-07-06
### Changed
- update jeap-crypto from 9.11.1 to 9.11.2
- update jeap-spring-boot-vault-starter from 23.10.1 to 23.10.2
- Fix deprecated `@Valid` container annotation on `authServers` in `ResourceServerProperties` (Hibernate Validator warning HV000271)

## [15.13.1] - 2026-07-01
### Changed
- update jeap-crypto from 9.11.0 to 9.11.1
- update jeap-spring-boot-vault-starter from 23.10.0 to 23.10.1
- Add missing `test` scope to test/mock dependencies (`spring-boot-webmvc-test` in swagger starter, `wiremock-standalone` in security starter)

## [15.13.0] - 2026-06-30

### Changed
- Update parent from 8.3.3 to 8.3.4
- update jeap-spring-boot-roles-anywhere-starter from 3.8.0 to 3.9.0
- update jeap-crypto from 9.10.0 to 9.11.0
- update jeap-spring-boot-vault-starter from 23.9.0 to 23.10.0

## [15.12.1] - 2026-06-24

### Changed
- Shorten common lib snapshot versions in the avro maven plugin: the snapshot version is now the timestamp-based version followed by `-SNAPSHOT` (`<timestamp-version>-SNAPSHOT`) instead of embedding the branch name
- Stop generating the additional classifier artifact for common (`*-messaging-common`) types in the avro maven plugin,
  as they only ever exist in a single version and are consumed without a classifier

## [15.12.0] - 2026-06-23

### Changed
- Update parent from 8.3.2 to 8.3.3
- update jeap-spring-boot-roles-anywhere-starter from 3.7.0 to 3.8.0
- update jeap-crypto from 9.9.0 to 9.10.0
- update jeap-spring-boot-vault-starter from 23.8.0 to 23.9.0

## [15.11.0] - 2026-06-22

### Changed
- Update parent from 8.3.1 to 8.3.2
- update jeap-spring-boot-roles-anywhere-starter from 3.6.0 to 3.7.0
- update jeap-crypto from 9.8.0 to 9.9.0
- update jeap-spring-boot-vault-starter from 23.7.0 to 23.8.0

## [15.10.0] - 2026-06-18

### Changed
- refactor the upload artifact in the avro maven plugin to ignore errors if the artifact is already present in the repository

## [15.9.0] - 2026-06-18

### Changed
- Update parent from 8.3.0 to 8.3.1
- update jeap-spring-boot-roles-anywhere-starter from 3.5.0 to 3.6.0
- update jeap-crypto from 9.7.0 to 9.8.0
- update jeap-spring-boot-vault-starter from 23.6.0 to 23.7.0

## [15.8.0] - 2026-06-17
### Changed
- update jeap-crypto from 9.6.0 to 9.7.0
- update jeap-spring-boot-vault-starter from 23.5.2 to 23.6.0
- Update parent from 8.2.0 to 8.3.0

## [15.7.0] - 2026-06-17

### Changed
- Update parent from 8.2.0 to 8.3.0
- update jeap-spring-boot-roles-anywhere-starter from 3.4.0 to 3.5.0
- Deprecated spring boot starter
- update jeap-spring-boot-vault-starter from 23.5.0 to 23.5.2
- update jeap-crypto from 9.5.0 to 9.6.0
- Sonar issues

## [15.6.0] - 2026-06-12

### Changed
- Update parent from 8.1.0 to 8.2.0
- Update logstash to 9.0 (managed from internal parent)
- update jeap-spring-boot-roles-anywhere-starter from 3.3.0 to 3.4.0
- Remove logstash version because it is managed by the internal parent now
- update jeap-crypto from 9.4.0 to 9.5.0
- update jeap-spring-boot-vault-starter from 23.4.0 to 23.5.0

## [15.5.0] - 2026-06-11
### Changed
  responses (e.g. Spring Boot's welcome page forwarding `/` to `index.html`). ETag content-caching is now disabled
  for FORWARD/INCLUDE dispatches so forwarded responses are served with their full body (without an ETag); regular
  requests keep their ETag unchanged.
- update jeap-crypto from 9.3.0 to 9.4.0
- update jeap-spring-boot-vault-starter from 23.3.0 to 23.4.0
- `jeap-spring-boot-web-config-starter`: the ShallowEtag filter no longer swallows the body of `forward:`-ed

## [15.4.0] - 2026-06-09
### Changed
- update jeap-crypto from 9.2.0 to 9.3.0
- update jeap-spring-boot-vault-starter from 23.2.0 to 23.3.0
- Update logstash-logback-encoder from 8.1 to 9.0 (migrates to Jackson 3)
- Update aws-advanced-jdbc-wrapper version to 4.0.1

## [15.3.0] - 2026-06-04

### Changed
- Update parent from 8.0.1 to 8.1.0
- update jeap-spring-boot-roles-anywhere-starter from 3.2.0 to 3.3.0
- update jeap-spring-boot-vault-starter from 23.1.0 to 23.2.0
- update jeap-crypto from 9.1.0 to 9.2.0
- update avro-serializer from 8.2.0 to 8.2.1
- update maven.api from 3.9.14 to 3.9.16
- update aws-msk-iam-auth from 2.3.5 to 2.3.7
- update maven-plugin-testing-harness from 3.5.0 to 3.5.1

## [15.2.1] - 2026-06-02

### Changed

- Exclude squareup wire dependency from glue schema registry serde: not used, fixes vulnerability scan (CVE-2026-45799)

## [15.2.0] - 2026-06-01

### Changed
- Update parent from 7.0.0 to 8.0.1
- update jeap-spring-boot-roles-anywhere-starter from 3.1.0 to 3.2.0
- update jeap-spring-boot-vault-starter from 23.0.0 to 23.1.0
- update jeap-crypto from 9.0.0 to 9.1.0

## [15.1.0] - 2026-05-29
### Changed
- update jeap-spring-boot-roles-anywhere-starter from 3.0.0 to 3.1.0

## [15.0.0] - 2026-05-26
### Changed
- Official release with spring boot 4
- Tracing stack migrated from Brave/Zipkin to OpenTelemetry (via Micrometer Tracing + OTel bridge).

## [14.0.0] - 2026-04-16

### Changed
- Update parent from 6.0.3 to 7.0.0-alpha-springboot4

## [13.4.0] - 2026-04-16

### Changed
- Update parent from 6.0.2 to 6.0.3
- update jeap-spring-boot-roles-anywhere-starter from 1.26.0 to 1.27.0
- update jeap-spring-boot-vault-starter from 21.2.0 to 21.3.0
- update jeap-crypto from 7.2.0 to 7.3.0

## [13.3.0] - 2026-04-13

### Changed
- Update parent from 6.0.0 to 6.0.2
- update jeap-spring-boot-roles-anywhere-starter from 1.24.0 to 1.26.0
- update jeap-spring-boot-vault-starter from 21.1.0 to 21.2.0
- update jeap-crypto from 7.1.0 to 7.2.0

## [13.2.1] - 2026-04-09

### Fixed
- Signature is not verified if requireSignature is set to false. 

## [13.2.0] - 2026-04-08

### Added
- Multi-cluster Kafka broker health indicator (`jeapKafka`) exposed via Spring Boot Actuator. 
- Configured `spring.kafka.listener.auth-exception-retry-interval=10s` by default so listener containers
  retry auth failures instead of stopping, allowing recovery without a restart.

## [13.1.0] - 2026-04-02

### Changed
- Update parent from 5.20.0 to 6.0.0
- update jeap-spring-boot-roles-anywhere-starter from 1.23.0 to 1.24.0
- update jeap-spring-boot-vault-starter from 21.0.0 to 21.1.0
- update jeap-crypto from 7.0.0 to 7.1.0

## [13.0.1] - 2026-04-01

### Changed
  - log warn instead of error when certificate (chain) is not valid

## [13.0.0] - 2026-03-30
### Changed
  only (without resource/tenant) now have distinct names to avoid confusion with the role-based overloads:
  | Old method                                  | New method                                              |
  |---------------------------------------------|---------------------------------------------------------|
  | `hasRoleForPartner(operation, partner)`     | `hasOperationForPartner(operation, partner)`            |
  | `hasRoleForAllPartners(operation)`          | `hasOperationForAllPartners(operation)`                 |
  | `getAllRoles(operation)`                    | `getAllRolesForOperation(operation)`                    |
  | `getAllRolesForPartner(operation, partner)` | `getAllRolesForOperationAndPartner(operation, partner)` |
  | `getAllRolesForAllPartners(operation)`      | `getAllRolesForOperationForAllPartners(operation)`      |
  | `getPartnersForRole(operation)`             | `getPartnersForOperation(operation)`                    |
  separator characters (`@`, `%`, `#`, `:`, `!`) are passed as expression parameters instead of decomposed values.
  Access is denied and an error is logged.
- update jeap-crypto from 6.5.0 to 7.0.0
- update jeap-spring-boot-vault-starter from 20.5.0 to 21.0.0
- **Breaking:** Renamed operation-only methods in `SemanticRoleRepository` for clarity. Methods that query by operation
- Added input validation to `SemanticRoleRepository` that detects misuse where full token role strings containing

## [12.5.0] - 2026-03-26

### Changed
- Update parent from 5.19.4 to 5.20.0
- update jeap-spring-boot-vault-starter from 20.4.0 to 20.5.0
- update jeap-crypto from 6.4.0 to 6.5.0
- update jeap-spring-boot-roles-anywhere-starter from 1.22.0 to 1.23.0

## [12.4.0] - 2026-03-23

### Changed
- Update parent from 5.19.3 to 5.19.4
- update jeap-spring-boot-roles-anywhere-starter from 1.21.0 to 1.22.0
- update jeap-spring-boot-vault-starter from 20.3.0 to 20.4.0
- update jeap-crypto from 6.3.0 to 6.4.0

## [12.3.0] - 2026-03-18
### Changed
- update jeap-crypto from 6.2.0 to 6.3.0
- update jeap-spring-boot-vault-starter from 20.2.0 to 20.3.0
- Added an eIAM claim set converter that can adapt eIAM-issued access tokens for jeap security.

## [12.2.0] - 2026-03-17
### Changed
- update jeap-crypto from 6.1.0 to 6.2.0
- update jeap-spring-boot-vault-starter from 20.1.0 to 20.2.0
- Added support for a different set of semantic role parts separators.

## [12.1.0] - 2026-03-12

### Changed
- Update parent from 5.19.2 to 5.19.3
- update jeap-spring-boot-roles-anywhere-starter from 1.20.0 to 1.21.0
- update jeap-spring-boot-vault-starter from 20.0.0 to 20.1.0
- update jeap-crypto from 6.0.0 to 6.1.0

## [12.0.0] - 2026-03-11

### Changed

-  Breaking Change
- **Removed**
    - Support for reactive
- update jeap-crypto from 5.16.0 to 6.0.0

## [11.18.0] - 2026-03-10

### Changed
- Update parent from 5.19.0 to 5.19.2
- update jeap-spring-boot-roles-anywhere-starter from 1.19.0 to 1.20.0
- update jeap-spring-boot-vault-starter from 19.15.0 to 19.16.0
- update jeap-crypto from 5.15.0 to 5.16.0

## [11.17.0] - 2026-03-02

### Changed
- Update parent from 5.18.0 to 5.19.0
- update jeap-spring-boot-roles-anywhere-starter from 1.18.0 to 1.19.0
- update jeap-spring-boot-vault-starter from 19.14.0 to 19.15.0
- update jeap-crypto from 5.14.0 to 5.15.0

## [11.16.0] - 2026-02-25

### Changed
- Update parent from 5.17.1 to 5.18.0
- update jeap-spring-boot-roles-anywhere-starter from 1.17.0 to 1.18.0
- update jeap-spring-boot-vault-starter from 19.13.0 to 19.14.0
- update jeap-crypto from 5.13.0 to 5.14.0

## [11.15.1] - 2026-02-25

### Fixed
- Improved template path resolution in the annotation processor for robust, cross-platform path handling and avoids issues with illegal characters in file paths.

## [11.15.0] - 2026-01-27

### Changed
- Update parent from 5.17.0 to 5.17.1
- update jeap-spring-boot-vault-starter from 19.12.0 to 19.13.0
- update jeap-crypto from 5.12.0 to 5.13.0
- update jeap-spring-boot-roles-anywhere-starter from 1.16.0 to 1.17.0

## [11.14.0] - 2026-01-23
### Changed
- added ErrorHandlingTargetFilter to filter out messages not intended for the consuming service (Header: jeap_eh_target_service)

## [11.13.0] - 2026-01-23
### Changed
- remove v from tag version in comparison of jeap-messaging-avro-maven-plugin GitClient

## [11.12.0] - 2026-01-21
### Changed
- update jeap-crypto from 5.11.0 to 5.12.0
- update jeap-spring-boot-vault-starter from 19.11.0 to 19.12.0
- Removed X-XSS-Protection header as recommended in https://developer.mozilla.org/en-US/docs/Web/HTTP/Reference/Headers/X-XSS-Protection

## [11.11.0] - 2026-01-20
### Changed
- update jeap-crypto from 5.10.0 to 5.11.0
- update jeap-spring-boot-vault-starter from 19.10.0 to 19.11.0
- Default server.forward-headers-strategy to NATIVE

## [11.10.0] - 2026-01-16
### Changed
  Enable via the `jeap.health.metric.contributor-metrics.enabled` property.
- update jeap-crypto from 5.9.0 to 5.10.0
- update jeap-spring-boot-vault-starter from 19.9.0 to 19.10.0
- Added support for exposing additional metrics about application health contributors.

## [11.9.0] - 2026-01-16

### Changed
- AvroMessageBuilder now validates the presence of the `variant` field in the message type before setting it, throwing an exception if it is undefined.

## [11.8.1] - 2026-01-14

### Changed
- ignore Sonar warnings in tests (MojoRule and AbstractMojoTestCase is deprecated) for the moment, java:S1874

## [11.8.0] - 2026-01-14

### Changed
- Update parent from 5.16.8 to 5.17.0
- update jeap-spring-boot-roles-anywhere-starter from 1.15.0 to 1.16.0
- update jeap-spring-boot-vault-starter from 19.8.0 to 19.9.0
- update jeap-crypto from 5.8.0 to 5.9.0
- update avro-serializer from 7.9.2 to 8.1.1
- update avro from 1.12.0 to 1.12.1
- update maven.api from 3.9.11 to 3.9.12
- update aws-msk-iam-auth from 2.3.2 to 2.3.5
- update protobuf-java from 4.32.1 to 4.33.4
- update org.eclipse.jgit from 7.3.0.202506031305-r to 7.5.0.202512021534-r
- update commons-io from 2.19.0 to 2.21.0

## [11.7.0] - 2026-01-07

### Changed
- Update parent from 5.16.7 to 5.16.8
- update jeap-spring-boot-roles-anywhere-starter from 1.14.0 to 1.15.0
- update jeap-spring-boot-vault-starter from 19.7.0 to 19.8.0
- update jeap-crypto from 5.7.0 to 5.8.0

## [11.6.0] - 2025-12-22

### Changed
- Update parent from 5.16.6 to 5.16.7
- update jeap-spring-boot-roles-anywhere-starter from 1.13.0 to 1.14.0
- update jeap-spring-boot-vault-starter from 19.6.0 to 19.7.0
- update jeap-crypto from 5.6.0 to 5.7.0

## [11.5.0] - 2025-12-19

### Changed
- Update parent from 5.16.5 to 5.16.6
- update jeap-spring-boot-vault-starter from 19.5.0 to 19.6.0
- update jeap-crypto from 5.5.0 to 5.6.0
- update jeap-spring-boot-roles-anywhere-starter from 1.12.0 to 1.13.0

## [11.4.0] - 2025-12-17

### Changed
- Update parent from 5.16.4 to 5.16.5
- update jeap-spring-boot-roles-anywhere-starter from 1.11.0 to 1.12.0
- update jeap-spring-boot-vault-starter from 19.4.1 to 19.5.0
- update jeap-crypto from 5.4.1 to 5.5.0

## [11.3.1] - 2025-12-16
### Changed
- update jeap-crypto from 5.4.0 to 5.4.1
- update jeap-spring-boot-vault-starter from 19.4.0 to 19.4.1
- Fix logback warnings due to deprecated features being used in the configuration

## [11.3.0] - 2025-12-15

### Changed
- Update parent from 5.16.3 to 5.16.4
- update jeap-spring-boot-roles-anywhere-starter from 1.10.0 to 1.11.0
- update jeap-spring-boot-vault-starter from 19.3.0 to 19.4.0
- update jeap-crypto from 5.3.0 to 5.4.0

## [11.2.0] - 2025-12-08

### Changed
- Update parent from 5.16.1 to 5.16.3
  
- update jeap-spring-boot-roles-anywhere-starter from 1.8.0 to 1.10.0
- update jeap-spring-boot-vault-starter from 19.2.0 to 19.3.0
- Update parent from 5.16.2 to 5.16.3
- update jeap-crypto from 5.1.0 to 5.3.0

## [11.1.0] - 2025-12-04

### Changed
- Update parent from 5.16.0 to 5.16.1
  
- update jeap-spring-boot-roles-anywhere-starter from 1.7.0 to 1.8.0
- update jeap-spring-boot-vault-starter from 19.0.0 to 19.1.0
- update jeap-crypto from 5.0.0 to 5.1.0

## [11.0.0] - 2025-12-03
### Changed
- update jeap-crypto from 4.5.0 to 5.0.0
- update jeap-spring-boot-vault-starter from 18.5.0 to 19.0.0
-  Breaking Change
    - **Removed**
      - jeap-spring-boot-cloud-autoconfig-starter
      - jeap-spring-boot-config-starter
      - other cloudfoundry specifics


## [10.3.0] - 2025-12-01

### Changed

- Use fully qualified name of avro schema record when determining Glue schema names

## [10.2.0] - 2025-11-28

### Changed
- Update parent from 5.15.1 to 5.16.0
  
- update jeap-spring-boot-roles-anywhere-starter from 1.6.0 to 1.7.0
- update jeap-spring-boot-vault-starter from 18.4.0 to 18.5.0
- update jeap-crypto from 4.4.0 to 4.5.0

## [10.1.0] - 2025-11-14
### Changed
- update jeap-crypto from 4.3.0 to 4.4.0
- update jeap-spring-boot-vault-starter from 18.3.0 to 18.4.0
- Update aws-advanced-jdbc-wrapper from 2.5.4 to 2.6.6


## [10.0.1] - 2025-11-14

### Changed

- Fix parsing of boolean decryption properties in JeapGlueAvroDeserializer

## [10.0.0] - 2025-11-13

### Changed

- Support Nifi-compatible decryption of messages in the Glue deserializer
- Remove legacy encryption in serializers
- Remove CustomKafkaAvroSerializerConfig as it no longer contains any custom properties. Use KafkaAvroSerializerConfig
  for confluent schema registry configuration directly if necessary.

## [9.4.0] - 2025-11-12

### Changed
- Update parent from 5.15.0 to 5.15.1
  
- update jeap-spring-boot-roles-anywhere-starter from 1.5.0 to 1.6.0
- update jeap-spring-boot-vault-starter from 18.2.0 to 18.3.0
- update jeap-crypto from 4.2.0 to 4.3.0

## [9.3.1] - 2025-10-30

### Fixed
- Fixed NullpointerException when signatureMetricsService not set 

## [9.3.0] - 2025-10-02

### Changed
- Update parent from 5.14.0 to 5.15.0
- update maven.api from 3.9.10 to 3.9.11
- update schema-registry-serde from 1.1.24 to 1.1.25
- update protobuf-java from 4.31.1 to 4.32.1

## [9.2.0] - 2025-09-26

### Changed
- allow non jEAP messages, when property jeap.messaging.authentication.subscriber.allowNonJeapMessages=true is set

## [9.1.1] - 2025-09-25

### Fixed
- Instantiating the signature verifier when require-signature set to false
- Check signature if certificate is available, and headers are set
- No exception is thrown when signatureRequired is set to false and certificate is not available on the consumer side

## [9.1.0] - 2025-09-19

### Changed
- Update parent from 5.13.0 to 5.14.0
- update jeap-spring-boot-vault-starter from 18.0.0 to 18.1.0
- update jeap-crypto from 4.0.0 to 4.1.0
  
- update jeap-spring-boot-roles-anywhere-starter from 1.3.0 to 1.4.0

## [9.0.2] - 2025-09-10

### Fixed
- Send headers to error service sender also in the case of failed deserialization

## [9.0.1] - 2025-09-03
### Changed
- Ignoring the bootstrap.properties and bootstrap.yaml files when looking for an application name in the
  message contract annotation processor, as such configurations are no longer supported by jEAP.

## [9.0.0] - 2025-09-02
### Changed
- update jeap-crypto from 3.28.0 to 4.0.0
- update jeap-spring-boot-vault-starter from 17.43.0 to 18.0.0
- Support for the Spring Cloud bootstrap context mechanism has been removed. Use the spring.config.import mechanism
  instead for your (external) microservice configuration. 


## [8.57.1] - 2025-09-02

### Fixed
- The GenericRecordDataDeserializer is now only available without signature check, which is now also removed from props

## [8.57.0] - 2025-09-01
### Changed
- update jeap-crypto from 3.27.0 to 3.28.0
- update jeap-spring-boot-vault-starter from 17.42.0 to 17.43.0
- The OAuth 2.0 client-related code has been extracted into its own starter, which is imported by the
  jeap-spring-boot-security-starter to maintain backward compatibility.


## [8.56.1] - 2025-08-29

### Fixed
- The GenericRecordDataDeserializer is now only available without signature check
- Better logging when signature verification fails

## [8.56.0] - 2025-08-26

### Changed
- Update parent from 5.12.1 to 5.13.0
  
- update jeap-spring-boot-roles-anywhere-starter from 1.2.0 to 1.3.0
- update jeap-spring-boot-vault-starter from 17.41.0 to 17.42.0
- update jeap-crypto from 3.26.0 to 3.27.0

## [8.55.0] - 2025-08-22

### Changed

- Added a new optional field 'variant' to interface MessageType
- Updated Domain Event and Command version to 1.3.0 to include the new 'variant' field

## [8.54.0] - 2025-08-14

### Changed
- Update parent from 5.12.0 to 5.12.1
- update jeap-spring-boot-vault-starter from 17.40.1 to 17.41.0
- update jeap-crypto from 3.25.1 to 3.26.0
  
- update jeap-spring-boot-roles-anywhere-starter from 1.1.1 to 1.2.0

## [8.53.1] - 2025-08-08
### Changed
- update jeap-crypto from 3.25.0 to 3.25.1
- update jeap-spring-boot-vault-starter from 17.40.0 to 17.40.1
- Make feature-policy header configurable in jeap-spring-boot-web-config-starter


## [8.53.0] - 2025-08-05

### Changed
- Update parent from 5.11.0 to 5.12.0
- updated springdoc-openapi from 2.8.6 to 2.8.9
- updated logstash from 8.0 to 8.1
- update jeap-spring-boot-vault-starter from 17.39.3 to 17.40.0
- update jeap-crypto from 3.24.3 to 3.25.0
- updated wiremock from 3.12.1 to 3.13.1
- update commons-compress from 1.27.1 to 1.28.0
  
- update jeap-spring-boot-roles-anywhere-starter from 1.0.0 to 1.1.1

## [8.52.0] - 2025-07-24
### Added
- Added jeap-spring-boot-roles-anywhere-starter support for aws msk

## [8.51.3] - 2025-07-09
### Changed
- update jeap-crypto from 3.24.2 to 3.24.3
- update jeap-spring-boot-vault-starter from 17.39.2 to 17.39.3
- switch from deprecated org.springframework.boot.autoconfigure.security.oauth2.client.servlet.OAuth2ClientAutoConfiguration to org.springframework.boot.autoconfigure.security.oauth2.client.OAuth2ClientAutoConfiguration


## [8.51.2] - 2025-07-09
### Changed
- update jeap-crypto from 3.24.1 to 3.24.2
- update jeap-spring-boot-vault-starter from 17.39.1 to 17.39.2
- ServletRequestSecurityTracer now properly handles non-REST requests (e.g., SOAP) by falling back to the request URI when the REST HandlerMapping pattern is not available.


## [8.51.1] - 2025-07-07
### Changed
- update jeap-crypto from 3.24.0 to 3.24.1
- update jeap-spring-boot-vault-starter from 17.39.0 to 17.39.1
- Make sure JeapPostgreSQLAWSDataSourceAutoConfig is evaluated before Spring's DataSourceAutoConfiguration to avoid
  DataSource bean conflicts.


## [8.51.0] - 2025-07-04

### Changed
- Update parent from 5.10.2 to 5.11.0
- update jeap-spring-boot-vault-starter from 17.38.0 to 17.39.0
- update guava-testlib from 31.1-jre to 33.4.8-jre
- update jeap-crypto from 3.23.0 to 3.24.0
- update testcontainers from 1.21.0 to 1.21.3
- update avro-serializer from 7.9.0 to 7.9.2
- update maven.api from 3.9.9 to 3.9.10
- update schema-registry-serde from 1.1.23 to 1.1.24
- update protobuf-java from 4.30.2 to 4.31.1
- update org.eclipse.jgit from 7.2.0.202503040940-r to 7.3.0.202506031305-r

## [8.50.0] - 2025-07-02

### Added

- Support for adding the tags from the remote repository in the avro-maven-plugin
- Support for Git token authentication when accessing a remote repository in the avro-maven-plugin
- Support for using the system's Git installation when accessing a remote repository without a Git token in the avro-maven-plugin 

## [8.49.1] - 2025-06-30

### Fixed

- The logging in the MessageTypeRegistryVerifierMojo now respects the Maven logging configuration.

## [8.49.0] - 2025-06-30

### Added

- Support for privileged producer in message signature validation (for mirrormaker)

## [8.48.0] - 2025-06-30

### Changed
- Made the avro plugin support token authentication and the registry plugin work locally only.

## [8.47.1] - 2025-06-19

### Fixed
- Fix bug in message signing verifier, where certificate common and service name were twisted 

## [8.47.0] - 2025-06-18

### Changed
- Update parent from 5.10.1 to 5.10.2
- update jeap-spring-boot-vault-starter.version from 17.37.0 to 17.38.0
- update jeap-crypto.version from 3.22.1 to 3.23.0

## [8.46.0] - 2025-06-18

### Changed
- Overwrite commons-io version (2.11.0) from spring-kafka-test 3.3.6 with 2.19.0 (CVE-2024-47554)
- Overwrite commons-beanutils version (1.9.4) from spring-kafka-test 3.3.6 with 1.11.0 (CVE-2025-48734)

## [8.45.0] - 2025-06-17

### Changed
- Update parent from 5.10.0 to 5.10.1
- Update because to upload (central-publish) didn't work properly
- update jeap-crypto.version from 3.21.0 to 3.22.1

## [8.44.0] - 2025-06-13

### Changed
- Update parent from 5.9.0 to 5.10.0
- update jeap-spring-boot-vault-starter.version from 17.35.0 to 17.36.0
- update jeap-crypto.version from 3.20.0 to 3.21.0

## [8.43.0] - 2025-06-13
### Changed
Moved jeap-messaging-outbox to its own repository.
Moved jeap-messaging-sequential-inbox to its own repository.

## [8.42.0] - 2025-06-12
### Changed
- update jeap-crypto.version from 3.19.0 to 3.20.0
- update jeap-spring-boot-vault-starter.version from 17.34.0 to 17.35.0
- security-starter-test: removed spring-security-rsa dependency as its functionality is now included in spring-security


## [8.41.0] - 2025-06-10

### Changed
- The main branch name used by the MessageTypeRegistryVerifier plugin is now configurable. Defaults to 'master'.

## [8.40.0] - 2025-06-05

### Changed
- Update parent from 5.8.1 to 5.9.0
- update jeap-crypto.version from 3.17.0 to 3.18.0
- Update parent from 5.8.1 to 5.9.0
- Project Name now required for uploads to Maven Central
- update jeap-crypto.version from 3.18.0 to 3.19.0
- update jeap-spring-boot-vault-starter.version from 17.32.0 to 17.34.0
- Update parent from 5.8.1 to 5.9.0

## [8.39.0] - 2025-06-04

### Changed
- SequentialInbox: Prevent parallel execution of housekeeping methods using SchedulerLock. Ensure the shedlock table exists if ShedLock is not already configured.

## [8.38.1] - 2025-05-26

### Changed
- some corrections because SONAR was complaining.

## [8.38.0] - 2025-05-26

### Changed
- update jeap-crypto.version from 3.15.0 to 3.17.0
- Update parent from 5.8.0 to 5.8.1

## [8.37.0] - 2025-05-14

### Changed

- Add topic name to JeapKafkaMessageCallback methods

## [8.36.0] - 2025-05-01

### Changed

- Invoke JeapKafkaMessageCallback methods when using transactions outbox / sequential inbox

## [8.35.0] - 2025-04-30

### Changed

- Update jeap-crypto from 3.14.0 to 3.15.0
- Update aws-msk-iam-auth from 2.3.1 to 2.3.2
- Update file-management from 3.1.0 to 3.2.0

## [8.34.0] - 2025-04-30

### Changed

- Update parent from 5.7.0 to 5.8.0

## [8.33.0] - 2025-04-24

### Added

- Add JeapKafkaMessageCallback for clients interested in notifications on message send and consume 

## [8.32.0] - 2025-04-23

### Changed

- Add contract exemptions for ReactionIdentifiedEvent and ReactionsObservedEvent
- Remove deprecated / unnecessary contract exemptions for process context service events

## [8.31.2] - 2025-04-03

### Changed

- More logging information for signature subscriber certificates

## [8.31.1] - 2025-04-01

### Changed

- Avoid logging constraint violation exception when two sequence instances are created at the same time

## [8.31.0] - 2025-03-31

### Changed

- Update parent from 5.6.1 to 5.7.0
- Update jeap-crypto from 3.13.0 to 3.14.0
- Update avro-serializer from 7.7.2 to 7.9.0
- Update aws-msk-iam-auth from 2.3.0 to 2.3.1
- Update protobuf-java from 4.29.0 to 4.30.2
- Update org.eclipse.jgit.version from 7.1.0.202411261347-r to 7.2.0.202503040940-r
- Update maven-invoker from 3.2.0 to 3.3.0

## [8.30.3] - 2025-03-28

### Fixed

- Message Contract Annotation Processor: Avoid creating duplicate contracts for the same message type / topic combination
  when generating contracts from templates. 

## [8.30.2] - 2025-03-26

### Fixed

- Sequential Inbox: Fix naming of metrics and remove histogram config for the handle-message metric

## [8.30.1] - 2025-03-26

### Fixed

- Removed unique constraint definition in entity SequenceInstance

## [8.30.0] - 2025-03-20

### Added

- The sequential inbox configuration now supports defining subtypes
  - This allows to define a sequence for different subtypes of the same avro message type

## [8.29.0] - 2025-03-18

### Changed

- Improved: The `Pessimistic Lock` around the inbox for a context no longer blocks Kafka partitions containing records that could already be processed.
- Processing or buffering these records can now occur before the `Pessimistic Lock`.

## [8.28.0] - 2025-03-14

### Changed

- Sequential Inbox: add support for encrypted and signed messages: store the specific headers of the consumed records in
  the database in order to reset these headers when serializing the stored sequenced messages.

## [8.27.2] - 2025-03-14

### Fixed

- Fixed sequential inbox record mode integration tests.

## [8.27.1] - 2025-03-13

### Fixed

- Read SequentialInbox configuration as InputStream so that it also works on RHOS

## [8.27.0] - 2025-03-12

### Changed

- The sequencing start timestamp can be set to define when the sequencing should begin. This can be configured using the optional property `jeap.messaging.sequential-inbox.sequencing-start-timestamp`.
- This change is necessary to handle messages that need to be newly sequenced, especially when their predecessors were received before the introduction of the sequence.
- If this property is not configured, the sequencing will start immediately. Messages with an already received predecessors can then not be processed. 

## [8.26.0] - 2025-03-06

### Changed

- Add message signing benchmarks
- Minor bugfixes in message signing
- Removed conflicting versions of the Amazon Corretto Crypto Provider (ACCP) that could lead to the ACCP being disabled

## [8.25.0] - 2025-03-06

### Changed

- Update parent from 5.5.5 to 5.6.0
- Update jeap-crypto from 3.11.0 to 3.12.0
- Update aws-msk-iam-auth from 2.2.0 to 2.3.0
- Update schema-registry-serde from 1.1.22 to 1.1.23

## [8.24.0] - 2025-03-05

### Changed

- Add metrics for the sequential inbox
  - jeap.messaging.sequential-inbox.metrics.waiting-messages counts the number of messages waiting to be processed (per messagetype)
  - jeap.messaging.sequential-inbox.metrics.consumed-messages counts the number of messages consumed in total (per messagetype)
  - jeap.messaging.sequential-inbox.metrics.waiting-message-delay measures the delay between the message being buffered and the message being processed (per messagetype)

## [8.23.0] - 2025-03-05

### Changed

- Update parent from 5.5.4 to 5.5.5

## [8.22.0] - 2025-03-04

### Added

- Add sequential inbox: provides a way to consume messages in a defined sequential order

## [8.21.0] - 2025-02-25

### Changed

- Add support for the validation of signed kafka record values and keys.
- Update parent from 5.5.3 to 5.5.4

## [8.20.0] - 2025-02-18

### Changed

- Preserve Signature headers for EHS (Error Handling Service).

## [8.19.0] - 2025-02-14

### Changed

- Add support for signing kafka record values and keys in outbox.

## [8.18.0] - 2025-02-13

### Changed

- Add support for signing kafka record values and keys.


## [8.17.0] - 2025-02-11

### Changed

- Add support for custom messagetype pom templates in the jeap-messaging-avro-maven-plugin
- Add configuration option for maven profile when publishing messagetypes on the trunk 
- Pass proxy properties to invoked maven instance when publishing messagetypes

## [8.16.0] - 2025-02-10

### Changed

- Update parent from 5.5.0 to 5.5.1

## [8.15.0] - 2025-02-07

### Added

- Update jeap-internal-spring-boot-parent to 5.5.0 (spring boot 3.4.2)
- Publish to maven central

## [8.14.0] - 2025-01-27

### Added

- Added possibility to find unused imports in IDL (Avro) files.

## [8.13.2] - 2025-01-10

### Added

- Added method to ensure a consumer contract just by the message type name in the ContractValidator interface.


## [8.13.1] - 2025-01-07

### Added

- Added new template path to annotation processor for automated consumer contract generation by json template files via @JeapMessageConsumerContractsByTemplates.

## [8.13.0] - 2024-12-20

### Added

- Implemented annotation processor for automated consumer contract generation by json template files.
- Added @JeapMessageConsumerContractsByTemplates 

## [8.12.0] - 2024-12-31

### Changed

- Update parent from 5.4.0 to 5.4.1

## [8.11.0] - 2024-12-18

### Changed

- upgrade spring boot to version 3.4.0

## [8.10.1] - 2024-12-17

### Added

- credential scan (trufflehog)

## [8.10.0] - 2024-12-09

### Changed

- Configure trivy scan for all branches

## [8.9.0] - 2024-12-06

### Changed

- Update parent from 5.2.5 to 5.3.0
- Prepare repository for Open Source distribution

## [8.8.2] - 2024-12-03

### Changed

- Improved Kafka embedded tests to be more stable

## [8.8.1] - 2024-11-21

### Changed

- Restricted the sizes on the composite primary key fields in the idempotent_processing table to comply with
  requirements of the AWS Database Migration Service.

## [8.8.0] - 2024-11-12

### Changed

- Prepare repository for Open Source distribution

## [8.7.0] - 2024-11-12

### Changed

- Added a stack trace hash to the message processing failed event.

## [8.6.0] - 2024-11-12

### Added

- License definition & license plugins

### Changed

- Moved avro compiler and validator classes into separate modules to avoid dependencies on the maven plugin to re-use
  the classes in other modules / services

## [8.5.0] - 2024-11-08

### Changed

- Update dependencies
  - org.codehaus.mojo:build-helper-maven-plugin from 3.0.0 to 3.6.0
  - org.apache.maven.shared:maven-invoker from 3.2.0 to 3.3.0
  - org.apache.commons:commons-text from 1.9 to 1.12
  - org.apache.maven.plugin-tools:maven-plugin-annotations from 3.6.0 to 3.15.1
  - org.junit-pioneer:junit-pioneer from 2.0.1 to 2.3.0
  - com.google.jimfs:jimfs from 1.2 to 1.3.0
  - net.logstash.logback:logstash-logback-encoder from 5.2 to 5.3
  - org.awaitility:awaitility from 4.2.0 to 4.2.2
  - com.github.java-json-tools:json-schema-validator from 2.2.12 to 2.2.14
  - org.skyscreamer:jsonassert from 1.5.0 to 1.5.3
  - jeap-crypto from 3.1.0 to 3.3.0
  - maven.api from 3.6.2 to 3.9.9
  - aws-msk-iam-auth from 2.1.1 to 2.2.0
  - schema-registry-serde from 1.1.20 to 1.1.21
  - org.eclipse.jgit from 6.0.0.202111291000-r to 6.10.0.202406032230-r
  - org.apache.commons:commons-compress from 1.26.1 to 1.27.1
  - removed com.github.tomakehurst

## [8.4.0] - 2024-11-07

### Changed

- Update parent from 5.1.1 to 5.2.1

## [8.3.0] - 2024-10-31

### Changed

- Update parent from 5.1.0 to 5.1.1

## [8.2.1] - 2024-10-24

- The transactional outbox's message relay process now relays messages persisted for a no longer configured cluster to
  the default cluster while respecting a default producer cluster override in such cases if configured.

## [8.2.0] - 2024-10-16

### Changed

- Update avro to 1.12.0, avro-serializer to 7.7.1 (fixes CVE-2024-47561)

## [8.1.1] - 2024-09-23

### Changed

- Update com.google.protobuf:protobuf-java from 3.19.6 to 3.25.5 to fix CVE-2024-7254

## [8.1.0] - 2024-09-20

### Changed

- Update parent from 5.0.0 to 5.1.0
- Update jeap-crypto from 3.0.0 to 3.1.0

## [8.0.0] - 2024-09-06

### Changed

- Update parent from 4.11.1 to 5.0.0 (java 21)
- Update jeap-crypto from 2.7.0 to 3.0.0 (java 21)

## [7.22.0] - 2024-08-29

### Changed

- Add a transactionId to contract-maven-plugin to identify uploads of the same transaction

## [7.21.0] - 2024-08-29

### Changed

- Added an optional user field to the jEAP message interface and the avro definitions.
- Added logging of the user id for incoming and outgoing messages.

## [7.20.0] - 2024-08-21

### Changed

- Update parent from 4.10.0 to 4.11.1

## [7.19.0] - 2024-07-17

### Changed

- remove json-schema-validator dependency, because it's not used anymore

## [7.18.0] - 2024-07-16

### Changed

- Update org.apache.maven.shared file-management version in order to avoid scan problems

## [7.17.0] - 2024-07-15

### Changed

- Update parent from 4.8.3 to 4.10.0

## [7.16.1] - 2024-07-03

### Changed

- little correction in the handling of truststore parameters

## [7.16.0] - 2024-07-02

### Changed

- Support for mutual authentication (ssl), this is needed on RHOS

## [7.15.0] - 2024-06-28

### Changed

- Transactional outbox: change the default retention duration of sent items from 7 to 2 days
- Transactional outbox: add new metric outbox_messages_ready_to_be_sent

## [7.14.0] - 2024-06-24

### Changed

- Avro-Maven-Plugin: the property enableDecimalLogicalType of avro compiler is configurable

## [7.13.0] - 2024-05-16

### Changed

- Changed the @TestKafkaListener to use its own consumer group id by default: ${spring.application.name:testapp}-test.

## [7.12.1] - 2024-05-03

### Changed

- Update parent from 4.8.2 to 4.8.3

## [7.11.0] - 2024-04-26

### Changed

- registry-maven-plugin: for the jeap system, the system prefix in message names is not mandatory

## [7.10.0] - 2024-04-02

### Added

- Added property jeap.messaging.kafka.cluster.producer.default-producer-cluster-override
  to mark a kafka cluster as the default cluster to produce messages to.

## [7.9.2] - 2024-03-28

### Changed

- Fixed a problem that would avoid starting applications when no BraveAutoConfiguration was found in classpath

## [7.9.1] - 2024-03-27

### Changed

- Manage version of commons-compress to use latest version without CVEs

## [7.9.0] - 2024-03-27

### Changed

- Update parent from 4.8.0 to 4.8.2 (Spring Boot 3.2.4)

## [7.8.1] - 2024-03-25

- Under some circumstances tracing for Kafka listener wasn't working

## [7.8.0] - 2024-03-25

- MessageProcessingFailedEvent: the stackTrace in payload is truncated if it is larger than the maximum length defined

## [7.7.1] - 2024-03-18

- Throwing more specific exceptions in the idempotent message handler.

## [7.7.0] - 2024-03-04

- Upgrading to jeap spring boot parent 4.8.0 (spring boot 3.2.3, management of bcprov-jdk18on dependency)
- Upgrading from bcprov-jdk15on to bcprov-jdk18on for the legacy message encryption feature

## [7.6.1] - 2024-02-29

- Added more integration tests for self-message case

## [7.6.0] - 2024-02-27

- Message deserializers (AWS Glue) are now instantiated for each message listener
- Target type in deserializers can be overridden

## [7.5.0] - 2024-02-26

- jEAP messaging Avro Maven plugin now generates additional artifacts with classifiers to enable message evolution for
  messages sent to same service

## [7.4.0] - 2024-02-20

- Make jEAP messaging infrastructure beans / interceptors work more seamlessly with non-jEAP avro messages

## [7.3.0] - 2024-02-19

- The compatibility mode in the message type descriptor is defined and validated for each message type version

## [7.2.0] - 2024-02-15

- Message deserializers are now instantiated for each message listener
- Target type in deserializers can be overridden

## [7.1.0] - 2024-02-15

- Update encryption / decryption to be able to handle multiple key management system technologies

## [7.0.1] - 2024-02-09

- Fix git tags comparison in avro-maven-plugin for the message-type-registry

## [7.0.0] - 2024-02-02

- Removed support for v1 messaging contracts

## [6.5.0] - 2024-01-25

- Upgraded jeap-internal-spring-boot-parent from 4.4.1 to 4.5.0 (spring boot 3.2.2)

## [6.4.1] - 22.01.2024

- Remove leftover properties in embedded kafka defaults

## [6.4.0] - 16.01.2024

- Upgrade internal parent to 4.4.0

## [6.3.2] - 05.01.2024

- Exclude swagger annotations dependency from confluent schema registry client due to conflicts
- Upgrade internal parent to 4.3.2

## [6.3.1] - 28.12.2023

- Make KafkaProperties safe to use when refreshing properties
- Allow mixing legacy and multi-cluster kakfa properties for migration use cases

## [6.3.0] - 21.12.2023

- Upgrade avro to 1.11.3, avro-serializer to 7.5.1

## [6.2.1] - 15.12.2023

- Embedded kafka properties take precedence if embedded kafka is active

## [6.2.0] - 14.12.2023

- Upgrade jeap-internal-spring-boot-parent from 4.0.0 to 4.3.0 (spring boot 3.2)

## [6.1.0] - 13.12.2023

- Added basic support for reactive Kafka (multi-cluster)

## [6.0.6] - 08.12.2023

- Set kafka admin instance for cluster on KafkaTemplate

## [6.0.5] - 04.12.2023

- Make SSL properties for Kafka connection optional for AWS as they are not required

## [6.0.4] - 04.12.2023

- Fix commons-logging dependency conflict with spring-jcl

## [6.0.3] - 01.12.2023

- Enable observation also for non-default cluster kafka templates

## [6.0.2] - 30.11.2023

- Add genericDataRecordDeserializer to KafkaAvroSerdeProvider

## [6.0.1] - 22.11.2023

- Fix KafkaAdmin configuration for non-default cluster

## [6.0.0] - 22.11.2023

- Support configuring more than one kafka cluster connection
- Replace EmbeddedKafkaProperties with automated Embedded Kafka detection
- Add column "cluster_name" to jEAP messaging outbox. Use this script to update your schema:
  `ALTER TABLE deferred_message ADD COLUMN cluster_name varchar;`

## [5.1.2] - 17.11.2023

- Consider multiple classpath locations when looking for message contracts

## [5.1.1] - 08.09.2023

- Import EmbeddedKafkaProperties in KafkaIntegrationTestBase as it is always required for embedded kafka tests

## [5.1.0] - 22.08.2023

- Avro Compiler Maven Plugin: Detect changes to message types also when schema is not changed
- Avro Registry Maven Plugin: Detect dangling schema files

## [5.0.0] - 16.08.2023

- Upgrade internal parent to 4.0.0 (spring boot 3.1)

## [4.14.6] - 07.08.2023

- Fix overly strict consumer contract validation: Ignore consumed version

## [4.14.5] - 18.07.2023

- Added trigger for automatic upgrade of jeap-spring-boot-parent

## [4.14.4] - 13.07.2023

- Fix validation of message type definition in schemas: Now takes correct version into account

## [4.14.3] - 05.07.2023

- AWS MSK / Glue logging and property validation improvements
- Make sure to differentiate key and value schema per topic for AWS Glue

## [4.14.2] - 30.06.2023

- Setting a region for AWS MSK is now only mandatory when using assume-role authentication

## [4.14.1] - 29.06.2023

- Fixed: The security protocol value for AWS MSK is now set as a String value and not as an enum value

## [4.14.0] - 28.06.2023

- retrieve and store traceIdHigh from traceContext to support traceId128
- When using the transactional outbox, you MUST ADD these columns to the `deferred_message` table:
  * ```ALTER TABLE deferred_message ADD column trace_id_string varchar;```
  * ```ALTER TABLE deferred_message ADD column trace_id_high bigint;```

## [4.13.1] - 23.06.2023

- Use dependency management for AWS SDK from internal parent

## [4.13.0] - 21.06.2023

- Add support for AWS Glue schema registry
- Add support for AWS MSK IAM Authentication

## [4.12.0] - 15.06.2023

- Internal refactoring: Separate confluent schema registry specific code into separate module
  - Note: Some internal configuration classes have been moved, i.e. CustomKafkaAvro* are now located under
    ch.admin.bit.jeap.messaging.kafka.serde.confluent

## [4.11.2] - 30.05.2023

- Fixed missing default value for kafka bootstrap servers in integration tests without embedded kafka

## [4.11.1] - 23.05.2023

- Fixed a possible null pointer exception in MessageProcessingFailedEventBuilder.getSerializedMessage(..) that could
  prevent the sending of a MessageProcessingFailedEvent if the original message's key was deserialized to an
  EmptyMessageKey with a null message.

## [4.11.0] - 10.05.2023

### Changed

- Include metadata about the original message in the MessageProcessingFailedEvent to avoid the need to deserialize it in
  the error handling service
- Use random port for embedded kafka tests to avoid test interference

## [4.10.0] - 10.05.2023

Non-public version, encryption flag header is missing in MessageProcessingFailedEvent

## [4.9.0] - 26.04.2023

### Added

- Support for encryption and decryption of messages using the jeap crypto library.

## [4.8.3] - 20.04.2023

### Changed

- Upgrade internal parent to 3.4.1 (spring boot 2.7.11)

## [4.8.2] - 05.04.2023

### Changed

- Publish sources for generated message types

## [4.8.1] - 30.03.2023

### Changed

- Detect message contract app name indepent of current working directory

## [4.8.0] - 27.03.2023

### Changed

- Schema validation follows the message type hierarchy described
  - Type (Record) recognition still works on a naming convention-basis, i.e. for Records ending with 'Reference' or 
    'Event', etc.
  - With the new behavior, Records ending with Reference or References will only be validated when they belong to a
    DomainEvent or Command.

## [4.7.1] - 07.03.2023

### Changed

- Default lifecycle phase to 'none' for the publish-messaging-contracts mojo to activate it using direct execution

## [4.7.0] - 03.03.2023

### Changed

- Registry-Maven-Plugin:
  - it is no longer possible to modify existing definitions in the descriptor
  - it is now possible to add a new version of a message defining a key even if the first versions did not define a key

- IdempotentMessageHandler:
  - ignore major version in IdempotentProcessingIdentity
  - if the microservice already consumes messages containing a version number, this data must be migrated using a SQL
    script with Flyway (table idempotent_processing, column idempotence_id_context)

## [4.6.0] - 20.02.2023

### Changed

- Upgrading to Java 17
- Upgrading dependency versions (e.g. jeap-internal-parent to 3.4.0)

## [4.5.4] - 17.02.2023

### Changed

- Revert log volume reduction concerning consumer and producer interceptors

## [4.5.3] - 03.02.2023

### Changed

- Reduce log volume on level info
- Support multiple topic names in message type descriptor

## [4.5.2] - 12.01.2023

### Changed

- For performance reasons, remove Spring Data queries in favor of native queries for batch message deletion. 

## [4.5.1] - 20.12.2022

### Added

- Support for finding the spring boot application name for contract annotations in sibling modules 

## [4.5.0] - 12.12.2022

### Added

- Support for producing/consuming messages without contract check in integration tests

## [4.4.2] - 08.12.2022

### Changed

- Fix null pointer in generate contracts if default topic is null
- Fix defintion of JeapMessageAnnotationProcessor (add container annotations to process multiple annotations)

## [4.4.1] - 07.12.2022

### Changed

- Fix version in generated pom for common message types

## [4.4.0] - 07.12.2022

### Changed

- Avro Maven Plugin
  - Support parallelization of message type upload to maven repository
  - Made trunk branch name configurable
  - Support skipping message type compilation
  - Reference the latest common type dependency

## [4.3.3] - 29.11.2022

### Changed

- Fixed hard dependency on MeterRegistry class in ContractConfig

## [4.3.2] - 29.11.2022

### Changed

- Made DefaultContractsValidator public to allow for re-use in process context/archive services

## [4.3.1] - 17.11.2022

### Fixed

- Fixed spring boot app name detection in contracts annotation processor

## [4.3.0] - 16.11.2022

### Added

- Added publisher and consumer contract validation support for v2 contracts. 

## [4.2.0] - 05.11.2022

### Added

- Added options to configure different kafka bootstrap servers for consumers, producers and admin clients.

## [4.1.3] - 03.11.2022

### Fixed

- Spring boot app name in dot notation is detected correctly in contract annotation processor

## [4.1.2] - 31.10.2022

### Fixed

- Removed @EnableTransactionManagement annotation from the autoconfigurations for the idempotent message handler
  annotation
  and for the transactional outbox as those annotations could interfere with the same annotation provided by the
  application if
  the application specified an order parameter.

## [4.1.1] - 21.10.2022

### Fixed

- Fixed '"traceContext" is null' when sending a message with the transactional outbox if the transaction manager has not
  been
  instrumented by the brave tracing library (usually happens only in unit tests).

## [4.1.0] - 14.10.2022

### Added

- jeap-messaging-contract-maven-plugin: Uploads jeap message contracts to the message contract service

## [4.0.1] - 12.10.2022

### Fixed

- Avro-Maven-Plugin registry generates the java source files in the same directory and no more in separated directories

## [4.0.0] - 04.10.2022

### Changed

- New goals in Avro-Maven-Plugin to generate the message types from the registry and to publish the files
- Avro-Maven-Plugin generates java source files in separated directories per MessageType
- Generated message type avro bindings contain type metadata (TypeRef) if retrieved from a message type registry
- Replaced Spring Kafka SeekToCurrentErrorHandler (deprecated) with DefaultErrorHandler
- Add KafkaConsumerPropertiesValidator to validate if error handling properties are set when consumers are present
- Add jeap-messaging-contract-annotations
- Removed deprecated EventHandlerException (replaced by MessageHandlerException)
- Use causing event ID as key when producing a MessageProcessingFailedEvent
- Moved KafkaMockTestConfig to the new package 'mockkafka' to avoid exceptions if projects are using component scan on the 'kafka' package
- Upgraded to jeap internal parent 3.3.0 (spring boot 2.7)

### Fixed
 
- Fixed possible race conditions in tests.
- Add further changes...

## [3.9.1] - 28.06.2022

### Fixed

- Convert KafkaMockTestConfig to KafkaMockTestBase to avoid exceptions during integration tests

## [3.9.0] - 02.06.2022

### Added

- Add version label to message consumer/producer metrics
- Added messageTypeVersion attribute to deferred messages
- When using the transactional outbox, you MUST ADD this column to the `deferred_message` table:
  ```ALTER TABLE deferred_message ADD column message_type_version varchar;```

## [3.8.0] - 24.05.2022

### Added

- Added KafkaMockTestConfig to run integration tests without kafka

## [3.7.1] - 18.05.2022

### Fixed

- Type bounds on AvroMessageBuilder were too strict and led to compile errors with custom abstract message builders

## [3.7.0] - 16.05.2022

### Changed

- Generated Avro bindings for jEAP messages automatically provide the message type version. Setting a (possibly)
  outdated message version manually is being deprecated.

## [3.6.0] - 11.04.2022

### Added

- Added CreateProcessInstanceCommand to contracts exemption list in DefaultContractsProvider

## [3.5.2] - 04.04.2022

### Changed

- Upgraded internal parent to 2.3.3 (spring boot 2.6.6)

## [3.5.1] - 29.03.2022

### Changed

- Upgraded internal parent to 2.3.1 (spring boot 2.6.4)

## [3.5.0] - 09.02.2022

### Added

- Added ProducerMetricsInterceptor and ConsumerMetricsInterceptor to provide metrics on consuming and sending messages.

## [3.4.2] - 01.02.2022

### Fixed

Fixed Kafka serializer configuration incorrectly applied to jEAP messaging Kafka message and key serializer beans.

## [3.4.1] - 17.01.2022

### Bugfix
- In the Avro-Schema, it's now possible to use union with an Array. 

    Example:
    ```
    record IdlTestReferences {
      union {null, array<IdlTestReference>} references;
    }
    record IdlTestReference{
      string type;
      union{string, null} optionalId;
    }
    ```

Fixed reference properties validation (e.g. allow 'union {null, array<Something>} someArray').

## [3.4.0] - 12.01.2022

### Added

- Added support for querying and resending failed transactional outbox messages.

## [3.3.0] - 07.01.2022

### Added

- Added metrics and tracing to the transactional outbox.

## [3.2.0] - 22.12.2021

### Changed

- Updated internal parent to 2.2.0 (spring boot 2.6.2)

### Added

- Added transactional outbox.
- Added idempotent message handler annotation and idempotent processing repository.

## [3.1.3] - 26.10.2021

### Changed

- Message Type Registry Validator
  - Message reference values may be of any valid avro primitive type
  - Message references fields can be arrays
  - Command type schema is validated

## [3.1.2] - 06.10.2021

### Fixed

- Fixing ErrorServiceSender not logging trace ids.

## [3.1.1] - 28.09.2021

### Fixed

- Fixing ConsumerLoggingInterceptor not logging trace ids.

## [3.1.0] - 08.07.2021

### Changed

- Simplified spring-kafka configuration to use spring boot defaults wherever possible
- This also allows to use standard spring.kafka.* properties to configure the kafka client and spring-kafka

## [3.0.2] - 22.06.2021

### Changed

- Upgraded to jeap-internal-spring-boot-parent 2.0.2 (spring boot 2.5.1)

## [3.0.1] - 11.06.2021

### Changed

- Validate if the message type from the descriptor is found in a schema to detect typos

## [3.0.0] - 01.06.2021

### Changed

- Update to Spring Boot 2.5.0, including Spring Kafka 2.7.1

## [2.3.0] - 25.05.2021

### Changed

- If autoRegisterSchema is enabled, message senders now register new schemas for message types with the compatibility
  mode defined in the message type registry.

## [2.2.1] - 19.05.2021

### Fixed

- Accept definingSystem as valid attribute in event descriptor validator

## [2.2.0] - 06.05.2021

### Changed

- Deprecate EmbeddedKafkaExtension in favor of @EmbeddedKafka

## [2.1.4] - 03.05.2021

### Fixed

- Allow payload to be an optional field

## [2.1.3] - 28.04.2021

### Changes

- Using default values in MessageProcessingFailedEventBuilder if the original exception is invalid

## [2.1.2] - 23.02.2021

### Changes

- Explicitly delete generated jeap-messaging classes to avoid accidentally deleting other generated files

## [2.1.1] - 25.01.2021

### Changes

- Reduce log level if a component does not contain any contracts

## [2.1.0] - 25.01.2021

### Changes

- Replace KafkaLocalProperties with DefaultKafkaProperties, providing sensible defaults for productive use, with the
  ability to override properties for local usage. Note: Requires to set the following properties also for local
  development under 'jeap.messaging.kafka' (default values for a local docker setup shown in parentheses):
  - bootstrap-servers (http://localhost:9092)
  - schema-registry-url (http://localhost:7781)
  - security-protocol (SASL_PLAINTEXT)
  - set-compatibility-mode-none (true or false, depending on whether you wnat the local schema registry to validate
    schema changes)

### Fixes

- Fix schema validation for minor version updates for commands

## [2.0.0] - 19.01.2021

### Changes

- Propertyname: jeap.event.kafka --> jeap.messaging.kafka

## [1.2.0] - 17.12.2020

- Added prometheus metrics for contract settings

## [1.1.1] - 08.12.2020

- Fixed problems with producing error messages

## [1.1.0] - 03.12.2020

- Renamed jeap-messaging-registry-verifier into jeap-messaging-registry-maven-plugin

## [1.0.1] - 03.12.2020

- Fixed Tests due change on dazit-message-type-registry

## [1.0.0] - 27.11.2020

Initial release, based on jeap-domainevent 7.3.1
