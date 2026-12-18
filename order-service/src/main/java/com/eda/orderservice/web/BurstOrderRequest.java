package com.eda.orderservice.web;

public record BurstOrderRequest(String customerName, String candyType, Integer quantity, Integer count) { }
