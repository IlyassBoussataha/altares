package com.alt.reservation.api.controller;

import com.alt.reservation.api.mapper.ReservationDtoMapper;
import com.alt.reservation.api.model.CreateReservationDto;
import com.alt.reservation.api.model.ReservationDto;
import com.alt.reservation.business.service.IReservationService;
import com.alt.reservation.utils.StatusEnum;
import java.util.List;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/v1/reservation")
public class ReservationController implements IReservationController {

    private final IReservationService reservationService;
    private final ReservationDtoMapper reservationDtoMapper;

    public ReservationController(IReservationService reservationService, ReservationDtoMapper reservationDtoMapper) {
        this.reservationService = reservationService;
        this.reservationDtoMapper = reservationDtoMapper;
    }

    @Override
    public ResponseEntity<String> createReservation(@RequestBody CreateReservationDto createReservationDto) {
        boolean created = reservationService.createReservation(reservationDtoMapper.mapToCreateReservation(createReservationDto));
        if (created) {
            return ResponseEntity.ok("Reservation created successfully");
        } else {
            return ResponseEntity.badRequest().body("Failed to create reservation");
        }
    }

    @Override
    public ResponseEntity<List<ReservationDto>> getAllReservations(int page, int size) {
        return ResponseEntity.ok(
            reservationService.getAllReservations(PageRequest.of(page, size))
            .stream().map(reservationDtoMapper::mapToReservationDto)
            .toList()
        );
    }

    @Override
    public ResponseEntity<Void> updateReservationStatus(@PathVariable String reservationCode, @RequestParam String status) {
        StatusEnum statusEnum = StatusEnum.getEnumFromName(status)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid Statut : " + status));
        reservationService.updateReservationStatus(reservationCode, statusEnum);
        return ResponseEntity.noContent().build();
    }
}
