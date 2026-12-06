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
@Table(name = "billings", uniqueConstraints = {
        @UniqueConstraint(columnNames = "id_order"),
        @UniqueConstraint(columnNames = "id_scheduling")
})
public class Billings {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 30)
    private String number;

    @Enumerated(EnumType.STRING)
    private BillingsType type;

    private LocalDateTime issueDate;

    private LocalDate dueDate;

    @Column(precision = 10, scale = 2)
    private BigDecimal subtotal;

    @Builder.Default
    @Column(precision = 10, scale = 2)
    private BigDecimal discount = BigDecimal.ZERO;

    @Column(precision = 10, scale = 2)
    private BigDecimal total;

    @Builder.Default
    @Enumerated(EnumType.STRING)
    private BillingsStatus status = BillingsStatus.PENDENTE;

    @Column(columnDefinition = "TEXT")
    private String notes;

    @ManyToOne
    @JoinColumn(name = "id_client", nullable = false)
    private Clients client;

    @ManyToOne
    @JoinColumn(name = "id_order")
    private Orders order;

    @ManyToOne
    @JoinColumn(name = "id_scheduling")
    private Schedulings scheduling;

    @ManyToOne
    @JoinColumn(name = "id_subscription")
    private Subscriptions subscription;

    @PrePersist
    @PreUpdate
    void validateAndCalculate() {
        if (issueDate == null) issueDate = LocalDateTime.now();
        if (discount == null) discount = BigDecimal.ZERO;
        total = subtotal.subtract(discount);

        int origins = (order != null ? 1 : 0) + (scheduling != null ? 1 : 0) + (subscription != null ? 1 : 0);
        boolean matches = switch (type) {
            case PEDIDO -> order != null;
            case SERVICO -> scheduling != null;
            case ASSINATURA -> subscription != null;
        };
        if (origins != 1 || !matches)
            throw new IllegalStateException("O faturamento deve ter exatamente uma origem compatível com o tipo " + type);
    }

}
