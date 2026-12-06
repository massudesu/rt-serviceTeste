package com.restrt.RestTail.repositories;

import com.restrt.RestTail.entities.Orders;
import com.restrt.RestTail.enums.*;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrdersRepository extends JpaRepository<Orders, Long> {

    List<Orders> findByClientId(Long clientId);

    List<Orders> findByStatus(OrdersStatus status);
}
