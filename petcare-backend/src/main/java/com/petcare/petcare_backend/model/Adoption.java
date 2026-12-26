package com.petcare.petcare_backend.model;
// ================================================================
// FILE: src/main/java/com/petcare/model/Adoption.java
// ================================================================
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "adoptions")
@Data @NoArgsConstructor @AllArgsConstructor
public class Adoption {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id")
    private Long userId;

    @Column(name = "adoptable_pet_id")
    private Long adoptablePetId;

    private String petName;
    private String petSpecies;
    private String petBreed;
    private Integer petAge;
    private String petGender;
    private String adopterName;
    private String adopterPhone;

    @Column(length = 500)
    private String adopterAddress;

    private String homeType;
    private String otherPets;

    @Column(length = 1000)
    private String reason;

    private String status = "Pending";  // Pending → Approved → Rejected
}