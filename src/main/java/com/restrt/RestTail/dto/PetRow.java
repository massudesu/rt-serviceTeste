package com.restrt.RestTail.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public record PetRow(
        Long id,
        String name,
        String gender,
        LocalDate birthdate,
        BigDecimal weight,
        String species,
        String category,
        String breed,
        String photo,
        String microchip,
        String observations,
        Long tutorId,
        String tutorName,
        String tutorPhone,
        String tutorCpf,
        String plan,
        LastVisit lastVisit,
        String status,
        String pendingVaccine) {

    public record LastVisit(LocalDateTime dateTime, String employee) {
    }
}
