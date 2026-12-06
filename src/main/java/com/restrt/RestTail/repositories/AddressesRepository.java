package com.restrt.RestTail.repositories;

import com.restrt.RestTail.entities.Addresses;
import com.restrt.RestTail.enums.*;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AddressesRepository extends JpaRepository<Addresses, Long> {

    List<Addresses> findByClientId(Long clientId);
}
