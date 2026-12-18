package com.eda.productionservice.messaging;

import org.apache.kafka.clients.producer.ProducerRecord;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.time.Instant;
import java.util.List;
import java.util.concurrent.TimeUnit;


@Component
public class OutboxPublisher {

    private static final Logger log = LoggerFactory.getLogger(OutboxPublisher.class);
    private static final int BATCH_SIZE = 100;

    private final OutboxRepository outbox;
    private final KafkaTemplate<String, String> kafka;

    public OutboxPublisher(OutboxRepository outbox, KafkaTemplate<String, String> kafka) {
        this.outbox = outbox;
        this.kafka = kafka;
    }

    @Scheduled(fixedDelayString = "${outbox.poll-interval-ms:500}")
    @Transactional
    public void publishPending() {
        List<OutboxEvent> batch = outbox.lockNextBatch(BATCH_SIZE);

        for (OutboxEvent event : batch) {
            ProducerRecord<String, String> record =
                    new ProducerRecord<>(event.getTopic(), event.getMessageKey(), event.getPayload());
            record.headers().add(KafkaRecords.EVENT_ID_HEADER,
                    event.getEventId().toString().getBytes(StandardCharsets.UTF_8));

            record.headers().add(KafkaRecords.EVENT_TYPE_HEADER,
                    event.getEventType().getBytes(StandardCharsets.UTF_8));
            record.headers().add(KafkaRecords.SCHEMA_VERSION_HEADER,
                    String.valueOf(event.getSchemaVersion()).getBytes(StandardCharsets.UTF_8));
            try {

                kafka.send(record).get(5, TimeUnit.SECONDS);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            } catch (Exception e) {

                log.warn("Kafka unavailable, outbox event #{} ({}) stays pending: {}",
                        event.getId(), event.getTopic(), e.getMessage());
                return;
            }
            event.markPublished();
            log.info("Outbox #{} -> {} ({} v{}, key {}, eventId {})", event.getId(), event.getTopic(),
                    event.getEventType(), event.getSchemaVersion(), event.getMessageKey(), event.getEventId());
        }
    }


    @Scheduled(fixedDelay = 3_600_000)
    @Transactional
    public void cleanUp() {
        int deleted = outbox.deletePublishedBefore(Instant.now().minus(Duration.ofDays(7)));
        if (deleted > 0) {
            log.info("Outbox cleanup: {} old events deleted", deleted);
        }
    }
}
