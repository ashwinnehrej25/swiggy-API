package com.skillfirstlab.swiggy.repository;

import com.skillfirstlab.swiggy.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
}