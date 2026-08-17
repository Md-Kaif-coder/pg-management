package com.pgmanagement.dto;

import java.time.LocalDate;

public record ComplaintRequest(
        String title,
        String description,
        String status,
        String priority,
        LocalDate createdDate,
        Long tenantId
) {
}