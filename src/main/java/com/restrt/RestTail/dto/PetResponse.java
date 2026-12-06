package com.restrt.RestTail.dto;

import com.restrt.RestTail.entities.Pets;

import java.math.BigDecimal;
import java.time.LocalDate;

public record PetResponse(
        Long id,
        String name,
        String species,
        String breed,
        String gender,
        LocalDate birthdate,
        BigDecimal weight,
        String microchip,
        String observations) {

    public static PetResponse from(Pets p) {
        return new PetResponse(p.getId(), p.getName(), p.getSpecies(), p.getBreed(), p.getGender(),
                p.getBirthdate(), p.getWeight(), p.getMicrochip(), p.getObservations());
    }
}
