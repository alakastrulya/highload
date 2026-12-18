package com.eda.notificationservice.messaging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;


@Component
public class IdempotencyGuard {

    private static final Logger log = LoggerFactory.getLogger(IdempotencyGuard.class);

    private final ProcessedEventRepository processed;

    public IdempotencyGuard(ProcessedEventRepository processed) {
        this.processed = processed;
    }


    @Transactional(propagation = Propagation.MANDATORY)
    public boolean firstTime(String eventId, String topic) {
        if (eventId == null) {

            return true;
        }
        boolean first = processed.markProcessed(eventId, topic) == 1;
        if (!first) {
            log.info("Duplicate event {} from {} skipped", eventId, topic);
        }
        return first;
    }
}
