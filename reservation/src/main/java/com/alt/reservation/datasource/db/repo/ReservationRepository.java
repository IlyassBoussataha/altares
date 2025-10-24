package com.alt.reservation.datasource.db.repo;

import com.alt.reservation.datasource.db.model.ReservationEntity;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReservationRepository extends JpaRepository<ReservationEntity, Long> {
    Optional<ReservationEntity> findByReservationCode(String reservationCode);
}
