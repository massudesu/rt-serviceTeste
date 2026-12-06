package com.restrt.RestTail.dto;

import com.restrt.RestTail.enums.EmployeesType;
import com.restrt.RestTail.enums.UsersType;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record UserResponse(
        Long id,
        String name,
        String email,
        String phone,
        String cpf,
        UsersType type,
        EmployeesType employeeType,
        LocalDate birthday,
        LocalDate admissionDate,
        LocalDateTime registerDate) {
}
