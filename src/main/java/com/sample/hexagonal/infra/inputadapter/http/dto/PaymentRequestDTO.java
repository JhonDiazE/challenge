package com.sample.hexagonal.infra.inputadapter.http.dto;

import com.sample.hexagonal.domain.model.PaymentProvider;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record PaymentRequestDTO(
        @NotNull String userId,
        @Positive double amount,
        @NotNull PaymentProvider provider
) {}
