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
@Table(name = "reports")
public class Reports {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    private String type;

    private LocalDateTime generationDate;

    private LocalDate startPeriod;

    private LocalDate endPeriod;

    private String fileUrl;

    @ManyToOne
    @JoinColumn(name = "id_user", nullable = false)
    private Users user;

    @PrePersist
    void onCreate() {
        if (generationDate == null) generationDate = LocalDateTime.now();
    }

}
