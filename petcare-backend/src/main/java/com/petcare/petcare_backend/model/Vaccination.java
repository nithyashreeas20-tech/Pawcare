package com.petcare.petcare_backend.model;
// ================================================================
// FILE: src/main/java/com/petcare/model/Vaccination.java
// ================================================================
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "vaccinations")
@Data @NoArgsConstructor @AllArgsConstructor
public class Vaccination {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "pet_id")
    private Long petId;

    @Column(name = "vet_id")
    private Long vetId;

    private String vaccineName;   // e.g. "Rabies"
    private LocalDate dateGiven;  // when vaccine was administered
    private LocalDate nextDueDate; // when next dose is needed
    private String batchNumber;   // vaccine lot number for tracking
    private String notes;
}