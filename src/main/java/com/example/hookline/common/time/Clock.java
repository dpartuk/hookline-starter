package com.example.hookline.common.time;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;

/**
 * The application's only source of the current time.
 *
 * <p>Inject this instead of calling {@code Instant.now()}, {@code LocalDate.now()} or {@code
 * System.currentTimeMillis()}, so that time-dependent code can be tested with a fake clock.
 */
public interface Clock {

  /** Returns the current instant. */
  Instant now();

  /** Returns today's date in the given time zone. */
  default LocalDate today(ZoneId zone) {
    return LocalDate.ofInstant(now(), zone);
  }
}
