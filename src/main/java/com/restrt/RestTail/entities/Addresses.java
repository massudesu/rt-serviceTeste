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
@Table(name = "addresses")
public class Addresses {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String street;

    @Column(length = 10)
    private String number;

    private String district;

    private String city;

    @Column(length = 2)
    private String state;

    @Column(length = 9)
    private String cep;

    @ManyToOne
    @JoinColumn(name = "id_client", nullable = false)
    private Clients client;

}
