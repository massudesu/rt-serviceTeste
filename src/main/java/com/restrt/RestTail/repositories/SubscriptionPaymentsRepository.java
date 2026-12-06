package com.restrt.RestTail.repositories;

import com.restrt.RestTail.entities.SubscriptionPayments;
import com.restrt.RestTail.enums.*;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SubscriptionPaymentsRepository extends JpaRepository<SubscriptionPayments, Long> {

    List<SubscriptionPayments> findBySubscriptionId(Long subscriptionId);

    List<SubscriptionPayments> findByBillingId(Long billingId);
}
