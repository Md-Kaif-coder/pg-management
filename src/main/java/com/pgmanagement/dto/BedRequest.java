package com.pgmanagement.dto;

public record BedRequest(
        String bedNumber,
        Double rent,
        String status,
        Long roomId
) {
}