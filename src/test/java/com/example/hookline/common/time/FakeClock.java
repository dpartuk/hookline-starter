package com.example.hookline.common.time;

import java.time.Duration;
import java.time.Instant;

/** A {@link Clock} for tests that only moves when told to. */
public class FakeClock implements Clock {

  private Instant current;

  public FakeClock(Instant start) {
    this.current = start;
  }

  @Override
  public synchronized Instant now() {
    return current;
  }

  /** Sets the current time. */
  public synchronized void set(Instant instant) {
    current = instant;
  }

  /** Moves the current time forward by the given duration. */
  public synchronized void advance(Duration duration) {
    current = current.plus(duration);
  }
}
