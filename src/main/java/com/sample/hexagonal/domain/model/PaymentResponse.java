package com.sample.hexagonal.domain.model;

public record PaymentResponse(
        String transactionId,
        String status,
        String message
) { }
