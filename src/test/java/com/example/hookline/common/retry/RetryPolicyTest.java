package com.example.hookline.common.retry;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.time.Duration;
import org.junit.jupiter.api.Test;

class RetryPolicyTest {

  private final RetryPolicy policy =
      new RetryPolicy(Duration.ofSeconds(10), Duration.ofHours(1), Duration.ofHours(24));

  @Test
  void doublesTheDelayForEachAttempt() {
    assertThat(policy.nextDelay(0)).isEqualTo(Duration.ofSeconds(10));
    assertThat(policy.nextDelay(1)).isEqualTo(Duration.ofSeconds(20));
    assertThat(policy.nextDelay(2)).isEqualTo(Duration.ofSeconds(40));
  }

  @Test
  void capsTheDelayAtTheMaximum() {
    assertThat(policy.nextDelay(9)).isEqualTo(Duration.ofHours(1));
    assertThat(policy.nextDelay(1_000)).isEqualTo(Duration.ofHours(1));
  }

  @Test
  void rejectsNegativeAttempts() {
    assertThatThrownBy(() -> policy.nextDelay(-1)).isInstanceOf(IllegalArgumentException.class);
  }

  @Test
  void isExhaustedOnceMaxElapsedHasPassed() {
    assertThat(policy.isExhausted(Duration.ofHours(23))).isFalse();
    assertThat(policy.isExhausted(Duration.ofHours(24))).isTrue();
  }
}
