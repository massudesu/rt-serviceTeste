package com.restrt.RestTail.controllers;

import com.restrt.RestTail.entities.Charts;
import com.restrt.RestTail.enums.*;
import com.restrt.RestTail.repositories.ChartsRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/charts")
public class ChartsController {

    private final ChartsRepository repository;

    public ChartsController(ChartsRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Charts> findAll(@RequestParam(required = false) Long petId) {
        if (petId != null) {
            return repository.findByPetId(petId);
        }
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Charts> findById(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Charts> create(@RequestBody Charts entity) {
        if (entity.getId() != null) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(entity));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Charts> update(@PathVariable Long id, @RequestBody Charts entity) {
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
