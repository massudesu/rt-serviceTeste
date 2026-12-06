package com.restrt.RestTail.repositories;

import com.restrt.RestTail.entities.Reports;
import com.restrt.RestTail.enums.*;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReportsRepository extends JpaRepository<Reports, Long> {

    List<Reports> findByUserId(Long userId);

    List<Reports> findByType(String type);
}
