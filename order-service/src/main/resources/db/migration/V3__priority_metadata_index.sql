
ALTER TABLE outbox_events
    ADD COLUMN event_type     VARCHAR(100) NOT NULL DEFAULT 'unknown',
    ADD COLUMN schema_version INTEGER      NOT NULL DEFAULT 1;


ALTER TABLE candy_orders
    ADD COLUMN priority VARCHAR(16) NOT NULL DEFAULT 'NORMAL'
        CHECK (priority IN ('NORMAL', 'EXPRESS'));


CREATE INDEX candy_orders_customer_idx ON candy_orders (customer_name);
