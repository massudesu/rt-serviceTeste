package com.restrt.RestTail.controllers;

import com.restrt.RestTail.entities.Consultations;
import com.restrt.RestTail.enums.*;
import com.restrt.RestTail.repositories.ConsultationsRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/consultations")
public class ConsultationsController {

    private final ConsultationsRepository repository;

    public ConsultationsController(ConsultationsRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Consultations> findAll(@RequestParam(required = false) Long schedulingId) {
        if (schedulingId != null) {
            return repository.findBySchedulingId(schedulingId);
        }
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Consultations> findById(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Consultations> create(@RequestBody Consultations entity) {
        if (entity.getId() != null) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(entity));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Consultations> update(@PathVariable Long id, @RequestBody Consultations entity) {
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
