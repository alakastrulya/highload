Chocolate Factory — data-intensive приложение

Финальный проект по курсу Data-Intensive Application Development (high-load systems).Event-Driven Architecture: 4 микросервиса на Spring Boot, которые общаются асинхронно через Apache Kafka, у каждого своя база PostgreSQL.

Магазин заказывает партию конфет → склад резервирует ингредиенты по рецепту → производственная линия варит партию → заказ завершается. Если что-то пошло не так, ингредиенты возвращаются на склад (Saga с компенсацией).
