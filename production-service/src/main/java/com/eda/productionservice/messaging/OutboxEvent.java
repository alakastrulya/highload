package com.eda.productionservice.messaging;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;


@Entity
@Table(name = "outbox_events")
public class OutboxEvent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private UUID eventId;
    private String topic;
    private String messageKey;
    private String payload;
    private String eventType;
    private Integer schemaVersion;
    private Instant createdAt;
    private Instant publishedAt;

    protected OutboxEvent() { }

    public OutboxEvent(String topic, String messageKey, String payload, String eventType, int schemaVersion) {
        this.eventId = UUID.randomUUID();
        this.topic = topic;
        this.messageKey = messageKey;
        this.payload = payload;
        this.eventType = eventType;
        this.schemaVersion = schemaVersion;
        this.createdAt = Instant.now();
    }

    public void markPublished() { this.publishedAt = Instant.now(); }

    public Long getId() { return id; }
    public UUID getEventId() { return eventId; }
    public String getTopic() { return topic; }
    public String getMessageKey() { return messageKey; }
    public String getPayload() { return payload; }
    public String getEventType() { return eventType; }
    public Integer getSchemaVersion() { return schemaVersion; }
    public Instant getCreatedAt() { return createdAt; }
    public Instant getPublishedAt() { return publishedAt; }
}
