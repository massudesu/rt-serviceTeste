package com.restrt.RestTail.controllers;

import com.restrt.RestTail.entities.Plans;
import com.restrt.RestTail.enums.*;
import com.restrt.RestTail.repositories.PlansRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/plans")
public class PlansController {

    private final PlansRepository repository;

    public PlansController(PlansRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Plans> findAll(@RequestParam(required = false) Boolean active) {
        if (active != null) {
            return repository.findByActive(active);
        }
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Plans> findById(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Plans> create(@RequestBody Plans entity) {
        if (entity.getId() != null) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(entity));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Plans> update(@PathVariable Long id, @RequestBody Plans entity) {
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
