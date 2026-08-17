package com.pgmanagement.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record PropertyRequest(
        String name,
        String address,
        String city,
        String description,
        String status
) {
}