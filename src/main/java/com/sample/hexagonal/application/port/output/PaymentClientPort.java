package com.sample.hexagonal.application.port.output;

import com.sample.hexagonal.domain.model.PaymentResponse;

public interface PaymentClientPort {
    PaymentResponse executePayment(double amount, String userId);
}
