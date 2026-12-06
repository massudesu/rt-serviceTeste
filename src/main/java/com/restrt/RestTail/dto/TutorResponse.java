package com.restrt.RestTail.dto;

import java.time.LocalDateTime;
import java.util.List;

public record TutorResponse(
        Long id,
        String name,
        String cpf,
        String phone,
        String district,
        String city,
        String state,
        List<PetInfo> pets,
        String plan,
        LastVisit lastVisit,
        boolean active,
        boolean overdue) {

    public record PetInfo(String name, String breed) {
    }

    public record LastVisit(LocalDateTime dateTime, String service, String employee) {
    }
}
