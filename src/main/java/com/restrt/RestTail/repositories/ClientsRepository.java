package com.restrt.RestTail.repositories;

import com.restrt.RestTail.entities.Clients;
import com.restrt.RestTail.enums.*;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ClientsRepository extends JpaRepository<Clients, Long> {

    List<Clients> findByUserId(Long userId);
}
