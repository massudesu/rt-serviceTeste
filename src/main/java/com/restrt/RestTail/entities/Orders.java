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
@Table(name = "orders")
public class Orders {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime orderDate;

    @Builder.Default
    @Enumerated(EnumType.STRING)
    private OrdersStatus status = OrdersStatus.PENDENTE;

    @Column(precision = 10, scale = 2)
    private BigDecimal total;

    @ManyToOne
    @JoinColumn(name = "id_client", nullable = false)
    private Clients client;

    @ManyToOne
    @JoinColumn(name = "id_coupon")
    private Coupons coupon;

    @PrePersist
    void onCreate() {
        if (orderDate == null) orderDate = LocalDateTime.now();
    }

}
