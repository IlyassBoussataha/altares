package com.alt.reservation.api.mapper;

import com.alt.reservation.api.model.CreateReservationDto;
import com.alt.reservation.api.model.ReservationDto;
import com.alt.reservation.business.model.CreateReservation;
import com.alt.reservation.business.model.Reservation;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ReservationDtoMapper {

    ReservationDto mapToReservationDto(Reservation reservation);
    CreateReservation mapToCreateReservation(CreateReservationDto createReservationDto);
}
