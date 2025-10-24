package com.alt.restaurant.datasource.repository;

import com.alt.restaurant.datasource.model.RestaurantEntity;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RestaurantRepository extends JpaRepository<RestaurantEntity, Long> {

    Optional<RestaurantEntity> findByCode(String code);
}
