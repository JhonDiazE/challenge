package com.sample.hexagonal.application.port.input;

import com.sample.hexagonal.domain.model.Payment;
import com.sample.hexagonal.domain.model.PaymentRequest;
import com.sample.hexagonal.domain.model.PaymentResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface PaymentUseCase {
    PaymentResponse processPayment(PaymentRequest request);
    Page<Payment> findAllPayments(Pageable pageable);
    Page<Payment> findByProvider(String provider, Pageable pageable);
}
