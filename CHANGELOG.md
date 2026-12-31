# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.0.0/), and this project adheres
to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [11.58.0] - 2026-12-31

### Changed
- Update parent from 15.9.0 to 15.9.1
- update jeap-spring-boot-vault-starter from 25.57.0 to 25.58.0

## [11.57.0] - 2026-12-30

### Changed
- Update parent from 15.8.0 to 15.9.0
- update jeap-spring-boot-vault-starter from 25.56.0 to 25.57.0

## [11.56.0] - 2026-12-29

### Changed
- Update parent from 15.7.0 to 15.8.0
- update jeap-spring-boot-vault-starter from 25.55.0 to 25.56.0

## [11.55.0] - 2026-12-29

### Changed
- Update parent from 15.6.0 to 15.7.0
- update jeap-spring-boot-vault-starter from 25.54.0 to 25.55.0

## [11.54.0] - 2026-12-26

### Changed
- Update parent from 15.5.0 to 15.6.0
- update jeap-spring-boot-vault-starter from 25.53.1 to 25.54.0

## [11.53.1] - 2026-12-23

### Changed
- No changes. Republished to fix a missing artifact in the previous release.

## [11.53.0] - 2026-12-22

### Changed
- Update parent from 15.4.1 to 15.5.0
- update jeap-spring-boot-vault-starter from 25.52.0 to 25.53.1
- No changes. Republished to fix a missing artifact in the previous release.

## [11.52.0] - 2026-12-21

### Changed
- Update parent from 15.3.0 to 15.4.1
- update jeap-spring-boot-vault-starter from 25.51.0 to 25.52.0

## [11.51.0] - 2026-12-19

### Changed
- Update parent from 15.2.0 to 15.3.0
- update jeap-spring-boot-vault-starter from 25.50.0 to 25.51.0

## [11.50.0] - 2026-12-18

### Changed
- Update parent from 15.1.1 to 15.2.0
- update jeap-spring-boot-vault-starter from 25.49.0 to 25.50.0

## [11.49.0] - 2026-12-16

### Changed
- Improved the validation of Vault key references: the secret engine path and the key name may contain letters, digits, `_`, `-` and `.`, with path segments separated by a single `/`. The path and the key name are each limited to 512 characters. Other secret engine paths and key names are no longer supported, neither in the configuration nor when decrypting existing data.
- Vault key references are now validated when they are created, e.g. from the configuration at application startup.
- Key references and key provider ids that are not valid are no longer included in exception messages.

## [11.48.0] - 2026-12-16

### Changed
- Update parent from 15.1.0 to 15.1.1
- update jeap-spring-boot-vault-starter from 25.48.0 to 25.49.0

## [11.47.0] - 2026-12-15

### Changed
- Update parent from 15.0.0 to 15.1.0
- update jeap-spring-boot-vault-starter from 25.47.1 to 25.48.0

## [11.46.1] - 2026-12-15
### Changed
- update jeap-spring-boot-vault-starter from 25.47.0 to 25.47.1
- security-starter: read the client id of access tokens from the claims `client_id`, `azp` and `clientId` (in this order) instead of from `clientId` only. `JeapAuthenticationToken.getClientId()` and the log messages about tokens without an audience now also provide the client id for user tokens issued by Keycloak.
- security-starter: the log message about a token with a non-matching audience now identifies the token (issuer, subject, client id, context, audience).

## [11.46.0] - 2026-12-12

### Changed
- Update parent from 14.1.0 to 15.0.0
- update jeap-spring-boot-vault-starter from 25.46.0 to 25.47.0

## [11.45.0] - 2026-12-11
### Changed
- update jeap-spring-boot-vault-starter from 25.45.0 to 25.46.0
- security-starter: suppress Bearer authentication error descriptions by default (`suppress-error-description: false` opts out); retain suppressed diagnostics at DEBUG when INFO failure logging is disabled (ALVA-486).

## [11.44.0] - 2026-12-11

### Changed
- Update parent from 14.0.0 to 14.1.0
- update jeap-spring-boot-vault-starter from 25.44.0 to 25.45.0

## [11.43.0] - 2026-12-10

### Changed
- Update parent from 13.5.0 to 14.0.0
- update jeap-spring-boot-vault-starter from 25.43.2 to 25.44.0

## [11.42.1] - 2026-12-10
### Changed
- update jeap-spring-boot-vault-starter from 25.43.0 to 25.43.1
- postgresql-aws-starter: avoid an additional DB roundtrip per NULL parameter without SQL type (JEAP-7981) by
  setting `spring.jdbc.getParameterType.ignore=true` (Spring does not detect the PostgreSQL driver behind the
  AWS JDBC Wrapper)
- update jeap-spring-boot-vault-starter from 25.43.1 to 25.43.2
- postgresql-aws-starter: fix Sonar code smell (empty methods) in the NullParameterRoundtripProbe test helper

## [11.42.0] - 2026-12-09

### Changed
- Update parent from 13.4.0 to 13.5.0
- update jeap-spring-boot-vault-starter from 25.42.0 to 25.43.0

## [11.41.0] - 2026-12-08

### Changed
- Update parent from 13.3.0 to 13.4.0
- update jeap-spring-boot-vault-starter from 25.41.0 to 25.42.0

## [11.40.0] - 2026-12-07

### Changed
- Update parent from 13.2.0 to 13.3.0
- update jeap-spring-boot-vault-starter from 25.40.0 to 25.41.0

## [11.39.0] - 2026-12-05

### Changed
- Update parent from 13.1.0 to 13.2.0
- update jeap-spring-boot-vault-starter from 25.39.0 to 25.40.0

## [11.38.0] - 2026-12-04

