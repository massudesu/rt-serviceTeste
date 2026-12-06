package com.restrt.RestTail.dto;

import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record RegisterRequest(
        @NotBlank(message = "Informe o nome") @Size(max = 100) String name,
        @NotBlank(message = "Informe o e-mail") @Email(message = "E-mail inválido") @Size(max = 100) String email,
        @NotBlank(message = "Informe o telefone") @Size(max = 50) String phone,
        @NotNull(message = "Informe a data de nascimento") @Past(message = "Data de nascimento inválida") LocalDate birthday,
        @NotBlank(message = "Informe o CPF") @Pattern(regexp = "\\d{3}\\.\\d{3}\\.\\d{3}-\\d{2}", message = "CPF inválido") String cpf,
        @NotBlank(message = "Informe a senha") @Size(min = 8, max = 72, message = "A senha deve ter de 8 a 72 caracteres") String password) {
}
