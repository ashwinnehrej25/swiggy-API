package com.skillfirstlab.swiggy.service;

import com.skillfirstlab.swiggy.entity.Order;
import com.skillfirstlab.swiggy.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    private final OrderRepository repository;

    public OrderService(OrderRepository repository) {
        this.repository = repository;
    }

    public Order createOrder(Order order) {
        return repository.save(order);
    }

    public List<Order> getAllOrders() {
        return repository.findAll();
    }

    public Order getOrderById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }

    public Order updateOrder(Long id, Order order) {

        Order existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        existing.setCustomerName(order.getCustomerName());
        existing.setFoodName(order.getFoodName());
        existing.setQuantity(order.getQuantity());
        existing.setTotalAmount(order.getTotalAmount());
        existing.setOrderStatus(order.getOrderStatus());

        return repository.save(existing);
    }

    public void deleteOrder(Long id) {
        repository.deleteById(id);
    }
}