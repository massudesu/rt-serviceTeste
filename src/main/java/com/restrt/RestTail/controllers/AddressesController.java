package com.restrt.RestTail.controllers;

import com.restrt.RestTail.entities.Addresses;
import com.restrt.RestTail.enums.*;
import com.restrt.RestTail.repositories.AddressesRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/addresses")
public class AddressesController {

    private final AddressesRepository repository;

    public AddressesController(AddressesRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Addresses> findAll(@RequestParam(required = false) Long clientId) {
        if (clientId != null) {
            return repository.findByClientId(clientId);
        }
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Addresses> findById(@PathVariable Long id) {
        return repository.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Addresses> create(@RequestBody Addresses entity) {
        if (entity.getId() != null) {
            return ResponseEntity.badRequest().build(); // nao aceita criar id
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(entity));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Addresses> update(@PathVariable Long id, @RequestBody Addresses entity) {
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
