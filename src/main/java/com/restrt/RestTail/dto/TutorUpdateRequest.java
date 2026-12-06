package com.restrt.RestTail.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record TutorUpdateRequest(
        @NotBlank(message = "Informe o nome") @Size(max = 100) String name,
        @NotBlank(message = "Informe o telefone") @Size(max = 50) String phone,
        @Past(message = "Data de nascimento inválida") LocalDate birthday,
        @Valid AddressData address) {
}
