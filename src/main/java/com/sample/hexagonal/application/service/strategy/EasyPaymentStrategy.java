package com.sample.hexagonal.application.service.strategy;

import com.sample.hexagonal.application.port.output.PaymentClientPort;
import com.sample.hexagonal.domain.model.PaymentRequest;
import com.sample.hexagonal.domain.model.PaymentResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component("EASY")
@RequiredArgsConstructor
public class EasyPaymentStrategy implements PaymentStrategy {

    private final PaymentClientPort easyClient;

    @Override
    public PaymentResponse pay(PaymentRequest request) {
        return easyClient.executePayment(request.amount(), request.userId());
    }
}
