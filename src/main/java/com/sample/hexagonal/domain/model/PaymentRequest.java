package com.sample.hexagonal.domain.model;

public record PaymentRequest(
        String userId,
        double amount,
        PaymentProvider provider
) { }
