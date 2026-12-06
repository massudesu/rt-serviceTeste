package com.restrt.RestTail.controllers;

import com.restrt.RestTail.dto.*;
import com.restrt.RestTail.services.AccountsService;
import com.restrt.RestTail.services.TutorsService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/tutors")
public class TutorsController {

    private final TutorsService tutors;
    private final AccountsService accounts;

    public TutorsController(TutorsService tutors, AccountsService accounts) {
        this.tutors = tutors;
        this.accounts = accounts;
    }

    @GetMapping("/{id}")
    public TutorDetail detail(@PathVariable Long id) {
        return accounts.tutorDetail(id);
    }

    @PostMapping
    public ResponseEntity<TutorCreated> create(@Valid @RequestBody TutorRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(accounts.createTutor(request));
    }

    @PutMapping("/{id}")
    public TutorDetail update(@PathVariable Long id, @Valid @RequestBody TutorUpdateRequest request) {
        return accounts.updateTutor(id, request);
    }

    @GetMapping
    public TutorsOverview findAll(@RequestParam(required = false) String q,
                                  @RequestParam(defaultValue = "ALL") String filter) {
        return tutors.list(q, filter);
    }
}
