package com.alt.restaurant.datasource.repository;

import com.alt.restaurant.datasource.model.TableEntity;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TableRepository extends JpaRepository<TableEntity, Long> {

    Optional<TableEntity> findByCode(String code);
}
