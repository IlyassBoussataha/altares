package com.alt.reservation.business.mapper;

import com.alt.reservation.business.model.Reservation;
import com.alt.reservation.datasource.db.model.ReservationEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ReservationMapper {

    Reservation mapToReservation(ReservationEntity reservationEntity);
    ReservationEntity mapToReservationEntity(Reservation reservation);
}
