package com.example.hookline.common.retry;

import java.time.Duration;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/** Creates the delivery {@link RetryPolicy} from {@code hookline.retry.*} properties. */
@Configuration
public class RetryConfiguration {

  @Bean
  RetryPolicy deliveryRetryPolicy(
      @Value("${hookline.retry.base-delay}") Duration baseDelay,
      @Value("${hookline.retry.max-delay}") Duration maxDelay,
      @Value("${hookline.retry.max-elapsed}") Duration maxElapsed) {
    return new RetryPolicy(baseDelay, maxDelay, maxElapsed);
  }
}
