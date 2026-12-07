package com.example.hookline.events;

import com.example.hookline.common.time.Clock;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/**
 * Publishes a stream of realistic sample events so there is something to deliver.
 *
 * <p>Keeps up to three quotes "in flight" and moves each one through its lifecycle, so several
 * events are emitted for the same quote, interleaved with events for other quotes.
 */
@Component
@ConditionalOnProperty(
    name = "hookline.sample-events.enabled",
    havingValue = "true",
    matchIfMissing = true)
public class SampleEventGenerator {

  private static final List<String> LIFECYCLE =
      List.of("quote.created", "quote.updated", "quote.approved", "invoice.paid");
  private static final int QUOTES_IN_FLIGHT = 3;

  private final EventPublisher publisher;
  private final Clock clock;
  private final Map<String, Integer> nextStepByQuote = new LinkedHashMap<>();
  private int nextQuoteNumber = 1001;

  public SampleEventGenerator(EventPublisher publisher, Clock clock) {
    this.publisher = publisher;
    this.clock = clock;
  }

  @Scheduled(fixedDelayString = "${hookline.sample-events.interval-ms:2000}")
  public synchronized void emitNext() {
    while (nextStepByQuote.size() < QUOTES_IN_FLIGHT) {
      nextStepByQuote.put("Q-" + nextQuoteNumber++, 0);
    }
    List<String> quoteIds = new ArrayList<>(nextStepByQuote.keySet());
    String quoteId = quoteIds.get(ThreadLocalRandom.current().nextInt(quoteIds.size()));
    int step = nextStepByQuote.get(quoteId);

    publisher.publish(
        new DomainEvent(
            UUID.randomUUID(),
            LIFECYCLE.get(step),
            quoteId,
            clock.now(),
            Map.of("quoteId", quoteId, "amount", "12500.00", "currency", "USD")));

    if (step + 1 == LIFECYCLE.size()) {
      nextStepByQuote.remove(quoteId);
    } else {
      nextStepByQuote.put(quoteId, step + 1);
    }
  }
}
