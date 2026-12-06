package com.restrt.RestTail.repositories;

import com.restrt.RestTail.entities.Categories;
import com.restrt.RestTail.enums.*;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CategoriesRepository extends JpaRepository<Categories, Long> {
}