### Changed
- Update parent from 13.0.0 to 13.1.0
- update jeap-spring-boot-vault-starter from 25.38.0 to 25.39.0

## [11.37.0] - 2026-12-03

### Changed
- Update parent from 12.0.1 to 13.0.0
- update jeap-spring-boot-vault-starter from 25.37.0 to 25.38.0
- Security starter IT support (`jeap-spring-boot-security-starter-it`): depend on `io.rest-assured:json-path-gpath`
  explicitly, as REST Assured 7 no longer brings a JSON path engine along with `rest-assured`.

## [11.36.0] - 2026-12-01

### Changed
- Update parent from 12.0.0 to 12.0.1
- Publish releases to Maven Central again
- update jeap-spring-boot-vault-starter from 25.35.0 to 25.37.0

## [11.35.0] - 2026-11-25

### Changed
- Update parent from 11.17.0 to 12.0.0
- update jeap-spring-boot-vault-starter from 25.34.0 to 25.35.0
- Application starter: adapt the reverse proxy defaults to Spring Boot 4.2. The forwarded header strategy now
  defaults to `server.request.header.forwarded.strategy=web-server` (replacing the deprecated
  `server.forward-headers-strategy=NATIVE`), and only if the application sets neither of the two properties itself,
  so an application's own setting of either property is respected (Spring Boot refuses to start if both are set).
  The `server.tomcat.use-relative-redirects=true` default was dropped, as Spring Boot defaults to relative redirects.

## [11.34.0] - 2026-11-21

### Changed
- Update parent from 11.16.0 to 11.17.0
- update jeap-spring-boot-vault-starter from 25.33.0 to 25.34.0

## [11.33.0] - 2026-11-19

### Changed
- Update parent from 11.15.0 to 11.16.0
- update jeap-spring-boot-vault-starter from 25.32.0 to 25.33.0

## [11.32.0] - 2026-11-17

### Changed
- Update parent from 11.14.0 to 11.15.0
- update jeap-spring-boot-vault-starter from 25.31.0 to 25.32.0

## [11.31.0] - 2026-11-14

### Changed
- Update parent from 11.13.0 to 11.14.0
- update jeap-spring-boot-vault-starter from 25.30.0 to 25.31.0

## [11.30.0] - 2026-11-10

### Changed
- Update parent from 11.12.0 to 11.13.0
- update jeap-spring-boot-vault-starter from 25.29.0 to 25.30.0

## [11.29.0] - 2026-11-09

### Changed
- Update parent from 11.11.0 to 11.12.0
- update jeap-spring-boot-vault-starter from 25.28.0 to 25.29.0

## [11.28.0] - 2026-11-03

### Changed
- Update parent from 11.10.0 to 11.11.0
- update jeap-spring-boot-vault-starter from 25.27.0 to 25.28.0

## [11.27.0] - 2026-11-03

### Changed
- Update parent from 11.9.2 to 11.10.0
- update jeap-spring-boot-vault-starter from 25.26.0 to 25.27.0

## [11.26.0] - 2026-10-31

### Changed
- Update parent from 11.9.1 to 11.9.2
- update jeap-spring-boot-vault-starter from 25.25.0 to 25.26.0

## [11.25.0] - 2026-10-28

### Changed
- Update parent from 11.9.0 to 11.9.1
- update jeap-spring-boot-vault-starter from 25.24.0 to 25.25.0

## [11.24.0] - 2026-10-27

### Changed
- Update parent from 11.8.1 to 11.9.0
- update jeap-spring-boot-vault-starter from 25.23.0 to 25.24.0

## [11.23.0] - 2026-10-27

### Changed
- Update parent from 11.8.0 to 11.8.1
- update jeap-spring-boot-vault-starter from 25.22.0 to 25.23.0

## [11.22.0] - 2026-10-26

### Changed
- Update parent from 11.7.0 to 11.8.0
- update jeap-spring-boot-vault-starter from 25.21.0 to 25.22.0

## [11.21.0] - 2026-10-24

### Changed
- Update parent from 11.6.0 to 11.7.0
- update jeap-spring-boot-vault-starter from 25.20.0 to 25.21.0

## [11.20.0] - 2026-10-20

### Changed
- Update parent from 11.5.0 to 11.6.0
- update jeap-spring-boot-vault-starter from 25.19.0 to 25.20.0

## [11.19.0] - 2026-10-17

### Changed
- Update parent from 11.4.1 to 11.5.0
- update jeap-spring-boot-vault-starter from 25.18.0 to 25.19.0

## [11.18.0] - 2026-10-15
### Changed
- update jeap-spring-boot-vault-starter from 25.17.0 to 25.18.0
- Add the platform-independent `@RetryOnDatabaseFailover` annotation. Retryable failures remain
  limited to the supported AWS JDBC failover case.
- Deprecate `@RetryOnAwsJdbcFailover` in favor of `@RetryOnDatabaseFailover`; retain it as a
  compatibility alias with the same retry settings.

## [11.17.0] - 2026-10-13

### Changed
- Update parent from 11.4.0 to 11.4.1
- update jeap-spring-boot-vault-starter from 25.16.0 to 25.17.0

## [11.16.0] - 2026-10-10

### Changed
- Update parent from 11.2.0 to 11.4.0
- update jeap-spring-boot-vault-starter from 25.15.0 to 25.16.0

## [11.15.0] - 2026-10-05

### Changed
- Update parent from 11.1.3 to 11.2.0
- update jeap-spring-boot-vault-starter from 25.14.0 to 25.15.0

## [11.14.0] - 2026-10-01

### Changed
- Update parent from 11.1.2 to 11.1.3
- update jeap-spring-boot-vault-starter from 25.13.0 to 25.14.0

## [11.13.0] - 2026-10-01

