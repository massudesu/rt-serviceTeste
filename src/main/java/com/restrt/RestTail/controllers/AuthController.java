package com.restrt.RestTail.controllers;

import com.restrt.RestTail.dto.AuthResponse;
import com.restrt.RestTail.dto.LoginRequest;
import com.restrt.RestTail.dto.RegisterRequest;
import com.restrt.RestTail.services.AccountsService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AccountsService accounts;

    public AuthController(AccountsService accounts) {
        this.accounts = accounts;
    }

    @PostMapping("/login")
    public AuthResponse login(@Valid @RequestBody LoginRequest request) {
        return accounts.login(request);
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(accounts.registerClient(request));
    }
}
