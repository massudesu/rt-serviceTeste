package com.restrt.RestTail.repositories;

import com.restrt.RestTail.entities.Recipes;
import com.restrt.RestTail.enums.*;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RecipesRepository extends JpaRepository<Recipes, Long> {

    List<Recipes> findByChartId(Long chartId);
}
