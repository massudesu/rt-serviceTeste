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
@Table(name = "schedulings")
public class Schedulings {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime dateTime;

    @Builder.Default
    @Enumerated(EnumType.STRING)
    private SchedulingsStatus status = SchedulingsStatus.AGENDADO;

    @Column(columnDefinition = "TEXT")
    private String observations;

    @ManyToOne
    @JoinColumn(name = "id_client", nullable = false)
    private Clients client;

    @ManyToOne
    @JoinColumn(name = "id_pet", nullable = false)
    private Pets pet;

    @ManyToOne
    @JoinColumn(name = "id_service", nullable = false)
    private Services service;

    @ManyToOne
    @JoinColumn(name = "id_employee", nullable = false)
    private Employees employee;

    @ManyToOne
    @JoinColumn(name = "id_clinic", nullable = false)
    private VeterinaryClinics clinic;

}
