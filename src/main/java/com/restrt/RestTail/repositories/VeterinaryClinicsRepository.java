package com.restrt.RestTail.repositories;

import com.restrt.RestTail.entities.VeterinaryClinics;
import com.restrt.RestTail.enums.*;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VeterinaryClinicsRepository extends JpaRepository<VeterinaryClinics, Long> {
}
