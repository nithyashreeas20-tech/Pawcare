package com.petcare.petcare_backend.model;
// ================================================================
// FILE: src/main/java/com/petcare/model/Grooming.java
// ================================================================
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "grooming")
@Data @NoArgsConstructor @AllArgsConstructor
public class Grooming {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "pet_id")
    private Long petId;

    @Column(name = "user_id")
    private Long userId;

    private String serviceType;      // e.g. "Bath & Dry, Haircut"
    private LocalDate appointmentDate;
    private LocalTime appointmentTime;
    private String notes;
    private Double amount;           // total cost
    private String status = "Pending"; // Pending → Done
}
