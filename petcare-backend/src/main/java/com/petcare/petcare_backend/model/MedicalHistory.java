package com.petcare.petcare_backend.model;
// ================================================================
// FILE: src/main/java/com/petcare/model/MedicalHistory.java
// ================================================================
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "medical_history")
@Data @NoArgsConstructor @AllArgsConstructor
public class MedicalHistory {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "pet_id")
    private Long petId;

    @Column(name = "vet_id")
    private Long vetId;

    @Column(name = "appointment_id")
    private Long appointmentId;  // links to the appointment this was for (can be null)

    private LocalDate visitDate;

    @Column(length = 1000)
    private String diagnosis;   // what was wrong with the pet

    @Column(length = 1000)
    private String treatment;   // what was done about it

    @Column(length = 1000)
    private String notes;       // extra vet notes / follow-up advice
}
