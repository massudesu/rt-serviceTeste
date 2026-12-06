package com.restrt.RestTail.repositories;

import com.restrt.RestTail.entities.Plans;
import com.restrt.RestTail.enums.*;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PlansRepository extends JpaRepository<Plans, Long> {

    List<Plans> findByActive(Boolean active);
}
