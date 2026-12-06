package com.restrt.RestTail.dto;

import com.restrt.RestTail.entities.Employees;
import com.restrt.RestTail.enums.EmployeesType;

import java.math.BigDecimal;
import java.time.LocalDate;

public record EmployeeResponse(
        Long id,
        String name,
        String email,
        String phone,
        String cpf,
        EmployeesType employeeType,
        LocalDate admissionDate,
        BigDecimal salary,
        String observations,
        Boolean active) {

    public static EmployeeResponse from(Employees e) {
        return new EmployeeResponse(
                e.getId(),
                e.getUser().getName(),
                e.getUser().getEmail(),
                e.getUser().getPhone(),
                e.getUser().getCpf(),
                e.getEmployeeType(),
                e.getAdmissionDate(),
                e.getSalary(),
                e.getObservations(),
                e.getActive());
    }
}
