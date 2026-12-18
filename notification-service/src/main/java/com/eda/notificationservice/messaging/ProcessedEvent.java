package com.eda.notificationservice.messaging;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;


@Entity
@Table(name = "processed_events")
public class ProcessedEvent {

    @Id
    private UUID eventId;
    private String topic;
    private Instant processedAt;

    protected ProcessedEvent() { }

    public UUID getEventId() { return eventId; }
    public String getTopic() { return topic; }
    public Instant getProcessedAt() { return processedAt; }
}
