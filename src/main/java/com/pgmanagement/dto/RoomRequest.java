package com.pgmanagement.dto;

public record RoomRequest(
        String roomNumber,
        Integer capacity,
        Double rent,
        String status,
        Long propertyId
) {
}