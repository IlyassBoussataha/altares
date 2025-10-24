package com.alt.reservation.business.service;

import com.alt.reservation.business.model.CreateReservation;
import com.alt.reservation.business.model.Reservation;
import com.alt.reservation.utils.StatusEnum;
import java.util.List;
import org.springframework.data.domain.Pageable;

public interface IReservationService {

    boolean createReservation(CreateReservation createReservation);

    List<Reservation> getAllReservations(Pageable pageable);

    void updateReservationStatus(String reservationId, StatusEnum status);
}
