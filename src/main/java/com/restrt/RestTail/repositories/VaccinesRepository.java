package com.restrt.RestTail.repositories;

import com.restrt.RestTail.entities.Vaccines;
import com.restrt.RestTail.enums.*;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface VaccinesRepository extends JpaRepository<Vaccines, Long> {

    List<Vaccines> findByChartId(Long chartId);

    long countByApplicationDate(LocalDate applicationDate);
}
