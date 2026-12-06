package com.restrt.RestTail.controllers;

import com.restrt.RestTail.entities.OrderItems;
import com.restrt.RestTail.enums.*;
import com.restrt.RestTail.repositories.OrderItemsRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/order-items")
public class OrderItemsController {

    private final OrderItemsRepository repository;

    public OrderItemsController(OrderItemsRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<OrderItems> findAll(@RequestParam(required = false) Long orderId) {
        if (orderId != null) {
            return repository.findByOrderId(orderId);
        }
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderItems> findById(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<OrderItems> create(@RequestBody OrderItems entity) {
        if (entity.getId() != null) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(entity));
    }

    @PutMapping("/{id}")
    public ResponseEntity<OrderItems> update(@PathVariable Long id, @RequestBody OrderItems entity) {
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
