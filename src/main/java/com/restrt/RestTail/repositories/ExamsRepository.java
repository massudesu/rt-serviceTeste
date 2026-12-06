package com.restrt.RestTail.repositories;

import com.restrt.RestTail.entities.Exams;
import com.restrt.RestTail.enums.*;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ExamsRepository extends JpaRepository<Exams, Long> {

    List<Exams> findByChartId(Long chartId);
}
