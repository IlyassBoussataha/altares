package com.alt.restaurant.business.service;

import com.alt.restaurant.business.model.Restaurant;
import com.alt.restaurant.business.model.Table;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Pageable;

public interface IRestaurantService {

    Restaurant createRestaurant(Restaurant r);
    Optional<Restaurant> upsertRestaurant(Restaurant restaurant);
    Optional<Restaurant> findByCode(String code);
    List<Restaurant> findAll(Pageable pageable);
    Optional<Table> updateTableAvailability(String tableCode, boolean available);
    Table addTableToRestaurant(String restaurantCode, Table table);
}
