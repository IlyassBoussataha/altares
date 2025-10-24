package com.alt.reservation.datasource.client.model;

import java.util.List;

public record RestaurantDto(String code, String name, String address, List<TableDto> tables) {
}
