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
@Table(name = "employees")
public class Employees {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(columnDefinition = "TEXT")
    private String observations;

    @Enumerated(EnumType.STRING)
    private EmployeesType employeeType;

    private LocalDate admissionDate;

    @Column(precision = 10, scale = 2)
    private BigDecimal salary;

    @Builder.Default
    private Boolean active = true;

    @OneToOne
    @JoinColumn(name = "id_user", nullable = false, unique = true)
    private Users user;

}
