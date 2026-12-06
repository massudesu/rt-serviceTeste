package com.restrt.RestTail.controllers;

import com.restrt.RestTail.entities.ServicesHistory;
import com.restrt.RestTail.enums.*;
import com.restrt.RestTail.repositories.ServicesHistoryRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/services-history")
public class ServicesHistoryController {

    private final ServicesHistoryRepository repository;

    public ServicesHistoryController(ServicesHistoryRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<ServicesHistory> findAll(@RequestParam(required = false) Long schedulingId) {
        if (schedulingId != null) {
            return repository.findBySchedulingId(schedulingId);
        }
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ServicesHistory> findById(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<ServicesHistory> create(@RequestBody ServicesHistory entity) {
        if (entity.getId() != null) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(entity));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ServicesHistory> update(@PathVariable Long id, @RequestBody ServicesHistory entity) {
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