### Changed
- Update parent from 11.1.1 to 11.1.2
- update jeap-spring-boot-vault-starter from 25.12.0 to 25.13.0

## [11.12.0] - 2026-09-29

### Changed
- Update parent from 11.1.0 to 11.1.1
- update jeap-spring-boot-vault-starter from 25.11.0 to 25.12.0

## [11.11.0] - 2026-09-26

### Changed
- Update parent from 11.0.0 to 11.1.0
- update jeap-spring-boot-vault-starter from 25.10.0 to 25.11.0

## [11.10.0] - 2026-09-24
### Changed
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

## [11.9.0] - 2026-09-22

### Changed
- Update parent from 10.0.1 to 11.0.0
- update jeap-spring-boot-vault-starter from 25.8.0 to 25.9.0

## [11.8.0] - 2026-09-22

### Changed
- Update parent from 10.0.0 to 10.0.1
- update jeap-spring-boot-vault-starter from 25.7.0 to 25.8.0

## [11.7.0] - 2026-09-19

### Changed
- Update parent from 9.7.1 to 10.0.0
- update jeap-spring-boot-vault-starter from 25.6.0 to 25.7.0

## [11.6.0] - 2026-09-17

### Changed
- Update parent from 9.7.0 to 9.7.1
- update jeap-spring-boot-vault-starter from 25.5.0 to 25.6.0
- Configure the AWS JDBC Wrapper's HikariCP exception override so recoverable failover connections are not evicted.

## [11.5.0] - 2026-09-17

### Changed
- Update parent from 9.6.2 to 9.7.0
- update jeap-spring-boot-vault-starter from 25.4.0 to 25.5.0

## [11.4.0] - 2026-09-15

### Changed
- Update parent from 9.6.1 to 9.6.2
- update jeap-spring-boot-vault-starter from 25.3.0 to 25.4.0

## [11.3.0] - 2026-09-15

### Changed
- Update parent from 9.6.0 to 9.6.1
- update jeap-spring-boot-vault-starter from 25.2.0 to 25.3.0

## [11.2.0] - 2026-09-12

### Changed
- Update parent from 9.5.0 to 9.6.0
- update jeap-spring-boot-vault-starter from 25.1.0 to 25.2.0

## [11.1.0] - 2026-09-11

### Changed
- Update parent from 9.4.2 to 9.5.0
- update jeap-spring-boot-vault-starter from 25.0.0 to 25.1.0

## [11.0.0] - 2026-09-11
### Changed
- update jeap-spring-boot-vault-starter from 24.33.0 to 25.0.0
- Default the AWS Advanced JDBC Wrapper dialect to `aurora-pg`, avoiding database-dialect auto-detection for Aurora
  PostgreSQL. Applications using standard RDS PostgreSQL must override
  `jeap.datasource.aws.wrapper.target-data-source-properties.wrapperDialect=rds-pg`.

## [10.31.0] - 2026-09-10

### Changed
- Update parent from 9.4.1 to 9.4.2
- update jeap-spring-boot-vault-starter from 24.32.0 to 24.33.0

## [10.30.0] - 2026-09-09

### Changed
- Update parent from 9.4.0 to 9.4.1
- update jeap-spring-boot-vault-starter from 24.31.0 to 24.32.0

## [10.29.0] - 2026-09-09
### Changed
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

## [10.28.0] - 2026-09-09

### Changed
- Update parent from 9.3.0 to 9.4.0
- update jeap-spring-boot-vault-starter from 24.29.0 to 24.30.0

## [10.27.0] - 2026-09-05

### Changed
- Update parent from 9.2.2 to 9.3.0
- update jeap-spring-boot-vault-starter from 24.28.0 to 24.29.0

## [10.26.0] - 2026-09-03
### Changed
- update jeap-spring-boot-vault-starter from 24.27.0 to 24.28.0
- Error responses from paths handled by `jeap-spring-boot-web-config-starter` now use
  `Cache-Control: no-store` instead of inheriting long-lived caching based on the request suffix.
  Cacheable responses now also emit standards-compliant HTTP dates in the `Expires` header.
- Resolve the built-in introspection conditions' fallback with `BindResult.orElseGet` instead of `orElse` so that the
  unboxed result is non-null by contract, addressing a SonarQube null-pointer finding. No behavior change.

## [10.25.0] - 2026-09-03

### Changed
- Update parent from 9.2.1 to 9.2.2
- update jeap-spring-boot-vault-starter from 24.26.0 to 24.27.0

## [10.24.0] - 2026-09-02
### Changed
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

## [10.23.0] - 2026-09-02

### Changed
- Update parent from 9.2.0 to 9.2.1
- update jeap-spring-boot-vault-starter from 24.24.0 to 24.25.0

## [10.22.0] - 2026-08-29

### Changed
- Update parent from 9.1.0 to 9.2.0
- update jeap-spring-boot-vault-starter from 24.23.1 to 24.24.0

## [10.21.2] - 2026-08-28

### Fixed
- Exclude both AWS SDK Apache HTTP clients when using the URL connection client.

## [10.21.1] - 2026-08-28

### Changed
- update jeap-spring-boot-vault-starter from 24.23.0 to 24.23.1

## [10.21.0] - 2026-08-27

### Changed
- Update parent from 9.0.3 to 9.1.0
- update jeap-spring-boot-vault-starter from 24.22.0 to 24.23.0

## [10.20.0] - 2026-08-27

### Changed
- Update parent from 9.0.1 to 9.0.3
- update jeap-spring-boot-vault-starter from 24.20.1 to 24.22.0
- Update parent from 9.0.2 to 9.0.3

## [10.19.2] - 2026-08-26

### Fixed
- Exclude the AWS SDK Apache 5 HTTP client when using the URL connection client.

