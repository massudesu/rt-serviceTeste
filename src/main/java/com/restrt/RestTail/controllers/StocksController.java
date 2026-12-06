package com.restrt.RestTail.controllers;

import com.restrt.RestTail.entities.Stocks;
import com.restrt.RestTail.enums.*;
import com.restrt.RestTail.repositories.StocksRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/stocks")
public class StocksController {

    private final StocksRepository repository;

    public StocksController(StocksRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Stocks> findAll(@RequestParam(required = false) Long productId) {
        if (productId != null) {
            return repository.findByProductId(productId);
        }
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Stocks> findById(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Stocks> create(@RequestBody Stocks entity) {
        if (entity.getId() != null) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(entity));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Stocks> update(@PathVariable Long id, @RequestBody Stocks entity) {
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
