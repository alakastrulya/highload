# Chocolate Factory — data-intensive application

Final project for the Data-Intensive Application Development course.

A chocolate factory as 4 Spring Boot microservices. A shop orders a batch of candies, the warehouse reserves ingredients by recipe, a production line cooks the batch, and the customer gets notifications. If production fails, the ingredients go back to the warehouse (Saga with compensation). Services talk only through Apache Kafka events; each service has its own PostgreSQL database.

![Architecture](docs/architecture.png)

## Stack

Java 17, Spring Boot 3.5, Spring Data JPA, Spring Kafka, Apache Kafka, PostgreSQL 17, Flyway.

| Service | Port | Database |
|---|---|---|
| Order | 8081 | orders_db |
| Warehouse | 8082 | warehouse_db |
| Production | 8083 | production_db |
| Notification | 8084 | notification_db |

## What is implemented

- **Transactions:** warehouse stock is reserved with `SELECT ... FOR UPDATE` (also optimistic `version` and SERIALIZABLE modes); lost-update demo with an audit check.
- **Event-driven architecture:** 5 topics, transactional outbox, idempotent consumers, dead-letter topics.
- **Replication:** PostgreSQL streaming replica on port 5433; reports read from the replica with read-your-writes via LSN.
- **Partitioning:** Kafka topics with 3 partitions (key = orderId); `stock_movements` partitioned by month (RANGE), `notifications` by `order_id` (HASH).
- **Storage and data models:** B-tree index with `EXPLAIN ANALYZE` demo, JSONB catalog with GIN index.
- **Encoding:** JSON events with `eventType` / `schemaVersion` headers, backward and forward compatible event versions.

## How to run

1. Start Kafka (`brew services start kafka`) and PostgreSQL.
2. Create the databases: `orders_db`, `warehouse_db`, `production_db`, `notification_db`. Flyway creates the tables on start.
3. Run the 4 `*ServiceApplication` classes from IntelliJ.
4. Import `chocolate-factory.postman_collection.json` into Postman and run the folders in order.
5. Optional: start the replica with `bash replication/setup-replica.sh`, SQL demos are in `sql/`.
