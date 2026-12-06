package com.restrt.RestTail.dto;

import com.restrt.RestTail.enums.EmployeesType;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;

public record EmployeeRequest(
        @NotBlank(message = "Informe o nome") @Size(max = 100) String name,
        @NotBlank(message = "Informe o e-mail") @Email(message = "E-mail inválido") @Size(max = 100) String email,
        @NotBlank(message = "Informe o telefone") @Size(max = 50) String phone,
        @NotBlank(message = "Informe o CPF") @Pattern(regexp = "\\d{3}\\.\\d{3}\\.\\d{3}-\\d{2}", message = "CPF inválido") String cpf,
        @NotBlank(message = "Informe a senha inicial") @Size(min = 8, max = 72, message = "A senha deve ter de 8 a 72 caracteres") String password,
        @NotNull(message = "Escolha a função do funcionário") EmployeesType employeeType,
        LocalDate admissionDate,
        @PositiveOrZero(message = "Salário inválido") BigDecimal salary,
        String observations) {
}
