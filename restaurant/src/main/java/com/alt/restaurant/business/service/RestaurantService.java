package com.alt.restaurant.business.service;

import com.alt.restaurant.business.mapper.RestaurantMapper;
import com.alt.restaurant.business.mapper.TableMapper;
import com.alt.restaurant.business.model.Restaurant;
import com.alt.restaurant.business.model.Table;
import com.alt.restaurant.datasource.model.RestaurantEntity;
import com.alt.restaurant.datasource.model.TableEntity;
import com.alt.restaurant.datasource.repository.RestaurantRepository;
import com.alt.restaurant.datasource.repository.TableRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
public class RestaurantService implements IRestaurantService {
    private final RestaurantRepository restaurantRepository;
    private final TableRepository tableRepository;
    private final RestaurantMapper restaurantMapper;
    private final TableMapper tableMapper;

    public RestaurantService(RestaurantRepository restaurantRepository, TableRepository tableRepository, RestaurantMapper restaurantMapper, TableMapper tableMapper) {
        this.restaurantRepository = restaurantRepository;
        this.tableRepository = tableRepository;
        this.restaurantMapper = restaurantMapper;
        this.tableMapper = tableMapper;
    }

    @Override
    @Transactional
    public Restaurant createRestaurant(Restaurant r) {
        return restaurantMapper.mapToRestaurant(
            restaurantRepository.save(restaurantMapper.mapToRestaurantEntity(r))
        );
    }

    @Override
    @Transactional
    public Optional<Restaurant> upsertRestaurant(Restaurant restaurant) {
        Optional<RestaurantEntity> existingOpt = restaurantRepository.findByCode(restaurant.getCode());
        RestaurantEntity entity;
        if (existingOpt.isPresent()) {
            entity = existingOpt.get();
            if (restaurant.getName() != null) entity.setName(restaurant.getName());
            if (restaurant.getAddress() != null) entity.setAddress(restaurant.getAddress());
            List<Table> tables = restaurant.getTables();
            if (tables != null){
                entity.getTables().clear();
                List<TableEntity> mappedTables = tableMapper.mapToTableEntity(tables);
                for (TableEntity newTable : mappedTables) {
                    Optional<TableEntity> existingTableOpt = tableRepository.findByCode(newTable.getCode());
                    if (existingTableOpt.isPresent()) {
                        TableEntity existingTable = existingTableOpt.get();
                        existingTable.setAvailable(newTable.isAvailable());
                        existingTable.setSeats(newTable.getSeats());
                        existingTable.setName(newTable.getName());
                        entity.getTables().add(existingTable);
                    } else {
                        newTable.setRestaurant(entity);
                        entity.getTables().add(newTable);
                    }
                }
            }
        } else {
            entity = restaurantMapper.mapToRestaurantEntity(restaurant);
        }
        return Optional.of(restaurantRepository.save(entity))
            .map(restaurantMapper::mapToRestaurant);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Restaurant> findByCode(String code) {
        return restaurantRepository.findByCode(code).map(restaurantMapper::mapToRestaurant);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Restaurant> findAll(Pageable pageable) {
        return restaurantRepository.findAll(pageable)
            .getContent()
            .stream()
            .map(restaurantMapper::mapToRestaurant)
            .toList();
    }

    @Override
    @Transactional
    public Optional<Table> updateTableAvailability(String tableCode, boolean available) {
        return tableRepository.findByCode(tableCode)
            .map(t -> {
                t.setAvailable(available);
                return tableMapper.mapToTable(tableRepository.save(t));
            });
    }

    @Override
    @Transactional
    public Table addTableToRestaurant(String restaurantCode, Table table) {
        TableEntity tableEntity = tableMapper.mapToTableEntity(table);
        RestaurantEntity restaurantEntity = restaurantRepository.findByCode(restaurantCode)
            .orElseThrow(() -> new IllegalArgumentException("Restaurant not found"));
        tableEntity.setRestaurant(restaurantEntity);
        return tableMapper.mapToTable(tableRepository.save(tableEntity));
    }
}
