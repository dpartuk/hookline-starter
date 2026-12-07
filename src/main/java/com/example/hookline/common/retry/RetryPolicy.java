package com.example.hookline.common.retry;

import java.time.Duration;
import java.util.Objects;

/**
 * Exponential backoff timing shared by everything in the service that retries.
 *
 * <p>The delay before retry number {@code attempt} (counting from 0) is {@code baseDelay *
 * 2^attempt}, capped at {@code maxDelay}. Retrying stops once {@code maxElapsed} has passed since
 * the first attempt. This class does not add jitter.
 */
public final class RetryPolicy {

  private final Duration baseDelay;
  private final Duration maxDelay;
  private final Duration maxElapsed;

  public RetryPolicy(Duration baseDelay, Duration maxDelay, Duration maxElapsed) {
    this.baseDelay = Objects.requireNonNull(baseDelay, "baseDelay");
    this.maxDelay = Objects.requireNonNull(maxDelay, "maxDelay");
    this.maxElapsed = Objects.requireNonNull(maxElapsed, "maxElapsed");
    if (baseDelay.isNegative() || baseDelay.isZero()) {
      throw new IllegalArgumentException("baseDelay must be positive");
    }
    if (maxDelay.compareTo(baseDelay) < 0) {
      throw new IllegalArgumentException("maxDelay must not be shorter than baseDelay");
    }
  }

  /**
   * Returns the delay before the given retry, without jitter.
   *
   * @param attempt the retry number, starting at 0
   */
  public Duration nextDelay(int attempt) {
    if (attempt < 0) {
      throw new IllegalArgumentException("attempt must not be negative: " + attempt);
    }
    long baseMillis = baseDelay.toMillis();
    long maxMillis = maxDelay.toMillis();
    // Checking against the shifted cap first keeps the shift below from overflowing.
    if (attempt >= Long.SIZE - 1 || baseMillis > (maxMillis >> attempt)) {
      return maxDelay;
    }
    return Duration.ofMillis(Math.min(baseMillis << attempt, maxMillis));
  }

  /** Returns whether retrying should stop after this much time since the first attempt. */
  public boolean isExhausted(Duration elapsedSinceFirstAttempt) {
    return elapsedSinceFirstAttempt.compareTo(maxElapsed) >= 0;
  }

  public Duration baseDelay() {
    return baseDelay;
  }

  public Duration maxDelay() {
    return maxDelay;
  }

  public Duration maxElapsed() {
    return maxElapsed;
  }
}
