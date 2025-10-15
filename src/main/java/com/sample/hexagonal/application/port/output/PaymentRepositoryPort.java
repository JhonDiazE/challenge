package com.sample.hexagonal.application.port.output;

import com.sample.hexagonal.domain.model.Payment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface PaymentRepositoryPort {
    Payment save(Payment payment);
    Page<Payment> findAll(Pageable pageable);
    Optional<Payment> findById(Long id);
    Page<Payment> findByProvider(String provider, Pageable pageable);
}
