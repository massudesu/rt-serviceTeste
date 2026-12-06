package com.restrt.RestTail.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;

public record PetRequest(
        Long clientId,
        @NotBlank(message = "Informe o nome do pet") @Size(max = 255) String name,
        @NotBlank(message = "Informe a espécie") @Size(max = 255) String species,
        @Size(max = 255) String breed,
        @Size(max = 255) String gender,
        @PastOrPresent(message = "Data de nascimento inválida") LocalDate birthdate,
        @PositiveOrZero(message = "Peso inválido") @DecimalMax(value = "999.99", message = "Peso inválido") BigDecimal weight,
        @Size(max = 30, message = "Microchip deve ter até 30 caracteres") String microchip,
        String observations) {
}
