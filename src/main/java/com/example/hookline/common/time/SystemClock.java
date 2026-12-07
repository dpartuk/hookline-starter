package com.example.hookline.common.time;

import java.time.Instant;
import org.springframework.stereotype.Component;

/** {@link Clock} backed by the system clock. The only class allowed to read the time directly. */
@Component
public class SystemClock implements Clock {

  @Override
  public Instant now() {
    return Instant.now();
  }
}
