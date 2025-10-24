package com.alt.restaurant.api.controller;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

import com.alt.restaurant.api.mapper.RestaurantDtoMapper;
import com.alt.restaurant.api.mapper.TableDtoMapper;
import com.alt.restaurant.api.model.RestaurantDto;
import com.alt.restaurant.api.model.TableDto;
import com.alt.restaurant.business.model.Restaurant;
import com.alt.restaurant.business.model.Table;
import com.alt.restaurant.business.service.IRestaurantService;
import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.data.domain.PageRequest;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.Link;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/restaurant")
public class RestaurantController implements IRestaurantController {

    private final IRestaurantService restaurantService;
    private final RestaurantDtoMapper restaurantDtoMapper;
    private final TableDtoMapper tableDtoMapper;

    public RestaurantController(IRestaurantService restaurantService, RestaurantDtoMapper restaurantDtoMapper, TableDtoMapper tableDtoMapper) {
        this.restaurantService = restaurantService;
        this.restaurantDtoMapper = restaurantDtoMapper;
        this.tableDtoMapper = tableDtoMapper;
    }


    @Override
    public ResponseEntity<EntityModel<RestaurantDto>> create(RestaurantDto dto) {
        Restaurant saved = restaurantService.createRestaurant(restaurantDtoMapper.mapToRestaurant(dto));
        RestaurantDto out = restaurantDtoMapper.mapToRestaurantDto(saved);
        EntityModel<RestaurantDto> model = EntityModel.of(out);
        model.add(linkTo(methodOn(RestaurantController.class).get(saved.getCode())).withSelfRel());
        model.add(linkTo(methodOn(RestaurantController.class).get(saved.getCode())).withRel("get"));
        model.add(linkTo(methodOn(RestaurantController.class).update(out)).withRel("update"));
        model.add(linkTo(methodOn(RestaurantController.class).addTable(saved.getCode(), new TableDto("1", 5, true))).withRel("addTable"));
        URI location = linkTo(methodOn(RestaurantController.class).get(saved.getCode())).toUri();
        return ResponseEntity.created(location).body(model);
    }

    @Override
    public CollectionModel<EntityModel<RestaurantDto>> getAll(int page, int size) {
        List<EntityModel<RestaurantDto>> models = restaurantService.findAll(PageRequest.of(page, size))
            .stream()
            .map(restaurantDtoMapper::mapToRestaurantDto)
            .map(dto -> {
                EntityModel<RestaurantDto> model = EntityModel.of(dto);
                model.add(linkTo(methodOn(RestaurantController.class).get(dto.code())).withSelfRel());
                return model;
            })
            .collect(Collectors.toList());

        Link selfLink = linkTo(methodOn(RestaurantController.class).getAll(page, size)).withSelfRel();

        return CollectionModel.of(models, selfLink);
    }

    @Override
    public ResponseEntity<EntityModel<RestaurantDto>> get(String code) {
        return restaurantService.findByCode(code)
            .map(r -> {
                RestaurantDto dto = restaurantDtoMapper.mapToRestaurantDto(r);
                EntityModel<RestaurantDto> model = EntityModel.of(dto);
                model.add(linkTo(methodOn(RestaurantController.class).get(code)).withSelfRel());
                return ResponseEntity.ok(model);
            })
            .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Override
    public ResponseEntity<EntityModel<RestaurantDto>> update(RestaurantDto dto) {
        return restaurantService.upsertRestaurant(restaurantDtoMapper.mapToRestaurant(dto))
            .map(r -> {
                RestaurantDto out = restaurantDtoMapper.mapToRestaurantDto(r);
                EntityModel<RestaurantDto> model = EntityModel.of(out);
                model.add(linkTo(methodOn(RestaurantController.class).get(out.code())).withSelfRel());
                return ResponseEntity.ok(model);
            })
            .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Override
    public ResponseEntity<EntityModel<TableDto>> addTable(String restaurantCode, TableDto dto) {
        Table saved = restaurantService.addTableToRestaurant(restaurantCode, tableDtoMapper.mapToTable(dto));
        TableDto out = tableDtoMapper.mapToTableDto(saved);
        EntityModel<TableDto> model = EntityModel.of(out);
        model.add(linkTo(methodOn(RestaurantController.class).get(restaurantCode)).withRel("restaurant"));
        return ResponseEntity.created(linkTo(methodOn(RestaurantController.class).get(restaurantCode)).toUri()).body(model);
    }

    @Override
    public ResponseEntity<TableDto> setAvailability(String tableCode, boolean available) {
        return restaurantService.updateTableAvailability(tableCode, available)
            .map(t -> ResponseEntity.ok(tableDtoMapper.mapToTableDto(t)))
            .orElseGet(() -> ResponseEntity.notFound().build());
    }

}