## [10.19.1] - 2026-08-26
### Changed
- update jeap-spring-boot-vault-starter from 24.20.0 to 24.20.1

## [10.19.0] - 2026-08-22

### Changed
- Update parent from 9.0.0 to 9.0.1
- update jeap-spring-boot-vault-starter from 24.19.0 to 24.20.0

## [10.18.0] - 2026-08-20

### Changed
- Update parent from 8.13.0 to 9.0.0
- update jeap-spring-boot-vault-starter from 24.18.0 to 24.19.0
- Fix failing token introspection when a client id contains colons by URL-encoding the client id and secret before
  using them as basic auth credentials (see RFC 6749).

## [10.17.0] - 2026-08-19

### Changed
- Update parent from 8.12.1 to 8.13.0
- update jeap-spring-boot-vault-starter from 24.17.0 to 24.18.0

## [10.16.0] - 2026-08-19

### Changed
- Update parent from 8.12.0 to 8.12.1
- update jeap-spring-boot-vault-starter from 24.16.0 to 24.17.0

## [10.15.0] - 2026-08-18

### Changed
- Update parent from 8.11.0 to 8.12.0
- update jeap-spring-boot-vault-starter from 24.15.0 to 24.16.0

## [10.14.0] - 2026-08-17

### Changed
- Update parent from 8.10.0 to 8.11.0
- update jeap-spring-boot-vault-starter from 24.14.0 to 24.15.0

## [10.13.0] - 2026-08-13

### Changed
- Update parent from 8.9.1 to 8.10.0
- update jeap-spring-boot-vault-starter from 24.12.0 to 24.14.0

## [10.12.0] - 2026-08-12

### Changed
- Update parent from 8.8.0 to 8.9.1
- update jeap-spring-boot-vault-starter from 24.11.0 to 24.12.0

## [10.11.0] - 2026-08-11

### Changed
- Update parent from 8.7.1 to 8.8.0
- update jeap-spring-boot-vault-starter from 24.10.0 to 24.11.0

## [10.10.0] - 2026-08-10

### Changed
- Update parent from 8.7.0 to 8.7.1
- update testcontainers-floci from 2.11.0 to 2.13.0
- update jeap-spring-boot-vault-starter from 24.9.0 to 24.10.0
- update aws-advanced-jdbc-wrapper from 4.0.1 to 4.3.0
- update springdoc-openapi from 3.0.3 to 3.1.0

## [10.9.0] - 2026-08-08

### Changed
- Update parent from 8.6.1 to 8.7.0
- update jeap-spring-boot-vault-starter from 24.8.0 to 24.9.0

## [10.8.0] - 2026-08-04

### Changed
- Update parent from 8.6.0 to 8.6.1
- update jeap-spring-boot-vault-starter from 24.7.0 to 24.8.0

## [10.7.0] - 2026-08-01

### Changed
- Update parent from 8.5.6 to 8.6.0
- update jeap-spring-boot-vault-starter from 24.6.1 to 24.7.0

## [10.6.1] - 2026-07-30
### Changed
- update jeap-spring-boot-vault-starter from 24.6.0 to 24.6.1
- `ReadReplicaAwareTransactionManager`: Fixed a race condition in the lazy creation of the transaction counters.
  Transactions started concurrently while the counters were being created could observe a partially initialized
  state and fail with a `NullPointerException`, e.g. when kafka messages are consumed right after startup. Both
  counters are now published together. In addition, a failure to resolve the `MeterRegistry` no longer fails the
  transaction: it is logged once, and the counters are created on a subsequent transaction.

## [10.6.0] - 2026-07-28

### Changed
- Update parent from 8.5.5 to 8.5.6
- update jeap-spring-boot-vault-starter from 24.5.0 to 24.6.0

## [10.5.0] - 2026-07-28
### Changed
- update jeap-spring-boot-vault-starter from 24.4.0 to 24.5.0
- Load the existing monitoring and Actuator defaults early through
  `SpringBootActuatorEndpointActivator`, while retaining lower precedence than application
  configuration. Our working assumption is that loading these defaults later via
  `@PropertySource` allowed Spring Boot 4 to evaluate the Prometheus auto-configuration before the
  endpoint was enabled, so `/actuator/prometheus` was not registered and requests fell through to
  the application's OAuth security chain. The existing `management.endpoint.<id>.enabled`
  properties remain unchanged for backwards compatibility.

## [10.4.0] - 2026-07-25

### Changed
- Update parent from 8.5.4 to 8.5.5
- update jeap-spring-boot-vault-starter from 24.3.0 to 24.4.0

## [10.3.0] - 2026-07-23

### Changed
- Update parent from 8.5.3 to 8.5.4
- update jeap-spring-boot-vault-starter from 24.2.0 to 24.3.0

## [10.2.0] - 2026-07-23

### Changed
- Update parent from 8.5.2 to 8.5.3
- update jeap-spring-boot-vault-starter from 24.1.0 to 24.2.0

## [10.1.0] - 2026-07-22

### Changed
- Update parent from 8.5.0 to 8.5.2
- update jeap-spring-boot-vault-starter from 24.0.0 to 24.1.0

## [10.0.0] - 2026-07-17
### Changed
- update jeap-spring-boot-vault-starter from 23.15.0 to 24.0.0
- Provide the official WireMock Spring Boot integration without exposing WireMock's Jetty dependencies, replacing direct WireMock standalone dependencies across all modules.

## [9.16.0] - 2026-07-15

### Changed
- Update parent from 8.4.0 to 8.5.0
- update jeap-spring-boot-vault-starter from 23.14.0 to 23.15.0

## [9.15.0] - 2026-07-13

