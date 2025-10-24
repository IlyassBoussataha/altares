package com.alt.reservation.business.service;

import com.alt.reservation.business.mapper.ReservationMapper;
import com.alt.reservation.business.model.CreateReservation;
import com.alt.reservation.business.model.Reservation;
import com.alt.reservation.datasource.client.model.RestaurantDto;
import com.alt.reservation.datasource.client.model.TableDto;
import com.alt.reservation.datasource.client.service.RestaurantClient;
import com.alt.reservation.datasource.db.repo.ReservationRepository;
import com.alt.reservation.utils.StatusEnum;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

@Service
public class ReservationService implements IReservationService {

    public static final DateTimeFormatter DATE_TIME_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss Z");

    private final ReservationRepository reservationRepository;
    private final RestaurantClient restaurantClient;
    private final ReservationMapper reservationMapper;

    public ReservationService(ReservationRepository reservationRepository, RestaurantClient restaurantClient, ReservationMapper reservationMapper) {
        this.reservationRepository = reservationRepository;
        this.restaurantClient = restaurantClient;
        this.reservationMapper = reservationMapper;
    }

    @Override
    @Transactional
    public boolean createReservation(CreateReservation createReservation) {
        String restaurantCode = createReservation.getRestaurantCode();
        RestaurantDto restaurant = restaurantClient.getRestaurant(restaurantCode);
        if (restaurant == null || CollectionUtils.isEmpty(restaurant.tables())) {
            return false;
        }
        // Search for an available table
        for (TableDto table : restaurant.tables()) {
            if (table.available()) {
                String tableCode = table.code();
                // Save the createReservation
                String customerName = createReservation.getCustomerName();
                Reservation reservation = Reservation.builder()
                    .reservationCode(restaurantCode + "-" + tableCode + "-" + customerName)
                    .restaurantCode(restaurantCode)
                    .tableCode(tableCode)
                    .customerName(customerName)
                    .startTime(getLocalDateTime(createReservation.getDateTime()))
                    .endTime(getLocalDateTime(createReservation.getDateTime()).plusHours(1)) // Assuming 1 hour reservation
                    .status(StatusEnum.CREATED.toString())
                    .build();
                reservationRepository.save(reservationMapper.mapToReservationEntity(reservation));
                // Reserve the table (make it unavailable)
                TableDto updatedTable = restaurantClient.setTableAvailability(tableCode, false);
                return updatedTable != null && !updatedTable.available();
            }
        }
        return false; // No available table
    }

    private static LocalDateTime getLocalDateTime(String dateTimeStr) {
        return ZonedDateTime.parse(dateTimeStr, DATE_TIME_FORMAT)
            .withZoneSameInstant(ZoneId.systemDefault()).toLocalDateTime();
    }

    @Override
    public List<Reservation> getAllReservations(Pageable pageable) {
        return reservationRepository.findAll(pageable)
            .getContent()
            .stream()
            .map(reservationMapper::mapToReservation)
            .toList();
    }

    @Override
    public void updateReservationStatus(String reservationId, StatusEnum status) {
        reservationRepository.findByReservationCode(reservationId).
            ifPresent(reservationEntity -> {
            reservationEntity.setStatus(status);
            reservationRepository.save(reservationEntity);
        });
    }
}
