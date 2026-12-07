# Contributing

## Code style

- Java 17. Follow the Google Java Style Guide; `.editorconfig` holds the formatting settings.
- Package by feature (`events`, `delivery`, `subscriptions`, ...), not by layer.

## Time

- Always get the current time from the injected `common.time.Clock`.
- Never call `Instant.now()`, `LocalDate.now()`, `LocalDateTime.now()` or
  `System.currentTimeMillis()` in production code. `SystemClock` is the only exception.
- In tests, use `FakeClock`.

## Retries

- Use `common.retry.RetryPolicy` for retry timing. Do not write new backoff logic.

## Logging

- Use SLF4J.
- `DEBUG`: routine, per-item logging (per request, per event, per attempt).
- `INFO`: rare lifecycle events only, such as startup or configuration loaded.
- `WARN`: something went wrong but the system recovers by itself.
- `ERROR`: failures that need someone's attention.
- Never log secrets, signing keys or personal data.

## Tests

- JUnit 5 and AssertJ.
- Core logic gets unit tests. Prefer fast tests that don't start Spring.
