package com.alt.restaurant.business.mapper;

import com.alt.restaurant.business.model.Restaurant;
import com.alt.restaurant.datasource.model.RestaurantEntity;
import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface RestaurantMapper {

    Restaurant mapToRestaurant(RestaurantEntity restaurantEntity);
    RestaurantEntity mapToRestaurantEntity(Restaurant Restaurant);
    List<RestaurantEntity> mapToRestaurantEntityList(List<Restaurant> Restaurant);

}
