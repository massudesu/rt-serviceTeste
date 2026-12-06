package com.restrt.RestTail.controllers;

import com.restrt.RestTail.entities.Recipes;
import com.restrt.RestTail.enums.*;
import com.restrt.RestTail.repositories.RecipesRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/recipes")
public class RecipesController {

    private final RecipesRepository repository;

    public RecipesController(RecipesRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Recipes> findAll(@RequestParam(required = false) Long chartId) {
        if (chartId != null) {
            return repository.findByChartId(chartId);
        }
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Recipes> findById(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Recipes> create(@RequestBody Recipes entity) {
        if (entity.getId() != null) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(entity));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Recipes> update(@PathVariable Long id, @RequestBody Recipes entity) {
        return repository.findById(id)
                .map(existing -> {
                    BeanUtils.copyProperties(entity, existing, "id");
                    return ResponseEntity.ok(repository.save(existing));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
