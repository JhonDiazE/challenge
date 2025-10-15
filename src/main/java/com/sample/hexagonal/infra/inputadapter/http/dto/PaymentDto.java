package com.sample.hexagonal.infra.inputadapter.http.dto;

public record PaymentDto(Long id, String provider, Double amount, String status) {}
