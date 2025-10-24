package com.alt.restaurant.api.controller;

import com.alt.restaurant.api.model.RestaurantDto;
import com.alt.restaurant.api.model.TableDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

public interface IRestaurantController {

    @Operation(
        summary = "Create a restaurant",
        description = "Creates a new restaurant and returns its information.",
        requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
            required = true,
            content = @Content(schema = @Schema(implementation = RestaurantDto.class))
        ),
        responses = {
            @ApiResponse(responseCode = "201", description = "Restaurant created", content = @Content(schema = @Schema(implementation = EntityModel.class))),
            @ApiResponse(responseCode = "400", description = "Invalid request")
        }
    )
    @PostMapping
    ResponseEntity<EntityModel<RestaurantDto>> create(@RequestBody RestaurantDto dto);

    @Operation(
        summary = "List restaurants",
        description = "Returns a paginated list of restaurants.",
        parameters = {
            @Parameter(name = "page", description = "Page number", example = "0"),
            @Parameter(name = "size", description = "Page size", example = "10")
        },
        responses = {
            @ApiResponse(responseCode = "200", description = "List of restaurants", content = @Content(schema = @Schema(implementation = CollectionModel.class)))
        }
    )
    @GetMapping
    CollectionModel<EntityModel<RestaurantDto>> getAll(@RequestParam(defaultValue = "0") int page,
                                                       @RequestParam(defaultValue = "10") int size);

    @Operation(
        summary = "Get a restaurant",
        description = "Returns the information of a restaurant by its code.",
        parameters = {
            @Parameter(name = "code", description = "Restaurant code", required = true)
        },
        responses = {
            @ApiResponse(responseCode = "200", description = "Restaurant found", content = @Content(schema = @Schema(implementation = EntityModel.class))),
            @ApiResponse(responseCode = "404", description = "Restaurant not found")
        }
    )
    @GetMapping("/{code}")
    ResponseEntity<EntityModel<RestaurantDto>> get(@PathVariable String code);

    @Operation(
        summary = "Update a restaurant",
        description = "Updates or creates a restaurant.",
        requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
            required = true,
            content = @Content(schema = @Schema(implementation = RestaurantDto.class))
        ),
        responses = {
            @ApiResponse(responseCode = "200", description = "Restaurant updated", content = @Content(schema = @Schema(implementation = EntityModel.class))),
            @ApiResponse(responseCode = "404", description = "Restaurant not found")
        }
    )
    @PutMapping
    ResponseEntity<EntityModel<RestaurantDto>> update(@RequestBody RestaurantDto dto);

    @Operation(
        summary = "Add a table to a restaurant",
        description = "Adds a new table to an existing restaurant.",
        parameters = {
            @Parameter(name = "restaurantCode", description = "Restaurant code", required = true)
        },
        requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
            required = true,
            content = @Content(schema = @Schema(implementation = TableDto.class))
        ),
        responses = {
            @ApiResponse(responseCode = "201", description = "Table added", content = @Content(schema = @Schema(implementation = EntityModel.class))),
            @ApiResponse(responseCode = "404", description = "Restaurant not found")
        }
    )
    @PostMapping("/{restaurantCode}/tables")
    ResponseEntity<EntityModel<TableDto>> addTable(@PathVariable String restaurantCode, @RequestBody TableDto dto);

    @Operation(
        summary = "Change table availability",
        description = "Changes the availability of a table by its code.",
        parameters = {
            @Parameter(name = "tableCode", description = "Table code", required = true),
            @Parameter(name = "available", description = "Availability", required = true)
        },
        responses = {
            @ApiResponse(responseCode = "200", description = "Availability changed", content = @Content(schema = @Schema(implementation = TableDto.class))),
            @ApiResponse(responseCode = "404", description = "Table not found")
        }
    )
    @PutMapping("/tables/{tableCode}/availability")
    ResponseEntity<TableDto> setAvailability(@PathVariable String tableCode, @RequestParam boolean available);
}
