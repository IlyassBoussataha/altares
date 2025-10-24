package com.alt.reservation.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.alt.reservation.business.mapper.ReservationMapper;
import com.alt.reservation.business.model.CreateReservation;
import com.alt.reservation.business.model.Reservation;
import com.alt.reservation.business.service.ReservationService;
import com.alt.reservation.datasource.client.model.RestaurantDto;
import com.alt.reservation.datasource.client.model.TableDto;
import com.alt.reservation.datasource.client.service.RestaurantClient;
import com.alt.reservation.datasource.db.model.ReservationEntity;
import com.alt.reservation.datasource.db.repo.ReservationRepository;
import com.alt.reservation.utils.StatusEnum;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

@ExtendWith(MockitoExtension.class)
class ReservationServiceTest {

    private static final LocalDateTime START_TIME = LocalDateTime.now();
    private static final LocalDateTime END_TIME = START_TIME.plusHours(1);
    private static final String RESERVATION_CODE = "R1-T1-John";
    private static final String RESTAURANT_CODE = "R1";
    private static final String TABLE_CODE = "T1";
    private static final String CUSTOMER_NAME = "John";

    @Mock
    private ReservationRepository reservationRepository;
    @Mock
    private RestaurantClient restaurantClient;
    @Mock
    private ReservationMapper reservationMapper;
    @InjectMocks
    private ReservationService reservationService;


    @Test
    void testCreateReservation_Success() {
        CreateReservation createReservation = mock(CreateReservation.class);
        when(createReservation.getRestaurantCode()).thenReturn(RESTAURANT_CODE);
        when(createReservation.getCustomerName()).thenReturn(CUSTOMER_NAME);
        when(createReservation.getDateTime()).thenReturn("2024-06-01 12:00:00 +0000");

        TableDto table = mock(TableDto.class);
        when(table.available()).thenReturn(true);
        when(table.code()).thenReturn(TABLE_CODE);

        RestaurantDto restaurant = mock(RestaurantDto.class);
        when(restaurant.tables()).thenReturn(List.of(table));
        when(restaurantClient.getRestaurant(RESTAURANT_CODE)).thenReturn(restaurant);

        ReservationEntity reservationEntity = new ReservationEntity();
        reservationEntity.setReservationCode(RESERVATION_CODE);
        reservationEntity.setRestaurantCode(RESTAURANT_CODE);
        reservationEntity.setTableCode(TABLE_CODE);
        reservationEntity.setCustomerName(CUSTOMER_NAME);
        reservationEntity.setStartTime(START_TIME);
        reservationEntity.setEndTime(END_TIME);
        reservationEntity.setStatus(StatusEnum.CREATED);

        when(reservationMapper.mapToReservationEntity(any())).thenReturn(reservationEntity);
        TableDto updatedTable = mock(TableDto.class);
        when(updatedTable.available()).thenReturn(false);
        when(restaurantClient.setTableAvailability(TABLE_CODE, false)).thenReturn(updatedTable);

        boolean result = reservationService.createReservation(createReservation);
        assertTrue(result);
        verify(reservationRepository).save(any());
        verify(restaurantClient).setTableAvailability(TABLE_CODE, false);
    }

    @Test
    void testCreateReservation_NoAvailableTable() {
        CreateReservation createReservation = mock(CreateReservation.class);
        when(createReservation.getRestaurantCode()).thenReturn(RESTAURANT_CODE);

        TableDto table = mock(TableDto.class);
        when(table.available()).thenReturn(false);

        RestaurantDto restaurant = mock(RestaurantDto.class);
        when(restaurant.tables()).thenReturn(List.of(table));
        when(restaurantClient.getRestaurant(RESTAURANT_CODE)).thenReturn(restaurant);

        boolean result = reservationService.createReservation(createReservation);
        assertFalse(result);
    }

    @Test
    void testGetAllReservations() {
        Pageable pageable = mock(Pageable.class);
        Reservation reservation = mock(Reservation.class);
        ReservationEntity entity = new ReservationEntity();
        Page<ReservationEntity> page = new PageImpl<>(List.of(entity));
        when(reservationRepository.findAll(pageable)).thenReturn(page);
        when(reservationMapper.mapToReservation(entity)).thenReturn(reservation);

        List<Reservation> result = reservationService.getAllReservations(pageable);
        assertEquals(1, result.size());
        assertEquals(reservation, result.getFirst());
    }

    @Test
    void testUpdateReservationStatus() {
        ReservationEntity entity = mock(ReservationEntity.class);
        when(reservationRepository.findByReservationCode("RES1")).thenReturn(Optional.of(entity));

        reservationService.updateReservationStatus("RES1", StatusEnum.CREATED);
        verify(reservationRepository).save(entity);
    }
}
