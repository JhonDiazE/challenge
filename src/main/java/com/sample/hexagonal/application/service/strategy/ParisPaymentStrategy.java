package com.sample.hexagonal.application.service.strategy;

import com.sample.hexagonal.application.port.output.PaymentClientPort;
import com.sample.hexagonal.domain.model.PaymentRequest;
import com.sample.hexagonal.domain.model.PaymentResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component("PARIS")
@RequiredArgsConstructor
public class ParisPaymentStrategy implements PaymentStrategy {

    private final PaymentClientPort parisClient;

    @Override
    public PaymentResponse pay(PaymentRequest request) {
        return parisClient.executePayment(request.amount(), request.userId());
    }
}
