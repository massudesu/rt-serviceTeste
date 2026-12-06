package com.restrt.RestTail.controllers;

import com.restrt.RestTail.dto.*;
import com.restrt.RestTail.services.AccountsService;
import com.restrt.RestTail.services.PetsService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/me")
public class ProfileController {

    private final AccountsService accounts;
    private final PetsService pets;

    public ProfileController(AccountsService accounts, PetsService pets) {
        this.accounts = accounts;
        this.pets = pets;
    }

    @GetMapping("/address")
    public AddressData address(@AuthenticationPrincipal Jwt jwt) {
        return accounts.myAddress(Long.valueOf(jwt.getSubject()));
    }

    @PutMapping("/address")
    public AddressData saveAddress(@AuthenticationPrincipal Jwt jwt, @Valid @RequestBody AddressData request) {
        return accounts.saveMyAddress(Long.valueOf(jwt.getSubject()), request);
    }

    @GetMapping("/pets")
    public List<PetResponse> myPets(@AuthenticationPrincipal Jwt jwt) {
        return pets.listByClient(accounts.clientOf(Long.valueOf(jwt.getSubject())).getId());
    }

    @PostMapping("/pets")
    public ResponseEntity<PetResponse> addPet(@AuthenticationPrincipal Jwt jwt, @Valid @RequestBody PetRequest request) {
        PetResponse created = pets.create(accounts.clientOf(Long.valueOf(jwt.getSubject())), request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping
    public UserResponse me(@AuthenticationPrincipal Jwt jwt) {
        return accounts.me(Long.valueOf(jwt.getSubject()));
    }

    @PutMapping
    public UserResponse update(@AuthenticationPrincipal Jwt jwt, @Valid @RequestBody ProfileUpdateRequest request) {
        return accounts.updateProfile(Long.valueOf(jwt.getSubject()), request);
    }
}
