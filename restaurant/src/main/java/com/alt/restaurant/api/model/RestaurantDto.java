package com.alt.restaurant.api.model;

import jakarta.validation.constraints.NotEmpty;
import java.util.List;

public record RestaurantDto(
    @NotEmpty(message = "Restaurant code should not be null nor empty")
    String code,
    @NotEmpty(message = "name should not be null nor empty")
    String name,
    @NotEmpty(message = "address should not be null nor empty")
    String address,
    List<TableDto> tables) {
}
