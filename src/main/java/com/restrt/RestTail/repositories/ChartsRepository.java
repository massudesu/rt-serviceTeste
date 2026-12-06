package com.restrt.RestTail.repositories;

import com.restrt.RestTail.entities.Charts;
import com.restrt.RestTail.enums.*;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ChartsRepository extends JpaRepository<Charts, Long> {

    List<Charts> findByPetId(Long petId);
}
