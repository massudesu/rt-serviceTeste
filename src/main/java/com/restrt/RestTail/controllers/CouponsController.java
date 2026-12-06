package com.restrt.RestTail.controllers;

import com.restrt.RestTail.entities.Coupons;
import com.restrt.RestTail.enums.*;
import com.restrt.RestTail.repositories.CouponsRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/coupons")
public class CouponsController {

    private final CouponsRepository repository;

    public CouponsController(CouponsRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Coupons> findAll(@RequestParam(required = false) String code) {
        if (code != null) {
            return repository.findByCode(code);
        }
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Coupons> findById(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Coupons> create(@RequestBody Coupons entity) {
        if (entity.getId() != null) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(entity));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Coupons> update(@PathVariable Long id, @RequestBody Coupons entity) {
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
