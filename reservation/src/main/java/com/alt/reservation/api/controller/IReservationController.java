package com.alt.reservation.api.controller;

import com.alt.reservation.api.model.CreateReservationDto;
import com.alt.reservation.api.model.ReservationDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

public interface IReservationController {

    /**
     * Creates a new reservation.
     *
     * @param createReservationDto reservation details to create
     * @return success or failure message
     */
    @Operation(
        summary = "Create a reservation",
        description = "Creates a new reservation and returns a success or failure message.",
        requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
            required = true,
            content = @Content(
                schema = @Schema(implementation = CreateReservationDto.class)
            )
        ),
        responses = {
            @ApiResponse(responseCode = "201", description = "Reservation created successfully", content = @Content(
                schema = @Schema(implementation = String.class)
            )),
            @ApiResponse(responseCode = "400", description = "Invalid request")
        }
    )
    @PostMapping("/create")
    ResponseEntity<String> createReservation(@RequestBody CreateReservationDto createReservationDto);

    /**
     * Retrieves all reservations with pagination.
     *
     * @param page page number
     * @param size page size
     * @return list of reservations
     */
    @Operation(
        summary = "List reservations",
        description = "Returns a paginated list of reservations.",
        parameters = {
            @Parameter(name = "page", description = "Page number", example = "0"),
            @Parameter(name = "size", description = "Page size", example = "10")
        },
        responses = {
            @ApiResponse(responseCode = "200", description = "List of reservations", content = @Content(
                schema = @Schema(implementation = ReservationDto.class)
            ))
        }
    )
    @GetMapping("/all")
    ResponseEntity<List<ReservationDto>> getAllReservations(
        @RequestParam int page,
        @RequestParam int size
    );

    /**
     * Updates the status of a reservation.
     *
     * @param reservationCode reservation code
     * @param status new status
     * @return no content response
     */
    @Operation(
        summary = "Update reservation status",
        description = "Updates the status of an existing reservation.",
        parameters = {
            @Parameter(name = "reservationCode", description = "Reservation code", required = true),
            @Parameter(name = "status", description = "New status", required = true)
        },
        responses = {
            @ApiResponse(responseCode = "204", description = "Status updated"),
            @ApiResponse(responseCode = "400", description = "Invalid status")
        }
    )
    @PutMapping("/{reservationCode}/status")
    ResponseEntity<Void> updateReservationStatus(
        @PathVariable String reservationCode,
        @RequestParam String status
    );
}
