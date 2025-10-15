package com.sample.hexagonal.application.service;

import com.sample.hexagonal.application.port.input.PaymentUseCase;
import com.sample.hexagonal.application.port.output.PaymentRepositoryPort;
import com.sample.hexagonal.application.service.strategy.EasyPaymentStrategy;
import com.sample.hexagonal.application.service.strategy.ParisPaymentStrategy;
import com.sample.hexagonal.application.service.strategy.PaymentStrategy;
import com.sample.hexagonal.domain.exceptions.StrategyNotFoundException;
import com.sample.hexagonal.domain.model.Payment;
import com.sample.hexagonal.domain.model.PaymentProvider;
import com.sample.hexagonal.domain.model.PaymentRequest;
import com.sample.hexagonal.domain.model.PaymentResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.EnumMap;
import java.util.Map;
import java.util.Objects;

@Service
public class PaymentService implements PaymentUseCase {

    private final Map<PaymentProvider, PaymentStrategy> strategies = new EnumMap<>(PaymentProvider.class);
    private final PaymentRepositoryPort paymentRepository;

    public PaymentService(
            EasyPaymentStrategy easyStrategy,
            ParisPaymentStrategy parisStrategy,
            PaymentRepositoryPort paymentRepository
    ) {
        strategies.put(PaymentProvider.EASY, easyStrategy);
        strategies.put(PaymentProvider.PARIS, parisStrategy);
        this.paymentRepository = paymentRepository;

    }

    @Override
    public PaymentResponse processPayment(PaymentRequest request) {
        PaymentStrategy strategy = strategies.get(request.provider());
        if (Objects.isNull(strategy))
            throw new StrategyNotFoundException("No strategy for provider: " + request.provider());
        PaymentResponse response = strategy.pay(request);

        // Guardar el resultado en la base de datos
        paymentRepository.save(new Payment(
                null,
                request.provider().name(),
                request.amount(),
                response.status()
        ));

        return response;
    }

    public Page<Payment> findAllPayments(Pageable pageable) {
        return paymentRepository.findAll(pageable);
    }

    public Page<Payment> findByProvider(String provider, Pageable pageable) {
        return paymentRepository.findByProvider(provider, pageable);
    }
}
