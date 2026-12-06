package com.restrt.RestTail.controllers;

import com.restrt.RestTail.entities.Payments;
import com.restrt.RestTail.enums.*;
import com.restrt.RestTail.repositories.PaymentsRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/payments")
public class PaymentsController {

    private final PaymentsRepository repository;

    public PaymentsController(PaymentsRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Payments> findAll(@RequestParam(required = false) Long orderId, @RequestParam(required = false) Long billingId, @RequestParam(required = false) PaymentsStatus status) {
        if (orderId != null) {
            return repository.findByOrderId(orderId);
        }
        if (billingId != null) {
            return repository.findByBillingId(billingId);
        }
        if (status != null) {
            return repository.findByStatus(status);
        }
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Payments> findById(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Payments> create(@RequestBody Payments entity) {
        if (entity.getId() != null) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(entity));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Payments> update(@PathVariable Long id, @RequestBody Payments entity) {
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
