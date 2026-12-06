package com.restrt.RestTail.repositories;

import com.restrt.RestTail.entities.Carts;
import com.restrt.RestTail.enums.*;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CartsRepository extends JpaRepository<Carts, Long> {

    List<Carts> findByClientId(Long clientId);
}