### Changed
- Update parent from 8.3.4 to 8.4.0
- update jeap-spring-boot-vault-starter from 23.13.0 to 23.14.0

## [9.14.0] - 2026-07-09
### Changed
- update jeap-spring-boot-vault-starter from 23.12.0 to 23.13.0
- `jeap-spring-boot-security-starter-test`: add named role profiles in `OidcAuthorizationMockServer` via `withRoleProfile(...)`, plus profile switching via `setActiveProfile(...)`.
- `jeap-spring-boot-security-starter-test`: add convenience identity-claim setters in `OidcAuthorizationMockServer` (`withGivenName(...)`, `withFamilyName(...)`, `withName(...)`, `withLocale(...)`) for access token, ID token and userinfo responses.
- `jeap-spring-boot-security-starter-test`: `OidcAuthorizationMockServer.reset()` now restores the default profile and clears runtime OAuth state without rotating the JWKS key.

## [9.13.0] - 2026-07-09
### Changed
- update jeap-spring-boot-vault-starter from 23.11.0 to 23.12.0
- Add OIDC Authorization mock server.

## [Unreleased]

### Changed
- Replaced LocalStack with Floci (floci.io) as AWS emulator in the integration tests

## [9.12.0] - 2026-07-09
### Changed
- update jeap-spring-boot-vault-starter from 23.10.2 to 23.11.0
- `jeap-spring-boot-swagger`: translate the actuator OpenAPI group's title and description from German to English ("Monitoring Endpunkte" → "Monitoring Endpoints")
- Update documentation 

## [9.11.2] - 2026-07-06
### Changed
- update jeap-spring-boot-vault-starter from 23.10.1 to 23.10.2
- Fix deprecated `@Valid` container annotation on `authServers` in `ResourceServerProperties` (Hibernate Validator warning HV000271)

## [9.11.1] - 2026-07-01
### Changed
- update jeap-spring-boot-vault-starter from 23.10.0 to 23.10.1
- Add missing `test` scope to test/mock dependencies (`spring-boot-webmvc-test` in swagger starter, `wiremock-standalone` in security starter)

## [9.11.0] - 2026-06-30

### Changed
- Update parent from 8.3.3 to 8.3.4
- update jeap-spring-boot-vault-starter from 23.9.0 to 23.10.0

## [9.10.0] - 2026-06-23

### Changed
- Update parent from 8.3.2 to 8.3.3
- update jeap-spring-boot-vault-starter from 23.8.0 to 23.9.0

## [9.9.0] - 2026-06-22

### Changed
- Update parent from 8.3.1 to 8.3.2
- update jeap-spring-boot-vault-starter from 23.7.0 to 23.8.0

## [9.8.0] - 2026-06-18

### Changed
- Update parent from 8.3.0 to 8.3.1
- update jeap-spring-boot-vault-starter from 23.6.0 to 23.7.0

## [9.7.0] - 2026-06-17
### Changed
- update jeap-spring-boot-vault-starter from 23.5.2 to 23.6.0
- Update parent from 8.2.0 to 8.3.0

## [9.6.0] - 2026-06-17

### Changed
- Update parent from 8.2.0 to 8.3.0
- Deprecated spring boot starter
- Sonar issues
- update jeap-spring-boot-vault-starter from 23.5.0 to 23.5.2

## [9.5.0] - 2026-06-12

### Changed
- Update parent from 8.1.0 to 8.2.0
- Remove logstash version because it is managed by the internal parent now
- update jeap-spring-boot-vault-starter from 23.4.0 to 23.5.0

