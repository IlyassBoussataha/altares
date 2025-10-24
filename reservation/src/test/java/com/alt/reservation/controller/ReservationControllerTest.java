package com.alt.reservation.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mockStatic;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.alt.reservation.api.controller.ReservationController;
import com.alt.reservation.api.mapper.ReservationDtoMapper;
import com.alt.reservation.api.model.CreateReservationDto;
import com.alt.reservation.api.model.ReservationDto;
import com.alt.reservation.business.model.CreateReservation;
import com.alt.reservation.business.model.Reservation;
import com.alt.reservation.business.service.IReservationService;
import com.alt.reservation.utils.StatusEnum;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;


@ExtendWith(MockitoExtension.class)
class ReservationControllerTest {

    private static final String RESTAURANT_CODE = "1001";
    private static final String CUSTOMER_NAME = "Jean Dupont";
    private static final String DATE_TIME = "2024-06-11 14:30:00 +0200";
    private static final String TABLE_CODE = "TABLE1";
    private static final String RESERVATION_CODE = "RES123";
    @Mock
    private IReservationService reservationService;

    @Mock
    private ReservationDtoMapper reservationDtoMapper;

    @InjectMocks
    private ReservationController reservationController;

    @Test
    void testCreateReservation_Success() {
        CreateReservationDto dto = new CreateReservationDto(RESTAURANT_CODE, CUSTOMER_NAME, DATE_TIME);
        CreateReservation createReservation = new CreateReservation(RESTAURANT_CODE, CUSTOMER_NAME, DATE_TIME);
        when(reservationDtoMapper.mapToCreateReservation(dto)).thenReturn(createReservation);
        when(reservationService.createReservation(createReservation)).thenReturn(true);

        ResponseEntity<String> response = reservationController.createReservation(dto);

        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    @Test
    void testCreateReservation_Failure() {
        CreateReservationDto dto = new CreateReservationDto(RESTAURANT_CODE, CUSTOMER_NAME, DATE_TIME);
        CreateReservation createReservation = new CreateReservation(RESTAURANT_CODE, CUSTOMER_NAME, DATE_TIME);
        when(reservationDtoMapper.mapToCreateReservation(dto)).thenReturn(createReservation);
        when(reservationService.createReservation(createReservation)).thenReturn(false);

        ResponseEntity<String> response = reservationController.createReservation(dto);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
    }

    @Test
    void testGetAllReservations() {
        ReservationDto reservationDto = new ReservationDto(RESERVATION_CODE, RESTAURANT_CODE, TABLE_CODE, CUSTOMER_NAME, LocalDateTime.now(), LocalDateTime.now(), StatusEnum.CREATED.name());
        Reservation reservation = new Reservation(RESERVATION_CODE, RESTAURANT_CODE, TABLE_CODE, CUSTOMER_NAME, LocalDateTime.now(), LocalDateTime.now(), StatusEnum.CREATED.name());
        when(reservationService.getAllReservations(PageRequest.of(0, 10))).thenReturn(List.of(reservation));
        when(reservationDtoMapper.mapToReservationDto(any())).thenReturn(reservationDto);

        ResponseEntity<List<ReservationDto>> response = reservationController.getAllReservations(0, 10);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(1, response.getBody().size());
    }

    @Test
    void testUpdateReservationStatus_Success() {
        StatusEnum created = StatusEnum.CREATED;
        String code = "ABC123";
        String status = created.name();

        ResponseEntity<Void> response = reservationController.updateReservationStatus(code, status);

        verify(reservationService).updateReservationStatus(code, created);
        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
    }

    @Test
    void testUpdateReservationStatus_InvalidStatus() {
        String code = "ABC123";
        String status = "INVALID";

        try (MockedStatic<StatusEnum> mocked = mockStatic(StatusEnum.class)) {
            mocked.when(() -> StatusEnum.getEnumFromName(status)).thenReturn(Optional.empty());

            assertThrows(IllegalArgumentException.class, () -> {
                reservationController.updateReservationStatus(code, status);
            });
        }
    }


}
