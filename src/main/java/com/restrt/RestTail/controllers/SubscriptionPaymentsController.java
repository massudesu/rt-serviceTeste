package com.restrt.RestTail.controllers;

import com.restrt.RestTail.entities.SubscriptionPayments;
import com.restrt.RestTail.enums.*;
import com.restrt.RestTail.repositories.SubscriptionPaymentsRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/subscription-payments")
public class SubscriptionPaymentsController {

    private final SubscriptionPaymentsRepository repository;

    public SubscriptionPaymentsController(SubscriptionPaymentsRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<SubscriptionPayments> findAll(@RequestParam(required = false) Long subscriptionId, @RequestParam(required = false) Long billingId) {
        if (subscriptionId != null) {
            return repository.findBySubscriptionId(subscriptionId);
        }
        if (billingId != null) {
            return repository.findByBillingId(billingId);
        }
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<SubscriptionPayments> findById(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<SubscriptionPayments> create(@RequestBody SubscriptionPayments entity) {
        if (entity.getId() != null) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(entity));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SubscriptionPayments> update(@PathVariable Long id, @RequestBody SubscriptionPayments entity) {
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
