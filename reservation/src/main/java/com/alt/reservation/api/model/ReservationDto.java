package com.alt.reservation.api.model;

import java.time.LocalDateTime;

public record ReservationDto(String reservationCode, String restaurantCode, String tableCode, String customerName, LocalDateTime startTime, LocalDateTime endTime, String status) {
}
