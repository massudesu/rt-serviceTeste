package com.restrt.RestTail.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ProfileUpdateRequest(
        @NotBlank(message = "Informe o nome") @Size(max = 100) String name,
        @NotBlank(message = "Informe o telefone") @Size(max = 50) String phone) {
}
