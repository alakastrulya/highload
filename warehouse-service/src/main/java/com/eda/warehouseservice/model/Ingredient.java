package com.eda.warehouseservice.model;

import jakarta.persistence.*;

@Entity
@Table(name = "ingredients")
public class Ingredient {

    @Id
    private String code;
    private String name;
    private Integer stockGrams;
    private Long version;

    protected Ingredient() { }

    public String getCode() { return code; }
    public String getName() { return name; }
    public Integer getStockGrams() { return stockGrams; }
    public Long getVersion() { return version; }
}
