package com.restrt.RestTail.entities;

import com.restrt.RestTail.enums.*;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "pets")
public class Pets {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String species;

    private String breed;

    private String gender;

    private LocalDate birthdate;

    @Column(precision = 5, scale = 2)
    private BigDecimal weight;

    private String photo;

    @Column(length = 30)
    private String microchip;

    @Column(columnDefinition = "TEXT")
    private String observations;

    @ManyToOne
    @JoinColumn(name = "id_client", nullable = false)
    private Clients client;

    // idade calculada a partir da data de nascimento
    @Transient
    public Integer getAge() {
        return birthdate == null ? null : Period.between(birthdate, LocalDate.now()).getYears();
    }

}
