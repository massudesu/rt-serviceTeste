package com.restrt.RestTail.repositories;

import com.restrt.RestTail.entities.Schedulings;
import com.restrt.RestTail.enums.*;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface SchedulingsRepository extends JpaRepository<Schedulings, Long> {

    List<Schedulings> findByClientId(Long clientId);

    List<Schedulings> findByPetId(Long petId);

    List<Schedulings> findByEmployeeId(Long employeeId);

    List<Schedulings> findByStatus(SchedulingsStatus status);

    List<Schedulings> findByDateTimeBetweenOrderByDateTimeAsc(LocalDateTime start, LocalDateTime end);
}
