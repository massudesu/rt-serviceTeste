package com.restrt.RestTail.controllers;

import com.restrt.RestTail.entities.Services;
import com.restrt.RestTail.enums.*;
import com.restrt.RestTail.repositories.ServicesRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/services")
public class ServicesController {

    private final ServicesRepository repository;

    public ServicesController(ServicesRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Services> findAll(@RequestParam(required = false) ServicesType type) {
        if (type != null) {
            return repository.findByType(type);
        }
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Services> findById(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Services> create(@RequestBody Services entity) {
        if (entity.getId() != null) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(entity));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Services> update(@PathVariable Long id, @RequestBody Services entity) {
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
