package com.restrt.RestTail.controllers;

import com.restrt.RestTail.entities.Subscriptions;
import com.restrt.RestTail.enums.*;
import com.restrt.RestTail.repositories.SubscriptionsRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/subscriptions")
public class SubscriptionsController {

    private final SubscriptionsRepository repository;

    public SubscriptionsController(SubscriptionsRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Subscriptions> findAll(@RequestParam(required = false) Long clientId, @RequestParam(required = false) Boolean active) {
        if (clientId != null) {
            return repository.findByClientId(clientId);
        }
        if (active != null) {
            return repository.findByActive(active);
        }
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Subscriptions> findById(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Subscriptions> create(@RequestBody Subscriptions entity) {
        if (entity.getId() != null) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(entity));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Subscriptions> update(@PathVariable Long id, @RequestBody Subscriptions entity) {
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
