package com.example.hookline.events;

import java.time.Instant;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/**
 * An event emitted by the platform, such as {@code quote.approved}.
 *
 * @param id unique id of this event
 * @param type event type, for example {@code quote.created}
 * @param entityId id of the business object the event is about, for example {@code Q-1001}
 * @param occurredAt when the event happened
 * @param data event-specific fields
 */
public record DomainEvent(
    UUID id, String type, String entityId, Instant occurredAt, Map<String, Object> data) {

  public DomainEvent {
    Objects.requireNonNull(id, "id");
    Objects.requireNonNull(type, "type");
    Objects.requireNonNull(entityId, "entityId");
    Objects.requireNonNull(occurredAt, "occurredAt");
    data = Map.copyOf(Objects.requireNonNull(data, "data"));
  }
}
