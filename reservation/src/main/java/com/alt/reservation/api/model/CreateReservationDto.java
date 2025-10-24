package com.alt.reservation.api.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;

public record CreateReservationDto(
    @NotEmpty(message = "restaurantCode should not be null nor empty")
    String restaurantCode,
    @NotEmpty(message = "customerName should not be null nor empty")
    String customerName,
    @Schema(example = "2024-06-11 14:30:00 +0200")
    @NotEmpty(message = "dateTime should not be null nor empty")
    @Pattern(regexp = "^[2-9]\\d\\d\\d-(0[1-9]|1[0-2])-(0[1-9]|[1-2]\\d|3[0-1])\\s([0-1]\\d|2[0-3]):[0-5]\\d:[0-5]\\d\\s[+-](0\\d|1[0-4])[0-5]\\d$",
        message = "Invalid dateTime format : yyyy-MM-dd HH:mm:ss Z")
    String dateTime) {
}
