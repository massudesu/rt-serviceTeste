package com.restrt.RestTail.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record TutorRequest(
        @NotBlank(message = "Informe o nome") @Size(max = 100) String name,
        @NotBlank(message = "Informe o e-mail") @Email(message = "E-mail inválido") @Size(max = 100) String email,
        @NotBlank(message = "Informe o telefone") @Size(max = 50) String phone,
        @NotBlank(message = "Informe o CPF") @Pattern(regexp = "\\d{3}\\.\\d{3}\\.\\d{3}-\\d{2}", message = "CPF inválido") String cpf,
        @NotNull(message = "Informe a data de nascimento") @Past(message = "Data de nascimento inválida") LocalDate birthday,
        @Valid AddressData address) {
}
