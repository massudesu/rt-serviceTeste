package com.restrt.RestTail.dto;

import java.time.LocalDate;

public record TutorDetail(
        Long id,
        String name,
        String email,
        String phone,
        String cpf,
        LocalDate birthday,
        AddressData address) {
}
