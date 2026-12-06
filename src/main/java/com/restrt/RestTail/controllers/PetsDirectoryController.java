package com.restrt.RestTail.controllers;

import com.restrt.RestTail.dto.PetRequest;
import com.restrt.RestTail.dto.PetResponse;
import com.restrt.RestTail.dto.PetRow;
import com.restrt.RestTail.dto.PetsOverview;
import com.restrt.RestTail.services.PetsService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/pets")
public class PetsDirectoryController {

    private final PetsService pets;

    public PetsDirectoryController(PetsService pets) {
        this.pets = pets;
    }

    @GetMapping("/overview")
    public PetsOverview overview(@RequestParam(required = false) String q,
                                 @RequestParam(defaultValue = "ALL") String filter) {
        return pets.directory(q, filter);
    }

    @GetMapping("/overview/{id}")
    public PetRow detail(@PathVariable Long id) {
        return pets.detail(id);
    }

    @PostMapping("/register")
    public ResponseEntity<PetResponse> register(@Valid @RequestBody PetRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(pets.registerForTutor(request));
    }
}
