package com.cbm.classic_business_model_BE.orders.service;

import com.cbm.classic_business_model_BE.orders.entity.OrderDetails;
import com.cbm.classic_business_model_BE.orders.entity.OrderDetailsId;
import com.cbm.classic_business_model_BE.orders.repository.OrderDetailsRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OrderDetailsService {

    private final OrderDetailsRepository orderDetailsRepository;

    public OrderDetailsService(OrderDetailsRepository orderDetailsRepository) {
        this.orderDetailsRepository = orderDetailsRepository;
    }

    public List<OrderDetails> getAllOrderDetails() {
        return orderDetailsRepository.findAll();
    }

    public Optional<OrderDetails> getOrderDetailById(int orderNumber, String productCode) {
        OrderDetailsId id = new OrderDetailsId(orderNumber, productCode);
        return orderDetailsRepository.findById(id);
    }

    public List<OrderDetails> getOrderDetailsByOrderNumber(int orderNumber) {
        return orderDetailsRepository.findByIdOrderNumberOrderByOrderLineNumberAsc(orderNumber);
    }

    public List<OrderDetails> getOrderDetailsByProductCode(String productCode) {
        return orderDetailsRepository.findByIdProductCode(productCode);
    }

    public OrderDetails createOrderDetail(OrderDetails orderDetails) {
        return orderDetailsRepository.save(orderDetails);
    }

    public Optional<OrderDetails> updateOrderDetail(int orderNumber, String productCode, OrderDetails updatedDetails) {
        OrderDetailsId id = new OrderDetailsId(orderNumber, productCode);
        return orderDetailsRepository.findById(id).map(existing -> {
            existing.setQuantityOrdered(updatedDetails.getQuantityOrdered());
            existing.setPriceEach(updatedDetails.getPriceEach());
            existing.setOrderLineNumber(updatedDetails.getOrderLineNumber());
            return orderDetailsRepository.save(existing);
        });
    }

    public boolean deleteOrderDetail(int orderNumber, String productCode) {
        OrderDetailsId id = new OrderDetailsId(orderNumber, productCode);
        if (orderDetailsRepository.existsById(id)) {
            orderDetailsRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
