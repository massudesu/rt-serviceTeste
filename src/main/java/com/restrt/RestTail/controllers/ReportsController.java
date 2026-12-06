package com.restrt.RestTail.controllers;

import com.restrt.RestTail.entities.Reports;
import com.restrt.RestTail.enums.*;
import com.restrt.RestTail.repositories.ReportsRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reports")
public class ReportsController {

    private final ReportsRepository repository;

    public ReportsController(ReportsRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Reports> findAll(@RequestParam(required = false) Long userId, @RequestParam(required = false) String type) {
        if (userId != null) {
            return repository.findByUserId(userId);
        }
        if (type != null) {
            return repository.findByType(type);
        }
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Reports> findById(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Reports> create(@RequestBody Reports entity) {
        if (entity.getId() != null) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(entity));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Reports> update(@PathVariable Long id, @RequestBody Reports entity) {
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
