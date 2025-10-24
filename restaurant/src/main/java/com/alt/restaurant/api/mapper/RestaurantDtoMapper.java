package com.alt.restaurant.api.mapper;

import com.alt.restaurant.api.model.RestaurantDto;
import com.alt.restaurant.business.model.Restaurant;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface RestaurantDtoMapper {

    Restaurant mapToRestaurant(RestaurantDto RestaurantDto);
    RestaurantDto mapToRestaurantDto(Restaurant Restaurant);
}
