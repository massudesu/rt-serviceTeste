package com.restrt.RestTail.dto;

import jakarta.validation.constraints.NotNull;

public record ActiveRequest(@NotNull(message = "Informe o status") Boolean active) {
}
