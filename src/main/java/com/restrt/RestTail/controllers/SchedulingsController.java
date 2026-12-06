package com.restrt.RestTail.controllers;

import com.restrt.RestTail.entities.Schedulings;
import com.restrt.RestTail.enums.*;
import com.restrt.RestTail.repositories.SchedulingsRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/schedulings")
public class SchedulingsController {

    private final SchedulingsRepository repository;

    public SchedulingsController(SchedulingsRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Schedulings> findAll(@RequestParam(required = false) Long clientId, @RequestParam(required = false) Long petId, @RequestParam(required = false) Long employeeId, @RequestParam(required = false) SchedulingsStatus status) {
        if (clientId != null) {
            return repository.findByClientId(clientId);
        }
        if (petId != null) {
            return repository.findByPetId(petId);
        }
        if (employeeId != null) {
            return repository.findByEmployeeId(employeeId);
        }
        if (status != null) {
            return repository.findByStatus(status);
        }
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Schedulings> findById(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Schedulings> create(@RequestBody Schedulings entity) {
        if (entity.getId() != null) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(entity));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Schedulings> update(@PathVariable Long id, @RequestBody Schedulings entity) {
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
