package com.cbm.classic_business_model_BE.orders.repository;

import com.cbm.classic_business_model_BE.orders.entity.OrderDetails;
import com.cbm.classic_business_model_BE.orders.entity.OrderDetailsId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderDetailsRepository extends JpaRepository<OrderDetails, OrderDetailsId> {

    // Fetch all line items belonging to a specific order
    List<OrderDetails> findByIdOrderNumber(int orderNumber);

    // Fetch all order entries for a specific product
    List<OrderDetails> findByIdProductCode(String productCode);

    // Fetch line items for an order sorted by their line sequence
    List<OrderDetails> findByIdOrderNumberOrderByOrderLineNumberAsc(int orderNumber);
}