## [9.4.0] - 2026-06-11
### Changed
  responses (e.g. Spring Boot's welcome page forwarding `/` to `index.html`). ETag content-caching is now disabled
  for FORWARD/INCLUDE dispatches so forwarded responses are served with their full body (without an ETag); regular
  requests keep their ETag unchanged.
- update jeap-spring-boot-vault-starter from 23.3.0 to 23.4.0
- `jeap-spring-boot-web-config-starter`: the ShallowEtag filter no longer swallows the body of `forward:`-ed

## [9.3.0] - 2026-06-09
### Changed
- update jeap-spring-boot-vault-starter from 23.2.0 to 23.3.0
- Update logstash-logback-encoder from 8.1 to 9.0 (migrates to Jackson 3)
- Update aws-advanced-jdbc-wrapper version to 4.0.1

## [9.2.0] - 2026-06-04

### Changed
- Update parent from 8.0.1 to 8.1.0
- update jeap-spring-boot-vault-starter from 23.1.0 to 23.2.0
- update guava-testlib from 33.5.0-jre to 33.6.0-jre

## [9.1.0] - 2026-06-01

### Changed
- Update parent from 7.0.0 to 8.0.1
- update jeap-spring-boot-vault-starter from 23.0.0 to 23.1.0

## [9.0.0] - 2026-05-26
### Changed
- Official release with spring boot 4
- It ignores requests with Accept: text/event-stream as the `ShallowEtagFilter` was waiting for the response to complete
  which never happens as it is a stream.
- update jeap-spring-boot-vault-starter from 22.5.0-alpha-springboot4 to 22.5.1-alpha-springboot4
- Custom subclass of `ShallowEtagFilter` called `SseAwareEtagHeaderFilter`
- Set `SseAwareEtagHeaderFilter` as default bean for the ShallowEtagFilter. 
- escaping Spring's MVC handling while the trace context (`traceId`, `spanId`) is still present.
  Enable via `jeap.logging.rest.unhandled-exception-logging.enabled=true`.
- update jeap-spring-boot-vault-starter from 22.4.0-alpha-springboot4 to 22.5.0-alpha-springboot4
- Added opt-in `UnhandledExceptionLoggingFilter` in `jeap-spring-boot-logging-starter` that logs exceptions

## [7.3.0] - 2026-04-16

### Changed
- Update parent from 6.0.2 to 6.0.3
- update jeap-spring-boot-vault-starter from 21.2.0 to 21.3.0

## [7.2.0] - 2026-04-13

### Changed
- Update parent from 6.0.0 to 6.0.2
- update jeap-spring-boot-vault-starter from 21.1.0 to 21.2.0

## [7.1.0] - 2026-04-02

### Changed
- Update parent from 5.20.0 to 6.0.0
- update jeap-spring-boot-vault-starter from 21.0.0 to 21.1.0

## [7.0.0] - 2026-03-30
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
- update jeap-spring-boot-vault-starter from 20.5.0 to 21.0.0
- **Breaking:** Renamed operation-only methods in `SemanticRoleRepository` for clarity. Methods that query by operation
- Added input validation to `SemanticRoleRepository` that detects misuse where full token role strings containing

## [6.5.0] - 2026-03-26

### Changed
- Update parent from 5.19.4 to 5.20.0
- update jeap-spring-boot-vault-starter from 20.4.0 to 20.5.0

## [6.4.0] - 2026-03-23

### Changed
- Update parent from 5.19.3 to 5.19.4
- update jeap-spring-boot-vault-starter from 20.3.0 to 20.4.0

## [6.3.0] - 2026-03-18
### Changed
- update jeap-spring-boot-vault-starter from 20.2.0 to 20.3.0
- Added an eIAM claim set converter that can adapt eIAM-issued access tokens for jeap security.

## [6.2.0] - 2026-03-17
### Changed
- update jeap-spring-boot-vault-starter from 20.1.0 to 20.2.0
- Added support for a different set of semantic role parts separators.

## [6.1.0] - 2026-03-12

### Changed
- Update parent from 5.19.2 to 5.19.3
- update jeap-spring-boot-vault-starter from 20.0.0 to 20.1.0

## [6.0.0] - 2026-03-11
### Changed
  - **Removed**
    - Support for reactive/webflux
    - Support removed from monitoring, tracing, swagger, security web-config starters
- update jeap-spring-boot-vault-starter from 19.16.0 to 20.0.0
-  Breaking Change

## [5.16.0] - 2026-03-10

### Changed
- Update parent from 5.19.0 to 5.19.2
- update jeap-spring-boot-vault-starter from 19.15.0 to 19.16.0

## [5.15.0] - 2026-03-02

### Changed
- Update parent from 5.18.0 to 5.19.0
- update jeap-spring-boot-vault-starter from 19.14.0 to 19.15.0

## [5.14.0] - 2026-02-25

### Changed
- Update parent from 5.17.1 to 5.18.0
- update jeap-spring-boot-vault-starter from 19.13.0 to 19.14.0

## [5.13.0] - 2026-01-27

### Changed
- Update parent from 5.17.0 to 5.17.1
- update jeap-spring-boot-vault-starter from 19.12.0 to 19.13.0

## [5.12.0] - 2026-01-21
### Changed
- update jeap-spring-boot-vault-starter from 19.11.0 to 19.12.0
- Removed X-XSS-Protection header as recommended in https://developer.mozilla.org/en-US/docs/Web/HTTP/Reference/Headers/X-XSS-Protection

## [5.11.0] - 2026-01-20
### Changed
- update jeap-spring-boot-vault-starter from 19.10.0 to 19.11.0
- Default server.forward-headers-strategy to NATIVE

## [5.10.0] - 2026-01-16
### Changed
  Enable via the `jeap.health.metric.contributor-metrics.enabled` property.
- update jeap-spring-boot-vault-starter from 19.9.0 to 19.10.0
- Added support for exposing additional metrics about application health contributors.

## [5.9.0] - 2026-01-14

### Changed
- Update parent from 5.16.8 to 5.17.0
- update jeap-spring-boot-vault-starter from 19.8.0 to 19.9.0
- update testcontainers from 1.21.3 to 1.21.4

## [5.8.0] - 2026-01-07

### Changed
- Update parent from 5.16.7 to 5.16.8
- update jeap-spring-boot-vault-starter from 19.7.0 to 19.8.0

## [5.7.0] - 2025-12-22

### Changed
- Update parent from 5.16.6 to 5.16.7
- update jeap-spring-boot-vault-starter from 19.6.0 to 19.7.0

## [5.6.0] - 2025-12-19

### Changed
- Update parent from 5.16.5 to 5.16.6
- update jeap-spring-boot-vault-starter from 19.5.0 to 19.6.0

## [5.5.0] - 2025-12-17

### Changed
- Update parent from 5.16.4 to 5.16.5
- update jeap-spring-boot-vault-starter from 19.4.1 to 19.5.0

## [5.4.1] - 2025-12-16
### Changed
- update jeap-spring-boot-vault-starter from 19.4.0 to 19.4.1
- Fix logback warnings due to deprecated features being used in the configuration

## [5.4.0] - 2025-12-15

### Changed
- Update parent from 5.16.3 to 5.16.4
- update jeap-spring-boot-vault-starter from 19.3.0 to 19.4.0

## [5.3.0] - 2025-12-08

### Changed
- Update parent from 5.16.2 to 5.16.3
- update jeap-spring-boot-vault-starter from 19.2.0 to 19.3.0

## [5.2.0] - 2025-12-08

### Changed
- Update parent from 5.16.1 to 5.16.2
- update jeap-spring-boot-vault-starter from 19.1.0 to 19.2.0

## [5.1.0] - 2025-12-04

### Changed
- Update parent from 5.16.0 to 5.16.1
- update jeap-spring-boot-vault-starter from 19.0.0 to 19.1.0

## [5.0.0] - 2025-12-03
### Changed
- update jeap-spring-boot-vault-starter from 18.5.0 to 19.0.0
-  Breaking Change
    - **Removed**
      - jeap-spring-boot-cloud-autoconfig-starter
      - jeap-spring-boot-config-starter
      - other cloudfoundry specifics


## [4.5.0] - 2025-11-28

### Changed
- Update parent from 5.15.1 to 5.16.0
- update jeap-spring-boot-vault-starter from 18.4.0 to 18.5.0

## [4.4.0] - 2025-11-14
### Changed
- update jeap-spring-boot-vault-starter from 18.3.0 to 18.4.0
- Update aws-advanced-jdbc-wrapper from 2.5.4 to 2.6.6


## [4.3.0] - 2025-11-12

### Changed
- Update parent from 5.15.0 to 5.15.1
- update jeap-spring-boot-vault-starter from 18.2.0 to 18.3.0

## [4.2.0] - 2025-10-02

### Changed
- Update parent from 5.14.0 to 5.15.0
- updated springdoc-openapi from 2.8.9 to 2.8.13
- update jeap-spring-boot-vault-starter from 18.1.0 to 18.2.0
- updated java-cfenv from 3.4.0 to 3.5.0

## [4.1.0] - 2025-09-19

### Changed
- Update parent from 5.13.0 to 5.14.0
- update jeap-spring-boot-vault-starter from 18.0.0 to 18.1.0

## [4.0.0] - 2025-09-02
### Changed
- update jeap-spring-boot-vault-starter from 17.43.0 to 18.0.0
- Support for the Spring Cloud bootstrap context mechanism has been removed. Use the spring.config.import mechanism
  instead for your (external) microservice configuration. 


## [3.28.0] - 2025-09-01
### Changed
- update jeap-spring-boot-vault-starter from 17.42.0 to 17.43.0
- The OAuth 2.0 client-related code has been extracted into its own starter, which is imported by the
  jeap-spring-boot-security-starter to maintain backward compatibility.


## [3.27.0] - 2025-08-26

### Changed
- Update parent from 5.12.1 to 5.13.0
- update jeap-spring-boot-vault-starter from 17.41.0 to 17.42.0

## [3.26.0] - 2025-08-14

### Changed
- Update parent from 5.12.0 to 5.12.1
- update jeap-spring-boot-vault-starter from 17.40.1 to 17.41.0

## [3.25.1] - 2025-08-08
### Changed
- update jeap-spring-boot-vault-starter from 17.40.0 to 17.40.1
- Make feature-policy header configurable in jeap-spring-boot-web-config-starter


## [3.25.0] - 2025-08-05

### Changed
- Update parent from 5.11.0 to 5.12.0
- updated springdoc-openapi from 2.8.6 to 2.8.9
- updated wiremock from 3.12.1 to 3.13.1
- update jeap-spring-boot-vault-starter from 17.39.3 to 17.40.0
- updated logstash from 8.0 to 8.1

## [3.24.3] - 2025-07-09
### Changed
- update jeap-spring-boot-vault-starter from 17.39.2 to 17.39.3
- switch from deprecated org.springframework.boot.autoconfigure.security.oauth2.client.servlet.OAuth2ClientAutoConfiguration to org.springframework.boot.autoconfigure.security.oauth2.client.OAuth2ClientAutoConfiguration


## [3.24.2] - 2025-07-09
### Changed
- update jeap-spring-boot-vault-starter from 17.39.1 to 17.39.2
- ServletRequestSecurityTracer now properly handles non-REST requests (e.g., SOAP) by falling back to the request URI when the REST HandlerMapping pattern is not available.


## [3.24.1] - 2025-07-07
### Changed
- update jeap-spring-boot-vault-starter from 17.39.0 to 17.39.1
- Make sure JeapPostgreSQLAWSDataSourceAutoConfig is evaluated before Spring's DataSourceAutoConfiguration to avoid
  DataSource bean conflicts.


## [3.24.0] - 2025-07-04

### Changed
- Update parent from 5.10.2 to 5.11.0
- update jeap-spring-boot-vault-starter from 17.38.0 to 17.39.0
- update testcontainers from 1.21.0 to 1.21.3
- update guava-testlib from 31.1-jre to 33.4.8-jre

## [3.23.0] - 2025-06-18

### Changed
- Update parent from 5.10.1 to 5.10.2
- update jeap-spring-boot-vault-starter.version from 17.37.0 to 17.38.0

## [3.22.1] - 2025-06-17

### Changed
- Update because to upload (central-publish) didn't work properly

## [3.22.0] - 2025-06-17

### Changed
- Update parent from 5.10.0 to 5.10.1
- update jeap-spring-boot-vault-starter.version from 17.36.0 to 17.37.0

## [3.21.0] - 2025-06-13

### Changed
- Update parent from 5.9.0 to 5.10.0
- update jeap-spring-boot-vault-starter.version from 17.35.0 to 17.36.0

## [3.20.0] - 2025-06-12
### Changed
- update jeap-spring-boot-vault-starter.version from 17.34.0 to 17.35.0
- security-starter-test: removed spring-security-rsa dependency as its functionality is now included in spring-security


## [3.19.0] - 2025-06-05
### Changed
- update jeap-spring-boot-vault-starter.version from 17.32.0 to 17.34.0
- Update parent from 5.8.1 to 5.9.0

## [3.18.0] - 2025-06-04

### Changed

- Update parent from 5.8.1 to 5.9.0

### Bugfix

- Project Name now required for uploads to Maven Central

## [3.17.0] - 2025-05-26
### Changed

- update jeap-spring-boot-vault-starter.version from 17.25.0 to 17.32.0
- Update parent from 5.8.0 to 5.8.1

## [3.16.0] - 2025-05-09

### Changed

- Support getting encrypted S3 objects by version ID in the crypto S3 template

## [3.15.0] - 2025-04-30

### Changed

- Update parent from 5.7.0 to 5.8.0

## [3.14.0] - 2025-03-27

### Changed

- Update parent from 5.6.0 to 5.7.0
- update jeap-spring-boot-vault-starter from 17.21.0 to 17.25.0
- update testcontainers from 1.19.8 to 1.20.6

## [3.13.0] - 2025-03-06

### Changed

- Removed conflicting versions of the Amazon Corretto Crypto Provider (ACCP) that could lead to the ACCP being disabled

## [3.12.0] - 2025-03-06

### Changed

- Update parent from 5.5.5 to 5.6.0
- update jeap-spring-boot-vault-starter from 17.19.0 to 17.21.0

## [3.11.0] - 2025-03-05

### Changed

- Update parent from 5.5.2 to 5.5.5

## [3.10.1] - 2025-02-12

### Changed

- Improve platform support (ex. aarch64) by providing Corretto Crypto Provider implementations for all available platforms
- Make Corretto Crypto Provider optional at runtime

## [3.10.0] - 2025-02-10

### Changed

- Update parent from 5.5.0 to 5.5.1

## [3.9.0] - 2025-02-07

### Changed

- Update parent from 5.4.1 to 5.5.0
- Maven central publication

## [3.8.0] - 2024-12-31

### Changed

- Update parent from 5.4.0 to 5.4.1

## [3.7.0] - 2024-12-17

### Changed

- upgrade spring boot to version 3.4.0 

## [3.6.1] - 2024-12-17

### Added

- credential scan (trufflehog)

## [3.6.0] - 2024-12-09

### Changed

- Configure trivy scan for all branches

## [3.5.0] - 2024-12-06

### Changed

- Update parent from 5.2.5 to 5.3.0
- Prepare repository for Open Source distribution

## [3.4.0] - 2024-11-12

### Changed

- Prepare repository for Open Source distribution

## [3.3.0] - 2024-11-07

### Changed

- Update parent from 5.2.0 to 5.2.1

## [3.2.1] - 2024-11-05

### Changed

- Add license definition & plugins

## [3.2.0] - 2024-10-31

### Changed

- Update parent from 5.1.0 to 5.1.1

## [3.1.0] - 2024-09-20

### Changed

- Update parent from 5.0.0 to 5.1.0

## [3.0.0] - 2024-09-06

### Changed

- Update parent from 4.11.1 to 5.0.0 (java 21)
- Update jeap-spring-boot-vault-starter to version 17.0.0 (java 21)

## [2.14.0] - 2024-08-21

### Changed

- Update parent from 4.10.0 to 4.11.1

## [2.13.0] - 2024-07-18

### Changed

- Update jeap-spring-boot-vault-starter to version 16.0.0

## [2.12.0] - 2024-07-15

### Changed

- Update parent from 4.8.3 to 4.10.0

## [2.11.0] - 2024-05-03

### Changed

- Update parent from 4.8.2 to 4.8.3

## [2.10.0] - 2024-03-27

### Changed

- Update parent from 4.8.0 to 4.8.2

## [2.9.2] - 2024-03-11

- Only require escrow key for AWS KMS at startup when keys are configured
- Add exclusion for apache HTTP client to s3 module

## [2.9.1] - 2024-03-05

- Add metrics for key usage

## [2.9.0] - 2024-03-04

- Upgraded to jeap internal parent 4.8.0 (Spring Boot 3.2.3)

## [2.8.0] - 2024-02-21

- Add escrow key support for AWS KMS

## [2.7.0] - 2024-02-14

- Add AWS KMS starter

## [2.6.0] - 2024-02-13

- Add AWS KMS support

## [2.5.0] - 2024-02-09

- Add multi-key format
- Internal refactoring in preparation of multiple KMS

## [2.4.0] - 2024-01-25

- Upgraded jeap-internal-spring-boot-parent from 4.4.1 to 4.5.0 (spring boot 3.2.2)

## [2.3.0] - 16.01.2024

- Upgrade internal parent to 4.4.0

## [2.2.0] - 08.01.2024

- Upgrade internal parent to 4.3.2
- Upgrade jeap-spring-boot-vault-starter from 13.0.0 to 14.0.0 (no bootstrap)

## [2.1.0] - 13.12.2023

- Upgrade internal parent to 4.3.0 (spring boot 3.2)

## [2.0.1] - 11.12.2023

- Fixed: JeapCryptoStringConverter supports encryption/decryption of empty string

## [2.0.0] - 16.08.2023

- Upgrade internal parent to 4.0.0 (spring boot 3.1)

## [1.4.1] - 18.07.2023

-  Added trigger for automatic upgrade of jeap-spring-boot-parent

## [1.4.0] - 11.07.2023

- Upgrade to AWS SDK v2

## [1.3.1] - 23.06.2023

- Update to internal parent 3.5.0
- Align ConditionalOnProperty annotation with spring-cloud-starter-vault

## [1.3.0] - 11.05.2023

- Adding jeap-crypto-db and the converter JeapCryptoStringConverter to encrypt / decrypt String attributes in entities.

## [1.2.0] - 02.05.2023

- Adding the KeyIdCryptoService interface to jeap-crypto-core and an implementation to jeap-crypto-vault-starter.

## [1.1.0] - 24.04.2023

- Application property `jeap.crypto.disabledForTestEnv=true` allows to disable encryption for local, dev and ref environments

## [1.0.1] - 20.04.2023

- Upgrade internal parent to 3.4.1 (spring boot 2.7.11)

## [1.0.0] - 16.03.2023

- Initial release
