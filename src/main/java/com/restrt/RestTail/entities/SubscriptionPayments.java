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
@Table(name = "subscription_payments")
public class SubscriptionPayments {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private PaymentsMethod paymentMethod;

    @Column(precision = 10, scale = 2)
    private BigDecimal price;

    private LocalDateTime paymentDate;

    @Builder.Default
    @Enumerated(EnumType.STRING)
    private PaymentsStatus status = PaymentsStatus.PENDENTE;

    @ManyToOne
    @JoinColumn(name = "id_subscription", nullable = false)
    private Subscriptions subscription;

    @ManyToOne
    @JoinColumn(name = "id_billing")
    private Billings billing;

}
