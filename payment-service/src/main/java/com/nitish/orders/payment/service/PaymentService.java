
package com.nitish.orders.payment.service;

import com.nitish.orders.payment.dto.PaymentRequest;
import com.nitish.orders.payment.entity.Payment;
import com.nitish.orders.payment.entity.PaymentStatus;
import com.nitish.orders.payment.repository.PaymentRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;

    public PaymentService(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    public Payment processPayment(PaymentRequest request) {

        Payment payment = new Payment();

        payment.setOrderNumber(request.getOrderNumber());
        payment.setAmount(request.getAmount());

        payment.setTransactionId(
                "TXN-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase()
        );

        payment.setStatus(PaymentStatus.SUCCESS);

        return paymentRepository.save(payment);
    }

    public Payment getPayment(String transactionId) {
        return paymentRepository.findByTransactionId(transactionId)
                .orElseThrow(() -> new RuntimeException("Payment not found"));
    }
}
