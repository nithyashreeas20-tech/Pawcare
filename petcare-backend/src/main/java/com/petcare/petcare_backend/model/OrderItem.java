package com.petcare.petcare_backend.model;
// ================================================================
// FILE: src/main/java/com/petcare/model/OrderItem.java
// Each item within an order
// ================================================================
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "order_items")
@Data @NoArgsConstructor @AllArgsConstructor
public class OrderItem {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "order_id")
    private Long orderId;

    @Column(name = "product_id")
    private Long productId;

    private Integer quantity;
    private Double price;  // price at time of purchase
}

