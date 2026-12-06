package com.restrt.RestTail.controllers;

import com.restrt.RestTail.dto.ActiveRequest;
import com.restrt.RestTail.dto.EmployeeRequest;
import com.restrt.RestTail.dto.EmployeeResponse;
import com.restrt.RestTail.services.AccountsService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/employees")
public class AdminEmployeesController {

    private final AccountsService accounts;

    public AdminEmployeesController(AccountsService accounts) {
        this.accounts = accounts;
    }

    @GetMapping
    public List<EmployeeResponse> findAll() {
        return accounts.listEmployees();
    }

    @PostMapping
    public ResponseEntity<EmployeeResponse> create(@Valid @RequestBody EmployeeRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(accounts.createEmployee(request));
    }

    @PatchMapping("/{id}/active")
    public EmployeeResponse setActive(@PathVariable Long id, @Valid @RequestBody ActiveRequest request) {
        return accounts.setEmployeeActive(id, request.active());
    }
}
