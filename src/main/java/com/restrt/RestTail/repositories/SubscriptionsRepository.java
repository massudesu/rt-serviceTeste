package com.restrt.RestTail.repositories;

import com.restrt.RestTail.entities.Subscriptions;
import com.restrt.RestTail.enums.*;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SubscriptionsRepository extends JpaRepository<Subscriptions, Long> {

    List<Subscriptions> findByClientId(Long clientId);

    List<Subscriptions> findByActive(Boolean active);

    long countByActive(Boolean active);
}
