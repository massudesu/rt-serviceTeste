package com.restrt.RestTail.repositories;

import com.restrt.RestTail.entities.Coupons;
import com.restrt.RestTail.enums.*;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CouponsRepository extends JpaRepository<Coupons, Long> {

    List<Coupons> findByCode(String code);
}
