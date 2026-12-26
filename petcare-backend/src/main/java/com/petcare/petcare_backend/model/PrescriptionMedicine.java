package com.petcare.petcare_backend.model;
// ================================================================
// FILE: src/main/java/com/petcare/model/PrescriptionMedicine.java
// Each row = one medicine in a prescription
// ================================================================
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "prescription_medicines")
@Data @NoArgsConstructor @AllArgsConstructor
public class PrescriptionMedicine {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String medicineName;   // e.g. "Amoxicillin"
    private String dosage;         // e.g. "250mg"
    private String frequency;      // e.g. "Twice daily"
    private String duration;       // e.g. "7 days"
}