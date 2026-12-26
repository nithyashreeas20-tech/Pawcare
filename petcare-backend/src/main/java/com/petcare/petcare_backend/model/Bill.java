package com.petcare.petcare_backend.model;
// ================================================================
// FILE: src/main/java/com/petcare/model/Bill.java
// ================================================================
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "bills")
@Data @NoArgsConstructor @AllArgsConstructor
public class Bill {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id")
    private Long userId;

    @Column(name = "pet_id")
    private Long petId;

    @Column(name = "boarding_id")
    private Long boardingId;

    @Column(name = "appointment_id")
    private Long appointmentId;

    @Column(name = "grooming_id")
    private Long groomingId;

    @Column(name = "adoption_id")
    private Long adoptionId;

    private String serviceType;   // Vet Appointment, Grooming, Boarding, etc.
    private Double amount;        // bill amount before tax
    private String status = "Pending";  // Pending → Paid

    // @Column columnDefinition sets the SQL type for the column
    @Column(columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private LocalDateTime createdAt = LocalDateTime.now();
}
