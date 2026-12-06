package com.restrt.RestTail.repositories;

import com.restrt.RestTail.entities.Billings;
import com.restrt.RestTail.enums.*;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BillingsRepository extends JpaRepository<Billings, Long> {

    List<Billings> findByClientId(Long clientId);

    List<Billings> findByStatus(BillingsStatus status);

    List<Billings> findByType(BillingsType type);
}
