package com.skillfirstlab.swiggy.service;

import com.skillfirstlab.swiggy.entity.Payment;
import com.skillfirstlab.swiggy.repository.PaymentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PaymentService {

    private final PaymentRepository repository;

    public PaymentService(PaymentRepository repository) {
        this.repository = repository;
    }

    public Payment createPayment(Payment payment) {
        return repository.save(payment);
    }

    public List<Payment> getAllPayments() {
        return repository.findAll();
    }

    public Payment getPaymentById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Payment not found"));
    }

    public Payment updatePayment(Long id, Payment payment) {

        Payment existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Payment not found"));

        existing.setOrderId(payment.getOrderId());
        existing.setAmount(payment.getAmount());
        existing.setPaymentMethod(payment.getPaymentMethod());
        existing.setPaymentStatus(payment.getPaymentStatus());

        return repository.save(existing);
    }

    public void deletePayment(Long id) {
        repository.deleteById(id);
    }
}