package com.sample.hexagonal.infra.outputadapter.persistence;

import com.sample.hexagonal.application.port.output.PaymentRepositoryPort;
import com.sample.hexagonal.domain.model.Payment;
import com.sample.hexagonal.infra.outputadapter.persistence.jpa.JpaPaymentRepository;
import com.sample.hexagonal.infra.outputadapter.persistence.jpa.entity.PaymentEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class PaymentRepositoryAdapter implements PaymentRepositoryPort {

    private final JpaPaymentRepository jpa;

    @Override
    public Payment save(Payment payment) {
        PaymentEntity entity = PaymentEntity.builder()
                .id(payment.id())
                .provider(payment.provider())
                .amount(payment.amount())
                .status(payment.status())
                .build();

        PaymentEntity saved = jpa.save(entity);
        return toDomain(saved);
    }

    @Override
    public Page<Payment> findAll(Pageable pageable) {
        Page<PaymentEntity> page = jpa.findAll(pageable);
        return new PageImpl<>(
                page.getContent()
                        .stream()
                        .map(this::toDomain)
                        .collect(Collectors.toList()),
                pageable,
                page.getTotalElements()
        );
    }

    @Override
    public java.util.Optional<Payment> findById(Long id) {
        return jpa.findById(id).map(this::toDomain);
    }

    @Override
    public Page<Payment> findByProvider(String provider, Pageable pageable) {
        Page<PaymentEntity> page = jpa.findByProvider(provider, pageable);
        return new PageImpl<>(
                page.getContent()
                        .stream()
                        .map(this::toDomain)
                        .collect(Collectors.toList()),
                pageable,
                page.getTotalElements()
        );
    }

    private Payment toDomain(PaymentEntity e) {
        return new Payment(e.getId(), e.getProvider(), e.getAmount(), e.getStatus());
    }
}
