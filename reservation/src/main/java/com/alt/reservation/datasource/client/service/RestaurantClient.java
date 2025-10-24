package com.alt.reservation.datasource.client.service;

import com.alt.reservation.datasource.client.model.RestaurantDto;
import com.alt.reservation.datasource.client.model.TableDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "restaurant-service")
public interface RestaurantClient {
    @GetMapping("/api/v1/restaurant/{code}")
    RestaurantDto getRestaurant(@PathVariable("code") String code);

    @PutMapping("/api/v1/restaurant/tables/{tableCode}/availability")
    TableDto setTableAvailability(@PathVariable("tableCode") String tableCode, @RequestParam("available") boolean available);
}
