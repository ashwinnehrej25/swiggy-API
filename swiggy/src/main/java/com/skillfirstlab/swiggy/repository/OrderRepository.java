package com.skillfirstlab.swiggy.repository;

import com.skillfirstlab.swiggy.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}