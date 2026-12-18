package com.eda.productionservice.repository;

import com.eda.productionservice.model.ProductionLine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface ProductionLineRepository extends JpaRepository<ProductionLine, Long> {

    Optional<ProductionLine> findFirstByCandyType(String candyType);


    @Modifying
    @Query(value = """
            UPDATE production_lines
               SET remaining_capacity = remaining_capacity - :qty
             WHERE candy_type = :candyType
               AND remaining_capacity >= :qty
            """, nativeQuery = true)
    int takeCapacity(@Param("candyType") String candyType, @Param("qty") int qty);
}
