package com.pgmanagement.dto;

import java.time.LocalDate;

public record AllocationRequest(
        Long tenantId,
        Long bedId,
        LocalDate startDate,
        LocalDate endDate,
        String status
) {
}