package com.restrt.RestTail.repositories;

import com.restrt.RestTail.entities.Payments;
import com.restrt.RestTail.enums.*;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PaymentsRepository extends JpaRepository<Payments, Long> {

    List<Payments> findByOrderId(Long orderId);

    List<Payments> findByBillingId(Long billingId);

    List<Payments> findByStatus(PaymentsStatus status);
}
