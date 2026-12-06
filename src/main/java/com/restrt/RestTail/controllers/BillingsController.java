package com.restrt.RestTail.controllers;

import com.restrt.RestTail.entities.Billings;
import com.restrt.RestTail.enums.*;
import com.restrt.RestTail.repositories.BillingsRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/billings")
public class BillingsController {

    private final BillingsRepository repository;

    public BillingsController(BillingsRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Billings> findAll(@RequestParam(required = false) Long clientId, @RequestParam(required = false) BillingsStatus status, @RequestParam(required = false) BillingsType type) {
        if (clientId != null) {
            return repository.findByClientId(clientId);
        }
        if (status != null) {
            return repository.findByStatus(status);
        }
        if (type != null) {
            return repository.findByType(type);
        }
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Billings> findById(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Billings> create(@RequestBody Billings entity) {
        if (entity.getId() != null) {
            return ResponseEntity.badRequest().build(); // nao aceita criar id
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(entity));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Billings> update(@PathVariable Long id, @RequestBody Billings entity) {
        return repository.findById(id).map(existing -> {
            BeanUtils.copyProperties(entity, existing, "id");
            return ResponseEntity.ok(repository.save(existing));
        }).orElse(ResponseEntity.notFound().build());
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
