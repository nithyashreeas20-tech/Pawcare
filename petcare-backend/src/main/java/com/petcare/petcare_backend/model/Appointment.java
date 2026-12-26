package com.petcare.petcare_backend.model;
// ================================================================
// FILE: src/main/java/com/petcare/model/Appointment.java
// ================================================================
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "appointments")
@Data @NoArgsConstructor @AllArgsConstructor
public class Appointment {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Links to the pet, vet, and user tables via foreign keys
    @Column(name = "pet_id")
    private Long petId;

    @Column(name = "vet_id")
    private Long vetId;

    @Column(name = "user_id")
    private Long userId;

    private LocalDate appointmentDate;   // stores date like 2024-12-15
    private LocalTime appointmentTime;   // stores time like 10:00

    private String reason;               // e.g. "General Checkup"
    private String notes;                // extra info from the user

    // Status values: Pending → Confirmed → Completed or Cancelled
    private String status = "Pending";
}
