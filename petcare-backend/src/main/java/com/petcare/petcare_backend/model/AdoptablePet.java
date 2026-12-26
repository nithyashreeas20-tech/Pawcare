package com.petcare.petcare_backend.model;
// ================================================================
// FILE: src/main/java/com/petcare/model/AdoptablePet.java
// ================================================================
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "adoptable_pets")
@Data @NoArgsConstructor @AllArgsConstructor
public class AdoptablePet {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String species;
    private String breed;
    private Integer age;
    private String gender;
}