package com.restrt.RestTail.repositories;

import com.restrt.RestTail.entities.Pets;
import com.restrt.RestTail.enums.*;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PetsRepository extends JpaRepository<Pets, Long> {

    List<Pets> findByClientId(Long clientId);
}
