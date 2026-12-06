package com.restrt.RestTail.repositories;

import com.restrt.RestTail.entities.Stocks;
import com.restrt.RestTail.enums.*;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StocksRepository extends JpaRepository<Stocks, Long> {

    List<Stocks> findByProductId(Long productId);
}
