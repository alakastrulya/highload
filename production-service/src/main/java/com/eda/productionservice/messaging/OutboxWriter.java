package com.eda.productionservice.messaging;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;


@Component
public class OutboxWriter {

    private final OutboxRepository outbox;
    private final ObjectMapper objectMapper;

    public OutboxWriter(OutboxRepository outbox, ObjectMapper objectMapper) {
        this.outbox = outbox;
        this.objectMapper = objectMapper;
    }


    @Transactional(propagation = Propagation.MANDATORY)
    public void add(String topic, Long orderId, Object event) {
        add(topic, orderId, event, 1);
    }


    @Transactional(propagation = Propagation.MANDATORY)
    public void add(String topic, Long orderId, Object event, int schemaVersion) {
        String payload;
        try {
            payload = objectMapper.writeValueAsString(event);
        } catch (JsonProcessingException e) {
            throw new IllegalStateException("Cannot serialize event for topic " + topic, e);
        }
        outbox.save(new OutboxEvent(topic, orderId.toString(), payload,
                event.getClass().getSimpleName(), schemaVersion));
    }
}
