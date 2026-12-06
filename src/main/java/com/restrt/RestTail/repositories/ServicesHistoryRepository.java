package com.restrt.RestTail.repositories;

import com.restrt.RestTail.entities.ServicesHistory;
import com.restrt.RestTail.enums.*;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ServicesHistoryRepository extends JpaRepository<ServicesHistory, Long> {

    List<ServicesHistory> findBySchedulingId(Long schedulingId);
}
