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
@Table(name = "order_items")
public class OrderItems {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer quantity;

    @Column(precision = 10, scale = 2)
    private BigDecimal unitPrice;

    @Column(precision = 10, scale = 2)
    private BigDecimal subtotal;

    @ManyToOne
    @JoinColumn(name = "id_order", nullable = false)
    private Orders order;

    @ManyToOne
    @JoinColumn(name = "id_product", nullable = false)
    private Products product;

    @PrePersist
    @PreUpdate
    void calcSubtotal() {
        if (unitPrice != null && quantity != null)
            subtotal = unitPrice.multiply(BigDecimal.valueOf(quantity));
    }

}
