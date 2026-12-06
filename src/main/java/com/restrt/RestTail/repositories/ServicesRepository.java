package com.restrt.RestTail.repositories;

import com.restrt.RestTail.entities.Services;
import com.restrt.RestTail.enums.*;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ServicesRepository extends JpaRepository<Services, Long> {

    List<Services> findByType(ServicesType type);
}
