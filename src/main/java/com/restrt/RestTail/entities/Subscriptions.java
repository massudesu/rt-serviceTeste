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
@Table(name = "subscriptions")
public class Subscriptions {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate startDate;

    private LocalDate finishDate;

    @Builder.Default
    private Boolean active = true;

    @ManyToOne
    @JoinColumn(name = "id_client", nullable = false)
    private Clients client;

    @ManyToOne
    @JoinColumn(name = "id_plan", nullable = false)
    private Plans plan;

}
