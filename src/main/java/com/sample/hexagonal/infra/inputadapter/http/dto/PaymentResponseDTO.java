package com.sample.hexagonal.infra.inputadapter.http.dto;

public record PaymentResponseDTO(
        String transactionId,
        String status,
        String message
) {}
