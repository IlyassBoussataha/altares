package com.alt.reservation.business.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class CreateReservation {
        private String restaurantCode;
        private String customerName;
        private String dateTime;
}
