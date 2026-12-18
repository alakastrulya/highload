package com.eda.orderservice.repository;

import com.eda.orderservice.model.CandyOrder;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CandyOrderRepository extends JpaRepository<CandyOrder, Long> {


    List<CandyOrder> findByCustomerName(String customerName);
}
