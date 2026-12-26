// ================================================================
// FILE: src/main/java/com/petcare/model/Prescription.java
// ================================================================
package com.petcare.petcare_backend.model;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "prescriptions")
@Data @NoArgsConstructor @AllArgsConstructor
public class Prescription {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "appointment_id")
    private Long appointmentId;

    @Column(name = "pet_id")
    private Long petId;

    @Column(name = "vet_id")
    private Long vetId;

    private LocalDate prescribedDate;

    @Column(length = 2000)
    private String instructions;  // follow-up notes

    @Column(length = 1000)
    private String dietAdvice;

    // One prescription can have MANY medicines
    // @OneToMany creates a separate "prescription_medicines" table automatically
    // cascade = also save/delete medicines when prescription is saved/deleted
    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinColumn(name = "prescription_id")  // foreign key in the medicines table
    private List<PrescriptionMedicine> medicines;
}
