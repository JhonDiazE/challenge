package com.sample.hexagonal.application.service.strategy;

import com.sample.hexagonal.domain.model.PaymentRequest;
import com.sample.hexagonal.domain.model.PaymentResponse;

public interface PaymentStrategy {
    PaymentResponse pay(PaymentRequest request);
}
