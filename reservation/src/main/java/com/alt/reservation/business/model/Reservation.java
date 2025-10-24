package com.alt.reservation.business.model;

import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class Reservation {
    private String reservationCode;
    private String restaurantCode;
    private String tableCode;
    private String customerName;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private String status;
}
