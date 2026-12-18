package com.eda.notificationservice.messaging;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.apache.kafka.common.header.Header;

import java.nio.charset.StandardCharsets;


public final class KafkaRecords {

    public static final String EVENT_ID_HEADER = "eventId";
    public static final String EVENT_TYPE_HEADER = "eventType";
    public static final String SCHEMA_VERSION_HEADER = "schemaVersion";

    private KafkaRecords() { }


    public static String eventId(ConsumerRecord<?, ?> record) {
        return header(record, EVENT_ID_HEADER);
    }


    public static int schemaVersion(ConsumerRecord<?, ?> record) {
        String value = header(record, SCHEMA_VERSION_HEADER);
        return value == null ? 1 : Integer.parseInt(value);
    }


    public static String header(ConsumerRecord<?, ?> record, String name) {
        Header header = record.headers().lastHeader(name);
        return header == null ? null : new String(header.value(), StandardCharsets.UTF_8);
    }
}
