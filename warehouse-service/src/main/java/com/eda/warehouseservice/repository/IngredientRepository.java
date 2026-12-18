package com.eda.warehouseservice.repository;

import com.eda.warehouseservice.model.Ingredient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Collection;
import java.util.List;


public interface IngredientRepository extends JpaRepository<Ingredient, String> {

    @Query(value = "SELECT * FROM ingredients WHERE code IN (:codes) ORDER BY code",
           nativeQuery = true)
    List<Ingredient> readAll(@Param("codes") Collection<String> codes);


    @Query(value = "SELECT * FROM ingredients WHERE code IN (:codes) ORDER BY code FOR UPDATE",
           nativeQuery = true)
    List<Ingredient> readAllForUpdate(@Param("codes") Collection<String> codes);


    @Modifying
    @Query(value = "UPDATE ingredients SET stock_grams = :newStock WHERE code = :code",
           nativeQuery = true)
    int writeStock(@Param("code") String code, @Param("newStock") int newStock);


    @Modifying
    @Query(value = """
            UPDATE ingredients
               SET stock_grams = :newStock, version = version + 1
             WHERE code = :code AND version = :expectedVersion
            """, nativeQuery = true)
    int writeStockIfVersion(@Param("code") String code,
                            @Param("newStock") int newStock,
                            @Param("expectedVersion") long expectedVersion);


    @Modifying
    @Query(value = """
            UPDATE ingredients
               SET stock_grams = stock_grams + :grams, version = version + 1
             WHERE code = :code
            """, nativeQuery = true)
    int addStock(@Param("code") String code, @Param("grams") int grams);
}
