package com.restrt.RestTail.controllers;

import com.restrt.RestTail.entities.Pets;
import com.restrt.RestTail.enums.*;
import com.restrt.RestTail.repositories.PetsRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pets")
public class PetsController {

    private final PetsRepository repository;

    public PetsController(PetsRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Pets> findAll(@RequestParam(required = false) Long clientId) {
        if (clientId != null) {
            return repository.findByClientId(clientId);
        }
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pets> findById(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Pets> create(@RequestBody Pets entity) {
        if (entity.getId() != null) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(entity));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Pets> update(@PathVariable Long id, @RequestBody Pets entity) {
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
