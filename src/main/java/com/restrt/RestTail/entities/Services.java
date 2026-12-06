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
@Table(name = "services")
public class Services {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    private String name;

    @Enumerated(EnumType.STRING)
    private ServicesType type;

    @Column(precision = 10, scale = 2)
    private BigDecimal price;

    private Integer duration;

    @Column(columnDefinition = "TEXT")
    private String description;

}
