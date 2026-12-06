package com.restrt.RestTail.repositories;

import com.restrt.RestTail.entities.Consultations;
import com.restrt.RestTail.enums.*;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ConsultationsRepository extends JpaRepository<Consultations, Long> {

    List<Consultations> findBySchedulingId(Long schedulingId);
}
