package com.sample.hexagonal.domain.model;

public record Payment(
        Long id,
        String provider,
        Double amount,
        String status
) {}
