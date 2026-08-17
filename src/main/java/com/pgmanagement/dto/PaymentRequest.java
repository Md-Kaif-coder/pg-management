package com.pgmanagement.dto;

import java.time.LocalDate;

public record PaymentRequest(
        Double amount,
        LocalDate paymentDate,
        String paymentMethod,
        String status,
        String month,
        Long tenantId
) {
}