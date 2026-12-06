package com.restrt.RestTail.controllers;

import com.restrt.RestTail.entities.CartItems;
import com.restrt.RestTail.enums.*;
import com.restrt.RestTail.repositories.CartItemsRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cart-items")
public class CartItemsController {

    private final CartItemsRepository repository;

    public CartItemsController(CartItemsRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<CartItems> findAll(@RequestParam(required = false) Long cartId) {
        if (cartId != null) {
            return repository.findByCartId(cartId);
        }
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CartItems> findById(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<CartItems> create(@RequestBody CartItems entity) {
        if (entity.getId() != null) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(entity));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CartItems> update(@PathVariable Long id, @RequestBody CartItems entity) {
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
