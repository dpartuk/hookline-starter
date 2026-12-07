package com.example.hookline.events;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Consumer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

/**
 * In-memory stand-in for the platform's event bus.
 *
 * <p>Listeners are called synchronously, on the publishing thread, in the order they subscribed.
 */
@Component
public class EventPublisher {

  private static final Logger log = LoggerFactory.getLogger(EventPublisher.class);

  private final List<Consumer<DomainEvent>> listeners = new CopyOnWriteArrayList<>();

  /** Registers a listener that receives every event published from now on. */
  public void subscribe(Consumer<DomainEvent> listener) {
    listeners.add(listener);
  }

  /** Publishes an event to every listener. */
  public void publish(DomainEvent event) {
    log.debug("Publishing event {} of type {} for {}", event.id(), event.type(), event.entityId());
    for (Consumer<DomainEvent> listener : listeners) {
      listener.accept(event);
    }
  }
}
