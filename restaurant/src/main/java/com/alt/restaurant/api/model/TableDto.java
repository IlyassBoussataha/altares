package com.alt.restaurant.api.model;

import jakarta.validation.constraints.NotEmpty;

public record TableDto(
    @NotEmpty(message = "Table code should not be null nor empty")
    String code,
    int seats,
    boolean available) {
}
