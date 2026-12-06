package com.restrt.RestTail.repositories;

import com.restrt.RestTail.entities.Products;
import com.restrt.RestTail.enums.*;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductsRepository extends JpaRepository<Products, Long> {

    List<Products> findByCategoryId(Long categoryId);

    List<Products> findByActive(Boolean active);
}
