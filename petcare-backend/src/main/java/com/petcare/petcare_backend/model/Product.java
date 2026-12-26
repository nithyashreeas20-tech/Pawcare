package com.petcare.petcare_backend.model;
// ================================================================
// FILE: src/main/java/com/petcare/model/Product.java
// ================================================================
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "products")
@Data @NoArgsConstructor @AllArgsConstructor
public class Product {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String category;     // Food, Toys, Accessories, Medicine, Grooming
    private Double price;
    private Integer stock;       // available quantity
    private String description;
}
