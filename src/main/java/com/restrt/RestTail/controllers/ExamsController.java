package com.restrt.RestTail.controllers;

import com.restrt.RestTail.entities.Exams;
import com.restrt.RestTail.enums.*;
import com.restrt.RestTail.repositories.ExamsRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/exams")
public class ExamsController {

    private final ExamsRepository repository;

    public ExamsController(ExamsRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Exams> findAll(@RequestParam(required = false) Long chartId) {
        if (chartId != null) {
            return repository.findByChartId(chartId);
        }
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Exams> findById(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Exams> create(@RequestBody Exams entity) {
        if (entity.getId() != null) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(entity));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Exams> update(@PathVariable Long id, @RequestBody Exams entity) {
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
