package com.restrt.RestTail.controllers;

import com.restrt.RestTail.entities.Carts;
import com.restrt.RestTail.enums.*;
import com.restrt.RestTail.repositories.CartsRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/carts")
public class CartsController {

    private final CartsRepository repository;

    public CartsController(CartsRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Carts> findAll(@RequestParam(required = false) Long clientId) {
        if (clientId != null) {
            return repository.findByClientId(clientId);
        }
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Carts> findById(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Carts> create(@RequestBody Carts entity) {
        if (entity.getId() != null) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(entity));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Carts> update(@PathVariable Long id, @RequestBody Carts entity) {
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
