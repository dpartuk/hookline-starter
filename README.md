# hookline-starter

Starter project for the Hookline webhook delivery POC.

## Requirements

- Java 17
- Maven 3.8 or later

## Run the service

```bash
mvn spring-boot:run
```

The service starts on http://localhost:8080. It publishes sample domain events every 2 seconds
(see `SampleEventGenerator`). The H2 console is at http://localhost:8080/h2-console
(JDBC URL `jdbc:h2:mem:hookline`, user `sa`, no password).

## Run the mock subscriber

A small, deliberately unreliable webhook receiver for manual testing:

```bash
java mock-subscriber/MockSubscriber.java 9090
```

It prints every request it receives, including the signature header.

## Run the tests

```bash
mvn test
```

## Layout

| Path | What it holds |
|---|---|
| `src/main/java/com/example/hookline/events` | `DomainEvent`, `EventPublisher` and the sample event generator |
| `src/main/java/com/example/hookline/common/time` | `Clock` abstraction |
| `src/main/java/com/example/hookline/common/retry` | `RetryPolicy` |
| `src/test/java/com/example/hookline/common/time` | `FakeClock` for tests |
| `mock-subscriber/` | Local flaky webhook receiver |

See `CONTRIBUTING.md` for team conventions.
