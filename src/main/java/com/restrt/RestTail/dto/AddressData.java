package com.restrt.RestTail.dto;

import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record AddressData(
        @Size(max = 255) String street,
        @Size(max = 10) String number,
        @Size(max = 255) String district,
        @Size(max = 255) String city,
        @Size(min = 2, max = 2, message = "UF deve ter 2 letras") String state,
        @Pattern(regexp = "\\d{5}-\\d{3}", message = "CEP inválido") String cep) {
}
