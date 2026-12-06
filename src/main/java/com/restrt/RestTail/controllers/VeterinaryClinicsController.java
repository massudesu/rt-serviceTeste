package com.restrt.RestTail.controllers;

import com.restrt.RestTail.entities.VeterinaryClinics;
import com.restrt.RestTail.enums.*;
import com.restrt.RestTail.repositories.VeterinaryClinicsRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/veterinary-clinics")
public class VeterinaryClinicsController {

    private final VeterinaryClinicsRepository repository;

    public VeterinaryClinicsController(VeterinaryClinicsRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<VeterinaryClinics> findAll() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<VeterinaryClinics> findById(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<VeterinaryClinics> create(@RequestBody VeterinaryClinics entity) {
        if (entity.getId() != null) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(entity));
    }

    @PutMapping("/{id}")
    public ResponseEntity<VeterinaryClinics> update(@PathVariable Long id, @RequestBody VeterinaryClinics entity) {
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
